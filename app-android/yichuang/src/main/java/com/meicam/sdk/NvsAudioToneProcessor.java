package com.meicam.sdk;

import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAudioToneProcessor {
    public static final int AUDIO_TONE_MODE_CARTOON = 2;
    public static final int AUDIO_TONE_MODE_CUSTOM = 5;
    public static final int AUDIO_TONE_MODE_ECHO = 6;
    public static final int AUDIO_TONE_MODE_FASTCARTOON = 3;
    public static final int AUDIO_TONE_MODE_FEMALE = 1;
    public static final int AUDIO_TONE_MODE_MALE = 0;
    public static final int AUDIO_TONE_MODE_MONSTER = 4;
    public static final int AUDIO_TONE_MODE_REVERB = 8;
    public static final int AUDIO_TONE_MODE_WAHWAH = 7;
    private final String TAG;
    private long m_internalObject;

    private NvsAudioToneProcessor() {
        this.TAG = "NvsAudioToneProcessor";
        this.m_internalObject = 0L;
    }

    public NvsAudioToneProcessor(int i) {
        this.TAG = "NvsAudioToneProcessor";
        this.m_internalObject = 0L;
        this.m_internalObject = nativeInit(i);
    }

    private native void nativeClearRemainSamples(long j);

    private native void nativeDestory(long j);

    private native long nativeInit(int i);

    private native void nativeProcessAudioSample(long j, ByteBuffer byteBuffer, int i, int i2, int i3, int i4);

    private native void nativeSetCustomToneModeParam(long j, float f2, float f3, float f4, boolean z);

    public void clearRemainSamples() {
        long j = this.m_internalObject;
        if (j != 0) {
            nativeClearRemainSamples(j);
        }
    }

    public void finalize() {
        long j = this.m_internalObject;
        if (j != 0) {
            nativeDestory(j);
            this.m_internalObject = 0L;
        }
        super.finalize();
    }

    public void processAudioSample(NvsAudioSampleBuffers nvsAudioSampleBuffers) {
        long j = this.m_internalObject;
        if (j != 0) {
            nativeProcessAudioSample(j, nvsAudioSampleBuffers.audioBuffer, nvsAudioSampleBuffers.sampleRate, nvsAudioSampleBuffers.channelCount, nvsAudioSampleBuffers.sampleformat, nvsAudioSampleBuffers.actualSampleCount);
        }
    }

    public void release() {
        long j = this.m_internalObject;
        if (j != 0) {
            nativeDestory(j);
        }
        this.m_internalObject = 0L;
    }

    public void setCustomToneModeParam(float f2, float f3, float f4, boolean z) {
        long j = this.m_internalObject;
        if (j != 0) {
            nativeSetCustomToneModeParam(j, f2, f3, f4, z);
        }
    }
}
