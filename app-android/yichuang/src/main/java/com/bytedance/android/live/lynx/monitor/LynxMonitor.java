package com.bytedance.android.live.lynx.monitor;

import com.bytedance.android.live.core.c.e;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.live.lynx.monitor.hostmonitor.HostLynxMonitorHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.tasm.LynxEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: LynxMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003:;<B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004J$\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ,\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u0006J,\u0010$\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u0006J,\u0010%\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ$\u0010(\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ$\u0010)\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ$\u0010*\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ$\u0010+\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ$\u0010,\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ,\u0010-\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ,\u0010.\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ,\u0010/\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ2\u00100\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u0002012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0004J$\u00105\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ(\u00106\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u0002072\b\b\u0002\u0010\"\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/bytedance/android/live/lynx/monitor/LynxMonitor;", "", "()V", "KEY_LYNX_VERSION", "", "LYNX_OFFLINE", "", "LYNX_ONLINE", "STATE_FAIL", "STATE_SUCCESS", "TTLIVE_LYNX_BUSINESS_TYPE_NOT_SPECIFIED", "TTLIVE_LYNX_ERROR", "TTLIVE_LYNX_FALLBACK", "TTLIVE_LYNX_FIRST_SCREEN", "TTLIVE_LYNX_INITAL", "TTLIVE_LYNX_OFFLINE", "TTLIVE_LYNX_OFFLINE_V2", "TTLIVE_LYNX_OVERVIEW_SERVICE", "TTLIVE_LYNX_PAGE_LOAD", "TTLIVE_LYNX_PAGE_START", "TTLIVE_LYNX_UPDATE_PAGE", "TYPE_CREATE_FAILED", "TYPE_PAGE_ERROR", "monitorBusinessTypeNotSpecified", "", IHostAction.BUNDLE_URL, "monitorLynxError", "status", "extra", "", "monitorLynxFallback", "type", "Lcom/bytedance/android/live/lynx/monitor/LynxMonitor$FallbackType;", "message", "path", "errorCode", "monitorLynxFallbackLegacy", "monitorLynxFirstScreen", "duration", "", "monitorLynxInitError", "monitorLynxInitResult", "monitorLynxOffLine", "monitorLynxOffLineV2", "monitorLynxOverview", "monitorLynxPageLoadError", "monitorLynxPageLoadResult", "monitorLynxPageStart", "monitorLynxReactRuntime", "Lcom/bytedance/android/live/lynx/monitor/LynxMonitor$ReactRuntimeStatus;", "runtimeVersion", "runtimeFileName", "offlineVersion", "monitorLynxUpdatePage", "monitorVerifyTemplate", "Lcom/bytedance/android/live/lynx/monitor/LynxMonitor$VerifyTemplateType;", "headerValue", "templateSize", "FallbackType", "ReactRuntimeStatus", "VerifyTemplateType", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxMonitor {
    public static final LynxMonitor a = new LynxMonitor();

    private LynxMonitor() {
    }

    public final void a(int i, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a("ttlive_lynx_offline", i, map2);
    }

    public final void b(int i, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a("ttlive_lynx_offline_v2", i, map2);
        Object obj = map2.get("path");
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
            obj = null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("offline", String.valueOf(i));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("virtual_aid", "88888");
        HostLynxMonitorHelper.a.a().a(null, "template_offline", str, jSONObject, null, null, jSONObject2, false);
    }

    public final void a(int i, long j, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a("ttlive_lynx_page_start", i, j, map2);
    }

    public final void b(int i, long j, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a(e.a("ttlive_lynx_page_load"), i, j, map2);
    }

    public final void c(int i, long j, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a(e.b("ttlive_lynx_page_load"), i, j, map2);
    }

    public final void d(int i, long j, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a("ttlive_lynx_first_screen", i, j, map2);
    }

    public final void c(int i, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a("ttlive_lynx_update_page", i, map2);
    }

    public final void d(int i, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a("ttlive_lynx_error", i, map2);
    }

    public final void a(String str) {
        l.d(str, IHostAction.BUNDLE_URL);
        f.a("ttlive_lynx_business_type_not_specified", 0, ak.a(t.a(IHostAction.BUNDLE_URL, str)));
    }

    public static /* synthetic */ void a(LynxMonitor lynxMonitor, a aVar, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        lynxMonitor.a(aVar, str, str2, i);
    }

    public final void a(a aVar, String str, String str2, int i) {
        l.d(aVar, "type");
        l.d(str, "message");
        l.d(str2, "path");
        b(aVar, str, str2, i);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_message", str);
        jSONObject.put("error_code", i);
        jSONObject.put("path", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", aVar.getG());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("virtual_aid", "88888");
        HostLynxMonitorHelper.a.a().a(null, "lynx_fallback", str2, jSONObject2, null, jSONObject, jSONObject3, false);
    }

    public static /* synthetic */ void b(LynxMonitor lynxMonitor, a aVar, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        lynxMonitor.b(aVar, str, str2, i);
    }

    public final void b(a aVar, String str, String str2, int i) {
        l.d(aVar, "type");
        l.d(str, "message");
        l.d(str2, "path");
        f.a("ttlive_lynx_fallback", 1, ak.a(new n[]{t.a("type", aVar.getG()), t.a("error_message", str), t.a("error_code", Integer.valueOf(i)), t.a("path", str2)}));
    }

    public final void e(int i, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "extra");
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        map2.put("lynx_version", e.y());
        f.a("ttlive_lynx_overview_service", i, map2);
    }

    public final void a(b bVar, String str, int i, int i2) {
        l.d(bVar, "type");
        l.d(str, "path");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", bVar.getE());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("header_value", i);
        jSONObject2.put("template_size", i2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("virtual_aid", "88888");
        HostLynxMonitorHelper.a.a().a(null, "lynx_verify_template", str, jSONObject, null, jSONObject2, jSONObject3, false);
    }

    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/lynx/monitor/LynxMonitor$FallbackType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "INIT_FAILED", "LOAD_FAILED", "MISS_GECKO", "UNKNOWN", "PLUGIN_NOT_INSTALLED", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.f.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        INIT_FAILED("LynxInitFailed"),
        LOAD_FAILED("OnLoadFailed"),
        MISS_GECKO("MissGecko"),
        UNKNOWN("UNKNOWN"),
        PLUGIN_NOT_INSTALLED("PLUGIN_NOT_INSTALLED");

        private final String g;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(String str) {
            this.g = str;
        }

        /* renamed from: getType, reason: from getter */
        public final String getG() {
            return this.g;
        }
    }

    /* compiled from: LynxMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/lynx/monitor/LynxMonitor$VerifyTemplateType;", "", "TYPE", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTYPE", "()Ljava/lang/String;", "EMPTY_FILE", "BROKEN_FILE", "VERIFY_SUCCEED", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.f.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum b {
        EMPTY_FILE("Empty file"),
        BROKEN_FILE("Broken file"),
        VERIFY_SUCCEED("Verify succeed");

        private final String e;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(String str) {
            this.e = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getE() {
            return this.e;
        }
    }
}
