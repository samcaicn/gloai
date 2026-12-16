package com.bytedance.android.monitorV2;

import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: InternalWatcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010!\u001a\u00020\"2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010 H\u0002J\u001e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004JH\u0010)\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u00042\u0006\u0010*\u001a\u00020\u00042\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010 2\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R~\u0010\u001d\u001ar\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00040\u0004\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u001f*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e0\u001e \u001f*8\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00040\u0004\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u001f*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e0\u001e\u0018\u00010 0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/monitorV2/InternalWatcher;", "", "()V", "CONFIG_URL_BASE64", "", "CONFIG_URL_OVERSEA_BASE64", "EVENT_BLANK_CHECK", "EVENT_BLANK_RESULT", "EVENT_INTERFACE_MONITOR", "EVENT_INTERNAL_ERROR", "EVENT_JSSDK_LOAD", "EVENT_PAGE_START", "EVENT_REPEAT_PAGE_START", "EVENT_STARTUP_INIT", "EVENT_URL_LOAD", "INTERNAL_AID", "PARAM_COMMON_CONTAINER_NAME", "PARAM_COMMON_ENGINE_TYPE", "PARAM_COMMON_LYNX_VERSION", "PARAM_COMMON_URL", "PARAM_CONFIG_FROM_CLASS", "PARAM_REPEAT_PAGE_START_URL", "PARAM_SPEC_EFFECTIVE_PERCENT", "PARAM_SPEC_ERROR_DESC", "PARAM_SPEC_ERROR_MSG", "PARAM_SPEC_RESULT", "PARAM_SPEC_SETTING_ID", "REPORT_URL_BASE64", "REPORT_URL_OVERSEA_BASE64", "commonMap", "", "kotlin.jvm.PlatformType", "", "fillCommon", "Lorg/json/JSONObject;", "common", "markCommon", "", "navigationId", Api.KEY_ENCRYPT_RESP_KEY, "value", "notice", Api.KEY_V1, "categoryParams", "metricParams", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class InternalWatcher {
    public static final InternalWatcher a = new InternalWatcher();
    private static final Map<String, Map<String, String>> b = Collections.synchronizedMap((Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalWatcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends m implements Function0<ab> {
        final /* synthetic */ String a;
        final /* synthetic */ Map b;
        final /* synthetic */ Map c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Map map, Map map2, String str2) {
            super(0);
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = str;
            this.b = map3;
            this.c = map4;
            this.d = str2;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            JSONObject a = InternalWatcher.a(InternalWatcher.a, (Map) ZeusTransformUtils.preCheckCast(InternalWatcher.a(InternalWatcher.a).get(this.a), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Map map = this.b;
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    a.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
                }
            }
            JSONObject jSONObject = new JSONObject();
            Map map2 = this.c;
            if (map2 != null) {
                Iterator it2 = map2.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry2.getValue());
                }
            }
            SDKMonitorUtils.getInstance("8560").monitorEvent(this.d, a, jSONObject, null);
        }
    }

    private InternalWatcher() {
    }

    public static final /* synthetic */ Map a(InternalWatcher internalWatcher) {
        return b;
    }

    public static final /* synthetic */ JSONObject a(InternalWatcher internalWatcher, Map map) {
        return internalWatcher.a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(String str, String str2, String str3) {
        l.d(str, "navigationId");
        l.d(str2, Api.KEY_ENCRYPT_RESP_KEY);
        l.d(str3, "value");
        Map<String, Map<String, String>> map = b;
        if (map.get(str) == null) {
            l.b(map, "commonMap");
            map.put(str, (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Map<String, String> map2 = map.get(str);
            if (map2 == null) {
                l.a();
            }
            ((Map) ZeusTransformUtils.preCheckCast(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("navigation_id", str);
        }
        Map<String, String> map3 = map.get(str);
        if (map3 == null) {
            l.a();
        }
        ((Map) ZeusTransformUtils.preCheckCast(map3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str2, str3);
    }

    public static /* synthetic */ void a(InternalWatcher internalWatcher, String str, String str2, Map map, Map map2, int i, Object obj) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, ? extends Object> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 4) != 0) {
            map3 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if ((i & 8) != 0) {
            map4 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        internalWatcher.a(str, str2, map3, map4);
    }

    public final void a(String str, String str2, Map<String, String> map, Map<String, ? extends Object> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str2, Api.KEY_V1);
        HybridMonitorExecutor.a.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new a(str, map3, map4, str2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final JSONObject a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Api.KEY_SDK_VERSION, "1.5.3-rc.10");
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
            }
        }
        return jSONObject;
    }
}
