package org.chromium.android_webview.nonembedded;

import J.N;
import WV.AbstractC0135Ff;
import WV.AbstractC0229Iv;
import WV.AbstractC0480Sn;
import WV.AbstractC0657Zi;
import WV.AbstractC0721ah;
import WV.AbstractC1409lM;
import WV.AbstractC1663pK;
import WV.C0284Ky;
import WV.C0610Xn;
import WV.C0636Yn;
import WV.C0662Zn;
import WV.C0708aU;
import WV.C0740b;
import WV.C1469mI;
import WV.C1473mM;
import WV.C1501mo;
import WV.C1565no;
import WV.C1965u3;
import WV.C2029v3;
import WV.C8;
import WV.EnumC0454Rn;
import WV.EnumC2157x3;
import WV.FW;
import WV.InterfaceC1218iM;
import WV.MI;
import WV.QK;
import WV.QW;
import WV.SF;
import WV.UI;
import WV.ZG;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import org.chromium.base.BundleUtils;
import org.chromium.base.PathUtils;
import org.chromium.components.crash.PureJavaExceptionHandler;
import org.chromium.ui.base.ResourceBundle;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WebViewApkApplication extends Application {
    public static synchronized boolean a() {
        synchronized (WebViewApkApplication.class) {
            try {
                C0284Ky c0284Ky = C0284Ky.i;
                if (c0284Ky.e()) {
                    return true;
                }
                c0284Ky.i(5);
                c0284Ky.b();
                synchronized (c0284Ky.e) {
                    c0284Ky.a();
                }
                N.V(7);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, WV.Jw] */
    /* JADX WARN: Type inference failed for: r4v3, types: [WV.o00, java.lang.Object] */
    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        AbstractC0721ah.a = this;
        Log.i("cr_WebViewApkApp", "version=134.0.6998.135 (699813531) minSdkVersion=29 isBundle=" + BundleUtils.isBundle() + " processName=" + Application.getProcessName());
        C0284Ky c0284Ky = C0284Ky.i;
        synchronized (c0284Ky.e) {
        }
        ?? obj = new Object();
        synchronized (c0284Ky.e) {
            c0284Ky.f = obj;
        }
        if (Application.getProcessName().contains(":webview_")) {
            PathUtils.c(null, null, "webview", "WebView");
            AbstractC0135Ff.a();
            ?? obj2 = new Object();
            if (PureJavaExceptionHandler.c) {
                Thread.setDefaultUncaughtExceptionHandler(new PureJavaExceptionHandler(Thread.getDefaultUncaughtExceptionHandler(), obj2));
            }
            FW.b = false;
            FW.a.j(new C8());
            HashMap hashMap = C1473mM.b;
            C1473mM c1473mM = AbstractC1409lM.a;
            InterfaceC1218iM[] interfaceC1218iMArr = SF.a;
            if (c1473mM.a == null) {
                c1473mM.a = interfaceC1218iMArr;
            } else {
                throw new IllegalStateException("Already registered a list of actions in this process");
            }
        }
        ResourceBundle.a = UI.a;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [WV.A3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [WV.kM, java.lang.Object] */
    @Override // android.app.Application
    public final void onCreate() {
        ZG zg;
        super.onCreate();
        if (Application.getProcessName().contains(":webview_service")) {
            C1469mI.a().getClass();
            Context context = AbstractC0721ah.a;
            C1965u3 c1965u3 = new C1965u3(new Object());
            c1965u3.b = new Object();
            C2029v3 c2029v3 = new C2029v3(c1965u3);
            EnumC2157x3 enumC2157x3 = EnumC2157x3.c;
            boolean a = c2029v3.a(context, enumC2157x3);
            AbstractC0229Iv abstractC0229Iv = c2029v3.c;
            if (!abstractC0229Iv.isEmpty()) {
                C0636Yn c0636Yn = new C0636Yn();
                c0636Yn.b = context;
                c0636Yn.a = enumC2157x3;
                c0636Yn.c = c2029v3.a;
                C0662Zn a2 = c0636Yn.a();
                QK c = c2029v3.c();
                C1565no c1565no = new C1565no(null);
                QW it = abstractC0229Iv.iterator();
                while (it.hasNext()) {
                    EnumC0454Rn enumC0454Rn = (EnumC0454Rn) it.next();
                    boolean containsKey = c.containsKey(enumC0454Rn);
                    EnumC2157x3 enumC2157x32 = a2.a;
                    Context context2 = a2.b;
                    if (!containsKey) {
                        c2029v3.f(context2, enumC0454Rn, enumC2157x32);
                    } else {
                        try {
                            zg = new MI((AbstractC0480Sn) ((Class) c.get(enumC0454Rn)).getDeclaredConstructor(null).newInstance(null));
                        } catch (ReflectiveOperationException unused) {
                            zg = C0740b.a;
                        }
                        if (!zg.b()) {
                            c2029v3.d(context2, enumC0454Rn, enumC2157x32);
                        } else {
                            C0610Xn c0610Xn = new C0610Xn(AbstractC0657Zi.a(enumC0454Rn.a(), "startup_"), enumC0454Rn, null, (AbstractC0480Sn) zg.a(), C0610Xn.k);
                            ArrayList arrayList = c1565no.a;
                            arrayList.contains(c0610Xn);
                            arrayList.add(c0610Xn);
                        }
                    }
                }
                C1501mo b = c1565no.b(a2);
                try {
                    b.b.get();
                } catch (InterruptedException | RuntimeException | ExecutionException unused2) {
                    c2029v3.e(context, C0708aU.i, enumC2157x3);
                }
                if (!a && !b.a) {
                    a = false;
                } else {
                    a = true;
                }
            }
            if (a) {
                AbstractC1663pK.c("Android.WebView.SafeMode.ReceivedFix", true);
                Log.i("cr_AppDoctorSafeMode", "Ran some fixes.");
            }
        }
    }
}
