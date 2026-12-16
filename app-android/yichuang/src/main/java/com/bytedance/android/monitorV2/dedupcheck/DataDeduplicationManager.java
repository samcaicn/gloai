package com.bytedance.android.monitorV2.dedupcheck;

import android.text.TextUtils;
import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: DataDeduplicationManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0006\u001e\u001f !\"#B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J4\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0018J0\u0010\u001d\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager;", "", "()V", "deDupHandlerMap", "", "", "Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$ICheckHandler;", "lastData", "Lorg/json/JSONObject;", "lastDeDupKey", "lastMonitor", "Lcom/bytedance/android/monitorV2/webview/IHybridMonitor;", "latestContainerType", "latestEventType", "nativeRepeatCount", "", "generateKey", "jsonObj", "eventType", "containerType", "isNeedCheck", "", "deDupKey", "postData", "", "monitor", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/HybridEvent;", "tryUploadBuffer", "updateLatestData", "CustomCheckHandler", "FetchErrorCheckHandler", "ICheckHandler", "JSBErrorCheckHandler", "JSBPerfCheckHandler", "NativeErrorCheckHandler", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DataDeduplicationManager {
    private final Map<String, c> a = ak.a(new n[]{t.a("jsbError", new d()), t.a("fetchError", new b()), t.a("nativeError", new f()), t.a("jsbPerf", new e()), t.a("custom", new a())});
    private String b;
    private JSONObject c;
    private int d;
    private String e;
    private String f;
    private com.bytedance.android.monitorV2.webview.b g;

    /* compiled from: DataDeduplicationManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$ICheckHandler;", "", "isDeDup", "", "lastJsonObj", "Lorg/json/JSONObject;", "jsonObj", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        boolean a(JSONObject jSONObject, JSONObject jSONObject2);
    }

    public final void a(com.bytedance.android.monitorV2.webview.b bVar, JSONObject jSONObject, String str, String str2, HybridEvent hybridEvent) {
        com.bytedance.android.monitorV2.webview.b bVar2 = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(jSONObject, "jsonObj");
        l.d(str, "eventType");
        l.d(str2, "containerType");
        String a2 = a(jSONObject, str, str2);
        if (this.a.containsKey(str) && a(a2)) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.a.get(str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar != null) {
                if (cVar.a(this.c, jSONObject)) {
                    this.d++;
                    if (hybridEvent != null) {
                        hybridEvent.a(HybridEvent.c.EVENT_REPEATED);
                    }
                } else {
                    a();
                    DataReporter.a.a(bVar2, jSONObject, str, str2, hybridEvent);
                }
            }
        } else {
            a();
            DataReporter.a.a(bVar2, jSONObject, str, str2, hybridEvent);
        }
        a(bVar2, jSONObject, str, str2);
    }

    private final void a(com.bytedance.android.monitorV2.webview.b bVar, JSONObject jSONObject, String str, String str2) {
        this.g = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = jSONObject;
        this.e = str;
        this.f = str2;
    }

    public final void a() {
        int i = this.d;
        if (i > 0) {
            com.bytedance.android.monitorV2.util.f.a(this.c, "native_repeat_count", i);
            DataReporter.a(DataReporter.a, this.g, this.c, this.e, this.f, null, 16, null);
            this.d = 0;
        }
    }

    private final boolean a(String str) {
        return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final String a(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("custom", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return "custom";
        }
        return str2 + '_' + str + '_' + com.bytedance.android.monitorV2.util.f.c(com.bytedance.android.monitorV2.util.f.d(jSONObject, "nativeBase"), "navigation_id");
    }

    /* compiled from: DataDeduplicationManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$JSBErrorCheckHandler;", "Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$ICheckHandler;", "()V", "isDeDup", "", "lastJsonObj", "Lorg/json/JSONObject;", "jsonObj", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.d.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements c {
        @Override // com.bytedance.android.monitorV2.dedupcheck.DataDeduplicationManager.c
        public boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
            return com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.d(jSONObject2, "nativeInfo"), com.bytedance.android.monitorV2.util.f.d(jSONObject, "nativeInfo"), "bridge_name", "error_code", "error_message");
        }
    }

    /* compiled from: DataDeduplicationManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$FetchErrorCheckHandler;", "Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$ICheckHandler;", "()V", "isDeDup", "", "lastJsonObj", "Lorg/json/JSONObject;", "jsonObj", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements c {
        @Override // com.bytedance.android.monitorV2.dedupcheck.DataDeduplicationManager.c
        public boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
            return com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.d(jSONObject2, "nativeInfo"), com.bytedance.android.monitorV2.util.f.d(jSONObject, "nativeInfo"), "url", "method", "status_code", "request_error_code", "request_error_msg", "error_code", "error_no", "error_msg");
        }
    }

    /* compiled from: DataDeduplicationManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$NativeErrorCheckHandler;", "Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$ICheckHandler;", "()V", "isDeDup", "", "lastJsonObj", "Lorg/json/JSONObject;", "jsonObj", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.d.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements c {
        @Override // com.bytedance.android.monitorV2.dedupcheck.DataDeduplicationManager.c
        public boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
            return com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.d(jSONObject2, "nativeInfo"), com.bytedance.android.monitorV2.util.f.d(jSONObject, "nativeInfo"), "scene", "error_code", "error_msg", "http_status");
        }
    }

    /* compiled from: DataDeduplicationManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$JSBPerfCheckHandler;", "Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$ICheckHandler;", "()V", "isDeDup", "", "lastJsonObj", "Lorg/json/JSONObject;", "jsonObj", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.d.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements c {
        @Override // com.bytedance.android.monitorV2.dedupcheck.DataDeduplicationManager.c
        public boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
            return com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.d(jSONObject2, "nativeInfo"), com.bytedance.android.monitorV2.util.f.d(jSONObject, "nativeInfo"), "bridge_name", "status_code", "status_description");
        }
    }

    /* compiled from: DataDeduplicationManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$CustomCheckHandler;", "Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager$ICheckHandler;", "()V", "isDeDup", "", "lastJsonObj", "Lorg/json/JSONObject;", "jsonObj", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements c {
        @Override // com.bytedance.android.monitorV2.dedupcheck.DataDeduplicationManager.c
        public boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
            return com.bytedance.android.monitorV2.util.f.b(jSONObject2, jSONObject);
        }
    }
}
