public class Radio {
    private int currentStation;
    private int currentVolume;
    private int stationsCount;  // НОВОЕ ПОЛЕ — количество станций

    // Конструктор по умолчанию (10 станций)
    public Radio() {
        this.stationsCount = 10;
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    // НОВЫЙ КОНСТРУКТОР — с указанием количества станций
    public Radio(int stationsCount) {
        if (stationsCount <= 0) {
            this.stationsCount = 10; // защита от некорректного значения
        } else {
            this.stationsCount = stationsCount;
        }
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    // ---- Геттеры ----
    public int getCurrentStation() {
        return currentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public int getStationsCount() {  // НОВЫЙ ГЕТТЕР (для тестов)
        return stationsCount;
    }

    // ---- Сеттер для станции (прямая установка) ----
    public void setStation(int station) {
        if (station >= 0 && station < stationsCount) {
            currentStation = station;
        }
    }

    // ---- Методы переключения станций (ОБНОВЛЕНЫ!) ----
    public void nextStation() {
        if (currentStation == stationsCount - 1) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    public void prevStation() {
        if (currentStation == 0) {
            currentStation = stationsCount - 1;
        } else {
            currentStation--;
        }
    }

    // ---- Методы регулировки громкости (БЕЗ ИЗМЕНЕНИЙ) ----
    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume++;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume--;
        }
    }
}