package jp.ac.funagi.iot.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.inject.Inject;

import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorType;
import jp.ac.funagi.iot.repository.SensorDataRepository;
import jp.ac.funagi.iot.support.CsvStorageProfile;

/** ServiceをCDIから取得し、保存先だけをMockitoで置き換える。 */
@QuarkusTest
@TestProfile(CsvStorageProfile.class)
class SensorDataServiceTest {
	@Inject
	SensorDataService service;
	@InjectMock
	SensorDataRepository repository;

	/**
	 * 正しいJSONが1件のデータに変換され、保存へ渡されることを確認するテスト
	 * @throws IOException
	 */
	@Test
	void T04_01_正常JSON登録() throws IOException {
		// 準備
		String json = """
				{
				"sensorId": "TRAIN-01",
				"sensorType": "TEMPERATURE",
				"value": 23.5,
				"unit": "C",
				"measuredAt": "2026-11-20T10:00:00"
				}
				""";
		SensorData expected = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C",
				LocalDateTime.of(2026, 11, 20, 10, 0, 0));

		// 実行と検証 
		service.register(json);
		verify(repository).save(expected);
	}

	/**
	 * 不正なJSONが保存されず、解析失敗を通知することを確認するテスト
	 * @throws IOException
	 */
	@Test
	void T04_02_不正JSON() throws IOException {
		// 準備
		String json = """
				{
				"sensorId": "TRAIN-01",
				"sensorType": "TEMPERATURE",
				"value": NaN,
				"unit": "C",
				"measuredAt": "2026-11-20T10:00:00"
				}
				""";

		// 実行と検証 
		/*指定したエラーでthrowsされるかを確かめる () -> この処理*/
		assertThrows(IOException.class, () -> service.register(json));
		/*repository が一回も使われていないかを確かめる*/
		verifyNoInteractions(repository);
	}

	/**
	 * 指定件数で保存先へ問い合わせ、取得した一覧が返ることを確認するテスト
	 */
	@Test
	void T04_03_一覧の委譲() {
		SensorData expected = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C",
				LocalDateTime.of(2026, 11, 20, 10, 0, 0));
		List<SensorData> list = new ArrayList<SensorData>();
		list.add(expected);
		
		when(repository.findAll(7)).thenReturn(list);

		List<SensorData> answer = service.findAll(7);

		verify(repository).findAll(7);
		// 準備しておいたデータで、きちんと返ってきているか
		assertEquals(list, answer);
	}
}
