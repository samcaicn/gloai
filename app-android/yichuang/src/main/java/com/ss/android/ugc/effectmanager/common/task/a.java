package com.ss.android.ugc.effectmanager.common.task;

import com.ss.android.ugc.effectmanager.common.b;

/* compiled from: ExceptionResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private int a;
    private String b;
    private Exception c;

    /* renamed from: d, reason: collision with root package name */
    private String f316d;

    /* renamed from: e, reason: collision with root package name */
    private String f317e;

    /* renamed from: f, reason: collision with root package name */
    private String f318f;

    public String a() {
        return this.b;
    }

    public void a(String str) {
        this.b = str;
    }

    public int b() {
        return this.a;
    }

    public a(int i, Exception exc) {
        this.a = -1;
        this.a = i;
        this.b = b.a(i);
        this.c = exc;
    }

    public String toString() {
        if (this.c != null) {
            return "ExceptionResult{errorCode=" + this.a + ", msg='" + this.b + "', requestUrl='" + this.f316d + "', selectedHost='" + this.f317e + "', remoteIp='" + this.f318f + "', exception=" + this.c.getMessage() + '}';
        }
        return "ExceptionResult{errorCode=" + this.a + ", msg='" + this.b + ", requestUrl='" + this.f316d + "', selectedHost='" + this.f317e + "', remoteIp='" + this.f318f + "'}";
    }
}
