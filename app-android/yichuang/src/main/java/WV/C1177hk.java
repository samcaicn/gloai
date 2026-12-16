package WV;

import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.Display;
import org.chromium.ui.display.DisplayAndroidManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1177hk implements DisplayManager.DisplayListener {
    public final /* synthetic */ DisplayAndroidManager a;

    public C1177hk(DisplayAndroidManager displayAndroidManager) {
        this.a = displayAndroidManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        ZH zh = (ZH) this.a.c.get(i);
        Display display = ((DisplayManager) AbstractC0721ah.a.getSystemService("display")).getDisplay(i);
        if (zh != null && display != null) {
            zh.f(display);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        WH wh;
        DisplayAndroidManager displayAndroidManager = this.a;
        if (i != displayAndroidManager.b) {
            SparseArray sparseArray = displayAndroidManager.c;
            ZH zh = (ZH) sparseArray.get(i);
            if (zh == null) {
                return;
            }
            if (ZH.y) {
                zh.u.unregisterComponentCallbacks(zh.v);
            }
            if (Build.VERSION.SDK_INT >= 34 && (wh = zh.x) != null) {
                zh.w.unregisterHdrSdrRatioChangedListener(wh);
                zh.x = null;
            }
            long j = displayAndroidManager.a;
            if (j != 0) {
                J.N.VIJO(29, i, j, displayAndroidManager);
            }
            sparseArray.remove(i);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }
}
