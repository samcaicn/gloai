package org.chromium.components.crash;

import WV.AbstractC0344Nh;
import WV.AbstractC0422Qh;
import WV.AbstractC0721ah;
import WV.AbstractC1960u;
import WV.C0256Jw;
import WV.C0267Kh;
import WV.C1670pR;
import WV.L8;
import android.os.DeadSystemException;
import java.io.File;
import java.lang.Thread;
import java.util.regex.Pattern;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PureJavaExceptionHandler implements Thread.UncaughtExceptionHandler {
    public static boolean c = true;
    public final Thread.UncaughtExceptionHandler a;
    public boolean b;

    public PureJavaExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C0256Jw c0256Jw) {
        this.a = uncaughtExceptionHandler;
    }

    public static void uninstallHandler() {
        c = false;
        AbstractC0344Nh.a.flushToNative();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (!this.b && c && !(th instanceof DeadSystemException)) {
            this.b = true;
            L8 l8 = new L8();
            C1670pR e = C1670pR.e();
            try {
                l8.b(th);
                l8.c();
                File file = l8.c;
                if (file != null && l8.a) {
                    Pattern pattern = C0267Kh.b;
                    if (!file.getName().contains(".try0")) {
                        file.renameTo(new File(AbstractC1960u.a(file.getPath(), ".try0")));
                    }
                    AbstractC0422Qh.a(AbstractC0721ah.a, true);
                }
                e.close();
            } catch (Throwable th2) {
                try {
                    e.close();
                } catch (Throwable unused) {
                }
                throw th2;
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
