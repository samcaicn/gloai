package WV;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0605Xi extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ C2180xQ d;
    public final /* synthetic */ C0631Yi e;

    public C0605Xi(ViewGroup viewGroup, View view, boolean z, C2180xQ c2180xQ, C0631Yi c0631Yi) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = c2180xQ;
        this.e = c0631Yi;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        if (this.c) {
            AbstractC2244yQ.a(this.d.a, view, viewGroup);
        }
        C0631Yi c0631Yi = this.e;
        c0631Yi.c.a.c(c0631Yi);
    }
}
