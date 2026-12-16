package WV;

import android.os.Trace;
import android.util.Log;
import org.chromium.android_webview.AwContents;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.p6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1649p6 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        AbstractC1410lN.a("AwClassPreloader.preloadClasses");
        try {
            Class[] clsArr = {W6.class, AwContents.class, AbstractC1073g7.class, Y7.class, C1747qe.class, SelectionPopupControllerImpl.class, WebContentsImpl.class, WindowAndroid.class};
            for (int i = 0; i < 8; i++) {
                String name = clsArr[i].getName();
                try {
                    Class.forName(name);
                } catch (ClassNotFoundException e) {
                    Log.w("cr_AwClassPreloader", "Failed to preload class: ".concat(name), e);
                }
            }
            Trace.endSection();
        } finally {
        }
    }
}
