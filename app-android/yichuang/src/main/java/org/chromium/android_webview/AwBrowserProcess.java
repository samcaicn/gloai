package org.chromium.android_webview;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1410lN;
import WV.AbstractC2269yp;
import WV.BO;
import WV.C0109Ef;
import WV.C0284Ky;
import WV.C0686a8;
import WV.C1469mI;
import WV.C1715q8;
import WV.C2035v9;
import WV.C2295zD;
import WV.I8;
import WV.InterfaceC1025fO;
import WV.RunnableC1137h6;
import WV.ServiceConnectionC1113gl;
import WV.ServiceConnectionC1651p8;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Parcel;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.safebrowsing.SupportedThreatTypesResponse;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.chromium.android_webview.AwBrowserProcess;
import org.chromium.android_webview.safe_browsing.AwSafeBrowsingConfigHelper;
import org.chromium.android_webview.supervised_user.AwSupervisedUserUrlClassifier;
import org.chromium.base.Callback;
import org.chromium.base.PathUtils;
import org.chromium.base.PowerMonitor;
import org.chromium.base.task.PostTask;
import org.chromium.components.component_updater.ComponentLoaderPolicyBridge;
import org.chromium.components.component_updater.EmbeddedComponentLoader$ComponentResultReceiver;
import org.chromium.components.metrics.AndroidMetricsLogUploader;
import org.chromium.components.policy.CombinedPolicyProvider;
import org.chromium.components.safe_browsing.SafeBrowsingApiBridge;
import org.chromium.content.browser.BrowserStartupControllerImpl;
import org.chromium.content.browser.ChildProcessLauncherHelperImpl;
import org.chromium.content.browser.LauncherThread;
import org.chromium.ui.display.DisplayAndroidManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwBrowserProcess {
    public static final int a = (int) TimeUnit.SECONDS.toMinutes(86400);
    public static final InterfaceC1025fO b = PostTask.a(1);
    public static String c;
    public static int d;
    public static String e;

    public static void a(File[] fileArr) {
        for (File file : fileArr) {
            if (!file.delete()) {
                AbstractC2269yp.a("Couldn't delete file ", file.getAbsolutePath(), "cr_AwBrowserProcess");
            }
        }
    }

    public static String b() {
        String str = c;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void c(final boolean z) {
        AbstractC1410lN.a("AwBrowserProcess.handleMinidumpsAndSetMetricsConsent");
        try {
            final boolean c2 = C0109Ef.d.c("enable-crash-reporter-for-testing");
            if (c2) {
                b.execute(new RunnableC1137h6(true));
            }
            C1469mI.a().b(new Callback() { // from class: WV.g6
                @Override // org.chromium.base.Callback
                /* renamed from: onResult */
                public final void a(Object obj) {
                    int i = AwBrowserProcess.a;
                    boolean equals = Boolean.TRUE.equals((Boolean) obj);
                    if (z) {
                        J.N.VZZ(0, equals, !AbstractC0883dB.a().a);
                    }
                    if (!c2) {
                        AwBrowserProcess.b.execute(new RunnableC1137h6(equals));
                    }
                }
            });
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [WV.J1, java.lang.Object] */
    public static void d() {
        AbstractC1410lN.a("AwBrowserProcess.initializeMetricsLogUploader");
        try {
            boolean b2 = AbstractC0721ah.b();
            C0686a8 c0686a8 = C0686a8.b;
            if ((!b2 || !c0686a8.b("WebViewUseMetricsUploadServiceOnlySdkRuntime")) && !c0686a8.b("WebViewUseMetricsUploadService")) {
                AndroidMetricsLogUploader.a = new C2295zD(new Object());
                Trace.endSection();
            }
            C1715q8 c1715q8 = new C1715q8(c0686a8.b("AndroidMetricsAsyncMetricLogging"));
            ServiceConnectionC1651p8 serviceConnectionC1651p8 = new ServiceConnectionC1651p8(new LinkedBlockingQueue(1));
            Intent intent = new Intent();
            intent.setClassName(b(), "org.chromium.android_webview.services.MetricsUploadService");
            if (BO.a(AbstractC0721ah.a, intent, serviceConnectionC1651p8)) {
                c1715q8.a.set(serviceConnectionC1651p8);
            } else {
                Log.w("cr_AwMetricsLogUploader", "Failed to initially bind to MetricsUploadService");
            }
            AndroidMetricsLogUploader.a = new C2295zD(c1715q8);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public static void e() {
        AbstractC1410lN.a("AwBrowserProcess.loadComponents");
        try {
            ComponentLoaderPolicyBridge[] componentLoaderPolicyBridgeArr = (ComponentLoaderPolicyBridge[]) N.O(6);
            if (componentLoaderPolicyBridgeArr.length == 0) {
                return;
            }
            ServiceConnectionC1113gl serviceConnectionC1113gl = new ServiceConnectionC1113gl(Arrays.asList(componentLoaderPolicyBridgeArr));
            Intent intent = new Intent();
            intent.setClassName(b(), "org.chromium.android_webview.services.ComponentsProviderService");
            HashSet hashSet = serviceConnectionC1113gl.a;
            if (!hashSet.isEmpty() && !AbstractC0721ah.a.bindService(intent, serviceConnectionC1113gl, 1)) {
                String.valueOf(intent);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ComponentLoaderPolicyBridge componentLoaderPolicyBridge = ((EmbeddedComponentLoader$ComponentResultReceiver) it.next()).a;
                    N.VIJ(4, 1, componentLoaderPolicyBridge.a);
                    componentLoaderPolicyBridge.a = 0L;
                }
                hashSet.clear();
            }
            Trace.endSection();
        } finally {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
        }
    }

    public static void f(String str, String str2, String str3) {
        C0284Ky c0284Ky = C0284Ky.i;
        c0284Ky.i(3);
        e = str3;
        if (str3 == null) {
            PathUtils.c(str, str2, "webview", "WebView");
        } else {
            String concat = "webview_".concat(str3);
            PathUtils.c(str, str2, concat, concat);
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            c0284Ky.g(AbstractC0721ah.a);
            synchronized (c0284Ky.e) {
                c0284Ky.a();
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [WV.P8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [WV.p9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [WV.UL, java.lang.Object] */
    public static void g() {
        AbstractC1410lN.a("AwBrowserProcess.start");
        try {
            final Context context = AbstractC0721ah.a;
            N.VO(0, Application.getProcessName());
            AwDataDirLock.b(context);
            boolean c2 = C0109Ef.d.c("webview-sandboxed-renderer");
            if (c2) {
                PostTask.c(0, new Runnable() { // from class: WV.j6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = AwBrowserProcess.a;
                        boolean z = ChildProcessLauncherHelperImpl.k;
                        LauncherThread.b.post(new RunnableC0133Fd(context));
                    }
                });
            }
            DisplayAndroidManager.f = true;
            CombinedPolicyProvider.a().b(new I8(context));
            AbstractC1410lN.a("AwBrowserProcess.maybeEnable");
            try {
                AwSafeBrowsingConfigHelper.a();
                Trace.endSection();
                AbstractC1410lN.a("AwBrowserProcess.startBrowserProcessesSync");
                try {
                    if (BrowserStartupControllerImpl.i == null) {
                        BrowserStartupControllerImpl.i = new BrowserStartupControllerImpl();
                    }
                    BrowserStartupControllerImpl.i.c(!c2);
                    Trace.endSection();
                    PowerMonitor.a();
                    C1469mI.a().getClass();
                    ?? obj = new Object();
                    synchronized (SafeBrowsingApiBridge.b) {
                        SafeBrowsingApiBridge.d = obj;
                        obj.a = new Object();
                    }
                    if (Build.VERSION.SDK_INT >= 30) {
                        AwContentsLifecycleNotifier.initialize();
                    }
                    AwSupervisedUserUrlClassifier a2 = AwSupervisedUserUrlClassifier.a();
                    if (a2 != null && N.Z(2)) {
                        final ?? obj2 = new Object();
                        final C2035v9 c2035v9 = a2.a;
                        Runnable runnable = new Runnable() { // from class: WV.t9
                            @Override // java.lang.Runnable
                            public final void run() {
                                C2035v9 c2035v92 = C2035v9.this;
                                final long elapsedRealtime = SystemClock.elapsedRealtime();
                                final C0515Tw c0515Tw = c2035v92.a;
                                c0515Tw.getClass();
                                C1927tT b2 = C1927tT.b();
                                b2.c = 32902;
                                b2.b = new Feature[]{AbstractC0583Wm.b};
                                b2.a = false;
                                b2.d = new SK() { // from class: WV.Qw
                                    @Override // WV.SK
                                    public final void accept(Object obj3, Object obj4) {
                                        C0515Tw.this.getClass();
                                        BinderC0463Rw binderC0463Rw = new BinderC0463Rw(1, (C2183xT) obj4);
                                        C0280Ku c0280Ku = (C0280Ku) ((InterfaceC0331Mu) ((WL) obj3).m());
                                        Parcel n = c0280Ku.n();
                                        AbstractC0367Oe.c(n, binderC0463Rw);
                                        c0280Ku.w(n, 3);
                                    }
                                };
                                ET c3 = MT.c(c0515Tw.b(0, b2.a()), c2035v92.b, c2035v92.c);
                                final C1652p9 c1652p9 = obj2;
                                c3.a(c2035v92.e, new AG() { // from class: WV.u9
                                    @Override // WV.AG
                                    public final void a(ET et) {
                                        AbstractC1663pK.k(SystemClock.elapsedRealtime() - elapsedRealtime, "Android.WebView.RestrictedContentBlocking.GetSupportedThreatTypes.CallDuration");
                                        boolean j = et.j();
                                        C1652p9 c1652p92 = c1652p9;
                                        boolean z = true;
                                        if (j) {
                                            AbstractC1663pK.h(0, 3, "Android.WebView.RestrictedContentBlocking.GetSupportedThreatTypes.Result");
                                            int[] iArr = ((SupportedThreatTypesResponse) et.i()).a;
                                            int length = iArr.length;
                                            int i = 0;
                                            while (true) {
                                                if (i < length) {
                                                    if (iArr[i] == 100) {
                                                        break;
                                                    } else {
                                                        i++;
                                                    }
                                                } else {
                                                    z = false;
                                                    break;
                                                }
                                            }
                                            c1652p92.a(Boolean.valueOf(z));
                                            return;
                                        }
                                        Exception h = et.h();
                                        if (h instanceof TimeoutException) {
                                            AbstractC1663pK.h(1, 3, "Android.WebView.RestrictedContentBlocking.GetSupportedThreatTypes.Result");
                                        } else {
                                            AbstractC1663pK.h(2, 3, "Android.WebView.RestrictedContentBlocking.GetSupportedThreatTypes.Result");
                                        }
                                        Log.e("cr_AwSupervisedUserDel", "Unable to determine if restricted content blocking is required. Exception: ".concat(String.valueOf(h)));
                                        c1652p92.a(Boolean.FALSE);
                                    }
                                });
                            }
                        };
                        c2035v9.e.getClass();
                        PostTask.c(1, runnable);
                    }
                    Trace.endSection();
                    PostTask.c(0, new Object());
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        } finally {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
        }
    }

    public static int getApkType() {
        return d;
    }

    public static void triggerMinidumpUploading() {
        c(false);
    }
}
