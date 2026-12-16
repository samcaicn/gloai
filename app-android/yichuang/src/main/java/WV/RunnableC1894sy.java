package WV;

import android.view.ActionMode;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1894sy implements Runnable {
    public final /* synthetic */ ActionMode a;
    public final /* synthetic */ C1958ty b;

    public RunnableC1894sy(C1958ty c1958ty, ActionMode actionMode) {
        this.a = actionMode;
        this.b = c1958ty;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.onDestroyActionMode(this.a);
    }
}
