package com.ss.bytertc.engine;

import android.util.Pair;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoStreamDescription.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    public Pair<Integer, Integer> a;
    public int b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public c f982d;

    /* renamed from: e, reason: collision with root package name */
    public b f983e;

    /* compiled from: VideoStreamDescription.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum c {
        SCALE_MODE_AUTO(0),
        SCALE_MODE_STRETCH(1),
        SCALE_MODE_FIT_WITH_CROPPING(2),
        SCALE_MODE_FIT_WITH_FILLING(3);


        /* renamed from: e, reason: collision with root package name */
        private int f991e;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }

        c(int i) {
            this.f991e = i;
        }

        public static c a(int i) {
            return values()[i];
        }

        public int a() {
            return this.f991e;
        }
    }

    /* compiled from: VideoStreamDescription.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        CODEC_MODE_AUTO(0),
        CODEC_MODE_HARDWARE(1),
        CODEC_MODE_SOFTWARE(2);


        /* renamed from: d, reason: collision with root package name */
        private int f985d;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.f985d = i;
        }
    }

    /* compiled from: VideoStreamDescription.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum d {
        CODEC_TYPE_AUTO(0),
        CODEC_TYPE_H264(1),
        CODEC_TYPE_BYTEVC1(2);


        /* renamed from: d, reason: collision with root package name */
        private int f993d;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }

        d(int i) {
            this.f993d = i;
        }
    }

    /* compiled from: VideoStreamDescription.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum b {
        Disabled(0),
        MaintainFramerate(1),
        MaintainQuality(2),
        Balance(3);


        /* renamed from: e, reason: collision with root package name */
        private int f988e;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(int i) {
            this.f988e = i;
        }

        public int a() {
            return this.f988e;
        }
    }

    public h() {
        this.f982d = c.SCALE_MODE_AUTO;
        this.f983e = b.MaintainFramerate;
    }

    public h(int i, int i2, int i3, int i4, int i5) {
        this.f982d = c.SCALE_MODE_AUTO;
        this.f983e = b.MaintainFramerate;
        this.a = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        this.b = i3;
        this.c = i4;
        this.f982d = c.a(i5);
    }

    public boolean a() {
        Pair<Integer, Integer> pair = this.a;
        return pair != null && ((Integer) ZeusTransformUtils.preCheckCast(pair.first, Integer.class, "com.byted.broadcast.lite")).intValue() > 0 && ((Integer) ZeusTransformUtils.preCheckCast(this.a.second, Integer.class, "com.byted.broadcast.lite")).intValue() > 0 && this.b > 0;
    }

    public String toString() {
        return "VideoStreamDescription{videoSize=" + this.a + ", frameRate=" + this.b + ", maxKbps=" + this.c + ", scaleMode=" + this.f982d + ", encodePreference=" + this.f983e + '}';
    }
}
