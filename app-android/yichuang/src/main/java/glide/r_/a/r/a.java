package glide.r_.a.r;

import android.text.TextUtils;
import glide.w_.a.m.f;
import glide.w_.a.m.i;

/* compiled from: GuidePageConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public static a a() {
        String h = i.h("guide_page_config");
        a aVar = !TextUtils.isEmpty(h) ? (a) glide.b(h, a.class) : null;
        return aVar == null ? new a() : aVar;
    }

    public boolean b() {
        return this.a && this.b && this.c && this.d && this.e;
    }

    public boolean c() {
        return this.a;
    }

    public boolean d() {
        return this.b;
    }

    public boolean e() {
        return this.c;
    }

    public boolean f() {
        return this.d;
    }

    public void g() {
        this.a = false;
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = false;
        i.m("guide_page_config", glide.a(this));
    }

    public void h(boolean z) {
        this.a = z;
        i.m("guide_page_config", glide.a(this));
    }

    public void i(boolean z) {
        this.b = z;
        i.m("guide_page_config", glide.a(this));
    }

    public void j(boolean z) {
        this.c = z;
        i.m("guide_page_config", glide.a(this));
    }

    public void k(boolean z) {
        this.d = z;
        i.m("guide_page_config", glide.a(this));
    }
}
