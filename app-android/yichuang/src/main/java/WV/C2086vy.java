package WV;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2086vy extends AnimatorListenerAdapter {
    public final /* synthetic */ PopupWindow a;
    public final /* synthetic */ ViewGroup b;

    public C2086vy(PopupWindow popupWindow, ViewGroup viewGroup) {
        this.a = popupWindow;
        this.b = viewGroup;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        PostTask.c(7, new RunnableC2022uy(this));
    }
}
