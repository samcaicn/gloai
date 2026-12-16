package com.bytedance.common.utility.android;

import android.content.Context;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ManifestData {
    private static Object readKey(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        try {
            return context2.getPackageManager().getApplicationInfo(context2.getPackageName(), RoomErrorKt.ERROR_CODE_TEEN_MODE).metaData.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getString(Context context, String str) {
        Object readKey = readKey((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        if (readKey == null) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(readKey, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static int getInt(Context context, String str) {
        Object readKey = readKey((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        if (readKey == null) {
            return -1;
        }
        return ((Integer) ZeusTransformUtils.preCheckCast(readKey, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public static Boolean getBoolean(Context context, String str) {
        Object readKey = readKey((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        if (readKey == null) {
            return null;
        }
        return (Boolean) ZeusTransformUtils.preCheckCast(readKey, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static Object get(Context context, String str) {
        return readKey((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }
}
