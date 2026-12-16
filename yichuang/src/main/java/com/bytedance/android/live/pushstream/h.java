package com.bytedance.android.live.pushstream;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveStreamConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {
    boolean A;
    int B;
    boolean C;
    boolean D;
    String E;
    boolean F;
    String G;
    String H;
    AssetManager I;
    Object J;
    String K;
    boolean L;
    int M;
    boolean N;
    String O;
    IStreamBuildLifecycle P;
    Context a;
    String b;
    int c;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
    boolean m;
    int n;
    int o;
    long p;
    int q;
    int r;
    com.bytedance.android.live.pushstream.c.a s;
    com.bytedance.android.live.pushstream.monitor.a t;
    com.bytedance.android.live.pushstream.c.b u;
    Intent v;
    int w;
    int x;
    int y;
    float z;

    h(a aVar) {
        this.A = true;
        this.a = ZeusTransformUtils.wrapperContext(aVar.a, "com.byted.broadcast.lite");
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.k = aVar.i;
        this.l = aVar.j;
        this.m = aVar.k;
        this.n = aVar.l;
        this.o = aVar.m;
        this.p = aVar.n;
        this.q = aVar.o;
        this.r = aVar.p;
        this.s = aVar.E;
        this.u = aVar.t;
        this.t = aVar.F;
        this.v = aVar.q;
        this.w = aVar.r;
        this.x = aVar.s;
        this.y = aVar.u;
        this.G = aVar.v;
        this.z = aVar.w;
        this.A = aVar.x;
        this.B = aVar.y;
        this.C = aVar.z;
        this.D = aVar.A;
        this.E = aVar.B;
        this.F = aVar.C;
        this.H = aVar.D;
        this.I = aVar.G;
        this.K = aVar.H;
        this.J = aVar.I;
        this.L = aVar.J;
        this.j = aVar.L;
        this.i = aVar.K;
        this.M = aVar.M;
        this.N = aVar.N;
        this.O = aVar.O;
        this.P = aVar.P;
    }

    /* compiled from: LiveStreamConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        boolean A;
        String B;
        boolean C;
        String D;
        com.bytedance.android.live.pushstream.c.a E;
        com.bytedance.android.live.pushstream.monitor.a F;
        AssetManager G;
        String H;
        Object I;
        boolean J;
        int K;
        int L;
        int M;
        boolean N;
        String O;
        IStreamBuildLifecycle P;
        Context a;
        String b;
        int c;
        int d;
        int e;
        int f;
        int g;
        int h;
        int i;
        int j;
        boolean k;
        int l;
        int m;
        long n;
        int o;
        int p;
        Intent q;
        int r;
        int s;
        com.bytedance.android.live.pushstream.c.b t;
        int u;
        String v;
        float w;
        boolean x;
        int y;
        boolean z;

        public a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.r = -1;
            this.s = -1;
            this.C = true;
            this.M = 2;
            this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public a a(com.bytedance.android.live.pushstream.c.a aVar) {
            this.E = (com.bytedance.android.live.pushstream.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.pushstream.c.a.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(com.bytedance.android.live.pushstream.c.b bVar) {
            this.t = (com.bytedance.android.live.pushstream.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.c.b.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(com.bytedance.android.live.pushstream.monitor.a aVar) {
            this.F = (com.bytedance.android.live.pushstream.monitor.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.pushstream.monitor.a.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(int i) {
            this.r = i;
            return this;
        }

        public a a(String str) {
            this.v = str;
            return this;
        }

        public a a(boolean z) {
            this.N = z;
            return this;
        }

        public h a() {
            int i = this.d;
            if (i == 0) {
                i = 500;
            }
            this.d = i;
            int i2 = this.e;
            if (i2 == 0) {
                i2 = 200;
            }
            this.e = i2;
            int i3 = this.f;
            if (i3 == 0) {
                i3 = 800;
            }
            this.f = i3;
            int i4 = this.i;
            if (i4 == 0) {
                i4 = 360;
            }
            this.i = i4;
            int i5 = this.j;
            if (i5 == 0) {
                i5 = 640;
            }
            this.j = i5;
            int i6 = this.g;
            if (i6 == 0) {
                i6 = 15;
            }
            this.g = i6;
            int i7 = this.m;
            if (i7 == 0) {
                i7 = 9;
            }
            this.m = i7;
            long j = this.n;
            if (j == 0) {
                j = 60000;
            }
            this.n = j;
            int i8 = this.o;
            if (i8 == 0) {
                i8 = 44100;
            }
            this.o = i8;
            this.p = this.p != 2 ? 1 : 2;
            this.b = TextUtils.isEmpty(this.b) ? "" : this.b;
            int i9 = this.l;
            this.l = i9 == 0 ? 1 : Math.min(i9, 3);
            int i10 = this.r;
            if (i10 == -1) {
                i10 = 4;
            }
            this.r = i10;
            int i11 = this.s;
            if (i11 == -1) {
                i11 = 1;
            }
            this.s = i11;
            this.v = "".equals(this.v) ? "live-stream-sdk" : this.v;
            int i12 = this.y;
            this.y = i12 != 0 ? i12 : 1;
            float f = this.w;
            if (f == 0.0f) {
                f = 2.0f;
            }
            this.w = f;
            String str = this.D;
            if (str == null) {
                str = "";
            }
            this.D = str;
            String str2 = this.B;
            if (str2 == null) {
                str2 = "";
            }
            this.B = str2;
            this.O = TextUtils.isEmpty(this.O) ? "" : this.O;
            return new h(this);
        }
    }
}
