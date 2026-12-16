package com.ss.bytertc.engine.e;

import com.ss.bytertc.engine.handler.a;
import com.ss.bytertc.engine.utils.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: RTCHandlerProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class f extends com.ss.bytertc.engine.handler.a {
    public WeakReference<com.ss.bytertc.engine.handler.a> a;
    public WeakReference<a> b;

    public f(com.ss.bytertc.engine.handler.a aVar, a aVar2) {
        a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, "com.byted.broadcast.lite");
        this.a = null;
        this.b = null;
        this.a = new WeakReference<>(aVar);
        this.b = new WeakReference<>(aVar3);
    }

    public com.ss.bytertc.engine.handler.a a() {
        WeakReference<com.ss.bytertc.engine.handler.a> weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return (com.ss.bytertc.engine.handler.a) ZeusTransformUtils.preCheckCast(weakReference.get(), com.ss.bytertc.engine.handler.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.bytertc.engine.handler.a
    public void a(a.C0045a c0045a) {
        com.ss.bytertc.engine.handler.a a = a();
        if (a != null) {
            a.a(c0045a);
        }
    }

    @Override // com.ss.bytertc.engine.handler.a
    public void a(int i) {
        com.ss.bytertc.engine.handler.a a = a();
        if (a != null) {
            a.a(i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.a
    public void a(c.a aVar, String str, Throwable th) {
        com.ss.bytertc.engine.handler.a a = a();
        if (a != null) {
            a.a(aVar, str, th);
        }
    }

    @Override // com.ss.bytertc.engine.handler.a
    public void a(String str, JSONObject jSONObject) {
        com.ss.bytertc.engine.handler.a a = a();
        if (a != null) {
            a.a(str, jSONObject);
        }
    }
}
