package jp.ac.funagi.iot.resource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.ClientErrorException;

import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorType;
import jp.ac.funagi.iot.resource.error.ErrorResponse;
import jp.ac.funagi.iot.service.SensorDataService;
import jp.ac.funagi.iot.support.CsvStorageProfile;

/** ResourceはCDIから取得して直接メソッドを呼ぶ。HTTPを送信しない。 */
@QuarkusTest
@TestProfile(CsvStorageProfile.class)
class SensorResourceTest {
	@Inject
	SensorResource resource;
	@InjectMock
	SensorDataService service;
	

	@Test
	void T06_01_件数1の取得() {
		// TODO（対応するテスト仕様書を参照）：件数1の取得で、サービスから受け取ったデータが返ることを確認する。
		List<SensorData> expected = List.of(
				new SensorData("TMP01", SensorType.TEMPERATURE, 23.5, "C",LocalDateTime.parse("2026-11-19T10:30:00")));
		when(service.findAll(1)).thenReturn(expected);
		
		List<SensorData> actual = resource.getSensors(1);
		
		assertEquals(expected, actual);
		verify(service).findAll(1);
		
		
	}

	@Test
	void T06_02_上限1000件() {
		// TODO（対応するテスト仕様書を参照）：上限1000件の指定を正常に処理することを確認する。
		List<SensorData> expected = List.of(
				new SensorData("TMP01", SensorType.TEMPERATURE, 23.5, "C",LocalDateTime.parse("2026-11-19T10:30:00")));
		when(service.findAll(1000)).thenReturn(expected);
		
		List<SensorData> actual = resource.getSensors(1000);
		
		assertEquals(expected, actual);
		verify(service).findAll(1000);
		
	}

	@Test
	void T06_03_件数0を拒否() {
		// TODO（対応するテスト仕様書を参照）：下限未満を拒否し、サービス処理を行わないことを確認する。
		ErrorResponse expected = new ErrorResponse("1~1000までの数値を半角で入力して下さい");
		
		ClientErrorException ex = assertThrows(ClientErrorException.class, ()->resource.getSensors(0));
		
		assertEquals(expected, ex.getResponse().getEntity());
		assertEquals(400, ex.getResponse().getStatus());
		verify(service,never()).findAll(0);
	}

	@Test
	void T06_04_件数1001を拒否() {
		// TODO（対応するテスト仕様書を参照）：上限超過を拒否し、サービス処理を行わないことを確認する。
ErrorResponse expected = new ErrorResponse("1~1000までの数値を半角で入力して下さい");
		
		ClientErrorException ex = assertThrows(ClientErrorException.class, ()->resource.getSensors(1001));
		
		assertEquals(expected, ex.getResponse().getEntity());
		assertEquals(400, ex.getResponse().getStatus());
		verify(service,never()).findAll(1001);
	}
}
