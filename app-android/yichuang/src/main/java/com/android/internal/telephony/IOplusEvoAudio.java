package com.android.internal.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusEvoAudio {
    public static final IOplusEvoAudio DEFAULT = new IOplusEvoAudio() { // from class: com.android.internal.telephony.IOplusEvoAudio.1
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface AudioDataListener {
        void onAudioRecordData(byte[] bArr);
    }

    default void initEvoAudio() {
    }

    default boolean initEvoPlaying() {
        return false;
    }

    default boolean initEvoRecording() {
        return false;
    }

    default boolean onEvoAudioDataReceived(byte[] bArr) {
        return false;
    }

    default void setEvoMute(boolean z) {
    }

    default boolean startEvoPlaying() {
        return false;
    }

    default boolean startEvoRecording() {
        return false;
    }

    default boolean stopEvoPlaying() {
        return false;
    }

    default boolean stopEvoRecording() {
        return false;
    }
}
