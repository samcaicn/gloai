package android.net.connectivity.org.chromium.base.memory;

import android.app.ActivityManager;
import android.net.connectivity.org.chromium.base.ContextUtils;
import android.os.Debug;
import android.os.Process;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class MemoryInfoBridge {
    public static Debug.MemoryInfo getActivityManagerMemoryInfoForSelf() {
        ActivityManager activityManager = (ActivityManager) ContextUtils.getApplicationContext().getSystemService("activity");
        int pid = Process.myPid();
        try {
            Debug.MemoryInfo[] infos = activityManager.getProcessMemoryInfo(new int[]{pid});
            if (infos == null) {
                return null;
            }
            return infos[0];
        } catch (SecurityException e) {
            return null;
        }
    }
}
