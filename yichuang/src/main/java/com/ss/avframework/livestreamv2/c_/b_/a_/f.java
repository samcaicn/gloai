package com.ss.avframework.livestreamv2.c_.b_.a_;

import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AudioSinkWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    private boolean a;
    private boolean b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f556d;

    /* renamed from: e, reason: collision with root package name */
    private int f557e;

    /* renamed from: f, reason: collision with root package name */
    private Thread f558f;

    /* renamed from: g, reason: collision with root package name */
    private e f559g;
    private com.ss.bytertc.engine.e_.c h;
    private d i;

    public f(e eVar, com.ss.bytertc.engine.e_.c cVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        this.c = 16000;
        this.f556d = 1;
        this.f557e = 10;
        AVLog.a(new Object[0]);
        this.f559g = eVar2;
        if (eVar2 != null) {
            this.c = eVar2.a();
            this.f556d = this.f559g.b();
            this.f557e = this.f559g.c();
            this.i = this.f559g.a((String) null);
        }
        this.h = cVar;
        this.a = true;
    }

    public void a() {
        AVLog.a(new Object[0]);
        if (this.a && this.b) {
            this.b = false;
            try {
                this.f558f.join(300L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            this.f558f = null;
        }
    }

    public void b() {
        d dVar;
        AVLog.a(new Object[0]);
        this.a = false;
        this.b = false;
        Thread thread = this.f558f;
        if (thread != null) {
            try {
                thread.join(300L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            this.f558f = null;
        }
        e eVar = this.f559g;
        if (eVar == null || (dVar = this.i) == null) {
            return;
        }
        eVar.a(dVar);
        this.i = null;
    }
}
