package com.ss.bytertc.engine.mediaio;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RTCVideoFrame extends a {

    @Retention(RetentionPolicy.SOURCE)
    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public @interface BufferType {
        public static final int PLANAR = 2;
        public static final int RAWDATA = 0;
        public static final int RTCBUFFER = 2;
        public static final int TEXTURE = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public @interface PixelFormat {
        public static final int I420 = 1;
        public static final int NV21 = 3;
        public static final int TEXTURE_2D = 10;
        public static final int TEXTURE_OES = 11;
        public static final int UNKNOW = 0;
    }
}
