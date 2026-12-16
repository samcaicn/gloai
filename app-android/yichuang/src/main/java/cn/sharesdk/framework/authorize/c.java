package cn.sharesdk.framework.authorize;

import android.content.Intent;

/* compiled from: SSOProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class c {
    public SSOAuthorizeActivity a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public SSOListener f123c;

    public c(SSOAuthorizeActivity sSOAuthorizeActivity) {
        this.a = sSOAuthorizeActivity;
        this.f123c = sSOAuthorizeActivity.getHelper().getSSOListener();
    }

    public abstract void a();

    public void a(int i) {
        this.b = i;
    }

    public void a(int i, int i2, Intent intent) {
    }

    public void a(Intent intent) {
    }
}
