package com.ss.ugc.live.a.a.d_;

/* compiled from: ProducerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e implements a<String> {
    private static d<String> a;
    private static d<String> b;
    private com.ss.ugc.live.a.a.b_.b c = new com.ss.ugc.live.a.a.b_.c();

    @Override // com.ss.ugc.live.a.a.d_.a
    public d<String> a(com.ss.ugc.live.a.a.c cVar, com.ss.ugc.live.a.a.e eVar) {
        if (!cVar.g()) {
            d<String> dVar = b;
            if (dVar != null) {
                return dVar;
            }
            d<String> a2 = a(eVar);
            b = a2;
            return a2;
        }
        d<String> dVar2 = a;
        if (dVar2 != null) {
            return dVar2;
        }
        f fVar = new f(a(eVar));
        a = fVar;
        return fVar;
    }

    private d<String> a(com.ss.ugc.live.a.a.e eVar) {
        return new b(new c(this.c, eVar.a()));
    }
}
