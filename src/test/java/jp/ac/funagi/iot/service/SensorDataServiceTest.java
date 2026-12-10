package jp.ac.funagi.iot.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorDataFilter;
import jp.ac.funagi.iot.model.SensorType;
import jp.ac.funagi.iot.repository.RepositoryException;
import jp.ac.funagi.iot.repository.SensorDataRepository;
import jp.ac.funagi.iot.support.JdbcStorageProfile;

/** Test_04：CDI管理のServiceとObjectMapperをQuarkusから取得する。 */
@QuarkusTest
@TestProfile(JdbcStorageProfile.class)
class SensorDataServiceTest {
	@Inject
	SensorDataService service;
	@InjectMock
	SensorDataRepository repository;

	private SensorData sample() {
		return new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C",
				LocalDateTime.parse("2026-11-20T10:00:00"));
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T04_01_正常JSON登録() throws IOException {
		String json = """
				{"sensorId":"TRAIN-01","sensorType":"TEMPERATURE","value":23.5,"unit":"C","measuredAt":"2026-11-20T10:00:00"}
				""";
		service.register(json);
		verify(repository).save(sample());
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T04_02_不正JSON() {
		assertThrows(IOException.class, () -> service.register("{ broken"));
		verify(repository, never()).save(any());
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T04_03_一覧の委譲() {
		List<SensorData> expected = List.of(sample());
		when(repository.findAll(7)).thenReturn(expected);
		assertEquals(expected, service.findAll(7));
		verify(repository).findAll(7);
	}

	/** 追加ケースでも使用する正常な受信JSON。 */
	private String validJson() {
		return """
				{"sensorId":"TRAIN-01","sensorType":"TEMPERATURE","value":23.5,
				 "unit":"C","measuredAt":"2026-11-20T10:00:00"}
				""";
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SDS_03_保存中の障害は伝える() {
		var error = new RepositoryException("DB障害", new IllegalStateException());
		doThrow(error).when(repository).save(any());
		assertSame(error, assertThrows(RepositoryException.class, () -> service.register(validJson())));
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SDS_05_条件付き検索を委譲() {
		SensorDataFilter filter = new SensorDataFilter(SensorType.TEMPERATURE, null, null, 1L);
		when(repository.search(10, filter)).thenReturn(List.of());
		assertEquals(List.of(), service.search(10, filter));
		verify(repository).search(10, filter);
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void SDS_06_取得中の障害は伝える() {
		var error = new RepositoryException("取得障害", new IllegalStateException());
		when(repository.findAll(10)).thenThrow(error);
		assertSame(error, assertThrows(RepositoryException.class, () -> service.findAll(10)));
		when(repository.search(eq(10), any())).thenThrow(error);
		var filter = new SensorDataFilter(SensorType.TEMPERATURE, null, null, null);
		assertSame(error, assertThrows(RepositoryException.class, () -> service.search(10, filter)));
	}
}
