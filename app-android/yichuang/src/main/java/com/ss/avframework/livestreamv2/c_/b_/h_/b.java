package com.ss.avframework.livestreamv2.c_.b_.h_;

import com.ss.avframework.opengl.VideoColorRange;

/* compiled from: RemoteYuvColorRangeReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private int a = -1;
    private long b = 0;
    private int c = 0;

    /* renamed from: d, reason: collision with root package name */
    private long f676d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f677e = -1;

    private String a(int i) {
        return i != 0 ? i != 1 ? "Unknown" : "VideoRange" : "FullRange";
    }

    public long a() {
        int i = this.c;
        if (i > 0) {
            return this.f676d / i;
        }
        return 0L;
    }

    public String b() {
        return a(this.a);
    }

    public String c() {
        return a(VideoColorRange.a(this.f677e));
    }
}
