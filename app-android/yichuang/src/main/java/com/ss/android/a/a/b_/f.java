package com.ss.android.a.a.b_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: HeaderGroup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f implements Cloneable {
    private List a = new ArrayList(16);

    public com.ss.android.a.a.b a(String str) {
        for (int i = 0; i < this.a.size(); i++) {
            com.ss.android.a.a.b bVar = (com.ss.android.a.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.ss.android.a.a.b_.class, "com.byted.broadcast.lite");
            if (bVar.b().equalsIgnoreCase(str)) {
                return bVar;
            }
        }
        return null;
    }

    public Object clone() throws CloneNotSupportedException {
        f fVar = (f) ZeusTransformUtils.preCheckCast(super.clone(), glide.class, "com.byted.broadcast.lite");
        fVar.a = new ArrayList(this.a);
        return fVar;
    }
}
