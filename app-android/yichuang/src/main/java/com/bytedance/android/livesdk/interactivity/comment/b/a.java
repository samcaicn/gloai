package com.bytedance.android.livesdk.interactivity.comment.b;

import com.mammon.audiosdk.structures.SAMICoreAudioBuffer;
import java.lang.reflect.Array;

/* compiled from: SamiDataUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static SAMICoreAudioBuffer a(byte[] bArr, float[] fArr) {
        SAMICoreAudioBuffer sAMICoreAudioBuffer = new SAMICoreAudioBuffer();
        sAMICoreAudioBuffer.numberChannels = 1;
        sAMICoreAudioBuffer.numberSamples = bArr.length >> 1;
        sAMICoreAudioBuffer.isInterleave = 0;
        sAMICoreAudioBuffer.data = (float[][]) Array.newInstance((Class<?>) float.class, 1, sAMICoreAudioBuffer.numberSamples);
        for (int i = 0; i < fArr.length; i++) {
            int i2 = i * 2;
            short s = (short) ((bArr[i2] & 255) | (bArr[i2 + 1] << 8));
            if (s == Short.MAX_VALUE) {
                fArr[i] = 1.0f;
            } else {
                fArr[i] = s / 32768.0f;
            }
        }
        sAMICoreAudioBuffer.data[0] = fArr;
        return sAMICoreAudioBuffer;
    }
}
