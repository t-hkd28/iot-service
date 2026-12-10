package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;

/** デバイスRepositoryの入力検証・戻り値の保護。 */
class AbstractDeviceRepositoryTest {
	private static class Stub extends AbstractDeviceRepository {
		int calls;
		String id;
		String sensorId;
		DeviceInput input;
		boolean outcome = true;
		RuntimeException failure;
		List<SensorLocation> locations = new ArrayList<>();
		List<SensorDevice> devices = new ArrayList<>();
		List<String> sensors = new ArrayList<>();

		private void touched() {
			calls++;
			if (failure != null) {
				throw failure;
			}
		}

		@Override
		protected List<SensorLocation> doFindLocations() {
			touched();
			return locations;
		}

		@Override
		protected List<SensorDevice> doFindAll() {
			touched();
			return devices;
		}

		@Override
		protected SensorDevice doFindById(String id) {
			touched();
			this.id = id;
			return null;
		}

		@Override
		protected void doInsert(DeviceInput input) {
			touched();
			this.input = input;
		}

		@Override
		protected boolean doUpdate(String id, DeviceInput input) {
			touched();
			this.id = id;
			this.input = input;
			return outcome;
		}

		@Override
		protected boolean doDelete(String id) {
			touched();
			this.id = id;
			return outcome;
		}

		@Override
		protected List<String> doFindSensorIds(String id) {
			touched();
			this.id = id;
			return sensors;
		}

		@Override
		protected void doAssign(String id, String sensorId) {
			touched();
			this.id = id;
			this.sensorId = sensorId;
		}

		@Override
		protected boolean doUnassign(String id, String sensorId) {
			touched();
			this.id = id;
			this.sensorId = sensorId;
			return outcome;
		}
	}

	private static DeviceInput input() {
		return new DeviceInput("D1", "測定器", 1L, null);
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void ADR_01_取得一覧は変更不可のコピー() {
		Stub r = new Stub();
		r.locations.add(new SensorLocation(1L, "教室"));
		r.devices.add(new SensorDevice("D1", "測定器", 1L, "教室", null));
		var locations = r.findLocations();
		var devices = r.findAll();
		assertThrows(UnsupportedOperationException.class, () -> locations.clear());
		assertThrows(UnsupportedOperationException.class, () -> devices.clear());
		r.locations.clear();
		r.devices.clear();
		assertEquals(1, locations.size());
		assertEquals(1, devices.size());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void ADR_02_指定IDの検証() {
		Stub r = new Stub();
		r.findById("D1");
		assertEquals("D1", r.id);
		for (String id : new String[] { null, "", " " }) {
			assertThrows(IllegalArgumentException.class, () -> r.findById(id));
		}
		assertEquals(1, r.calls);
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void ADR_03_登録データの検証() {
		Stub r = new Stub();
		r.insert(input());
		assertEquals(input(), r.input);
		assertThrows(IllegalArgumentException.class, () -> r.insert(null));
		assertEquals(1, r.calls);
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void ADR_04_更新値の検証() {
		Stub r = new Stub();
		assertTrue(r.update("D1", input()));
		assertThrows(IllegalArgumentException.class, () -> r.update("", input()));
		assertThrows(IllegalArgumentException.class, () -> r.update("D1", null));
		assertEquals(1, r.calls);
	}

	@Tag("extension")
	@Tag("I17")
	@Test
	void ADR_05_削除IDの検証() {
		Stub r = new Stub();
		assertTrue(r.delete("D1"));
		assertThrows(IllegalArgumentException.class, () -> r.delete(" "));
		assertEquals(1, r.calls);
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void ADR_06_割当センサーの一覧はコピー() {
		Stub r = new Stub();
		r.sensors.add("S1");
		var values = r.findSensorIds("D1");
		assertThrows(UnsupportedOperationException.class, () -> values.add("S2"));
		r.sensors.clear();
		assertEquals(List.of("S1"), values);
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void ADR_07_割当一覧取得のID検証() {
		Stub r = new Stub();
		assertThrows(IllegalArgumentException.class, () -> r.findSensorIds(null));
		assertEquals(0, r.calls);
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void ADR_08_割当処理の委譲() {
		Stub r = new Stub();
		r.assign("D1", "S1");
		assertEquals("D1", r.id);
		assertEquals("S1", r.sensorId);
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void ADR_09_割当IDの不正値() {
		Stub r = new Stub();
		for (String id : new String[] { null, "", " " }) {
			assertThrows(IllegalArgumentException.class, () -> r.assign(id, "S1"));
			assertThrows(IllegalArgumentException.class, () -> r.assign("D1", id));
		}
		assertEquals(0, r.calls);
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void ADR_10_解除処理とIDの検証() {
		Stub r = new Stub();
		assertTrue(r.unassign("D1", "S1"));
		r.outcome = false;
		assertFalse(r.unassign("D1", "S2"));
		assertThrows(IllegalArgumentException.class, () -> r.unassign("", "S1"));
		assertEquals(2, r.calls);
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void ADR_11_具象クラスの例外を伝える() {
		Stub r = new Stub();
		r.failure = new RepositoryException("エラー", new IllegalStateException());
		assertSame(r.failure, assertThrows(RepositoryException.class, r::findAll));
	}
}
