package com.ss.avframework.a;

import com.ss.avframework.transport.MP4Transport;

/* compiled from: NativeMp4Recorder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends MP4Transport implements a {
    public b(boolean z, boolean z2) {
        super(z, z2);
    }

    @Override // com.ss.avframework.transport.MP4Transport, com.ss.avframework.transport.a, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        super.a();
    }

    @Override // com.ss.avframework.a.a
    public int W_() {
        nativeStopRecord();
        return 0;
    }

    public int f() {
        nativeStartRecord();
        return 0;
    }
}
