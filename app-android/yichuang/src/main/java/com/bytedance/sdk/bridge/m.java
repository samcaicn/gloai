package com.bytedance.sdk.bridge;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SubscriberInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    private final Map<String, f> a = new HashMap();

    public void a(String str, f fVar) {
        this.a.put(str, fVar);
    }

    public Collection<f> a() {
        return this.a.values();
    }

    public boolean a(String str) {
        return this.a.containsKey(str);
    }
}
