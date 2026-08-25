import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    // ---------- ТЕСТЫ ДЛЯ СТАНЦИЙ (прямая установка) ----------
    @Test
    public void shouldSetStationInRange() {
        Radio radio = new Radio();
        radio.setStation(5);
        Assertions.assertEquals(5, radio.getCurrentStation());
    }

    @Test
    public void shouldNotSetStationBelowZero() {
        Radio radio = new Radio();
        radio.setStation(-1);
        Assertions.assertEquals(0, radio.getCurrentStation()); // осталась 0
    }

    @Test
    public void shouldNotSetStationAboveNine() {
        Radio radio = new Radio();
        radio.setStation(10);
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    // ---------- ТЕСТЫ ДЛЯ КНОПКИ NEXT (СЛЕДУЮЩАЯ) ----------
    @Test
    public void shouldSwitchToNextStationFrom0to1() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.nextStation();
        Assertions.assertEquals(1, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFrom9to0WhenNext() {
        Radio radio = new Radio();
        radio.setStation(9);
        radio.nextStation();
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFrom5to6WhenNext() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.nextStation();
        Assertions.assertEquals(6, radio.getCurrentStation());
    }

    // ---------- ТЕСТЫ ДЛЯ КНОПКИ PREV (ПРЕДЫДУЩАЯ) ----------
    @Test
    public void shouldSwitchToPrevStationFrom1to0() {
        Radio radio = new Radio();
        radio.setStation(1);
        radio.prevStation();
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFrom0to9WhenPrev() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.prevStation();
        Assertions.assertEquals(9, radio.getCurrentStation());
    }

    @Test
    public void shouldSwitchFrom5to4WhenPrev() {
        Radio radio = new Radio();
        radio.setStation(5);
        radio.prevStation();
        Assertions.assertEquals(4, radio.getCurrentStation());
    }

    // ---------- ТЕСТЫ ДЛЯ ГРОМКОСТИ ----------
    @Test
    public void shouldIncreaseVolumeFrom0to1() {
        Radio radio = new Radio();
        radio.increaseVolume();
        Assertions.assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    public void shouldNotIncreaseVolumeAbove100() {
        Radio radio = new Radio();
        // Устанавливаем громкость на 100 (прямого сеттера нет, поэтому "накручиваем")
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        // Попытка увеличить ещё раз
        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    public void shouldNotDecreaseVolumeBelowZero() {
        Radio radio = new Radio();
        // Громкость уже 0
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    // Дополнительный тест: проверка границы громкости 99 -> 100
    @Test
    public void shouldIncreaseVolumeFrom99to100() {
        Radio radio = new Radio();
        for (int i = 0; i < 99; i++) {
            radio.increaseVolume();
        }
        radio.increaseVolume(); // 99 -> 100
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    // Дополнительный тест: проверка границы громкости 1 -> 0
    @Test
    public void shouldDecreaseVolumeFrom1to0() {
        Radio radio = new Radio();
        radio.increaseVolume(); // стало 1
        radio.decreaseVolume(); // стало 0
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }
}