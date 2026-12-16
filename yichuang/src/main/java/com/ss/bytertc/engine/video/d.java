package com.ss.bytertc.engine.video;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoEncoderConfiguration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    public c a;
    public com.ss.bytertc.engine.video.a b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public a f1032d;

    /* compiled from: VideoEncoderConfiguration.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        ORIENTATION_MODE_ADAPTIVE(0),
        ORIENTATION_MODE_FIXED_LANDSCAPE(1),
        ORIENTATION_MODE_FIXED_PORTRAIT(2);


        /* renamed from: d, reason: collision with root package name */
        private int f1034d;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.f1034d = i;
        }
    }

    public String toString() {
        return "VideoEncoderConfiguration{dimensions=" + this.a + ", frameRate=" + this.b + ", bitrate=" + this.c + ", orienttationMode=" + this.f1032d + '}';
    }
}
