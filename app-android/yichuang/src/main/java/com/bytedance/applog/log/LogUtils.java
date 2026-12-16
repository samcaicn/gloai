package com.bytedance.applog.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.store.BaseData;
import com.bytedance.applog.store.Event;
import com.bytedance.applog.store.EventMisc;
import com.bytedance.applog.store.EventV3;
import com.bytedance.applog.store.ForwardEvent;
import com.bytedance.applog.store.Launch;
import com.bytedance.applog.store.Page;
import com.bytedance.applog.store.Terminate;
import com.bytedance.applog.util.JsonUtils;
import com.bytedance.applog.util.Utils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LogUtils {
    public static final String EVENT_TYPE_EVENT_V3 = "EVENT_V3";
    public static final String EVENT_TYPE_FORWARD_EVENT = "FORWARD_EVENT";
    public static final String EVENT_TYPE_LAUNCH = "LAUNCH";
    public static final String EVENT_TYPE_LOG_DATA = "LOG_DATA";
    public static final String EVENT_TYPE_PROFILE = "PROFILE";
    public static final String EVENT_TYPE_TERMINATE = "TERMINATE";
    public static final String EVENT_TYPE_TRACE = "TRACE";
    public static final String KEY_LOCAL_EVENT_ID = "$$EVENT_LOCAL_ID";
    private static volatile Boolean buzEnabled = false;

    public static void setEnable(boolean z) {
        buzEnabled = Boolean.valueOf(z);
    }

    public static boolean isDisabled() {
        return !buzEnabled.booleanValue();
    }

    public static void sendJsonFetcher(String str, EventBus.DataFetcher dataFetcher) {
        EventBus.DataFetcher dataFetcher2 = (EventBus.DataFetcher) ZeusTransformUtils.wrapperContextForParams(dataFetcher, EventBus.DataFetcher.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (isDisabled() || Utils.isEmpty(str)) {
            return;
        }
        ((EventBus) ZeusTransformUtils.preCheckCast(EventBus.global.get(new Object[0]), EventBus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).emit(wrapEvent(str), dataFetcher2);
    }

    public static void sendString(String str, String str2) {
        if (isDisabled() || Utils.isEmpty(str)) {
            return;
        }
        ((EventBus) ZeusTransformUtils.preCheckCast(EventBus.global.get(new Object[0]), EventBus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).emit(wrapEvent(str), str2);
    }

    public static void sendJson(String str, JSONObject jSONObject) {
        if (isDisabled() || Utils.isEmpty(str)) {
            return;
        }
        ((EventBus) ZeusTransformUtils.preCheckCast(EventBus.global.get(new Object[0]), EventBus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).emit(wrapEvent(str), jSONObject);
    }

    public static void sendObject(String str, final Object obj) {
        if (isDisabled() || Utils.isEmpty(str)) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, BaseData.class)) {
            ((EventBus) ZeusTransformUtils.preCheckCast(EventBus.global.get(new Object[0]), EventBus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).emit(wrapEvent(str), new EventBus.DataFetcher() { // from class: com.bytedance.applog.log.LogUtils.1
                @Override // com.bytedance.applog.log.EventBus.DataFetcher
                public Object fetch() {
                    JSONObject packJson = ((BaseData) ZeusTransformUtils.preCheckCast(obj, BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toPackJson();
                    JSONObject jSONObject = new JSONObject();
                    JsonUtils.mergeJsonObject(packJson, jSONObject);
                    try {
                        jSONObject.put("$$APP_ID", ((BaseData) ZeusTransformUtils.preCheckCast(obj, BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAppId());
                        jSONObject.put("$$EVENT_TYPE", LogUtils.extractEventType((BaseData) ZeusTransformUtils.preCheckCast(obj, BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                        jSONObject.put(LogUtils.KEY_LOCAL_EVENT_ID, ((BaseData) ZeusTransformUtils.preCheckCast(obj, BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).localEventId);
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        } else {
            ((EventBus) ZeusTransformUtils.preCheckCast(EventBus.global.get(new Object[0]), EventBus.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).emit(wrapEvent(str), obj);
        }
    }

    private static String wrapEvent(String str) {
        return "applog_" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String extractEventType(BaseData baseData) {
        if (baseData == null) {
            return "";
        }
        if (ZeusTransformUtils.instanceOf(baseData, ForwardEvent.class)) {
            return EVENT_TYPE_FORWARD_EVENT;
        }
        if (ZeusTransformUtils.instanceOf(baseData, EventV3.class)) {
            return "applog_trace".equals(((EventV3) ZeusTransformUtils.preCheckCast(baseData, EventV3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEvent()) ? "TRACE" : "EVENT_V3";
        }
        if (ZeusTransformUtils.instanceOf(baseData, Page.class)) {
            return "EVENT_V3";
        }
        if (ZeusTransformUtils.instanceOf(baseData, Event.class)) {
            return ((Event) ZeusTransformUtils.preCheckCast(baseData, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).category.toUpperCase(Locale.ROOT);
        }
        return ZeusTransformUtils.instanceOf(baseData, Launch.class) ? "LAUNCH" : ZeusTransformUtils.instanceOf(baseData, Terminate.class) ? "TERMINATE" : ZeusTransformUtils.instanceOf(baseData, EventMisc.class) ? EVENT_TYPE_LOG_DATA : "";
    }
}
