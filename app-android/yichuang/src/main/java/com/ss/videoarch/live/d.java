package com.ss.videoarch.live;

/* compiled from: LiveIOConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    final String a;
    final String b;
    final int c;

    /* renamed from: d, reason: collision with root package name */
    final float f1323d;

    private d(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.f1323d = aVar.f1324d;
    }

    /* compiled from: LiveIOConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private String a;
        private String b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private float f1324d;

        public a a(String str) {
            this.a = str;
            return this;
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a a(int i) {
            this.c = i;
            return this;
        }

        public a a(float f2) {
            this.f1324d = f2;
            return this;
        }

        public d a() {
            return new d(this);
        }
    }
}
