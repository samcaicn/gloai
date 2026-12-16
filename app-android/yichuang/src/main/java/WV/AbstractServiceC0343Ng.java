package WV;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import org.chromium.base.BuildInfo;
import org.chromium.base.EarlyTraceEvent;
import org.chromium.base.ThreadUtils;
import org.chromium.base.process_launcher.FileDescriptorInfo;
import org.chromium.content.app.ContentChildProcessServiceDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ng, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractServiceC0343Ng extends Service {
    public C0392Pd a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        final C0392Pd c0392Pd = this.a;
        boolean z = c0392Pd.m;
        BinderC0366Od binderC0366Od = c0392Pd.o;
        if (z) {
            return binderC0366Od;
        }
        c0392Pd.b.stopSelf();
        c0392Pd.f = intent.getBooleanExtra("org.chromium.base.process_launcher.extra.bind_to_caller", false);
        c0392Pd.m = true;
        c0392Pd.a.getClass();
        Bundle extras = intent.getExtras();
        C0284Ky c0284Ky = C0284Ky.i;
        C0258Jy c0258Jy = c0284Ky.d;
        extras.getLong("org.chromium.base.android.linker.base_load_address", 0L);
        c0284Ky.i(extras.getInt("org.chromium.content.common.child_service_params.library_process_type", 2));
        final String stringExtra = intent.getStringExtra("org.chromium.base.process_launcher.extra.browser_package_name");
        if (stringExtra == null) {
            stringExtra = c0392Pd.c.getApplicationInfo().packageName;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: WV.Ld
            @Override // java.lang.Runnable
            public final void run() {
                C0392Pd c0392Pd2 = C0392Pd.this;
                String str = stringExtra;
                c0392Pd2.a.getClass();
                C0284Ky c0284Ky2 = C0284Ky.i;
                synchronized (c0284Ky2.e) {
                    c0284Ky2.h(str);
                }
            }
        });
        return binderC0366Od;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, org.chromium.content.app.ContentChildProcessServiceDelegate] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Thread$UncaughtExceptionHandler, java.lang.Object] */
    @Override // android.app.Service
    public final void onCreate() {
        long j;
        super.onCreate();
        Context applicationContext = getApplicationContext();
        ?? obj = new Object();
        if (!BuildInfo.a()) {
            Thread.setDefaultUncaughtExceptionHandler(new Object());
        }
        final C0392Pd c0392Pd = new C0392Pd(obj, this, applicationContext);
        this.a = c0392Pd;
        Log.i("cr_ChildProcessService", "Creating new ChildProcessService pid=" + Process.myPid());
        if (!C0392Pd.p) {
            C0392Pd.p = true;
            AbstractC0721ah.a = c0392Pd.c;
            c0392Pd.a.getClass();
            if (Process.is64Bit()) {
                j = 8388608;
            } else {
                j = 4194304;
            }
            Thread thread = new Thread(null, new Runnable() { // from class: WV.Md
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.lang.Runnable] */
                @Override // java.lang.Runnable
                public final void run() {
                    String[] strArr;
                    FileDescriptorInfo[] fileDescriptorInfoArr;
                    String str;
                    String str2;
                    C0392Pd c0392Pd2 = C0392Pd.this;
                    try {
                        synchronized (c0392Pd2.i) {
                            while (true) {
                                try {
                                    strArr = c0392Pd2.j;
                                    if (strArr != null) {
                                        break;
                                    } else {
                                        c0392Pd2.i.wait();
                                    }
                                } finally {
                                }
                            }
                        }
                        C0109Ef.d(strArr);
                        if (!C0109Ef.d.c("android-skip-child-service-init-for-testing")) {
                            if (C0109Ef.d.c("renderer-wait-for-java-debugger")) {
                                Debug.waitForDebugger();
                            }
                            int i = EarlyTraceEvent.a;
                            ContentChildProcessServiceDelegate contentChildProcessServiceDelegate = c0392Pd2.a;
                            Context context = c0392Pd2.c;
                            contentChildProcessServiceDelegate.getClass();
                            C0284Ky c0284Ky = C0284Ky.i;
                            synchronized (c0284Ky.e) {
                            }
                            C0258Jy c0258Jy = c0284Ky.d;
                            c0258Jy.b.getClass();
                            c0258Jy.a = true;
                            c0284Ky.g(context);
                            contentChildProcessServiceDelegate.a();
                            synchronized (c0392Pd2.e) {
                                c0392Pd2.l = true;
                                c0392Pd2.e.notifyAll();
                            }
                            synchronized (c0392Pd2.i) {
                                try {
                                    c0392Pd2.i.notifyAll();
                                    while (true) {
                                        fileDescriptorInfoArr = c0392Pd2.k;
                                        if (fileDescriptorInfoArr != null) {
                                            break;
                                        } else {
                                            c0392Pd2.i.wait();
                                        }
                                    }
                                } finally {
                                }
                            }
                            SparseArray sparseArray = c0392Pd2.a.e;
                            int[] iArr = new int[fileDescriptorInfoArr.length];
                            String[] strArr2 = new String[fileDescriptorInfoArr.length];
                            int[] iArr2 = new int[fileDescriptorInfoArr.length];
                            long[] jArr = new long[fileDescriptorInfoArr.length];
                            long[] jArr2 = new long[fileDescriptorInfoArr.length];
                            int i2 = 0;
                            while (true) {
                                FileDescriptorInfo[] fileDescriptorInfoArr2 = c0392Pd2.k;
                                if (i2 >= fileDescriptorInfoArr2.length) {
                                    break;
                                }
                                FileDescriptorInfo fileDescriptorInfo = fileDescriptorInfoArr2[i2];
                                if (sparseArray != null) {
                                    str2 = (String) sparseArray.get(fileDescriptorInfo.a);
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    strArr2[i2] = str2;
                                } else {
                                    iArr[i2] = fileDescriptorInfo.a;
                                }
                                iArr2[i2] = fileDescriptorInfo.b.detachFd();
                                jArr[i2] = fileDescriptorInfo.c;
                                jArr2[i2] = fileDescriptorInfo.d;
                                i2++;
                            }
                            J.N.VOOOOO(0, strArr2, iArr, iArr2, jArr, jArr2);
                            ContentChildProcessServiceDelegate contentChildProcessServiceDelegate2 = c0392Pd2.a;
                            J.N.VIJO(11, contentChildProcessServiceDelegate2.c, contentChildProcessServiceDelegate2.d, contentChildProcessServiceDelegate2);
                            ThreadUtils.b().post(new Object());
                            long uptimeMillis = SystemClock.uptimeMillis() - Process.getStartUptimeMillis();
                            if (Process.isIsolated()) {
                                str = ".Isolated";
                            } else {
                                str = ".NotIsolated";
                            }
                            AbstractC1663pK.b(uptimeMillis, "Android.ChildProcessStartTimeV2.All");
                            AbstractC1663pK.b(uptimeMillis, "Android.ChildProcessStartTimeV2".concat(str));
                            J.N.VO(11, c0392Pd2.a.a);
                            J.N.IZ(0, false);
                            try {
                                c0392Pd2.n.c();
                            } catch (RemoteException e) {
                                Log.e("cr_ChildProcessService", "Failed to call clean exit callback.", e);
                            }
                            J.N.V(19);
                        }
                    } catch (Throwable th) {
                        try {
                            c0392Pd2.n.p(C0392Pd.class.getName() + "\n" + Log.getStackTraceString(th));
                            throw th;
                        } catch (RemoteException e2) {
                            Log.e("cr_ChildProcessService", "Failed to call reportExceptionInInit.", e2);
                            throw th;
                        }
                    }
                }
            }, "ChildProcessMain", j);
            c0392Pd.i = thread;
            thread.start();
            return;
        }
        throw new RuntimeException("Illegal child process reuse.");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.a.getClass();
        Log.i("cr_ChildProcessService", "Destroying ChildProcessService pid=" + Process.myPid());
        System.exit(0);
        this.a = null;
    }
}
