package com.bytedance.android.monitor.entity;

import com.bytedance.android.monitor.b_.b;
import com.bytedance.android.monitor.util.e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PvData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/monitor/entity/PvData;", "Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "()V", "invokeTime", "", "getInvokeTime", "()J", "setInvokeTime", "(J)V", "fillInJsonObject", "", "jsonObject", "Lorg/json/JSONObject;", "com.bytedance.android.livesdk.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.d.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PvData extends b {
    private long b;

    public PvData() {
        super("navigationStart");
        this.b = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "jsonObject");
        e.a(jSONObject, "invoke_ts", this.b);
    }
}
