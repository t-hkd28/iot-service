package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorType;

/** Test_01：共通処理はCDIの外でテストする。 */
class AbstractSensorDataRepositoryTest {
	private final LocalDateTime time = LocalDateTime.parse("2026-11-20T10:00:00");

	private SensorData sample() {
		return new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", time);
	}

	private static class FakeRepository extends AbstractSensorDataRepository {
		SensorData saved;
		int saveCount, findCount, lastLimit;
		List<SensorData> result = new ArrayList<>();

		@Override
		protected void doSave(SensorData data) {
			saved = data;
			saveCount++;
		}

		@Override
		protected List<SensorData> doFindAll(int limit) {
			lastLimit = limit;
			findCount++;
			return result;
		}
	}

	@Test
	void T01_01_正常データの保存() {
		// 準備
		FakeRepository repository = new FakeRepository();
		SensorData data = sample();
		
		// 実行
		repository.save(data);
		
		// 検証
		assertEquals(1, repository.saveCount);
		assertSame(data, repository.saved);
	}

	@Test
	void T01_02_データ未指定() {
		// 準備
		FakeRepository repository = new FakeRepository();
		
		// 実行
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(null);
		});
		
		// 検証
		assertEquals(0, repository.saveCount);
	}

	@Test
	void T01_03_識別子が不正() {
		// 準備
		FakeRepository repository = new FakeRepository();
		SensorData nullIdData = new SensorData(null, SensorType.TEMPERATURE, 23.5, "C", time);
		SensorData emptyData = new SensorData("", SensorType.TEMPERATURE, 23.5, "C", time);
		SensorData blankData = new SensorData(" ", SensorType.TEMPERATURE, 23.5, "C", time);
		
		// 実行
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(nullIdData);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(emptyData);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(blankData);
		});
		
		// 検証
		assertEquals(0, repository.saveCount);
	}

	@Test
	void T01_04_種別が未指定() {
		// 準備
		FakeRepository repository = new FakeRepository();
		SensorData data = new SensorData("TRAIN-01", null, 23.5, "C", time);
		
		// 実行
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(data);
		});
		
		// 検証
		assertEquals(0, repository.saveCount);
	}

	@Test
	void T01_05_単位が不正() {
		// 準備
		FakeRepository repository = new FakeRepository();
		SensorData nullData = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, null, time);
		SensorData emptyData = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "", time);
		SensorData blankData = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, " ", time);
		
		// 実行
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(nullData);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(emptyData);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(blankData);
		});
		
		// 検証
		assertEquals(0, repository.saveCount);
	}

	@Test
	void T01_06_測定日時が未指定() {
		// 準備
		FakeRepository repository = new FakeRepository();
		SensorData data = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", null);
		
		// 実行
		assertThrows(IllegalArgumentException.class, () -> {
			repository.save(data);
		});
		
		// 検証
		assertEquals(0, repository.saveCount);
	}

	@Test
	void T01_07_取得件数の境界値() {
		// 準備
		FakeRepository repository = new FakeRepository();
		repository.result.clear();
		
		// 実行
		List<SensorData> listMin = repository.findAll(1);
		
		
		// 検証
		assertEquals(0, listMin.size());
		assertEquals(1, repository.findCount);
		assertEquals(1, repository.lastLimit);
		
		List<SensorData> listMax = repository.findAll(1000);
		
		assertEquals(0, listMax.size());
		assertEquals(2, repository.findCount);
		assertEquals(1000, repository.lastLimit);
	}

	@Test
	void T01_08_取得件数が不正() {
		// 準備
		FakeRepository repository = new FakeRepository();
		repository.result.clear();
				
		// 実行
		assertThrows(IllegalArgumentException.class, () -> {
			repository.findAll(0);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			repository.findAll(1001);
		});
		
		// 検証
		assertEquals(0, repository.findCount);
	}

	@Test
	void T01_09_一覧を変更できない() {
		// 準備
		FakeRepository repository = new FakeRepository();
		SensorData data1 = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", time);
		SensorData data2 = new SensorData("TRAIN-02", SensorType.TEMPERATURE, 25.5, "C", time);
		repository.result = new ArrayList<>();
		repository.result.add(data1);
		
		// 実行
		List<SensorData> list = repository.findAll(10);
		
		// 検証
		assertThrows(UnsupportedOperationException.class, () -> {
			list.add(data2);
		});
		repository.result.add(data2);
		assertEquals(1, list.size());
		assertSame(data1, list.get(0));
	}
}
