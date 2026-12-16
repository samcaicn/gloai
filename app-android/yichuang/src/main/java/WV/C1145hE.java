package WV;

import android.app.Dialog;
import android.os.Looper;
import android.view.View;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hE, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1145hE {
    public static final Object j = new Object();
    public final Object a = new Object();
    public final C1153hM b = new C1153hM();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;

    public C1145hE() {
        Object obj = j;
        this.f = obj;
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        N3.a().a.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
        } else {
            throw new IllegalStateException(AbstractC1915tH.a("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(C0025Az c0025Az) {
        if (c0025Az.b) {
            int i = c0025Az.c;
            int i2 = this.g;
            if (i < i2) {
                c0025Az.c = i2;
                C0009Aj c0009Aj = c0025Az.a;
                Object obj = this.e;
                c0009Aj.getClass();
                if (((InterfaceC0517Ty) obj) != null) {
                    DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj = c0009Aj.a;
                    if (dialogInterfaceOnCancelListenerC0061Cj.c0) {
                        View K = dialogInterfaceOnCancelListenerC0061Cj.K();
                        if (K.getParent() == null) {
                            Dialog dialog = dialogInterfaceOnCancelListenerC0061Cj.g0;
                            if (dialog != null) {
                                dialog.setContentView(K);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                }
            }
        }
    }

    public final void c(C0025Az c0025Az) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (c0025Az != null) {
                b(c0025Az);
                c0025Az = null;
            } else {
                C1153hM c1153hM = this.b;
                c1153hM.getClass();
                C1023fM c1023fM = new C1023fM(c1153hM);
                c1153hM.c.put(c1023fM, Boolean.FALSE);
                while (c1023fM.hasNext()) {
                    b((C0025Az) ((Map.Entry) c1023fM.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }
}
