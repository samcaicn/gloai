package com.bytedance.android.monitor.lynx.data.entity;

import com.bytedance.android.monitor.b_.b;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.monitor.util.e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxJsbFetchErrorData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e¨\u0006("}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxJsbFetchErrorData;", "Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "()V", LynxMonitorModule.ERROR_CODE, "", "getErrorCode", "()I", "setErrorCode", "(I)V", LynxMonitorModule.ERROR_MESSAGE, "", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", "hitPrefetch", "getHitPrefetch", "setHitPrefetch", "jsbReturn", "getJsbReturn", "setJsbReturn", "method", "getMethod", "setMethod", "requestErrorCode", "getRequestErrorCode", "setRequestErrorCode", "requestErrorMsg", "getRequestErrorMsg", "setRequestErrorMsg", "statusCode", "getStatusCode", "setStatusCode", "url", "getUrl", "setUrl", "fillInJsonObject", "", "jsonObject", "Lorg/json/JSONObject;", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxJsbFetchErrorData extends b {
    private String b;
    private String c;
    private int d;
    private int e;
    private String f;
    private int g;
    private int h;
    private String i;
    private int j;

    public LynxJsbFetchErrorData() {
        super("fetchError");
    }

    public final void a(String str) {
        this.b = str;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void a(int i) {
        this.e = i;
    }

    public final void c(String str) {
        this.i = str;
    }

    @Override // com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "jsonObject");
        e.a(jSONObject, "method", this.b);
        e.a(jSONObject, "error_code", this.j);
        e.a(jSONObject, "error_msg", this.i);
        e.a(jSONObject, "url", this.c);
        e.a(jSONObject, "status_code", this.d);
        e.a(jSONObject, "request_error_code", this.e);
        e.a(jSONObject, "request_error_msg", this.f);
        e.a(jSONObject, "jsb_ret", this.g);
        e.a(jSONObject, "hit_prefetch", this.h);
    }
}
