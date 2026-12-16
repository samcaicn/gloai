package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class v {
    public boolean a = true;
    public boolean b = true;
    private final MediaCodec c;
    private final String d;
    private final VideoEncodeParams e;
    private final ServerVideoProducerConfig f;

    /* renamed from: com.tencent.liteav.videoproducer.encoder.v$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[VideoEncoderDef.EncoderProfile.values().length];
            b = iArr;
            try {
                iArr[VideoEncoderDef.EncoderProfile.PROFILE_MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[VideoEncoderDef.EncoderProfile.PROFILE_HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[VideoEncoderDef.EncoderProfile.PROFILE_BASELINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[VideoEncoderDef.BitrateMode.values().length];
            a = iArr2;
            try {
                iArr2[VideoEncoderDef.BitrateMode.CBR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[VideoEncoderDef.BitrateMode.VBR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[VideoEncoderDef.BitrateMode.CQ.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public v(MediaCodec mediaCodec, String str, VideoEncodeParams videoEncodeParams, ServerVideoProducerConfig serverVideoProducerConfig) {
        this.c = mediaCodec;
        this.d = str;
        this.e = videoEncodeParams;
        this.f = serverVideoProducerConfig;
    }

    @RequiresApi(api = 21)
    private boolean a(int i, MediaCodecInfo.EncoderCapabilities encoderCapabilities) {
        ServerVideoProducerConfig serverVideoProducerConfig;
        Boolean isHardwareEncoderBitrateModeCBRSupported;
        if (i == 2 && (serverVideoProducerConfig = this.f) != null && (isHardwareEncoderBitrateModeCBRSupported = serverVideoProducerConfig.isHardwareEncoderBitrateModeCBRSupported()) != null) {
            return isHardwareEncoderBitrateModeCBRSupported.booleanValue();
        }
        return encoderCapabilities.isBitrateModeSupported(i);
    }

    @RequiresApi(api = 23)
    private static Pair<Integer, Integer> a(MediaFormat mediaFormat) {
        int i;
        int i2 = 0;
        try {
            i = mediaFormat.getInteger("profile");
        } catch (Exception e) {
            LiteavLog.i("MediaFormatBuilder", "get profile fail.", e);
            i = 0;
        }
        try {
            i2 = mediaFormat.getInteger("level");
        } catch (Exception e2) {
            LiteavLog.i("MediaFormatBuilder", "get level fail.", e2);
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @RequiresApi(api = 21)
    private MediaCodecInfo.VideoCapabilities a(int i, int i2) {
        MediaCodecInfo.CodecCapabilities createFromProfileLevel;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 21 && (createFromProfileLevel = MediaCodecInfo.CodecCapabilities.createFromProfileLevel(this.d, i, i2)) != null) {
            return createFromProfileLevel.getVideoCapabilities();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013b  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.media.MediaFormat a() {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.encoder.v.a():android.media.MediaFormat");
    }
}
