package com.bytedance.android.live.core.d;

import android.text.TextUtils;

/* compiled from: CustomApiServerException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.live.base.c_.b {

    /* renamed from: a, reason: collision with root package name */
    private String f3312a;

    /* renamed from: b, reason: collision with root package name */
    private String f3313b;

    public a(int i, String str, String str2) {
        super(i);
        if (TextUtils.isEmpty(str)) {
            this.f3312a = "";
        } else {
            this.f3312a = str;
        }
        if (TextUtils.isEmpty(str2)) {
            this.f3313b = "";
        } else {
            this.f3313b = str2;
        }
    }

    public String g() {
        return this.f3312a;
    }

    @Override // com.bytedance.android.live.base.c_.b, com.bytedance.android.live.base.c_.a, java.lang.Throwable
    public String getMessage() {
        return " TYPE = CustomApiServerException, url = " + this.f3312a + ", xTtLogId = " + this.f3313b + "  " + super.getMessage();
    }
}
