package WV;

import android.app.Activity;
import android.app.FragmentManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class XK {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, EnumC0413Py enumC0413Py) {
        C0569Vy d;
        if ((activity instanceof InterfaceC0517Ty) && (d = ((InterfaceC0517Ty) activity).d()) != null) {
            d.d(enumC0413Py);
        }
    }

    public static void b(AbstractActivityC0628Yf abstractActivityC0628Yf) {
        ZK.Companion.getClass();
        abstractActivityC0628Yf.registerActivityLifecycleCallbacks(new ZK());
        FragmentManager fragmentManager = abstractActivityC0628Yf.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC0699aL(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
