package com.music.kitchord.legacy;

import android.app.Activity;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.io.IOException;

/**
 * Minimal API-19-compatible playback shell. Accepts direct audio stream URLs;
 * YouTube Music extraction/authentication is intentionally not implied here.
 */
public final class MainActivity extends Activity {
    private MediaPlayer player;
    private EditText url;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xff101820);
        getWindow().setNavigationBarColor(0xff101820);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 36, 24, 24);
        root.setBackgroundColor(0xff101820);

        TextView title = new TextView(this);
        title.setText("KITCHORD LEGACY");
        title.setTextColor(0xffffffff);
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        status = new TextView(this);
        status.setText("Android 4.4 player • Direct audio streams");
        status.setTextColor(0xffb8c5d1);
        status.setPadding(0, 24, 0, 18);
        root.addView(status);

        url = new EditText(this);
        url.setSingleLine(true);
        url.setHint("https://example.com/audio.mp3");
        url.setTextColor(0xffffffff);
        url.setHintTextColor(0xff8c9aa7);
        root.addView(url);

        Button play = new Button(this);
        play.setText("PLAY STREAM");
        root.addView(play);
        play.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { playUrl(url.getText().toString().trim()); }
        });

        Button stop = new Button(this);
        stop.setText("STOP");
        root.addView(stop);
        stop.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { releasePlayer(); status.setText("Stopped"); }
        });

        TextView note = new TextView(this);
        note.setText("Offline playback: use a local audio player/file manager to open a downloaded audio file. Library and download management will be added after the playback base is verified.");
        note.setTextColor(0xffb8c5d1);
        note.setPadding(0, 28, 0, 0);
        root.addView(note);
        setContentView(root);
    }

    private void playUrl(String source) {
        if (source.length() == 0) {
            Toast.makeText(this, "Enter a direct audio URL", Toast.LENGTH_SHORT).show();
            return;
        }
        releasePlayer();
        player = new MediaPlayer();
        player.setAudioStreamType(AudioManager.STREAM_MUSIC);
        try {
            player.setDataSource(source);
            player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override public void onPrepared(MediaPlayer mp) {
                    mp.start();
                    status.setText("Playing stream");
                }
            });
            player.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override public boolean onError(MediaPlayer mp, int what, int extra) {
                    status.setText("Could not play this stream (format, URL or TLS issue).");
                    releasePlayer();
                    return true;
                }
            });
            status.setText("Connecting…");
            player.prepareAsync();
        } catch (IOException e) {
            status.setText("Invalid or unsupported stream URL");
            releasePlayer();
        }
    }

    private void releasePlayer() {
        if (player != null) {
            try { if (player.isPlaying()) player.stop(); } catch (IllegalStateException ignored) {}
            player.release();
            player = null;
        }
    }

    @Override protected void onDestroy() {
        releasePlayer();
        super.onDestroy();
    }
}
