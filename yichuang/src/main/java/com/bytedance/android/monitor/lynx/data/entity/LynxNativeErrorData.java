package com.bytedance.android.monitor.lynx.data.entity;

import com.bytedance.android.monitor.b_.b;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.monitor.util.e;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxNativeErrorData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxNativeErrorData;", "Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "()V", LynxMonitorModule.ERROR_CODE, "", "getErrorCode", "()I", "setErrorCode", "(I)V", "errorMsg", "", "getErrorMsg", "()Ljava/lang/String;", "setErrorMsg", "(Ljava/lang/String;)V", "scene", "getScene", "setScene", "appendNativeInfoParams", "", "jsonObject", "Lorg/json/JSONObject;", "fillInJsonObject", "Companion", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxNativeErrorData extends b {
    public static final a b = new a(null);
    private String c;
    private int d;
    private String e;

    public LynxNativeErrorData() {
        super("nativeError");
        this.c = "lynx_error";
    }

    /* compiled from: LynxNativeErrorData.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxNativeErrorData$Companion;", "", "()V", "LYNX_ERROR_CODE_JAVASCRIPT", "", "LYNX_ERROR_CODE_LAYOUT", "LYNX_ERROR_CODE_LOAD_TEMPLATE", "LYNX_ERROR_CODE_RESOURCE", "LYNX_ERROR_CODE_TEMPLATE_PROVIDER", "LYNX_ERROR_CODE_UPDATE", "lynx_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitor.lynx.c.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(String str) {
        this.c = str;
    }

    public final void a(int i) {
        this.d = i;
    }

    public final void b(String str) {
        this.e = str;
    }

    @Override // com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "jsonObject");
        b(jSONObject);
    }

    private final void b(JSONObject jSONObject) {
        e.a(jSONObject, "scene", this.c);
        e.a(jSONObject, "error_code", this.d);
        e.a(jSONObject, "error_msg", this.e);
    }
}
