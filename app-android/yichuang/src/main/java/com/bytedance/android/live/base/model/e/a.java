package com.bytedance.android.live.base.model.e;

import java.io.IOException;

/* compiled from: NetworkErrorException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public int f2184a;

    /* renamed from: b, reason: collision with root package name */
    private String f2185b;

    public int a() {
        return this.f2184a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f2185b;
    }
}
