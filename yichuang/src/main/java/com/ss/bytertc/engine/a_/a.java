package com.ss.bytertc.engine.a_;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: VideoSinkTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends HandlerThread {
    private Handler a;
    private Object b;

    public a() {
        super("VideoSinkTaskManager", 0);
        this.b = new Object();
    }

    public void a() {
        synchronized (this.b) {
            start();
            this.a = new Handler(getLooper());
        }
    }

    public void b() {
        synchronized (this.b) {
            if (Build.VERSION.SDK_INT >= 18) {
                quitSafely();
            } else {
                quit();
            }
            this.a = null;
        }
    }
}
