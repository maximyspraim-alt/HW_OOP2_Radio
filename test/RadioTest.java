import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    // ---------- ТЕСТЫ КОНСТРУКТОРОВ ----------
    @Test
    public void shouldCreateWithDefaultStationsCount() {
        Radio radio = new Radio();
        Assertions.assertEquals(10, radio.getStationsCount());
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void shouldCreateWithCustomStationsCount() {
        Radio radio = new Radio(30);
        Assertions.assertEquals(30, radio.getStationsCount());
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void shouldCreateWithInvalidStationsCount() {
        Radio radio = new Radio(0);
        Assertions.assertEquals(10, radio.getStationsCount()); // защита от 0
    }

    @Test
    public void shouldCreateWithNegativeStationsCount() {
        Radio radio = new Radio(-5);
        Assertions.assertEquals(10, radio.getStationsCount()); // защита от отрицательных
    }

    // ---------- ТЕСТЫ ДЛЯ СТАНЦИЙ (прямая установка) ----------
    @Test
    public void shouldSetStationInRangeForDefault() {
        Radio radio = new Radio();
        radio.setStation(5);
        Assertions.assertEquals(5, radio.getCurrentStation());
    }

    @Test
    public void shouldSetStationInRangeForCustom() {
        Radio radio = new Radio(30);
        radio.setStation(29);
        Assertions.assertEquals(29, radio.getCurrentStation());
    }

    @Test
    public void shouldNotSetStationAboveMaxForDefault() {
        Radio radio = new Radio();
        radio.setStation(10);
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void shouldNotSetStationAboveMaxForCustom() {
        Radio radio = new Radio(30);
        radio.setStation(30);
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void shouldNotSetStationBelowZero() {
        Radio radio = new Radio();
        radio.setStation(-1);
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    // ---------- ТЕСТЫ ДЛЯ КНОПКИ NEXT ----------
    @Test
    public void shouldSwitchToNextStationForDefault() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.nextStation();
        Assertions.assertEquals(6, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFromMaxToZeroForDefault() {
        Radio radio = new Radio();
        radio.setStation(9);
        radio.nextStation();
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchToNextStationForCustom() {
        Radio radio = new Radio(30);
        radio.setStation(5);
        radio.nextStation();
        Assertions.assertEquals(6, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFromMaxToZeroForCustom() {
        Radio radio = new Radio(30);
        radio.setStation(29);
        radio.nextStation();
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    // ---------- ТЕСТЫ ДЛЯ КНОПКИ PREV ----------
    @Test
    public void shouldSwitchToPrevStationForDefault() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.prevStation();
        Assertions.assertEquals(4, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFromZeroToMaxForDefault() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.prevStation();
        Assertions.assertEquals(9, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchToPrevStationForCustom() {
        Radio radio = new Radio(30);
        radio.setStation(5);
        radio.prevStation();
        Assertions.assertEquals(4, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFromZeroToMaxForCustom() {
        Radio radio = new Radio(30);
        radio.setStation(0);
        radio.prevStation();
        Assertions.assertEquals(29, radio.getCurrentStation());
    }

    // ---------- ТЕСТЫ ДЛЯ ГРОМКОСТИ (БЕЗ ИЗМЕНЕНИЙ) ----------
    @Test
    public void shouldIncreaseVolumeFrom0to1() {
        Radio radio = new Radio();
        radio.increaseVolume();
        Assertions.assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    public void shouldNotIncreaseVolumeAbove100() {
        Radio radio = new Radio();
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    public void shouldDecreaseVolumeFrom1to0() {
        Radio radio = new Radio();
        radio.increaseVolume();
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    public void shouldNotDecreaseVolumeBelowZero() {
        Radio radio = new Radio();
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    public void shouldIncreaseVolumeFrom99to100() {
        Radio radio = new Radio();
        for (int i = 0; i < 99; i++) {
            radio.increaseVolume();
        }
        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }
}