package com.ss.ugc.live.a.a.d_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: Md5Producer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements com.ss.ugc.live.a.a.a<String>, d<String> {
    private d<String> a;
    private com.ss.ugc.live.a.a.a<String> b;

    @Override // com.ss.ugc.live.a.a.a
    public /* synthetic */ void a(com.ss.ugc.live.a.a.c cVar, String str) {
        a2(cVar, (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
    }

    public b(d dVar) {
        this.a = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.ugc.live.a.a.d_.d
    public void a(com.ss.ugc.live.a.a.c cVar, com.ss.ugc.live.a.a.a<String> aVar) {
        this.b = (com.ss.ugc.live.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.ugc.live.a.a.a_.class, "com.byted.broadcast.lite");
        this.a.a(cVar, this);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.ss.ugc.live.a.a.c cVar, String str) {
        try {
            File file = new File(str);
            String a = com.ss.ugc.live.a.a.e_.a.a(file);
            if (!cVar.e().equals(a)) {
                a(cVar, (com.ss.ugc.live.a.a.c_.a) new com.ss.ugc.live.a.a.c_.b(String.format("File %1$s md5 is not equals", str), cVar, a));
                file.delete();
            } else {
                com.ss.ugc.live.a.a.a<String> aVar = this.b;
                if (aVar != null) {
                    aVar.a(cVar, (com.ss.ugc.live.a.a.c) str);
                }
            }
        } catch (Exception e2) {
            a(cVar, (com.ss.ugc.live.a.a.c_.a) new com.ss.ugc.live.a.a.c_.b(String.format("File %1$s md5 error", str), e2, cVar, ""));
        }
    }

    @Override // com.ss.ugc.live.a.a.a
    public void a(com.ss.ugc.live.a.a.c cVar, com.ss.ugc.live.a.a.c_.a aVar) {
        com.ss.ugc.live.a.a.a<String> aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.a(cVar, aVar);
        }
    }

    @Override // com.ss.ugc.live.a.a.a
    public void a(com.ss.ugc.live.a.a.c cVar, int i) {
        com.ss.ugc.live.a.a.a<String> aVar = this.b;
        if (aVar != null) {
            aVar.a(cVar, i);
        }
    }
}
