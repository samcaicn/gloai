package com.itgsa.opensdk.roiencode;

import android.media.MediaCodec;
import android.media.MediaFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface RoiEncodeInterface {
    int enableRoiEncode(MediaFormat mediaFormat, int i);

    boolean isRoiEncodeEnable(MediaCodec mediaCodec);

    @Deprecated
    int isRoiEncodeSupported();

    int isRoiEncodeSupported(MediaCodec mediaCodec);

    int setRoiParameter(MediaCodec mediaCodec, String str, long j);
}
