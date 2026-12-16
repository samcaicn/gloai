package com.ss.android.ugc.effectmanager.b.a.a;

import android.text.TextUtils;
import java.net.URI;

/* compiled from: Host.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private String a;
    private String b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private long f309d;

    /* renamed from: e, reason: collision with root package name */
    private String f310e;

    public a(String str) {
        this.c = -1;
        URI create = URI.create(str);
        this.a = create.getHost();
        this.b = create.getScheme();
        this.c = create.getPort();
        this.f310e = create.getPath();
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        String str = b() + "://" + a();
        if (this.c != -1) {
            str = str + ":" + this.c;
        }
        if (TextUtils.isEmpty(this.f310e)) {
            return str;
        }
        return str + this.f310e;
    }

    public String toString() {
        return "Host{weightTime=" + this.f309d + ", schema='" + this.b + "', host='" + this.a + "'}";
    }
}
