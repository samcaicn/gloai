package com.lynx.tasm.base;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ALogReflect.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static long a() {
        try {
            return ((Long) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.ss.android.agilelogger.ALog", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("getALogSimpleWriteFuncAddr", new Class[0]).invoke(null, new Object[0]), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
        } catch (Exception e) {
            Log.e("lynx", "No ALog found in the host [ " + e.getMessage() + " ]");
            return 0L;
        }
    }
}
