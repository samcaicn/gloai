package WV;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0751b8 {
    public static final WeakHashMap g = new WeakHashMap();
    public static final WeakHashMap h = new WeakHashMap();
    public boolean a;
    public C0257Jx b;
    public C0231Ix c;
    public WeakReference d;
    public int e;
    public int f;

    public final void a(long j, boolean z) {
        Window window;
        int i;
        C0023Ax c0023Ax;
        if (!this.a || (window = (Window) this.d.get()) == null) {
            return;
        }
        WeakHashMap weakHashMap = h;
        int intValue = ((Integer) weakHashMap.getOrDefault(window, 0)).intValue();
        C0231Ix c0231Ix = this.c;
        C0023Ax c0023Ax2 = null;
        if (z) {
            i = intValue + 1;
            C0205Hx c0205Hx = new C0205Hx(10, j);
            if (c0231Ix.a != null) {
                C0179Gx c0179Gx = c0231Ix.b;
                c0179Gx.getClass();
                Handler handler = AbstractC0153Fx.a;
                handler.post(new RunnableC0101Dx(c0179Gx.a, c0205Hx, true, handler, null));
            }
        } else {
            i = intValue - 1;
            C0205Hx c0205Hx2 = new C0205Hx(10, j);
            long uptimeMillis = SystemClock.uptimeMillis() * 1000000;
            if (c0231Ix.a != null) {
                C0179Gx c0179Gx2 = c0231Ix.b;
                c0179Gx2.getClass();
                if (uptimeMillis <= 0) {
                    c0023Ax = null;
                } else {
                    c0023Ax = new C0023Ax(uptimeMillis);
                }
                Handler handler2 = AbstractC0153Fx.a;
                handler2.post(new RunnableC0101Dx(c0179Gx2.a, c0205Hx2, false, handler2, c0023Ax));
            }
        }
        C0205Hx c0205Hx3 = C0205Hx.d;
        if (i == 0) {
            long uptimeMillis2 = SystemClock.uptimeMillis() * 1000000;
            if (c0231Ix.a != null) {
                C0179Gx c0179Gx3 = c0231Ix.b;
                c0179Gx3.getClass();
                if (uptimeMillis2 > 0) {
                    c0023Ax2 = new C0023Ax(uptimeMillis2);
                }
                C0023Ax c0023Ax3 = c0023Ax2;
                Handler handler3 = AbstractC0153Fx.a;
                handler3.post(new RunnableC0101Dx(c0179Gx3.a, c0205Hx3, false, handler3, c0023Ax3));
            }
            weakHashMap.remove(window);
            return;
        }
        if (i == 1 && z && c0231Ix.a != null) {
            C0179Gx c0179Gx4 = c0231Ix.b;
            c0179Gx4.getClass();
            Handler handler4 = AbstractC0153Fx.a;
            handler4.post(new RunnableC0101Dx(c0179Gx4.a, c0205Hx3, true, handler4, null));
        }
        weakHashMap.put(window, Integer.valueOf(i));
    }
}
