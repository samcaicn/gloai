package com.bytedance.android.livesdk.performance;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MemoryUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    public static Map<String, Long> a(Context context) {
        return a(b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    public static Debug.MemoryInfo b(Context context) {
        return a(Process.myPid(), (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private static Debug.MemoryInfo a(int i, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        int[] iArr = {i};
        ActivityManager activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("activity"), ActivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activityManager == null) {
            return null;
        }
        Debug.MemoryInfo[] processMemoryInfo = Build.VERSION.SDK_INT >= 5 ? activityManager.getProcessMemoryInfo(iArr) : null;
        if (processMemoryInfo == null) {
            return null;
        }
        return processMemoryInfo[0];
    }

    public static Map<String, Long> a(Debug.MemoryInfo memoryInfo) {
        HashMap hashMap = new HashMap();
        if (memoryInfo != null && Build.VERSION.SDK_INT > 23) {
            try {
                hashMap.put("mem_summary_java_heap", Long.valueOf(Long.parseLong(memoryInfo.getMemoryStat("summary.java-heap")) * 1024));
                hashMap.put("mem_summary_native_heap", Long.valueOf(Long.parseLong(memoryInfo.getMemoryStat("summary.native-heap")) * 1024));
                hashMap.put("mem_summary_code", Long.valueOf(Long.parseLong(memoryInfo.getMemoryStat("summary.code")) * 1024));
                hashMap.put("mem_summary_stack", Long.valueOf(Long.parseLong(memoryInfo.getMemoryStat("summary.stack")) * 1024));
                hashMap.put("mem_summary_private_other", Long.valueOf(Long.parseLong(memoryInfo.getMemoryStat("summary.private-other")) * 1024));
                hashMap.put("mem_summary_system", Long.valueOf(Long.parseLong(memoryInfo.getMemoryStat("summary.system")) * 1024));
            } catch (NumberFormatException e) {
                com.bytedance.android.live.core.b.a.e("MemoryUtils", "memInfo2Map: " + e.toString());
            }
        }
        return hashMap;
    }
}
