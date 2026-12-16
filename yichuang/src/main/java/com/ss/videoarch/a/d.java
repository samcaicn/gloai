package com.ss.videoarch.a;

import org.json.JSONObject;

/* compiled from: INetworkClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface d {
    a a(String str, String str2);

    a b(String str, String str2);

    /* compiled from: INetworkClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        public final JSONObject a;
        public final String b;
        public final String c;

        /* renamed from: d, reason: collision with root package name */
        public final int f1289d;

        /* renamed from: e, reason: collision with root package name */
        public final Exception f1290e;

        private a(C0056a c0056a) {
            this.a = c0056a.a;
            this.b = c0056a.b;
            this.c = c0056a.c;
            this.f1290e = c0056a.f1296d;
            this.f1289d = c0056a.f1297e;
        }

        public static C0056a a() {
            return new C0056a();
        }

        /* compiled from: INetworkClient.java */
        /* renamed from: com.ss.videoarch.a.d$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static class C0056a {
            JSONObject a;
            String b;
            String c;

            /* renamed from: d, reason: collision with root package name */
            Exception f1296d;

            /* renamed from: e, reason: collision with root package name */
            int f1297e;

            private C0056a() {
            }

            public C0056a a(JSONObject jSONObject) {
                this.a = jSONObject;
                return this;
            }

            public C0056a a(String str) {
                this.b = str;
                return this;
            }

            public C0056a b(String str) {
                this.c = str;
                return this;
            }

            public C0056a a(Exception exc) {
                this.f1296d = exc;
                return this;
            }

            public a a() {
                return new a(this);
            }
        }
    }
}
