package jp.ac.funagi.iot.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** 検索条件の入力検証（工程④：SDF）。 */
class SensorDataFilterTest {
	private final LocalDateTime base = LocalDateTime.of(2026, 11, 30, 10, 0);

	@Tag("extension")
	@Tag("I01")
	@Test
	void FIL_01_すべて省略した条件は空() {
		assertTrue(new SensorDataFilter(null, null, null, null).isEmpty());
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void FIL_02_条件が一つでもあれば空ではない() {
		assertFalse(new SensorDataFilter(SensorType.TEMPERATURE, null, null, null).isEmpty());
		assertFalse(new SensorDataFilter(null, base, null, null).isEmpty());
		assertFalse(new SensorDataFilter(null, null, base, null).isEmpty());
		assertFalse(new SensorDataFilter(null, null, null, 1L).isEmpty());
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void FIL_03_開始が終了より前なら許可() {
		assertDoesNotThrow(() -> new SensorDataFilter(null, base, base.plusSeconds(1), 1L));
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void FIL_04_開始終了が同じなら拒否() {
		assertThrows(IllegalArgumentException.class,
				() -> new SensorDataFilter(null, base, base, null));
		assertThrows(IllegalArgumentException.class,
				() -> new SensorDataFilter(null, base.plusSeconds(1), base, null));
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void FIL_05_開始または終了のみの期間指定() {
		assertDoesNotThrow(() -> new SensorDataFilter(null, base, null, null));
		assertDoesNotThrow(() -> new SensorDataFilter(null, null, base, null));
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void FIL_06_設置場所は正の値のみ許可() {
		assertThrows(IllegalArgumentException.class,
				() -> new SensorDataFilter(null, null, null, 0L));
		assertThrows(IllegalArgumentException.class,
				() -> new SensorDataFilter(null, null, null, -1L));
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void FIL_07_正の設置場所IDは許可() {
		assertDoesNotThrow(() -> new SensorDataFilter(null, null, null, 1L));
		assertDoesNotThrow(() -> new SensorDataFilter(null, null, null, 999L));
	}
}
