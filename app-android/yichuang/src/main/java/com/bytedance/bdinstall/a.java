package com.bytedance.bdinstall;

import java.util.HashMap;
import java.util.Map;

/* compiled from: AbsDeviceTokenService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
abstract class a implements o {
    public abstract String b();

    @Override // com.bytedance.bdinstall.o
    public Map<String, String> a() {
        String b = b();
        HashMap hashMap = new HashMap();
        if (b == null) {
            b = "";
        }
        hashMap.put("x-tt-dt", b);
        return hashMap;
    }
}
