package WV;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.widget.ListView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.t5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1903t5 implements Runnable {
    public final /* synthetic */ ViewOnTouchListenerC1640oz a;

    public RunnableC1903t5(ViewOnTouchListenerC1640oz viewOnTouchListenerC1640oz) {
        this.a = viewOnTouchListenerC1640oz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewOnTouchListenerC1640oz viewOnTouchListenerC1640oz = this.a;
        if (!viewOnTouchListenerC1640oz.o) {
            return;
        }
        boolean z = viewOnTouchListenerC1640oz.m;
        C1839s5 c1839s5 = viewOnTouchListenerC1640oz.a;
        if (z) {
            viewOnTouchListenerC1640oz.m = false;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            c1839s5.e = currentAnimationTimeMillis;
            c1839s5.g = -1L;
            c1839s5.f = currentAnimationTimeMillis;
            c1839s5.h = 0.5f;
        }
        if ((c1839s5.g > 0 && AnimationUtils.currentAnimationTimeMillis() > c1839s5.g + c1839s5.i) || !viewOnTouchListenerC1640oz.e()) {
            viewOnTouchListenerC1640oz.o = false;
            return;
        }
        boolean z2 = viewOnTouchListenerC1640oz.n;
        ListView listView = viewOnTouchListenerC1640oz.c;
        if (z2) {
            viewOnTouchListenerC1640oz.n = false;
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            listView.onTouchEvent(obtain);
            obtain.recycle();
        }
        if (c1839s5.f != 0) {
            long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
            float a = c1839s5.a(currentAnimationTimeMillis2);
            long j = currentAnimationTimeMillis2 - c1839s5.f;
            c1839s5.f = currentAnimationTimeMillis2;
            viewOnTouchListenerC1640oz.q.scrollListBy((int) (((float) j) * ((a * 4.0f) + ((-4.0f) * a * a)) * c1839s5.d));
            ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
            listView.postOnAnimation(this);
            return;
        }
        throw new RuntimeException("Cannot compute scroll delta before calling start()");
    }
}
