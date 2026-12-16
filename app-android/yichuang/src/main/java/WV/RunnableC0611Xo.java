package WV;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0611Xo implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AbstractViewOnTouchListenerC0637Yo b;

    public /* synthetic */ RunnableC0611Xo(AbstractViewOnTouchListenerC0637Yo abstractViewOnTouchListenerC0637Yo, int i) {
        this.a = i;
        this.b = abstractViewOnTouchListenerC0637Yo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ViewParent parent = this.b.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                AbstractViewOnTouchListenerC0637Yo abstractViewOnTouchListenerC0637Yo = this.b;
                abstractViewOnTouchListenerC0637Yo.a();
                View view = abstractViewOnTouchListenerC0637Yo.d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC0637Yo.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    abstractViewOnTouchListenerC0637Yo.g = true;
                    return;
                }
                return;
        }
    }
}
