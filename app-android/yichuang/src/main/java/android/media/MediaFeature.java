package android.media;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class MediaFeature {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public @interface MediaHdrType {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class HdrType {
        public static final String DOLBY_VISION = "android.media.feature.hdr.dolby_vision";
        public static final String HDR10 = "android.media.feature.hdr.hdr10";
        public static final String HDR10_PLUS = "android.media.feature.hdr.hdr10_plus";
        public static final String HLG = "android.media.feature.hdr.hlg";

        private HdrType() {
        }
    }
}
