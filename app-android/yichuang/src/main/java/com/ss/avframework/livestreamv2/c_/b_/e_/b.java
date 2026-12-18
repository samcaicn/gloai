package com.ss.avframework.livestreamv2.c_.b_.e_;

import android.text.TextUtils;
import com.ss.avframework.livestreamv2.c_.b_;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends com.ss.avframework.livestreamv2.c_.b_.e_.a {
    private String a;
    private b.g b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private String f614d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f615e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f616f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f617g = false;
    private a h;
    private String i;

    /* compiled from: InteractConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        String a(String str);
    }

    public a B() {
        return this.h;
    }

    public String C() {
        return this.i;
    }

    public b h(String str) {
        this.a = str;
        return this;
    }

    public String D() {
        return this.a;
    }

    public b a(b.g gVar) {
        this.b = (b.g) ZeusTransformUtils.wrapperContextForParams(gVar, b.g.class, "com.byted.broadcast.lite");
        return this;
    }

    public b.g E() {
        return this.b;
    }

    public b i(String str) {
        this.c = str;
        return this;
    }

    public int F() {
        if (!TextUtils.isEmpty(this.c)) {
            if (this.c.startsWith("#")) {
                this.c = this.c.substring(1);
            }
            try {
                return Integer.valueOf(this.c, 16).intValue();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return 0;
    }

    public String G() {
        return this.f614d;
    }

    public void f(boolean z) {
        this.f615e = z;
    }

    public boolean H() {
        return this.f615e;
    }

    public boolean I() {
        return this.f616f;
    }

    public void g(boolean z) {
        this.f616f = z;
    }

    public boolean J() {
        return this.f617g;
    }
}
