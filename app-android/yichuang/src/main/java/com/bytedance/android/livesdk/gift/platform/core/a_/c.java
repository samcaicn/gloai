package com.bytedance.android.livesdk.gift.platform.core.a_;

import com.ss.ugc.live.a.a.d_.d;
import com.ss.ugc.live.a.a.d_.f;
import com.ss.ugc.live.a.a.e_;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TTProducerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements com.ss.ugc.live.a.a.d_.a<String> {
    private static d<String> a;
    private static d<String> b;

    public d<String> a(com.ss.ugc.live.a.a.c cVar, e eVar) {
        if (cVar != null && !cVar.g()) {
            d<String> dVar = b;
            if (dVar != null) {
                return dVar;
            }
            d<String> a2 = a(eVar.a());
            b = a2;
            return a2;
        }
        d<String> dVar2 = a;
        if (dVar2 != null) {
            return dVar2;
        }
        f fVar = new f(a(eVar.a()));
        a = fVar;
        return fVar;
    }

    private d<String> a(com.ss.ugc.live.a.a.a_.b bVar) {
        return new com.ss.ugc.live.a.a.d_.b(new b((com.ss.ugc.live.a.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.a.a.a_.b.class, "com.byted.broadcast.lite")));
    }
}
