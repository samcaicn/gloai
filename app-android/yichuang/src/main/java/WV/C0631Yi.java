package WV;

import android.animation.AnimatorSet;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0631Yi extends AbstractC2116wQ {
    public final C0579Wi c;
    public AnimatorSet d;

    public C0631Yi(C0579Wi c0579Wi) {
        this.c = c0579Wi;
    }

    @Override // WV.AbstractC2116wQ
    public final void a(ViewGroup viewGroup) {
        AnimatorSet animatorSet = this.d;
        C0579Wi c0579Wi = this.c;
        if (animatorSet == null) {
            c0579Wi.a.c(this);
        } else if (c0579Wi.a.g) {
            animatorSet.reverse();
        } else {
            animatorSet.end();
        }
    }

    @Override // WV.AbstractC2116wQ
    public final void b(ViewGroup viewGroup) {
        C2180xQ c2180xQ = this.c.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            c2180xQ.c(this);
        } else {
            animatorSet.start();
        }
    }

    @Override // WV.AbstractC2116wQ
    public final void c(U9 u9) {
        C0579Wi c0579Wi = this.c;
        AnimatorSet animatorSet = this.d;
        C2180xQ c2180xQ = c0579Wi.a;
        if (animatorSet == null) {
            c2180xQ.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT >= 34 && c2180xQ.c.m) {
            long totalDuration = animatorSet.getTotalDuration();
            long j = u9.c * ((float) totalDuration);
            if (j == 0) {
                j = 1;
            }
            if (j == totalDuration) {
                j = totalDuration - 1;
            }
            animatorSet.setCurrentPlayTime(j);
        }
    }

    @Override // WV.AbstractC2116wQ
    public final void d(ViewGroup viewGroup) {
        AnimatorSet animatorSet;
        boolean z;
        C0631Yi c0631Yi;
        C0579Wi c0579Wi = this.c;
        if (!c0579Wi.a()) {
            C1438lp b = c0579Wi.b(viewGroup.getContext());
            if (b != null) {
                animatorSet = b.b;
            } else {
                animatorSet = null;
            }
            this.d = animatorSet;
            C2180xQ c2180xQ = c0579Wi.a;
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c2180xQ.c;
            if (c2180xQ.a == 3) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            View view = abstractComponentCallbacksC1117gp.H;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet2 = this.d;
            if (animatorSet2 != null) {
                c0631Yi = this;
                animatorSet2.addListener(new C0605Xi(viewGroup, view, z2, c2180xQ, c0631Yi));
            } else {
                c0631Yi = this;
            }
            AnimatorSet animatorSet3 = c0631Yi.d;
            if (animatorSet3 != null) {
                animatorSet3.setTarget(view);
            }
        }
    }
}
