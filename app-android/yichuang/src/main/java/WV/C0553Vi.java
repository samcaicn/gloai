package WV;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0553Vi extends AbstractC2116wQ {
    public final C0579Wi c;

    public C0553Vi(C0579Wi c0579Wi) {
        this.c = c0579Wi;
    }

    @Override // WV.AbstractC2116wQ
    public final void a(ViewGroup viewGroup) {
        C0579Wi c0579Wi = this.c;
        View view = c0579Wi.a.c.H;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        c0579Wi.a.c(this);
    }

    @Override // WV.AbstractC2116wQ
    public final void b(ViewGroup viewGroup) {
        C0579Wi c0579Wi = this.c;
        boolean a = c0579Wi.a();
        C2180xQ c2180xQ = c0579Wi.a;
        if (a) {
            c2180xQ.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = c2180xQ.c.H;
        C1438lp b = c0579Wi.b(context);
        if (b != null) {
            Animation animation = b.a;
            if (animation != null) {
                if (c2180xQ.a != 1) {
                    view.startAnimation(animation);
                    c2180xQ.c(this);
                    return;
                } else {
                    viewGroup.startViewTransition(view);
                    RunnableC1502mp runnableC1502mp = new RunnableC1502mp(animation, viewGroup, view);
                    runnableC1502mp.setAnimationListener(new AnimationAnimationListenerC0527Ui(c2180xQ, viewGroup, view, this));
                    view.startAnimation(runnableC1502mp);
                    return;
                }
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
