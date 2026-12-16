package WV;

import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Mf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0316Mf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC0316Mf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((MainActivity) this.b).invalidateOptionsMenu();
                return;
            case 1:
                try {
                    MainActivity.e((MainActivity) this.b);
                    return;
                } catch (IllegalStateException e) {
                    if (AbstractC1190hx.a(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        return;
                    } else {
                        throw e;
                    }
                } catch (NullPointerException e2) {
                    if (!AbstractC1190hx.a(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            default:
                ViewTreeObserverOnDrawListenerC0524Uf viewTreeObserverOnDrawListenerC0524Uf = (ViewTreeObserverOnDrawListenerC0524Uf) this.b;
                Runnable runnable = viewTreeObserverOnDrawListenerC0524Uf.b;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC0524Uf.b = null;
                    return;
                }
                return;
        }
    }
}
