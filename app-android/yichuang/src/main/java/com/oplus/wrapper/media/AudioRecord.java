package com.oplus.wrapper.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AudioRecord {
    private final android.media.AudioRecord mAudioRecord;

    public AudioRecord(android.media.AudioAttributes attributes, android.media.AudioFormat format, int bufferSizeInBytes, int sessionId) throws IllegalArgumentException {
        this.mAudioRecord = new android.media.AudioRecord(attributes, format, bufferSizeInBytes, sessionId);
    }

    public android.media.AudioRecord getAudioRecord() {
        return this.mAudioRecord;
    }
}
