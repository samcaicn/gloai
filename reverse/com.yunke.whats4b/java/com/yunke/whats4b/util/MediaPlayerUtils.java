package com.yunke.whats4b.util;
public class MediaPlayerUtils {
    private static com.yunke.whats4b.util.MediaPlayerUtils mMediaPlayUtils;
    private android.media.MediaPlayer mMediaPlayer;

    private MediaPlayerUtils()
    {
        this.mMediaPlayer = new android.media.MediaPlayer();
        return;
    }

    static synthetic android.media.MediaPlayer access$000(com.yunke.whats4b.util.MediaPlayerUtils p0)
    {
        return p0.mMediaPlayer;
    }

    public static com.yunke.whats4b.util.MediaPlayerUtils getInstance()
    {
        if (com.yunke.whats4b.util.MediaPlayerUtils.mMediaPlayUtils == null) {
            com.yunke.whats4b.util.MediaPlayerUtils.mMediaPlayUtils = new com.yunke.whats4b.util.MediaPlayerUtils();
        }
        return com.yunke.whats4b.util.MediaPlayerUtils.mMediaPlayUtils;
    }

    public int getCurrentPosition()
    {
        int v0_0 = this.mMediaPlayer;
        if ((v0_0 == 0) || (!v0_0.isPlaying())) {
            return 0;
        } else {
            return this.mMediaPlayer.getCurrentPosition();
        }
    }

    public int getDutation()
    {
        int v0_0 = this.mMediaPlayer;
        if ((v0_0 == 0) || (!v0_0.isPlaying())) {
            return 0;
        } else {
            return this.mMediaPlayer.getDuration();
        }
    }

    public boolean isPlaying()
    {
        int v0_0 = this.mMediaPlayer;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isPlaying();
        }
    }

    public void pause()
    {
        android.media.MediaPlayer v0 = this.mMediaPlayer;
        if (v0 != null) {
            v0.pause();
        }
        return;
    }

    public void play(android.content.Context p2, String p3)
    {
        com.yunke.util.YunkeLog.d("MediaPlayerUtils", new StringBuilder().append("录音文件路径").append(p3).toString());
        if (this.mMediaPlayer == null) {
            this.mMediaPlayer = new android.media.MediaPlayer();
        }
        try {
            android.media.MediaPlayer v2_5 = this.mMediaPlayer;
        } catch (android.media.MediaPlayer v2_6) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("play caught > ").append(v2_6.toString()).toString(), v2_6);
            return;
        }
        if (v2_5 != null) {
            v2_5.reset();
        }
        this.mMediaPlayer.setDataSource(p3);
        this.mMediaPlayer.setOnPreparedListener(new com.yunke.whats4b.util.MediaPlayerUtils$1(this));
        this.mMediaPlayer.setOnCompletionListener(new com.yunke.whats4b.util.MediaPlayerUtils$2(this));
        this.mMediaPlayer.setOnErrorListener(new com.yunke.whats4b.util.MediaPlayerUtils$3(this));
        this.mMediaPlayer.prepareAsync();
        return;
    }

    public void releaseMediaPlayer()
    {
        int v0_0 = this.mMediaPlayer;
        if (v0_0 != 0) {
            v0_0.stop();
            this.mMediaPlayer.release();
            this.mMediaPlayer = 0;
        }
        return;
    }

    public void setPlayOnCompleteListener(android.media.MediaPlayer$OnCompletionListener p2)
    {
        android.media.MediaPlayer v0 = this.mMediaPlayer;
        if (v0 != null) {
            v0.setOnCompletionListener(p2);
        }
        return;
    }

    public void stop()
    {
        android.media.MediaPlayer v0_0 = this.mMediaPlayer;
        if ((v0_0 != null) && (v0_0.isPlaying())) {
            this.mMediaPlayer.stop();
        }
        return;
    }

    public void stopMediaPlayer()
    {
        android.media.MediaPlayer v0_0 = this.mMediaPlayer;
        try {
            if (v0_0 != null) {
                v0_0.setOnPreparedListener(0);
                this.mMediaPlayer.setOnCompletionListener(0);
                this.mMediaPlayer.stop();
            }
        } catch (IllegalStateException) {
        }
        this.mMediaPlayer = 0;
        return;
    }
}
