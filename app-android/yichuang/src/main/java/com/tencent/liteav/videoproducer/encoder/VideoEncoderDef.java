package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaFormat;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.videobase.i;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface VideoEncoderDef {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum BitrateMode {
        CBR(0),
        VBR(1),
        CQ(2);

        private static final BitrateMode[] d = values();
        public int mValue;

        BitrateMode(int i) {
            this.mValue = i;
        }

        public static BitrateMode a(int i) {
            for (BitrateMode bitrateMode : d) {
                if (i == bitrateMode.mValue) {
                    return bitrateMode;
                }
            }
            return VBR;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class EncodeAbility {
        public boolean a = true;
        public boolean b = false;
        public boolean c = false;

        @CalledByNative("EncodeAbility")
        public boolean isSupportHEVC() {
            return this.c;
        }

        @CalledByNative("EncodeAbility")
        public boolean isSupportRPS() {
            return this.a;
        }

        @CalledByNative("EncodeAbility")
        public boolean isSupportSVC() {
            return this.b;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum EncodeStrategy {
        PREFER_HARDWARE(0),
        PREFER_SOFTWARE(1),
        USE_HARDWARE_ONLY(2),
        USE_SOFTWARE_ONLY(3);

        private static final EncodeStrategy[] e = values();
        public int mValue;

        EncodeStrategy(int i) {
            this.mValue = i;
        }

        public static EncodeStrategy a(int i) {
            for (EncodeStrategy encodeStrategy : e) {
                if (encodeStrategy.mValue == i) {
                    return encodeStrategy;
                }
            }
            return PREFER_HARDWARE;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum EncoderProfile {
        PROFILE_BASELINE(1),
        PROFILE_MAIN(2),
        PROFILE_HIGH(3),
        PROFILE_BASELINERPS(4),
        PROFILE_MAINRPS(5),
        PROFILE_HIGHRPS(6);

        private static final EncoderProfile[] g = values();
        public int mValue;

        EncoderProfile(int i) {
            this.mValue = i;
        }

        public static EncoderProfile a(int i) {
            for (EncoderProfile encoderProfile : g) {
                if (i == encoderProfile.mValue) {
                    return encoderProfile;
                }
            }
            return PROFILE_BASELINE;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class EncoderProperty {
        public a a;
        public ReferenceStrategy b;
        public CodecType c;

        public EncoderProperty(a aVar, ReferenceStrategy referenceStrategy, CodecType codecType) {
            this.a = aVar;
            this.b = referenceStrategy;
            this.c = codecType;
        }

        @CalledByNative("EncoderProperty")
        public int getCodecType() {
            return this.c.mValue;
        }

        @CalledByNative("EncoderProperty")
        public int getEncoderType() {
            return this.a.value;
        }

        @CalledByNative("EncoderProperty")
        public int getReferenceStrategy() {
            return this.b.mValue;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum ReferenceStrategy {
        FIX_GOP(0),
        RPS(1),
        SVC(2),
        UNLIMITED_GOP(3);

        private static final ReferenceStrategy[] e = values();
        public int mValue;

        ReferenceStrategy(int i) {
            this.mValue = i;
        }

        public static ReferenceStrategy a(int i) {
            for (ReferenceStrategy referenceStrategy : e) {
                if (i == referenceStrategy.mValue) {
                    return referenceStrategy;
                }
            }
            return FIX_GOP;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface VideoEncoderDataListener {
        void onEncodedFail(i.a aVar);

        void onEncodedNAL(EncodedVideoFrame encodedVideoFrame, boolean z);

        void onOutputFormatChanged(MediaFormat mediaFormat);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum a {
        HARDWARE(1),
        SOFTWARE(2);

        public int value;

        a(int i) {
            this.value = i;
        }
    }
}
