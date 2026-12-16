package com.ss.android.ugc.aweme.live.alphaplayer.f;

import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: PlayerProgressHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static final com.ss.android.ugc.aweme.live.alphaplayer.a.d a = new com.ss.android.ugc.aweme.live.alphaplayer.a.d() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.f.c.1
        @Override // com.ss.android.ugc.aweme.live.alphaplayer.a.d
        public void a(long j) {
        }
    };
    private com.ss.android.ugc.aweme.live.alphaplayer.d.c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> b;
    private com.ss.android.ugc.aweme.live.alphaplayer.a.d c = a;

    /* renamed from: d, reason: collision with root package name */
    private long f302d = 500;

    /* renamed from: e, reason: collision with root package name */
    private Timer f303e;

    public void a(com.ss.android.ugc.aweme.live.alphaplayer.d.c<com.ss.android.ugc.aweme.live.alphaplayer.d.a<com.ss.android.ugc.aweme.live.alphaplayer.d.a>> cVar) {
        this.b = (com.ss.android.ugc.aweme.live.alphaplayer.d.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.aweme.live.alphaplayer.d.c.class, "com.byted.broadcast.lite");
    }

    public void a() {
        if (this.b == null || this.c == a) {
            return;
        }
        d();
        this.f303e = new PthreadTimer("PlayerProgressHelper");
        this.f303e.schedule(new TimerTask() { // from class: com.ss.android.ugc.aweme.live.alphaplayer.f.c.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (c.this.b == null || c.this.c == null) {
                    return;
                }
                c.this.c.a(c.this.b.k());
            }
        }, this.f302d - (this.b.k() % this.f302d), this.f302d);
    }

    public void b() {
        if (this.b == null || this.c == a) {
            return;
        }
        d();
    }

    public void c() {
        d();
        this.b = null;
        this.f302d = 500L;
        this.c = a;
    }

    private void d() {
        Timer timer = this.f303e;
        if (timer != null) {
            timer.cancel();
            this.f303e.purge();
            this.f303e = null;
        }
    }
}
