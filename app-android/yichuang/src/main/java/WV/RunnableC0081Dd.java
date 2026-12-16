package WV;

import android.os.RemoteException;
import java.util.ArrayList;
import org.chromium.content.browser.ChildProcessLauncherHelperImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Dd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0081Dd implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        C1809rd c1809rd;
        ArrayList arrayList = ChildProcessLauncherHelperImpl.n.c;
        if (arrayList.isEmpty()) {
            c1809rd = null;
        } else {
            c1809rd = ((C0185Hd) arrayList.get(arrayList.size() - 1)).a;
        }
        if (c1809rd != null) {
            InterfaceC1056ft interfaceC1056ft = c1809rd.k;
            c1809rd.k();
            if (interfaceC1056ft != null) {
                try {
                    interfaceC1056ft.y();
                } catch (RemoteException unused) {
                }
            }
            synchronized (c1809rd.a) {
                c1809rd.H = true;
            }
            C0521Uc c0521Uc = c1809rd.g;
            if (c0521Uc != null) {
                c1809rd.g = null;
                c0521Uc.b(c1809rd);
            }
        }
    }
}
