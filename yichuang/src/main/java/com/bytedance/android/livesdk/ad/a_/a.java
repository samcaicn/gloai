package com.bytedance.android.livesdk.ad.a_;

import android.content.Context;
import android.media.AudioRecord;

/* compiled from: AudioRecorderChecker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements d {
    @Override // com.bytedance.android.livesdk.ad.a_.d
    public boolean a(Context context, String str) {
        return a();
    }

    private static boolean a() {
        AudioRecord audioRecord;
        Exception e;
        int minBufferSize;
        int i;
        try {
            minBufferSize = AudioRecord.getMinBufferSize(44100, 3, 2);
            audioRecord = new AudioRecord(1, 44100, 3, 2, minBufferSize);
        } catch (Exception e2) {
            audioRecord = null;
            e = e2;
        }
        try {
            audioRecord.startRecording();
            if (minBufferSize > 0) {
                i = audioRecord.read(new byte[minBufferSize], 0, minBufferSize);
                try {
                    audioRecord.release();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } else {
                i = 0;
            }
            return i > 0;
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            if (audioRecord != null) {
                try {
                    audioRecord.release();
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }
}
