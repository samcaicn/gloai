package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private String f883a;

    /* renamed from: b, reason: collision with root package name */
    private String f884b;

    /* renamed from: c, reason: collision with root package name */
    private int f885c;

    public u(Context context) {
        this.f883a = null;
        this.f884b = null;
        this.f885c = -1;
    }

    public String a() {
        if (!TextUtils.isEmpty(this.f883a) && !"0".equals(this.f883a)) {
            return this.f883a;
        }
        if (!TextUtils.isEmpty(this.f884b) && !"0".equals(this.f884b)) {
            return this.f884b;
        }
        String d = com.apm.insight.g.a().d();
        this.f883a = d;
        if (!TextUtils.isEmpty(d) && !"0".equals(this.f883a)) {
            return this.f883a;
        }
        String b2 = t.a().b();
        this.f884b = b2;
        return b2;
    }

    public void a(String str) {
        this.f883a = str;
        t.a().b(str);
    }

    public boolean b() {
        return this.f883a != null;
    }
}
