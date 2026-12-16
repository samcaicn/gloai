package com.ss.bytertc.engine.utils;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: VideoFrameConverter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private d a;
    private d b;
    private HandlerThread c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f1026d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1027e;

    public e() {
        this.f1027e = false;
        HandlerThread handlerThread = new HandlerThread("video-frame-converter");
        this.c = handlerThread;
        handlerThread.start();
        this.f1026d = new Handler(this.c.getLooper());
        this.f1027e = true;
    }

    public synchronized void a() {
        d dVar = this.a;
        if (dVar != null) {
            dVar.a();
        }
        d dVar2 = this.b;
        if (dVar2 != null) {
            dVar2.a();
        }
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.f1027e = false;
    }
}
