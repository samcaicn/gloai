package com.bytedance.android.monitor.lynx.data.entity;

import com.bytedance.android.monitor.entity.e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxCommonData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxCommonData;", "Lcom/bytedance/android/monitor/entity/NativeCommon;", "()V", "pageVersion", "", "getPageVersion", "()Ljava/lang/String;", "setPageVersion", "(Ljava/lang/String;)V", "templateState", "", "getTemplateState", "()I", "setTemplateState", "(I)V", "fillInJsonObject", "", "jsonObject", "Lorg/json/JSONObject;", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxCommonData extends e {
    private int l;
    private String m = "";

    public LynxCommonData() {
        this.c = "lynx";
    }

    public final void a(int i) {
        this.l = i;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.m = str;
    }

    @Override // com.bytedance.android.monitor.entity.e, com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        com.bytedance.android.monitor.util.e.a(jSONObject, "template_state", this.l);
        com.bytedance.android.monitor.util.e.a(jSONObject, "lynx_version", "1.8.1-alpha.1161-cq");
        com.bytedance.android.monitor.util.e.a(jSONObject, "page_version", this.m);
    }
}
