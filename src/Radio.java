public class Radio {
    private int currentStation;
    private int currentVolume;

    // Конструктор (можно не писать, поля по умолчанию = 0)
    public Radio() {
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

    // ---- Сеттер для станции (прямая установка) ----
    public void setStation(int station) {
        if (station >= 0 && station <= 9) {
            currentStation = station;
        }
    }

    // ---- Методы переключения станций ----
    public void nextStation() {
        if (currentStation == 9) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    public void prevStation() {
        if (currentStation == 0) {
            currentStation = 9;
        } else {
            currentStation--;
        }
    }

    // ---- Методы регулировки громкости ----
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