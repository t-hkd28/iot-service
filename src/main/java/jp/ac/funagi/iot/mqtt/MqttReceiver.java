package jp.ac.funagi.iot.mqtt;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;

import jp.ac.funagi.iot.service.SensorDataService;

/**
 * MQTTブローカーに接続し、指定トピックのメッセージを受信するクラス。
 * <p>
 * 受信コールバックではペイロードを文字列に変換して処理をExecutorへ渡す。
 * 保存処理をコールバック内で直接実行しないことで、MQTT受信処理の滞留を抑える。
 * </p>
 */
public class MqttReceiver {

	/** MQTTブローカーの接続先。 */
	private final String brokerUrl;
	/** 購読するMQTTトピック。 */
	private final String topic;
	/** MQTTクライアントID。 */
	private final String clientId;
	/** MQTT通信のQoS。 */
	private final int qos;
	/** MQTTブローカーへの接続に使用するクライアント。 */
	private MqttClient client;
	/** 処理を委譲するサービス。 */
	private final SensorDataService service;

	/** 受信データの保存を別スレッドで実行するExecutor。 */
	private ExecutorService executor;

	/**
	 * MQTT接続情報と、受信データを登録するサービスを設定する。
	 *
	 * @param brokerUrl MQTTブローカーの接続先URL
	 * @param topic 購読するトピック
	 * @param clientId MQTTクライアントID
	 * @param qos MQTT QoSレベル
	 * @param service センサーデータ登録サービス
	 */
	public MqttReceiver(String brokerUrl, String topic, String clientId, int qos, SensorDataService service) {
		this.brokerUrl = brokerUrl;
		this.topic = topic;
		this.clientId = clientId;
		this.qos = qos;
		this.service = service;
	}

	/**
	 * Executorを用意し、ブローカーへ接続してトピックの購読を開始する。
	 * <p>
	 * メッセージ受信時はJSON文字列をExecutorに投入し、別スレッドで登録する。
	 * </p>
	 *
	 * @throws MqttException 接続または購読の開始に失敗した場合
	 */
	public void start() throws MqttException {
		executor = Executors.newSingleThreadExecutor();

		try {
			client = new MqttClient(brokerUrl, clientId, new MemoryPersistence());
			client.connect();
			// MQTTコールバックでは受信データの取り出しと非同期処理への引き渡しだけを行う。
			client.subscribe(topic, qos, (t, message) -> {
				String json = new String(message.getPayload(), StandardCharsets.UTF_8);
				// DBへのI/Oを受信コールバックから切り離して実行する。
				executor.submit(() -> {
					try {
						service.register(json);
					} catch (Exception e) {
						e.printStackTrace();
					}
				});
			});
		} catch (MqttException startEx) {
			try {
				stop();
			} catch (MqttException stopEx) {
				startEx.addSuppressed(stopEx);
			}
			throw startEx;
		}
	}

	/**
	 * MQTT接続を切断・クライアントを解放し、非同期処理用Executorを終了する。
	 *
	 * @throws MqttException MQTTクライアントの切断または解放に失敗した場合
	 */
	public void stop() throws MqttException {
		try {
			if (client != null) {
				try {
					if (client.isConnected()) {
						client.disconnect();
					}
				} finally {
					client.close();
				}
			}
		} finally {
			if (executor != null) {
				executor.shutdown();
			}
		}
	}

}
