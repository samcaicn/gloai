package com.bytedance.framwork.core.b.b;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: MonitorConfigure.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static b a = new a();
    private static ConcurrentHashMap<String, b> b;

    static {
        ConcurrentHashMap<String, b> concurrentHashMap = new ConcurrentHashMap<>();
        b = concurrentHashMap;
        concurrentHashMap.put(Constants.DEFAULT_GROUP, a);
    }

    public static void a(String str, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar2 == null) {
            return;
        }
        b.put(str, bVar2);
    }

    public static int a(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).reportInterval();
        }
        return a.reportInterval();
    }

    public static int b(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).reportCount();
        }
        return a.reportCount();
    }

    public static List<String> a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).reportUrl(str2);
        }
        return a.reportUrl(str2);
    }

    public static JSONObject c(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).reportJsonHeaderInfo();
        }
        return a.reportJsonHeaderInfo();
    }

    public static int d(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).reportFailRepeatCount();
        }
        return a.reportFailRepeatCount();
    }

    public static int e(String str) {
        int reportFailRepeatBaseTime;
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            reportFailRepeatBaseTime = ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).reportFailRepeatBaseTime();
        } else {
            reportFailRepeatBaseTime = a.reportFailRepeatBaseTime();
        }
        return reportFailRepeatBaseTime * 1000;
    }

    public static boolean f(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return ((b) ZeusTransformUtils.preCheckCast(b.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRemoveSwitch();
        }
        return a.getRemoveSwitch();
    }
}
