package jp.ac.funagi.iot.resource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorAssignmentInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;
import jp.ac.funagi.iot.repository.RepositoryException;
import jp.ac.funagi.iot.service.DeviceService;

/** デバイスAPIのResourceをCDI上で直接呼び出す。 */
@QuarkusTest
class DeviceResourceTest {
	@Inject
	DeviceResource resource;
	@InjectMock
	DeviceService service;

	private DeviceInput input() {
		return new DeviceInput("D1", "測定器", 1L, null);
	}

	private SensorDevice device() {
		return new SensorDevice("D1", "測定器", 1L, "教室", null);
	}

	private void assertStatus(int status, Runnable call) {
		assertEquals(status, assertThrows(WebApplicationException.class, call::run)
				.getResponse().getStatus());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DRS_01_設置場所とデバイスの一覧() {
		var locations = List.of(new SensorLocation(1L, "教室"));
		var devices = List.of(device());
		when(service.findLocations()).thenReturn(locations);
		when(service.findAll()).thenReturn(devices);
		assertEquals(locations, resource.getLocations());
		assertEquals(devices, resource.getDevices());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DRS_02_登録成功は201() {
		assertEquals(201, resource.registerDevice(input()).getStatus());
		verify(service).register(input());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DRS_03_登録時の入力エラーと重複() {
		doThrow(new IllegalArgumentException("無効")).when(service).register(input());
		assertStatus(400, () -> resource.registerDevice(input()));
		reset(service);
		doThrow(new IllegalStateException("重複")).when(service).register(input());
		assertStatus(409, () -> resource.registerDevice(input()));
	}

	@Tag("extension")
	@Tag("I13")
	@Test
	void DRS_04_詳細の取得と未登録() {
		when(service.findById("D1")).thenReturn(device());
		assertEquals(device(), resource.getDevice("D1"));
		assertStatus(404, () -> resource.getDevice("NONE"));
	}

	@Tag("extension")
	@Tag("I13")
	@Test
	void DRS_05_不正IDの拒否() {
		when(service.findById("")).thenThrow(new IllegalArgumentException("無効"));
		assertStatus(400, () -> resource.getDevice(""));
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void DRS_06_更新成功と対象なし() {
		when(service.update("D1", input())).thenReturn(true);
		assertEquals(204, resource.updateDevice("D1", input()).getStatus());
		assertStatus(404, () -> resource.updateDevice("NONE", input()));
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void DRS_07_更新値のエラー() {
		when(service.update("D1", input())).thenThrow(new IllegalArgumentException("無効"));
		assertStatus(400, () -> resource.updateDevice("D1", input()));
	}

	@Tag("extension")
	@Tag("I17")
	@Test
	void DRS_08_削除成功対象なし割当あり() {
		when(service.delete("D1")).thenReturn(true);
		assertEquals(204, resource.deleteDevice("D1").getStatus());
		assertStatus(404, () -> resource.deleteDevice("NONE"));
		when(service.delete("D2")).thenThrow(new IllegalStateException("割当あり"));
		assertStatus(409, () -> resource.deleteDevice("D2"));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DRS_09_割当一覧の取得() {
		when(service.findSensorIds("D1")).thenReturn(List.of("S1"));
		assertEquals(List.of("S1"), resource.getSensorIds("D1"));
		when(service.findSensorIds("NONE")).thenThrow(new NoSuchElementException());
		assertStatus(404, () -> resource.getSensorIds("NONE"));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DRS_10_割当と不正入力と重複() {
		var input = new SensorAssignmentInput("S1");
		assertEquals(201, resource.assignSensor("D1", input).getStatus());
		doThrow(new IllegalArgumentException("無効")).when(service).assign("D2", input);
		assertStatus(400, () -> resource.assignSensor("D2", input));
		doThrow(new IllegalStateException("重複")).when(service).assign("D3", input);
		assertStatus(409, () -> resource.assignSensor("D3", input));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void DRS_11_割当解除成功と対象なし() {
		when(service.unassign("D1", "S1")).thenReturn(true);
		assertEquals(204, resource.unassignSensor("D1", "S1").getStatus());
		assertStatus(404, () -> resource.unassignSensor("D1", "NONE"));
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void DRS_12_予期しないDB障害はそのまま伝える() {
		var problem = new RepositoryException("DB障害", new IllegalStateException());
		when(service.findById("D1")).thenThrow(problem);
		assertSame(problem, assertThrows(RepositoryException.class,
				() -> resource.getDevice("D1")));
	}
}
