package jp.ac.funagi.iot.mqtt;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;

import jp.ac.funagi.iot.service.SensorDataService;

/** 【訓練生実装】MQTT受信と非同期保存処理への引き渡しを担当する。 */
public class MqttReceiver {

    private final String brokerUrl;
    private final String topic;
    private final String clientId;
    private final int qos;
    private final SensorDataService service;
    private MqttClient client;
    private ExecutorService executor;


    public MqttReceiver(String brokerUrl, String topic, String clientId, int qos, SensorDataService service) {
        this.brokerUrl = brokerUrl;
        this.topic = topic;
        this.clientId = clientId;
        this.qos = qos;
        this.service = service;
    }

    public void start() throws MqttException {
        // 保存処理用Executorを用意する。
    	executor = Executors.newSingleThreadExecutor();
    	
        // MqttClientを生成し、ブローカーへ接続する。
    	client = new MqttClient(brokerUrl, clientId);
    	MqttConnectOptions options = new MqttConnectOptions();
    	// 継続データ取得のためCleanSessionをfalseにしてみる
    	options.setCleanSession(false);
    	options.setAutomaticReconnect(true);
    	client.connect(options);
    	
        // topicをsubscribeし、受信コールバックを登録する。
    	client.subscribe(topic, qos, (topic, message) -> {
    		
            // コールバック内ではJSON文字列化とexecutor.submitだけを行う。
    		byte[] jsonBytes = message.getPayload();
    		String json = new String(jsonBytes, StandardCharsets.UTF_8);
    		
    		executor.submit(() -> {
    			try {
    		        // submitされたタスクからservice.register(json)を呼び出す。
					service.register(json);
				} catch (IOException e) {
					// 例外を握りつぶす。
					e.printStackTrace();
				}
    		});
    	});
    }

    public void stop() throws MqttException {
    	if (client != null) {
			if (client.isConnected()) {
				try {
			        // 接続中ならdisconnect
					client.disconnect();
				} catch (MqttException e) {
					e.printStackTrace();
				}
			}
			try {
				// clientをclose
				client.close();
			} catch (MqttException e) {
				e.printStackTrace();
			}
		}
    	if (executor != null) {
    		// executorをshutdown
        	executor.shutdown();
		}

    }
}
