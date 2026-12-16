package com.tencent.liteav.videobase.utils;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a {
    private long a;
    private long b;
    private final InterfaceC0020a c;
    private long d;
    private long e = (int) Math.max(1000L, TimeUnit.SECONDS.toMillis(1));
    private String f;

    /* renamed from: com.tencent.liteav.videobase.utils.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface InterfaceC0020a {
    }

    public a(String str, @NonNull InterfaceC0020a interfaceC0020a) {
        this.f = str;
        a();
        this.c = interfaceC0020a;
    }

    public final void a() {
        this.a = 0L;
        this.b = 0L;
        this.d = 0L;
    }
}
