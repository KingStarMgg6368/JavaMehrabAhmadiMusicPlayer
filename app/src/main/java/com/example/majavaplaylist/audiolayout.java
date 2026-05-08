package com.example.majavaplaylist;

import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.os.Handler;
public class audiolayout extends LinearLayout {

    private ImageView imageView;
    private TextView titleText;
    private SeekBar seekBar;
    private MediaPlayer mediaPlayer;
    private Handler handler = new Handler();

    private String title = "Ebi";
    private int imageResource = R.mipmap.ic_launcher_round;
    private int audioRawResource = -1;
    private boolean isPlaying = false;
    private int currentPosition = 0;

    private Runnable updateSeekBar = new Runnable() {
        @Override
        public void run() {
            if (mediaPlayer != null && isPlaying) {
                seekBar.setProgress(mediaPlayer.getCurrentPosition());
                handler.postDelayed(this, 1000);
            }
        }
    };

    public audiolayout(Context context) {
        super(context);
        init(null);
    }

    public audiolayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
    }

    public audiolayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        inflate(getContext(), R.layout.audiolayout, this);


        imageView = findViewById(R.id.custom_image);
        titleText = findViewById(R.id.custom_title);
        seekBar = findViewById(R.id.custom_seekbar);

        if (attrs != null) {
            TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.CustomPlayerView);

            // Get parameters
            String titleAttr = a.getString(R.styleable.CustomPlayerView_title);
            if (titleAttr != null) {
                title = titleAttr;
                titleText.setText(title);
            }

            int imageAttr = a.getResourceId(R.styleable.CustomPlayerView_customImage, -1);
            if (imageAttr != -1) {
                imageResource = imageAttr;
                imageView.setImageResource(imageResource);
            }

            audioRawResource = a.getResourceId(R.styleable.CustomPlayerView_audioRaw, -1);

            a.recycle();

            // Setup audio if provided
            if (audioRawResource != -1) {
                setupAudio(audioRawResource);
            }
        }

        setupSeekBarListener();
    }

    private void setupAudio(int rawResourceId) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }

        mediaPlayer = MediaPlayer.create(getContext(), rawResourceId);

        if (mediaPlayer != null) {
            mediaPlayer.setOnPreparedListener(mp -> {
                seekBar.setMax(mediaPlayer.getDuration());
                if (currentPosition > 0) {
                    mediaPlayer.seekTo(currentPosition);
                }
            });

            mediaPlayer.setOnCompletionListener(mp -> {
                isPlaying = false;
                seekBar.setProgress(0);
                currentPosition = 0;
                handler.removeCallbacks(updateSeekBar);
            });
        }
    }

    private void setupSeekBarListener() {
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                    currentPosition = progress;
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    // Public methods to control the player
    public void play() {
        if (mediaPlayer != null && !isPlaying) {
            mediaPlayer.start();
            isPlaying = true;
            handler.post(updateSeekBar);
        }
    }

    public void pause() {
        if (mediaPlayer != null && isPlaying) {
            mediaPlayer.pause();
            isPlaying = false;
            handler.removeCallbacks(updateSeekBar);
        }
    }

    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
            isPlaying = false;
            currentPosition = 0;
            seekBar.setProgress(0);
            handler.removeCallbacks(updateSeekBar);
        }
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    public void setTitle(String title) {
        this.title = title;
        titleText.setText(title);
    }

    public void setCustomImage(int resourceId) {
        this.imageResource = resourceId;
        imageView.setImageResource(resourceId);
    }

    public void setAudioRaw(int resourceId) {
        this.audioRawResource = resourceId;
        setupAudio(resourceId);
    }

    public int getCurrentPosition() {
        return mediaPlayer != null ? mediaPlayer.getCurrentPosition() : 0;
    }

    public int getDuration() {
        return mediaPlayer != null ? mediaPlayer.getDuration() : 0;
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        handler.removeCallbacks(updateSeekBar);
    }
}