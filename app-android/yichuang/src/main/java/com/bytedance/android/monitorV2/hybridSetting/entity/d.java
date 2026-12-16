package com.bytedance.android.monitorV2.hybridSetting.entity;

import java.util.HashMap;
import java.util.Map;

/* compiled from: HybridSettingResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public int d;
    public long e;
    public a a = new a();
    public e b = new e();
    public long c = 0;
    public Map<String, Integer> f = new HashMap();

    public String toString() {
        return "HybridSettingResponse{bidInfo=" + this.a + ", switchConfig=" + this.b + ", updateTime='" + this.c + "', duration=" + this.d + ", settingId=" + this.e + "', allEventSample=" + this.f + '}';
    }
}
