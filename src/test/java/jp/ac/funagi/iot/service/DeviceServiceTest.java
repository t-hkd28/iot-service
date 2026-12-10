package jp.ac.funagi.iot.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorAssignmentInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;
import jp.ac.funagi.iot.repository.DeviceRepository;
import jp.ac.funagi.iot.repository.RepositoryException;

/** デバイスの入力値検証と保存処理への委譲。 */
@QuarkusTest
class DeviceServiceTest {
	@Inject
	DeviceService service;
	@InjectMock
	DeviceRepository repository;

	private DeviceInput valid() {
		return new DeviceInput("D1", "測定器", 1L, "説明");
	}

	private SensorDevice device() {
		return new SensorDevice("D1", "測定器", 1L, "実習室", "説明");
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_01_設置場所とデバイス一覧() {
		var locations = List.of(new SensorLocation(1L, "実習室"));
		var devices = List.of(device());
		when(repository.findLocations()).thenReturn(locations);
		when(repository.findAll()).thenReturn(devices);
		assertEquals(locations, service.findLocations());
		assertEquals(devices, service.findAll());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_02_登録成功() {
		service.register(valid());
		verify(repository).insert(valid());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_03_登録情報が未設定() {
		assertThrows(IllegalArgumentException.class, () -> service.register(null));
		verifyNoInteractions(repository);
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_04_登録IDの境界() {
		for (String id : new String[] { null, "", " ", "x".repeat(51) }) {
			assertThrows(IllegalArgumentException.class,
					() -> service.register(new DeviceInput(id, "名", 1L, null)));
		}
		service.register(new DeviceInput("x".repeat(50), "名", 1L, null));
		verify(repository, times(1)).insert(any());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_05_名称の境界() {
		for (String name : new String[] { null, "", " ", "x".repeat(101) }) {
			assertThrows(IllegalArgumentException.class,
					() -> service.register(new DeviceInput("D1", name, 1L, null)));
		}
		service.register(new DeviceInput("D1", "x".repeat(100), 1L, null));
		verify(repository, times(1)).insert(any());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_06_設置場所の境界() {
		for (Long location : new Long[] { null, 0L, -1L }) {
			assertThrows(IllegalArgumentException.class,
					() -> service.register(new DeviceInput("D1", "名称", location, null)));
		}
		verifyNoInteractions(repository);
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_07_説明の境界() {
		service.register(new DeviceInput("D1", "名称", 1L, null));
		service.register(new DeviceInput("D1", "名称", 1L, "x".repeat(300)));
		assertThrows(IllegalArgumentException.class,
				() -> service.register(new DeviceInput("D1", "名称", 1L, "x".repeat(301))));
		verify(repository, times(2)).insert(any());
	}

	@Tag("extension")
	@Tag("I13")
	@Test
	void DSV_08_登録済みと未登録デバイスの検索() {
		when(repository.findById("D1")).thenReturn(device());
		assertEquals(device(), service.findById("D1"));
		assertNull(service.findById("NONE"));
	}

	@Tag("extension")
	@Tag("I13")
	@Test
	void DSV_09_不正なデバイスIDの検索() {
		for (String id : new String[] { null, "", " ", "x".repeat(51) }) {
			assertThrows(IllegalArgumentException.class, () -> service.findById(id));
		}
		verifyNoInteractions(repository);
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void DSV_10_デバイス更新の結果() {
		when(repository.update("D1", valid())).thenReturn(true);
		assertTrue(service.update("D1", valid()));
		assertFalse(service.update("D2", new DeviceInput("D2", "測定器", 1L, "説明")));
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void DSV_11_変更できないID() {
		assertThrows(IllegalArgumentException.class,
				() -> service.update("D1", new DeviceInput("D2", "測定器", 1L, null)));
		verifyNoInteractions(repository);
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void DSV_12_更新時の省略IDと同一ID() {
		service.update("D1", new DeviceInput(null, "測定器", 1L, null));
		service.update("D1", valid());
		verify(repository, times(2)).update(eq("D1"), any());
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void DSV_13_更新時の入力検証() {
		assertThrows(IllegalArgumentException.class,
				() -> service.update("D1", new DeviceInput("D1", "", 1L, null)));
		assertThrows(IllegalArgumentException.class,
				() -> service.update("D1", new DeviceInput("D1", "測定器", 0L, null)));
		verifyNoInteractions(repository);
	}

	@Tag("extension")
	@Tag("I17")
	@Test
	void DSV_14_削除の成功と未登録と不正ID() {
		when(repository.delete("D1")).thenReturn(true);
		assertTrue(service.delete("D1"));
		assertFalse(service.delete("NONE"));
		assertThrows(IllegalArgumentException.class, () -> service.delete(""));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DSV_15_センサー一覧取得はデバイス存在が前提() {
		when(repository.findById("D1")).thenReturn(device());
		when(repository.findSensorIds("D1")).thenReturn(List.of("S1", "S2"));
		assertEquals(List.of("S1", "S2"), service.findSensorIds("D1"));
		assertThrows(NoSuchElementException.class, () -> service.findSensorIds("NONE"));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DSV_16_センサーの割当() {
		when(repository.findById("D1")).thenReturn(device());
		service.assign("D1", new SensorAssignmentInput("S1"));
		verify(repository).assign("D1", "S1");
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DSV_17_未登録デバイスへ割り当て不可() {
		assertThrows(NoSuchElementException.class,
				() -> service.assign("NONE", new SensorAssignmentInput("S1")));
		verify(repository, never()).assign(anyString(), anyString());
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DSV_18_センサー入力の不正値() {
		when(repository.findById("D1")).thenReturn(device());
		assertThrows(IllegalArgumentException.class, () -> service.assign("D1", null));
		for (String sensorId : new String[] { null, "", " ", "x".repeat(51) }) {
			assertThrows(IllegalArgumentException.class,
					() -> service.assign("D1", new SensorAssignmentInput(sensorId)));
		}
		verify(repository, never()).assign(anyString(), anyString());
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DSV_19_センサーIDの最大長() {
		when(repository.findById("D1")).thenReturn(device());
		service.assign("D1", new SensorAssignmentInput("S"));
		service.assign("D1", new SensorAssignmentInput("x".repeat(50)));
		verify(repository, times(2)).assign(eq("D1"), anyString());
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DSV_20_割当解除の成功と対象なし() {
		when(repository.findById("D1")).thenReturn(device());
		when(repository.unassign("D1", "S1")).thenReturn(true);
		assertTrue(service.unassign("D1", "S1"));
		assertFalse(service.unassign("D1", "S2"));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DSV_21_不正な割当解除() {
		assertThrows(NoSuchElementException.class, () -> service.unassign("NONE", "S1"));
		when(repository.findById("D1")).thenReturn(device());
		assertThrows(IllegalArgumentException.class, () -> service.unassign("D1", " "));
		verify(repository, never()).unassign(anyString(), anyString());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DSV_22_保存先の例外は隠さない() {
		var problem = new RepositoryException("DBエラー", new IllegalStateException());
		doThrow(problem).when(repository).insert(any());
		assertSame(problem, assertThrows(RepositoryException.class, () -> service.register(valid())));
	}
}
