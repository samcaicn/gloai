package WV;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ui, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AnimationAnimationListenerC0527Ui implements Animation.AnimationListener {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ C0553Vi c;

    public AnimationAnimationListenerC0527Ui(C2180xQ c2180xQ, ViewGroup viewGroup, View view, C0553Vi c0553Vi) {
        this.a = viewGroup;
        this.b = view;
        this.c = c0553Vi;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        final View view = this.b;
        final C0553Vi c0553Vi = this.c;
        final ViewGroup viewGroup = this.a;
        viewGroup.post(new Runnable() { // from class: WV.Ti
            @Override // java.lang.Runnable
            public final void run() {
                viewGroup.endViewTransition(view);
                C0553Vi c0553Vi2 = c0553Vi;
                c0553Vi2.c.a.c(c0553Vi2);
            }
        });
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
