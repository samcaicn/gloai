package com.bytedance.android.livesdk.utils;

import android.content.Context;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.geckox.net.Api;
import com.bytedance.ttnet.config.AppConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AppUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public static boolean a(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith(Api.SCHEMA_HTTPS);
    }

    public static String a(Context context, String str) {
        return AppConfig.getInstance((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).filterUrlOnUIThread(str);
    }

    public static int a() {
        try {
            IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iHostContext.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager().getApplicationInfo(iHostContext.appName(), RoomErrorKt.ERROR_CODE_TEEN_MODE).metaData.getInt("BROADCAST_API_VERSION_CODE", -1);
        } catch (Throwable unused) {
            return -1;
        }
    }
}
