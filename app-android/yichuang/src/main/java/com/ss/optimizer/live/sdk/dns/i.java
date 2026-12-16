package com.ss.optimizer.live.sdk.dns;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PingResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i {
    public final String a;
    public final List<com.ss.optimizer.live.sdk.dns.a.a> b;
    public final float c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1069d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(String str, List<com.ss.optimizer.live.sdk.dns.a.a> list, int i) {
        List<com.ss.optimizer.live.sdk.dns.a.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.a = str;
        this.b = list2;
        if (list2 == null || list2.isEmpty()) {
            this.c = 1.0f;
            this.f1069d = Float.MAX_VALUE;
            return;
        }
        this.c = 1.0f - ((list2.size() * 1.0f) / i);
        float f2 = 0.0f;
        Iterator<com.ss.optimizer.live.sdk.dns.a.a> it = list2.iterator();
        while (it.hasNext()) {
            com.ss.optimizer.live.sdk.dns.a.a aVar = (com.ss.optimizer.live.sdk.dns.a.a) ZeusTransformUtils.preCheckCast(it.next(), com.ss.optimizer.live.sdk.dns.a.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                f2 += aVar.c;
            }
        }
        this.f1069d = f2 / list2.size();
    }
}
