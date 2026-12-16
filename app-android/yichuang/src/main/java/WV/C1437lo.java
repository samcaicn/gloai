package WV;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1437lo {
    public boolean a = false;
    public boolean b = false;

    public final boolean a() {
        if (!this.a && !this.b) {
            return false;
        }
        return true;
    }

    public final void b(C0558Vn c0558Vn) {
        boolean z = this.a;
        c0558Vn.getClass();
        this.a = z;
        this.b = this.b;
    }

    public final void c(Context context) {
        int i;
        if (this.b) {
            int myPid = Process.myPid();
            int myUid = Process.myUid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                Log.e("AppDoctorRestartUtil", "Failed to get ActivityManager.");
            } else {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.uid == myUid && (i = runningAppProcessInfo.pid) != myPid) {
                        Log.i("AppDoctorRestartUtil", String.format("Killing '%s' pid=%d", runningAppProcessInfo.processName, Integer.valueOf(i)));
                        Process.killProcess(runningAppProcessInfo.pid);
                    }
                }
            }
            Process.killProcess(Process.myPid());
            return;
        }
        if (this.a) {
            Process.killProcess(Process.myPid());
        }
    }
}
