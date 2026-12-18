package com.ss.avframework.livestreamv2.c_.b_;

import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.livestreamv2.c_.c;
import com.ss.avframework.utils.AVLog;

/* compiled from: InteractAudioSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class d implements com.ss.avframework.livestreamv2.c_.b_.a_.d {
    private com.ss.avframework.livestreamv2.g_.a a;
    private com.ss.avframework.livestreamv2.c b;
    private c.a c;

    /* renamed from: d, reason: collision with root package name */
    private f f566d;

    /* renamed from: e, reason: collision with root package name */
    private String f567e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f568f = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(f fVar, String str, int i, int i2) {
        this.f566d = fVar;
        this.f567e = str;
        if (fVar.c()) {
            return;
        }
        AVLog.g("InteractAudioSink", "Using livecore audio capture, should use livecore audio play too.");
        com.ss.avframework.livestreamv2.c l = fVar.a().l();
        this.b = l;
        if (l == null) {
            AVLog.g("InteractAudioSink", "mOutAudioStream is null, maybe LiveStream is being released.");
            return;
        }
        l.a();
        com.ss.avframework.livestreamv2.g_.a j = fVar.a().j();
        this.a = j;
        j.a(this.b.f());
        com.ss.avframework.livestreamv2.c_.c u = this.f566d.a().u();
        if (u != null) {
            c.a a = u.a(this.f567e, i, i2, 16);
            this.c = a;
            if (a != null) {
                a.a(1.0f);
                this.c.a(this.b.f());
                this.c.a(2L);
            }
            this.f566d.a().s();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        synchronized (this) {
            com.ss.avframework.livestreamv2.c cVar = this.b;
            if (cVar != null) {
                com.ss.avframework.livestreamv2.g_.a aVar = this.a;
                if (aVar != null) {
                    aVar.b(cVar.f());
                    this.a = null;
                }
                c.a aVar2 = this.c;
                if (aVar2 != null) {
                    aVar2.a(0L);
                    this.c.a((AudioTrack) null);
                }
                this.b.b();
                this.b.e();
                this.b = null;
            }
            c.a aVar3 = this.c;
            if (aVar3 != null) {
                aVar3.b();
                this.c = null;
            }
        }
    }
}
