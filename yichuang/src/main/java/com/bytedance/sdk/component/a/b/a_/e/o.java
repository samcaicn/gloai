package com.bytedance.sdk.component.a.b.a_.e;

import java.io.IOException;

/* compiled from: StreamResetException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class o extends IOException {
    public final b a;

    public o(b bVar) {
        super("stream was reset: " + bVar);
        this.a = bVar;
    }
}
