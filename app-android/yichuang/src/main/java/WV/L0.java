package WV;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Process;
import android.util.SparseArray;
import java.lang.ref.WeakReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class L0 {
    public Handler a;
    public SparseArray b;
    public int c;
    public WeakReference d;

    public final boolean a(String str) {
        boolean z;
        if (K2.a(AbstractC0721ah.a, str, Process.myPid(), Process.myUid()) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            SharedPreferences.Editor edit = AbstractC0655Zg.a.edit();
            edit.remove("HasRequestedAndroidPermission::" + str);
            edit.apply();
        }
        return z;
    }
}
