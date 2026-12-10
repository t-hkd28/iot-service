package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorDataFilter;
import jp.ac.funagi.iot.model.SensorType;

/** Test_01：共通処理自体はCDI管理外なので、Quarkusは起動しない。 */
class AbstractSensorDataRepositoryTest {
	private final LocalDateTime time = LocalDateTime.parse("2026-11-20T10:00:00");

	private SensorData sample() {
		return new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", time);
	}

	private static class FakeRepository extends AbstractSensorDataRepository {
		SensorData saved;
		int saveCount, findCount, lastLimit;
		int calls, limit;
		SensorDataFilter filter;
		RuntimeException failure;
		List<SensorData> result = new ArrayList<>();

		@Override
		protected void doSave(SensorData data) {
			if (failure != null) {
				throw failure;
			}
			saved = data;
			saveCount++;
			calls++;
		}

		@Override
		protected List<SensorData> doFindAll(int limit) {
			if (failure != null) {
				throw failure;
			}
			this.limit = limit;
			lastLimit = limit;
			findCount++;
			calls++;
			return result;
		}

		@Override
		protected List<SensorData> doSearch(int limit, SensorDataFilter condition) {
			if (failure != null) {
				throw failure;
			}
			this.limit = limit;
			this.filter = condition;
			calls++;
			return result;
		}
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_01_正常データの保存() {
		FakeRepository repo = new FakeRepository();
		SensorData data = sample();
		repo.save(data);
		assertEquals(1, repo.saveCount);
		assertSame(data, repo.saved);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_02_データ未指定() {
		FakeRepository repo = new FakeRepository();
		assertThrows(IllegalArgumentException.class, () -> repo.save(null));
		assertEquals(0, repo.saveCount);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_03_識別子が不正() {
		FakeRepository repo = new FakeRepository();
		for (String id : new String[] { null, "", "  " }) {
			SensorData data = new SensorData(id, SensorType.TEMPERATURE, 23.5, "C", time);
			assertThrows(IllegalArgumentException.class, () -> repo.save(data));
		}
		assertEquals(0, repo.saveCount);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_04_種別が未指定() {
		FakeRepository repo = new FakeRepository();
		assertThrows(IllegalArgumentException.class,
				() -> repo.save(new SensorData("TRAIN-01", null, 23.5, "C", time)));
		assertEquals(0, repo.saveCount);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_05_単位が不正() {
		FakeRepository repo = new FakeRepository();
		for (String unit : new String[] { null, "", "  " }) {
			SensorData data = new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, unit, time);
			assertThrows(IllegalArgumentException.class, () -> repo.save(data));
		}
		assertEquals(0, repo.saveCount);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_06_測定日時が未指定() {
		FakeRepository repo = new FakeRepository();
		assertThrows(IllegalArgumentException.class,
				() -> repo.save(new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", null)));
		assertEquals(0, repo.saveCount);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_07_取得件数の境界値() {
		FakeRepository repo = new FakeRepository();
		assertTrue(repo.findAll(1).isEmpty());
		assertEquals(1, repo.lastLimit);
		assertTrue(repo.findAll(1000).isEmpty());
		assertEquals(1000, repo.lastLimit);
		assertEquals(2, repo.findCount);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_08_取得件数が不正() {
		FakeRepository repo = new FakeRepository();
		assertThrows(IllegalArgumentException.class, () -> repo.findAll(0));
		assertThrows(IllegalArgumentException.class, () -> repo.findAll(1001));
		assertEquals(0, repo.findCount);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T01_09_一覧を変更できない() {
		FakeRepository repo = new FakeRepository();
		repo.result.add(sample());
		List<SensorData> received = repo.findAll(1);
		assertThrows(UnsupportedOperationException.class, () -> received.add(sample()));
		repo.result.clear();
		assertEquals(1, received.size());
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SR_10_検索件数の両境界() {
		FakeRepository repo = new FakeRepository();
		SensorDataFilter filter = new SensorDataFilter(SensorType.TEMPERATURE, null, null, null);
		repo.search(1, filter);
		assertEquals(1, repo.limit);
		repo.search(1000, filter);
		assertEquals(1000, repo.limit);
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SR_11_検索件数範囲外() {
		FakeRepository repo = new FakeRepository();
		var filter = new SensorDataFilter(SensorType.TEMPERATURE, null, null, null);
		for (int limit : new int[] { 0, 1001 }) {
			assertThrows(IllegalArgumentException.class, () -> repo.search(limit, filter));
		}
		assertEquals(0, repo.calls);
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SR_12_検索条件nullは拒否() {
		FakeRepository repo = new FakeRepository();
		assertThrows(IllegalArgumentException.class, () -> repo.search(100, null));
		assertEquals(0, repo.calls);
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SR_13_検索条件なしは一覧処理へ() {
		FakeRepository repo = new FakeRepository();
		repo.search(100, new SensorDataFilter(null, null, null, null));
		assertEquals(1, repo.calls);
		assertNull(repo.filter);
		assertEquals(100, repo.limit);
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void SR_14_検索結果は変更できないコピー() {
		FakeRepository repo = new FakeRepository();
		repo.result.add(sample());
		List<SensorData> result = repo.search(100, new SensorDataFilter(SensorType.TEMPERATURE, null, null, null));
		assertThrows(UnsupportedOperationException.class, () -> result.clear());
		repo.result.clear();
		assertEquals(1, result.size());
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void SR_15_保存先の異常はそのまま伝える() {
		FakeRepository repo = new FakeRepository();
		var problem = new RepositoryException("故障", new IllegalStateException());
		repo.failure = problem;
		assertSame(problem, assertThrows(RepositoryException.class, () -> repo.save(sample())));
		assertSame(problem, assertThrows(RepositoryException.class, () -> repo.findAll(10)));
		var filter = new SensorDataFilter(SensorType.TEMPERATURE, null, null, null);
		assertSame(problem, assertThrows(RepositoryException.class, () -> repo.search(10, filter)));
	}
}
