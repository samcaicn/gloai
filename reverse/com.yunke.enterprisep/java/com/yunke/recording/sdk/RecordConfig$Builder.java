package com.yunke.recording.sdk;
public class RecordConfig$Builder {
    private final com.yunke.recording.sdk.RecordConfig config;

    public RecordConfig$Builder()
    {
        this.config = new com.yunke.recording.sdk.RecordConfig(0);
        return;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder asrPhraseId(String p2)
    {
        com.yunke.recording.sdk.RecordConfig.a(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder audioSource(int p2)
    {
        com.yunke.recording.sdk.RecordConfig.b(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder bitRate(int p2)
    {
        if (p2 <= 0) {
            p2 = 64000;
        }
        com.yunke.recording.sdk.RecordConfig.c(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig build()
    {
        return this.config;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder channels(int p4)
    {
        if ((p4 != 1) && (p4 != 2)) {
            p4 = 1;
        }
        com.yunke.recording.sdk.RecordConfig.d(this.config, p4);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder enableAsr(boolean p2)
    {
        com.yunke.recording.sdk.RecordConfig.e(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder enableMessageAudioStream(boolean p2)
    {
        com.yunke.recording.sdk.RecordConfig.f(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder extraData(String p2)
    {
        com.yunke.recording.sdk.RecordConfig.g(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder notificationText(String p2)
    {
        com.yunke.recording.sdk.RecordConfig.h(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder notificationTitle(String p2)
    {
        com.yunke.recording.sdk.RecordConfig.i(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder sampleRate(int p2)
    {
        if (p2 <= 0) {
            p2 = 16000;
        }
        com.yunke.recording.sdk.RecordConfig.j(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder savePath(String p2)
    {
        com.yunke.recording.sdk.RecordConfig.k(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder segmentDuration(long p2, java.util.concurrent.TimeUnit p4)
    {
        com.yunke.recording.sdk.RecordConfig.l(this.config, p4.toMillis(p2));
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder segmentDurationMs(long p2)
    {
        com.yunke.recording.sdk.RecordConfig.l(this.config, p2);
        return this;
    }

    public com.yunke.recording.sdk.RecordConfig$Builder stopTime(long p2)
    {
        com.yunke.recording.sdk.RecordConfig.m(this.config, p2);
        return this;
    }
}
