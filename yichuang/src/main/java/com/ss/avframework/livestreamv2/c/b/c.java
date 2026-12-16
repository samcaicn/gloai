package com.ss.avframework.livestreamv2.c.b;

import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractAudioClientFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements com.ss.avframework.livestreamv2.c.b.a.c {
    com.ss.avframework.livestreamv2.c.b.c.a a;
    private int b;
    private int c;

    public c(com.ss.avframework.livestreamv2.c.b.c.a aVar) {
        this.b = 44100;
        this.c = 2;
        this.a = aVar;
        if (aVar == null || aVar.a() == null) {
            return;
        }
        this.b = this.a.a().e();
        this.c = this.a.a().f();
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.c
    public com.ss.avframework.livestreamv2.c.b.a.b a() {
        AVLog.b("InteractAudioClientFactory", "Create audio client ");
        b bVar = new b(this.b, this.c);
        this.a.a(bVar);
        return bVar;
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.c
    public void a(com.ss.avframework.livestreamv2.c.b.a.b bVar) {
        com.ss.avframework.livestreamv2.c.b.a.b bVar2 = (com.ss.avframework.livestreamv2.c.b.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c.b.a.b.class, "com.byted.broadcast.lite");
        AVLog.b("InteractAudioClientFactory", "Destroy audio client ");
        this.a.b((b) ZeusTransformUtils.preCheckCast((b) ZeusTransformUtils.preCheckCast(bVar2, b.class, "com.byted.broadcast.lite"), b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.c
    public int b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        return i;
    }

    @Override // com.ss.avframework.livestreamv2.c.b.a.c
    public int c() {
        int i;
        synchronized (this) {
            i = this.b;
        }
        return i;
    }
}
