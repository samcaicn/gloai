package com.tencent.liteav.base.system;

import com.tencent.liteav.base.ContextUtils;
import java.util.concurrent.Callable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Callable {
    private static final g a = new g();

    private g() {
    }

    public static Callable a() {
        return a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean valueOf;
        valueOf = Boolean.valueOf(com.tencent.liteav.base.util.i.a(ContextUtils.getApplicationContext()));
        return valueOf;
    }
}
