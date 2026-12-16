package WV;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnTouchListenerC1512mz implements View.OnTouchListener {
    public final /* synthetic */ JC a;

    public ViewOnTouchListenerC1512mz(JC jc) {
        this.a = jc;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C0746b3 c0746b3;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        JC jc = this.a;
        if (action == 0 && (c0746b3 = jc.v) != null && c0746b3.isShowing() && x >= 0 && x < jc.v.getWidth() && y >= 0 && y < jc.v.getHeight()) {
            jc.r.postDelayed(jc.n, 250L);
            return false;
        }
        if (action == 1) {
            jc.r.removeCallbacks(jc.n);
            return false;
        }
        return false;
    }
}
