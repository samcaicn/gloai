package com.ss.avframework.livestreamv2.c_.b_;

import android.os.Handler;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: InteractVideoSinkFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k implements com.ss.avframework.livestreamv2.c_.b_.h_.h {
    private final com.ss.avframework.livestreamv2.c_.b_.c_.a a;
    private final com.ss.avframework.opengl.b b;
    private final Handler c;

    /* renamed from: d, reason: collision with root package name */
    private Map<String, j> f691d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private f f692e;

    public k(com.ss.avframework.livestreamv2.c_.b_.c_.a aVar) {
        f a = aVar.a();
        this.f692e = a;
        this.a = aVar;
        if (a.i.l || this.f692e.i.m) {
            com.ss.avframework.opengl.b b = com.ss.avframework.utils.g.b("GLInteractVideoSinkFactory");
            this.b = b;
            b.start();
            this.c = b.e();
            return;
        }
        this.b = null;
        this.c = null;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.h_.h
    public void a(com.ss.avframework.livestreamv2.c_.b_.h_.g gVar) {
        com.ss.avframework.livestreamv2.c_.b_.h_.g gVar2 = (com.ss.avframework.livestreamv2.c_.b_.h_.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.ss.avframework.livestreamv2.c_.b_.h_.g.class, "com.byted.broadcast.lite");
        if (gVar2 != null) {
            com.ss.avframework.livestreamv2.c_.b_.h_.g gVar3 = (com.ss.avframework.livestreamv2.c_.b_.h_.g) ZeusTransformUtils.preCheckCast(this.f691d.remove(gVar2.c()), com.ss.avframework.livestreamv2.c_.b_.h_.g.class, "com.byted.broadcast.lite");
            if (gVar3 != gVar2) {
                if (gVar3 != null) {
                    ((j) ZeusTransformUtils.preCheckCast(gVar3, j.class, "com.byted.broadcast.lite")).a();
                }
                String str = "remove " + gVar2.c() + ": expect " + gVar2 + ", actual " + gVar3;
                AVLog.g("InteractVideoSinkFactory", str);
                AVLog.b(5, "InteractVideoSinkFactory", str, null);
            }
            ((j) ZeusTransformUtils.preCheckCast(gVar2, j.class, "com.byted.broadcast.lite")).a();
        }
    }

    public j a(String str) {
        return (j) ZeusTransformUtils.preCheckCast(this.f691d.get(str), j.class, "com.byted.broadcast.lite");
    }
}
