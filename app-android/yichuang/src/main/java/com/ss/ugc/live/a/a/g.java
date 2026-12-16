package com.ss.ugc.live.a.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: GiftResourceRequestList.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    private final c a;
    private final List<d> b = new CopyOnWriteArrayList();

    public g(c cVar) {
        this.a = cVar;
    }

    public void a(d dVar) {
        this.b.add((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public List<d> a() {
        return this.b;
    }

    public c b() {
        return this.a;
    }
}
