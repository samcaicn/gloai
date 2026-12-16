package com.ss.android.videoshop.log;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: TraceItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static final SimpleDateFormat a = new SimpleDateFormat("HH:mm:ss.SSS");
    private VideoTraceState b;
    private String c;

    /* renamed from: d, reason: collision with root package name */
    private Date f409d = new Date();

    /* renamed from: e, reason: collision with root package name */
    private Object f410e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f411f;

    public a() {
    }

    public a(VideoTraceState videoTraceState, String str, Object obj) {
        this.b = videoTraceState;
        this.c = str;
        this.f410e = obj;
    }

    public void a(boolean z) {
        this.f411f = z;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(a(this.f409d));
        sb.append(" ");
        sb.append(this.b.name().toLowerCase());
        if (TextUtils.isEmpty(this.c)) {
            str = "";
        } else {
            str = ", extra='" + this.c;
        }
        sb.append(str);
        return sb.toString();
    }

    private static String a(Date date) {
        try {
            return a.format(date);
        } catch (Exception unused) {
            return null;
        }
    }
}
