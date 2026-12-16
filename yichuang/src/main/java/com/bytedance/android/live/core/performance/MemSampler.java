package com.bytedance.android.live.core.performance;

import android.content.Context;
import android.os.Process;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MemSampler extends BaseSampler<JSONObject> {
    public MemSampler(int i, int i2) {
        super(i, i2);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = new JSONObject();
        if (this.d == null || this.d.get() == null) {
            return;
        }
        a.a(jSONObject, (Context) ZeusTransformUtils.preCheckCast(this.d.get(), Context.class, "com.byted.broadcast.lite"), Process.myPid());
        a((MemSampler) jSONObject);
        if (this.f3376c != null) {
            this.f3376c.postDelayed(this, this.f3374a);
        }
    }
}
