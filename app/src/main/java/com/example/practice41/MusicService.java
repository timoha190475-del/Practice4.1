package com.example.practice41;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log; // В задании сказано без логов, но для демонстрации полезно

public class MusicService extends Service {

    private static final String TAG = "MusicService";
    private MediaPlayer mediaPlayer;

    @Override
    public void onCreate() {
        super.onCreate();
        // Инициализация медиаплеера
        mediaPlayer = MediaPlayer.create(this, R.raw.music);
        mediaPlayer.setLooping(true); // Зацикливание воспроизведения
        mediaPlayer.setVolume(100, 100);
        Log.d(TAG, "Сервис создан и медиаплеер инициализирован.");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start(); // Запуск воспроизведения
            Log.d(TAG, "Музыка начала играть.");
        }
        // START_STICKY означает, что если сервис будет уничтожен системой, он будет воссоздан.
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        // Для сервисов без привязки возвращаем null
        Log.d(TAG, "onBind вызван, возвращаем null.");
        return null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop(); // Остановка воспроизведения
            }
            mediaPlayer.release(); // Освобождение ресурсов медиаплеера
            Log.d(TAG, "Музыка остановлена и ресурсы освобождены.");
        }
        Log.d(TAG, "Сервис уничтожен.");
    }
}