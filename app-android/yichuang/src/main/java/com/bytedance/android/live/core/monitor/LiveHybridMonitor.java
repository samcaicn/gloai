package com.bytedance.android.live.core.monitor;

import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveHybridMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002JP\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/core/monitor/LiveHybridMonitor;", "Lcom/bytedance/android/live/core/monitor/BaseMonitor;", "()V", "SERVICE_NAME_MONITOR_CONTAINER", "", "addCommonParams", "", "extraParam", "Lorg/json/JSONObject;", "monitorContainer", "containerType", "schema", "url", "methodName", NotificationCompat.CATEGORY_STATUS, "", "errorMsg", "BusinessParams", "ContainerType", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveHybridMonitor extends a {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveHybridMonitor f3300a = new LiveHybridMonitor();

    @JvmStatic
    public static final void a(String str, String str2, String str3, String str4) {
        a(str, str2, str3, str4, 0, null, null, TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL, null);
    }

    private LiveHybridMonitor() {
    }

    public static /* synthetic */ void a(String str, String str2, String str3, String str4, int i, String str5, JSONObject jSONObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        String str6 = (i2 & 2) != 0 ? "" : str2;
        String str7 = (i2 & 4) != 0 ? "" : str3;
        String str8 = (i2 & 8) != 0 ? "" : str4;
        int i3 = (i2 & 16) != 0 ? 0 : i;
        String str9 = (i2 & 32) == 0 ? str5 : "";
        if ((i2 & 64) != 0) {
            jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite");
        }
        a(str, str6, str7, str8, i3, str9, jSONObject);
    }

    @JvmStatic
    public static final void a(String str, String str2, String str3, String str4, int i, String str5, JSONObject jSONObject) {
        l.d(str, "containerType");
        l.d(str2, "schema");
        l.d(str3, "url");
        l.d(str4, "methodName");
        l.d(str5, "errorMsg");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f3300a.a(jSONObject);
        a.a(jSONObject, "container_type", str);
        a.a(jSONObject, "schema", str2);
        a.a(jSONObject, "url", str3);
        a.a(jSONObject, "method_name", str4);
        a.a(jSONObject, "error_msg", str5);
        f.b("ttlive_monitor_container", i, jSONObject);
    }

    private final void a(JSONObject jSONObject) {
        a.a(jSONObject, "device_name", Build.MODEL);
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        a.a(jSONObject, "host_app_id", String.valueOf(iHostContext != null ? iHostContext.hostAppId() : 0));
        IHostContext iHostContext2 = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        a.a(jSONObject, "webcast_app_id", String.valueOf(iHostContext2 != null ? iHostContext2.appId() : 0));
    }
}
