package com.bytedance.android.live.core.verify.b;

import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CertVerifyParam.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends com.bytedance.android.live.core.verify.b.a {

    /* renamed from: a, reason: collision with root package name */
    private String f3707a;

    /* renamed from: b, reason: collision with root package name */
    private String f3708b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3709c;
    private String d;
    private boolean e;
    private int f;
    private com.bytedance.android.live.core.verify.a.a g;

    private b(a aVar) {
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.f3710a, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        a(aVar.f3711b);
        b(aVar.f3712c);
        c(aVar.d);
        d(aVar.e);
        e(aVar.f);
        a(aVar.g);
        f(aVar.h);
        this.e = aVar.i;
        a(aVar.j);
        a(aVar.k);
    }

    public com.bytedance.android.live.core.verify.a.a d() {
        return this.g;
    }

    public void a(com.bytedance.android.live.core.verify.a.a aVar) {
        this.g = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
    }

    public String e() {
        return this.f3707a;
    }

    public void d(String str) {
        this.f3707a = str;
    }

    public String f() {
        return this.f3708b;
    }

    public void e(String str) {
        this.f3708b = str;
    }

    public boolean g() {
        return this.f3709c;
    }

    public void a(boolean z) {
        this.f3709c = z;
    }

    public String h() {
        if (TextUtils.isEmpty(this.d)) {
            return a();
        }
        return this.d;
    }

    public void a(int i) {
        this.f = i;
    }

    public void f(String str) {
        this.d = str;
    }

    /* compiled from: CertVerifyParam.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f3710a;

        /* renamed from: b, reason: collision with root package name */
        private String f3711b;

        /* renamed from: c, reason: collision with root package name */
        private String f3712c;
        private String d;
        private String e;
        private String f;
        private boolean g;
        private String h;
        private boolean i;
        private int j;
        private com.bytedance.android.live.core.verify.a.a k;

        public a a(Context context) {
            this.f3710a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            return this;
        }

        public a a(String str) {
            this.f3711b = str;
            return this;
        }

        public a b(String str) {
            this.f3712c = str;
            return this;
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a d(String str) {
            this.e = str;
            return this;
        }

        public a e(String str) {
            this.f = str;
            return this;
        }

        public a a(boolean z) {
            this.g = z;
            return this;
        }

        public a f(String str) {
            this.h = str;
            return this;
        }

        public a b(boolean z) {
            this.i = z;
            return this;
        }

        public a a(com.bytedance.android.live.core.verify.a.a aVar) {
            this.k = (com.bytedance.android.live.core.verify.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.verify.a.a.class, "com.byted.broadcast.lite");
            return this;
        }

        public b a() {
            return new b(this);
        }
    }
}
