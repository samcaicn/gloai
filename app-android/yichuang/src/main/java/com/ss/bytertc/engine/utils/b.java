package com.ss.bytertc.engine.utils;

import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: CommonUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ActivityManager activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("activity"), ActivityManager.class, "com.byted.broadcast.lite");
        String packageName = context2.getPackageName();
        List runningAppProcesses = SystemHookUtils.getRunningAppProcesses(activityManager, "com.byted.broadcast.lite");
        if (runningAppProcesses == null) {
            return false;
        }
        Iterator it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) ZeusTransformUtils.preCheckCast(it.next(), ActivityManager.RunningAppProcessInfo.class, "com.byted.broadcast.lite");
            if (runningAppProcessInfo.processName.equals(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }
}
