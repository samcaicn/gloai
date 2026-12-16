package com.bytedance.android.monitor.g;

import com.bytedance.android.monitor.a.b;
import org.json.JSONObject;

/* compiled from: AbsHybridMonitorBaseService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b implements com.bytedance.android.monitor.a.b {
    private boolean a = true;
    private b.a b;

    @Override // com.bytedance.android.monitor.a.b
    public void a(b.a aVar) {
        this.b = aVar;
    }

    public boolean a() {
        return this.a;
    }

    public void c(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        b.a aVar;
        if (!a() || (aVar = this.b) == null || aVar.a == null) {
            return;
        }
        if (this.b.b != null) {
            str = this.b.b.b(str);
            com.bytedance.android.monitor.l.a.a(jSONObject2, "service", str);
        }
        this.b.a.b(str, i, jSONObject, jSONObject2);
    }
}
