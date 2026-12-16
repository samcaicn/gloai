package WV;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class JU {
    public static void a(LV lv) {
        String str = ((E) lv).c;
        AtomicReference atomicReference = AbstractC1375kq.a;
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static void b(LV lv, IU iu) {
        if (d(lv)) {
            Trace.beginSection("<propagated>");
            a(lv);
        } else {
            InterfaceC0219Il interfaceC0219Il = ((E) lv).a;
            if (interfaceC0219Il != null) {
                b(interfaceC0219Il, iu);
            }
            a(lv);
        }
    }

    public static void c(LV lv, IU iu) {
        if (d(lv)) {
            Trace.endSection();
            Trace.endSection();
            return;
        }
        Trace.endSection();
        InterfaceC0219Il interfaceC0219Il = ((E) lv).a;
        if (interfaceC0219Il != null) {
            c(interfaceC0219Il, iu);
        }
    }

    public static boolean d(LV lv) {
        if (((E) lv).d != Thread.currentThread()) {
            return true;
        }
        return false;
    }
}
