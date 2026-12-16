package com.bytedance.applog.util;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.store.BaseData;
import com.bytedance.applog.store.Event;
import com.bytedance.applog.store.EventMisc;
import com.bytedance.applog.store.EventV3;
import com.bytedance.applog.store.Launch;
import com.bytedance.applog.store.Terminate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventsSenderUtils {
    private static final List<String> logTags = Collections.singletonList("EncryptUtils");
    private static final Map<String, IEventsSender> appEventSenderMap = new ConcurrentHashMap();

    private static void initSender(String str) {
        IEventsSender findIEventsSender;
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str) || (findIEventsSender = findIEventsSender(str)) == null) {
            return;
        }
        map.put(str, findIEventsSender);
    }

    public static void setEventsSenderEnable(String str, boolean z, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        initSender(str);
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str)) {
            ((IEventsSender) ZeusTransformUtils.preCheckCast(map.get(str), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setEnable(z, context2);
        } else {
            LoggerImpl.global().error(logTags, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static void putEvent(String str, String str2, JSONArray jSONArray) {
        initSender(str);
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str)) {
            ((IEventsSender) ZeusTransformUtils.preCheckCast(map.get(str), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).putEvent(str2, jSONArray);
        }
    }

    public static boolean isEnable(String str) {
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str)) {
            return ((IEventsSender) ZeusTransformUtils.preCheckCast(map.get(str), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEnable();
        }
        return false;
    }

    public static void setEventVerifyHost(String str, String str2) {
        initSender(str);
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str)) {
            ((IEventsSender) ZeusTransformUtils.preCheckCast(map.get(str), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setEventVerifyUrl(str2);
        } else {
            LoggerImpl.global().error(logTags, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static String getType(BaseData baseData) {
        if (ZeusTransformUtils.instanceOf(baseData, Event.class)) {
            return Api.KEY_V1;
        }
        if (ZeusTransformUtils.instanceOf(baseData, EventV3.class)) {
            return Api.KEY_V3;
        }
        if (ZeusTransformUtils.instanceOf(baseData, EventMisc.class)) {
            return "log_data";
        }
        if (ZeusTransformUtils.instanceOf(baseData, Launch.class)) {
            return Api.KEY_LAUNCH;
        }
        if (ZeusTransformUtils.instanceOf(baseData, Terminate.class)) {
            return "terminate";
        }
        return null;
    }

    private static IEventsSender findIEventsSender(String str) {
        AppLogInstance instanceByAppId;
        if (!ReflectUtils.hasClass("com.bytedance.applog.et_verify.EventVerify") || (instanceByAppId = AppLogHelper.getInstanceByAppId(str)) == null) {
            return null;
        }
        try {
            Constructor constructor = ZeusTransformUtils.forName("com.bytedance.applog.et_verify.EventVerify", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(AppLogInstance.class);
            constructor.setAccessible(true);
            IEventsSender iEventsSender = (IEventsSender) ZeusTransformUtils.preCheckCast(constructor.newInstance(instanceByAppId), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iEventsSender == null) {
                LoggerImpl.global().warn(logTags, "can't find event verify, should compile with ET", new Object[0]);
            } else {
                LoggerImpl.global().debug(logTags, "found event sender: {}", iEventsSender);
            }
            return iEventsSender;
        } catch (Exception unused) {
            LoggerImpl.global().warn(logTags, "can't find event verify, should compile with ET", new Object[0]);
            return null;
        } catch (Throwable th) {
            LoggerImpl.global().warn(logTags, "can't find event verify, should compile with ET", new Object[0]);
            throw th;
        }
    }

    public static void loginEtWithScheme(String str, String str2, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        initSender(str);
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str)) {
            ((IEventsSender) ZeusTransformUtils.preCheckCast(map.get(str), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).loginEtWithScheme(str2, context2);
        } else {
            LoggerImpl.global().error(logTags, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static void setEventVerifyInterval(String str, long j) {
        initSender(str);
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str)) {
            ((IEventsSender) ZeusTransformUtils.preCheckCast(map.get(str), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setEventVerifyInterval(j);
        } else {
            LoggerImpl.global().error(logTags, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static void setSpecialKeys(String str, List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        initSender(str);
        Map<String, IEventsSender> map = appEventSenderMap;
        if (map.containsKey(str)) {
            ((IEventsSender) ZeusTransformUtils.preCheckCast(map.get(str), IEventsSender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setSpecialKeys(list2);
        } else {
            LoggerImpl.global().error(logTags, "can't find ET, should compile with ET", new Object[0]);
        }
    }
}
