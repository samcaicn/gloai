package com.ss.avframework.livestreamv2.g_;

import com.ss.avframework.engine.AudioTrack;

/* compiled from: IRecorderManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface a {

    /* compiled from: IRecorderManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
        void a();

        void a(int i, Exception exc);

        void a(String str);
    }

    void a();

    void a(AudioTrack audioTrack);

    void a(String str, b bVar, C0034a c0034a, int i);

    C0034a b();

    void b(AudioTrack audioTrack);

    /* compiled from: IRecorderManager.java */
    /* renamed from: com.ss.avframework.livestreamv2.g_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0034a {
        public int b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public long f770d;

        /* renamed from: e, reason: collision with root package name */
        public int f771e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f772f;
        public int h;
        public int i;
        public long j;
        public boolean a = true;

        /* renamed from: g, reason: collision with root package name */
        public boolean f773g = true;
        public boolean k = true;
        public boolean l = false;

        public C0034a a() {
            C0034a c0034a = new C0034a();
            c0034a.f772f = this.f772f;
            c0034a.b = this.b;
            c0034a.c = this.c;
            c0034a.f771e = this.f771e;
            c0034a.a = this.a;
            c0034a.f770d = this.f770d;
            c0034a.f773g = this.f773g;
            c0034a.i = this.i;
            c0034a.h = this.h;
            c0034a.j = this.j;
            return c0034a;
        }
    }
}
