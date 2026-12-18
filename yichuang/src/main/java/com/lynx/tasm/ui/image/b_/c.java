package com.lynx.tasm.ui.image.b_;

import android.content.Context;
import android.net.Uri;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private Uri a;
    private String b;
    private double c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f104d;

    public c(Context context, String str, double d2, double d3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = str;
        this.c = d2 * d3;
        this.a = a(context2);
    }

    public c(Context context, String str) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, 0.0d, 0.0d);
    }

    public String a() {
        return this.b;
    }

    public Uri b() {
        return (Uri) ZeusTransformUtils.preCheckCast(com.lynx.tasm.base.b.a(this.a), Uri.class, "com.byted.broadcast.lite");
    }

    public double c() {
        return this.c;
    }

    private Uri a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Uri parse = Uri.parse(this.b);
            return parse.getScheme() == null ? b(context2) : parse;
        } catch (Exception unused) {
            return b(context2);
        }
    }

    private Uri b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f104d = true;
        return e.a().c(context2, this.b);
    }
}
