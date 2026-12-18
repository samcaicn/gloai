package com.ss.ugc.live.a.a.d_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: UnzipProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f implements com.ss.ugc.live.a.a.a<String>, d<String> {
    private d<String> a;
    private com.ss.ugc.live.a.a.a<String> b;

    @Override // com.ss.ugc.live.a.a.a
    public /* synthetic */ void a(com.ss.ugc.live.a.a.c cVar, String str) {
        a2(cVar, (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
    }

    public f(d dVar) {
        this.a = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.ugc.live.a.a.d_.d
    public void a(com.ss.ugc.live.a.a.c cVar, com.ss.ugc.live.a.a.a<String> aVar) {
        this.b = (com.ss.ugc.live.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.ugc.live.a.a.a_.class, "com.byted.broadcast.lite");
        this.a.a(cVar, this);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.ss.ugc.live.a.a.c cVar, String str) {
        String str2 = null;
        try {
            str2 = str.substring(0, str.lastIndexOf("/"));
            com.ss.ugc.live.a.a.e_.e.a(str, str2);
            com.ss.ugc.live.a.a.a<String> aVar = this.b;
            if (aVar != null) {
                aVar.a(cVar, (com.ss.ugc.live.a.a.c) str2);
            }
            new File(str).delete();
        } catch (Exception e2) {
            a(cVar, (com.ss.ugc.live.a.a.c_.a) new com.ss.ugc.live.a.a.c_.d("unzip exception", e2, cVar));
            if (str2 != null) {
                com.ss.ugc.live.a.a.e_.b.a(new File(str2));
            }
        }
    }

    @Override // com.ss.ugc.live.a.a.a
    public void a(com.ss.ugc.live.a.a.c cVar, com.ss.ugc.live.a.a.c_.a aVar) {
        com.ss.ugc.live.a.a.a<String> aVar2 = this.b;
        if (aVar2 == null) {
            return;
        }
        aVar2.a(cVar, aVar);
    }

    @Override // com.ss.ugc.live.a.a.a
    public void a(com.ss.ugc.live.a.a.c cVar, int i) {
        com.ss.ugc.live.a.a.a<String> aVar = this.b;
        if (aVar == null) {
            return;
        }
        aVar.a(cVar, i);
    }
}
