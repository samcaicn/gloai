package com.apm.insight.log.a;

import com.apm.insight.log.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Comparator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class d implements Comparator<b.a> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(b.a aVar, b.a aVar2) {
        b.a aVar3 = (b.a) ZeusTransformUtils.preCheckCast(aVar, b.a.class, "com.byted.broadcast.lite");
        b.a aVar4 = (b.a) ZeusTransformUtils.preCheckCast(aVar2, b.a.class, "com.byted.broadcast.lite");
        if (aVar3.f779b < aVar4.f779b) {
            return 1;
        }
        return aVar3.f779b == aVar4.f779b ? 0 : -1;
    }
}
