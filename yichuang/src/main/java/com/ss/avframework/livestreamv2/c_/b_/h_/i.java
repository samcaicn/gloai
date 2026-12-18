package com.ss.avframework.livestreamv2.c_.b_.h_;

import com.ss.avframework.livestreamv2.c_.b_.b_.a;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.mediaio.IVideoSink;

/* compiled from: VideoSinkWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i implements IVideoSink {
    private boolean a;
    private boolean b;
    private a c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f682d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f683e;

    /* renamed from: f, reason: collision with root package name */
    private g f684f;

    /* renamed from: g, reason: collision with root package name */
    private a.InterfaceC0029a f685g;
    private f h;

    public synchronized void a() {
        AVLog.a(new Object[0]);
        if (!this.b) {
            this.f685g = null;
            this.b = true;
            this.a = false;
            d();
            this.c.a();
            AVLog.g("VideoSinkWrapper", this + " released done");
        }
    }

    private void d() {
        AVLog.a(new Object[0]);
        g gVar = this.f684f;
        this.f684f = null;
        if (gVar != null) {
            this.h.a().a(gVar);
        }
    }

    public void b() {
        this.f682d = true;
    }

    public void a(boolean z) {
        this.f683e = z;
        g gVar = this.f684f;
        if (gVar != null) {
            gVar.a(z);
        }
    }

    public boolean c() {
        return !this.f682d;
    }

    /* compiled from: VideoSinkWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class a {
        final /* synthetic */ i a;
        private boolean b;
        private Runnable c;

        public synchronized void a() {
            this.b = false;
            if (this.a.h.b() != null) {
                this.a.h.b().removeCallbacks(this.c);
            }
        }
    }
}
