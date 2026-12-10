package jp.ac.funagi.iot.resource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jakarta.inject.Inject;
import jakarta.ws.rs.ClientErrorException;
import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorDataFilter;
import jp.ac.funagi.iot.model.SensorType;
import jp.ac.funagi.iot.resource.error.ErrorResponse;
import jp.ac.funagi.iot.service.SensorDataService;
import jp.ac.funagi.iot.support.JdbcStorageProfile;

/** Test_06：Quarkus/CDIからResourceを取得。HTTPリクエストは送らない。 */
@QuarkusTest
@TestProfile(JdbcStorageProfile.class)
class SensorResourceTest {
	@Inject
	SensorResource resource;
	@InjectMock
	SensorDataService service;

	private SensorData sample() {
		return new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C",
				LocalDateTime.parse("2026-11-20T10:00:00"));
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T06_01_件数1の取得() {
		List<SensorData> expected = List.of(sample());
		when(service.findAll(1)).thenReturn(expected);
		assertEquals(expected, resource.getSensors(1, null, null, null, null));
		verify(service).findAll(1);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T06_02_上限1000件() {
		when(service.findAll(1000)).thenReturn(List.of());
		assertEquals(List.of(), resource.getSensors(1000, null, null, null, null));
		verify(service).findAll(1000);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T06_03_件数0を拒否() {
		ClientErrorException ex = assertThrows(ClientErrorException.class,
				() -> resource.getSensors(0, null, null, null, null));
		assertEquals(400, ex.getResponse().getStatus());
		assertInstanceOf(ErrorResponse.class, ex.getResponse().getEntity());
		verifyNoInteractions(service);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T06_04_件数1001を拒否() {
		ClientErrorException ex = assertThrows(ClientErrorException.class,
				() -> resource.getSensors(1001, null, null, null, null));
		assertEquals(400, ex.getResponse().getStatus());
		verifyNoInteractions(service);
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SRS_04_三種類の種別検索() {
		for (SensorType type : SensorType.values()) {
			resource.getSensors(10, type.name(), null, null, null);
			verify(service).search(10, new SensorDataFilter(type, null, null, null));
		}
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SRS_05_未指定と空欄は従来一覧() {
		for (String type : new String[] { "", "  " }) {
			resource.getSensors(10, type, null, null, null);
		}
		resource.getSensors(10, null, null, null, null);
		verify(service, times(3)).findAll(10);
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SRS_06_無効な種別は拒否() {
		for (String type : new String[] { "UNKNOWN", "temperature" }) {
			assertEquals(400, assertThrows(ClientErrorException.class,
					() -> resource.getSensors(10, type, null, null, null)).getResponse().getStatus());
		}
		verifyNoInteractions(service);
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void SRS_07_開始日時のみ() {
		var from = LocalDateTime.of(2026, 11, 30, 10, 0);
		resource.getSensors(10, null, "2026-11-30T10:00:00", null, null);
		verify(service).search(10, new SensorDataFilter(null, from, null, null));
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void SRS_08_終了日時のみ() {
		var to = LocalDateTime.of(2026, 11, 30, 11, 0);
		resource.getSensors(10, null, null, "2026-11-30T11:00:00", null);
		verify(service).search(10, new SensorDataFilter(null, null, to, null));
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void SRS_09_日時の範囲指定() {
		var from = LocalDateTime.of(2026, 11, 30, 10, 0);
		var to = from.plusHours(1);
		resource.getSensors(10, null, "2026-11-30T10:00:00", "2026-11-30T11:00:00", null);
		verify(service).search(10, new SensorDataFilter(null, from, to, null));
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void SRS_10_逆転と同時刻は拒否() {
		for (String from : new String[] { "2026-11-30T11:00:00", "2026-11-30T12:00:00" }) {
			assertThrows(ClientErrorException.class, () -> resource.getSensors(
					10, null, from, "2026-11-30T11:00:00", null));
		}
		verifyNoInteractions(service);
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void SRS_11_書式不正と存在しない日付() {
		for (String from : new String[] { "2026/11/30", "2026-02-30T10:00:00" }) {
			assertThrows(ClientErrorException.class,
					() -> resource.getSensors(10, null, from, null, null));
		}
		verifyNoInteractions(service);
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void SRS_12_空欄日時は省略扱い() {
		resource.getSensors(10, null, " ", "", null);
		verify(service).findAll(10);
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void SRS_13_種別と日時の複合条件() {
		var from = LocalDateTime.of(2026, 11, 30, 10, 0);
		resource.getSensors(10, "TEMPERATURE", "2026-11-30T10:00:00", null, null);
		verify(service).search(10, new SensorDataFilter(SensorType.TEMPERATURE, from, null, null));
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void SRS_14_設置場所検索() {
		resource.getSensors(10, null, null, null, 2L);
		verify(service).search(10, new SensorDataFilter(null, null, null, 2L));
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void SRS_15_不正な設置場所() {
		for (long id : new long[] { 0, -1 }) {
			assertThrows(ClientErrorException.class,
					() -> resource.getSensors(10, null, null, null, id));
		}
		verifyNoInteractions(service);
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void SRS_16_種別期間場所の複合条件() {
		var from = LocalDateTime.of(2026, 11, 30, 10, 0);
		var to = from.plusHours(1);
		resource.getSensors(10, "HUMIDITY", "2026-11-30T10:00:00", "2026-11-30T11:00:00", 2L);
		verify(service).search(10, new SensorDataFilter(SensorType.HUMIDITY, from, to, 2L));
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void SRS_17_取得結果ゼロ件() {
		var filter = new SensorDataFilter(SensorType.HUMIDITY, null, null, null);
		when(service.search(10, filter)).thenReturn(List.of());
		assertTrue(resource.getSensors(10, "HUMIDITY", null, null, null).isEmpty());
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void SRS_18_検索時の障害を伝える() {
		var filter = new SensorDataFilter(SensorType.HUMIDITY, null, null, null);
		when(service.search(10, filter)).thenThrow(new IllegalStateException("障害"));
		assertThrows(IllegalStateException.class,
				() -> resource.getSensors(10, "HUMIDITY", null, null, null));
	}
}
