package com.bytedance.a.a;

import android.app.Application;

/* compiled from: ApmBaseContext.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f931a = false;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f932b = false;

    /* renamed from: c, reason: collision with root package name */
    private static Application f933c;

    public static boolean a() {
        return f931a && !f932b;
    }

    public static Application getContext() {
        return f933c;
    }
}
