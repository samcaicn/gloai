package com.ss.ugc.live.a.a;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GiftResourceConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private final com.ss.ugc.live.a.a.a_.b a;
    private final com.ss.ugc.live.a.a.d_.a b;
    private final int c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1206d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1207e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1208f;

    private e(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.f1206d = aVar.f1209d;
        this.f1207e = aVar.f1210e;
        this.f1208f = aVar.f1211f;
    }

    public com.ss.ugc.live.a.a.a_.b a() {
        return this.a;
    }

    public com.ss.ugc.live.a.a.d_.a b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.f1206d * 1000;
    }

    public int e() {
        return this.f1207e;
    }

    public int f() {
        return this.f1208f;
    }

    /* compiled from: GiftResourceConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private com.ss.ugc.live.a.a.a_.b a;
        private com.ss.ugc.live.a.a.d_.a b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private int f1209d;

        /* renamed from: e, reason: collision with root package name */
        private int f1210e;

        /* renamed from: f, reason: collision with root package name */
        private int f1211f;

        /* renamed from: g, reason: collision with root package name */
        private final Context f1212g;

        public a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.c = 2;
            this.f1209d = 5;
            this.f1210e = 3;
            this.f1211f = 0;
            this.f1212g = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        public a a(com.ss.ugc.live.a.a.a_.b bVar) {
            this.a = (com.ss.ugc.live.a.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.a.a.a_.b.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(com.ss.ugc.live.a.a.d_.a aVar) {
            this.b = (com.ss.ugc.live.a.a.d_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.ugc.live.a.a.d_.a.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(int i) {
            this.f1210e = i;
            return this;
        }

        public a b(int i) {
            this.f1211f = i;
            return this;
        }

        public e a() {
            if (this.a == null) {
                this.a = new com.ss.ugc.live.a.a.a_.a(this.f1212g);
            }
            if (this.b == null) {
                this.b = new com.ss.ugc.live.a.a.d_.e();
            }
            return new e(this);
        }
    }
}
