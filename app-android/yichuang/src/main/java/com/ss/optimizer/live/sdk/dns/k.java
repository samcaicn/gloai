package com.ss.optimizer.live.sdk.dns;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ResolveResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k {
    public final String a;
    public final List<String> b;
    public final long c;

    public k(String str, List<String> list, long j) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.a = str;
        this.c = j;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
    }

    public String toString() {
        String str = "\"" + this.a + "\":[";
        if (this.b != null) {
            for (int i = 0; i < this.b.size(); i++) {
                str = str + "\"" + ((String) ZeusTransformUtils.preCheckCast(this.b.get(i), String.class, "com.byted.broadcast.lite")) + "\"";
                if (i != this.b.size() - 1) {
                    str = str + ",";
                }
            }
        }
        return str + "]";
    }
}
