package com.bytedance.framwork.core.b.b;

import java.util.List;
import org.json.JSONObject;

/* compiled from: DefaultMonitorConfigure.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    @Override // com.bytedance.framwork.core.b.b.b
    public boolean getRemoveSwitch() {
        return false;
    }

    @Override // com.bytedance.framwork.core.b.b.b
    public int reportCount() {
        return 100;
    }

    @Override // com.bytedance.framwork.core.b.b.b
    public int reportFailRepeatBaseTime() {
        return 15;
    }

    @Override // com.bytedance.framwork.core.b.b.b
    public int reportFailRepeatCount() {
        return 4;
    }

    @Override // com.bytedance.framwork.core.b.b.b
    public int reportInterval() {
        return 120;
    }

    @Override // com.bytedance.framwork.core.b.b.b
    public JSONObject reportJsonHeaderInfo() {
        return null;
    }

    @Override // com.bytedance.framwork.core.b.b.b
    public List<String> reportUrl(String str) {
        return null;
    }
}
