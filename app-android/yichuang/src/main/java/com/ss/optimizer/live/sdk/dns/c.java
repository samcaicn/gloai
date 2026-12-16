package com.ss.optimizer.live.sdk.dns;

import java.util.concurrent.Callable;

/* compiled from: HttpPostLocalDnsTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements Callable<com.ss.optimizer.live.sdk.a.a.a> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public com.ss.optimizer.live.sdk.a.a.a call() throws Exception {
        return new com.ss.optimizer.live.sdk.a.a.a(com.ss.optimizer.live.sdk.a.d.a().b().a("/video/live/qos/v2/ipSettings", (Object) a.c()));
    }
}
