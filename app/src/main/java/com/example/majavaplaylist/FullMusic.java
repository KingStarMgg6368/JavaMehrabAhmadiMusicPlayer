package com.example.majavaplaylist;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FullMusic extends AppCompatActivity {

    private TextView titleText;
    private ImageView profileImage;
    private SeekBar seekBar;
    private Button btnRewind, btnPlayPause, btnForward;
    private MediaPlayer mediaPlayer;
    private String songTitle;
    private int songResourceId;
    private int imageResourceId;
    private boolean isPlaying = false;
    private Handler handler = new Handler();
    public FullMusic() {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_full_music);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initializeUI();
        getParametersFromIntent();
        setupUI();
        initializeMediaPlayer();
        setupListeners();
        setupSeekBar();
    }

    private void initializeUI() {
        titleText = findViewById(R.id.Title);
        profileImage = findViewById(R.id.Profile);
        seekBar = findViewById(R.id.seekbar);
        btnRewind = findViewById(R.id.seekb);
        btnPlayPause = findViewById(R.id.puse);
        btnForward = findViewById(R.id.seekf);
    }

    private void getParametersFromIntent() {

        Bundle extras = getIntent().getExtras();

        if (extras != null) {
            songTitle = extras.getString("TITLE", "Unknown Title");
            songResourceId = extras.getInt("SONG_RESOURCE_ID", 0);
            imageResourceId = extras.getInt("IMAGE_RESOURCE_ID", R.drawable.ebi);
        } else {

            songTitle = "EBI";
            songResourceId = getResources().getIdentifier("ebi_song", "raw", getPackageName());
            imageResourceId = R.drawable.ebi;
        }
    }

    private void setupUI() {
        if (titleText != null && songTitle != null) {
            titleText.setText(songTitle);
        }
        if (profileImage != null && imageResourceId != 0) {
            profileImage.setImageResource(imageResourceId);
        }
    }

    private void initializeMediaPlayer() {
        try {
            if (songResourceId != 0) {
                mediaPlayer = MediaPlayer.create(this, songResourceId);
                if (mediaPlayer != null) {
                    seekBar.setMax(mediaPlayer.getDuration());
                    btnPlayPause.setText("▶");
                }
            } else {
                Toast.makeText(this, "No audio file found", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error loading audio", Toast.LENGTH_SHORT).show();
        }
    }

    private void setupListeners() {

        btnPlayPause.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                if (isPlaying) {
                    pauseMusic();
                } else {
                    playMusic();
                }
            }
        });


        btnRewind.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                int newPosition = currentPosition - 10000;

                if (newPosition < 0) {
                    newPosition = 0;
                }

                mediaPlayer.seekTo(newPosition);
                updateSeekBar();
                Toast.makeText(this, "Backward 10 seconds", Toast.LENGTH_SHORT).show();
            }
        });

        btnForward.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                int duration = mediaPlayer.getDuration();
                int newPosition = currentPosition + 10000;

                if (newPosition > duration) {
                    newPosition = duration;
                }

                mediaPlayer.seekTo(newPosition);
                updateSeekBar();
                Toast.makeText(this, "Forward 10 seconds", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupSeekBar() {
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    private void playMusic() {
        if (mediaPlayer != null && !isPlaying) {
            mediaPlayer.start();
            isPlaying = true;
            btnPlayPause.setText("⏸");
            startSeekBarUpdate();
        }
    }

    private void pauseMusic() {
        if (mediaPlayer != null && isPlaying) {
            mediaPlayer.pause();
            isPlaying = false;
            btnPlayPause.setText("▶");
            stopSeekBarUpdate();
        }
    }

    private void startSeekBarUpdate() {
        handler.postDelayed(updateSeekBarRunnable, 100);
    }

    private void stopSeekBarUpdate() {
        handler.removeCallbacks(updateSeekBarRunnable);
    }

    private void updateSeekBar() {
        if (mediaPlayer != null && seekBar != null) {
            seekBar.setProgress(mediaPlayer.getCurrentPosition());
        }
    }

    private Runnable updateSeekBarRunnable = new Runnable() {
        @Override
        public void run() {
            if (mediaPlayer != null && isPlaying) {
                updateSeekBar();

                if (mediaPlayer.getCurrentPosition() >= mediaPlayer.getDuration() - 100) {
                    pauseMusic();
                    seekBar.setProgress(0);
                    Toast.makeText(FullMusic.this, "Playback finished", Toast.LENGTH_SHORT).show();
                } else {
                    handler.postDelayed(this, 100);
                }
            }
        }
    };

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            if (isPlaying) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
        handler.removeCallbacks(updateSeekBarRunnable);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isPlaying) {
            pauseMusic();
        }
    }
}