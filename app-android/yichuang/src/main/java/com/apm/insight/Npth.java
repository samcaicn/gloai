package com.apm.insight;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.runtime.ConfigManager;
import glide.d_.b.a.b;
import glide.d_.b.a.c;
import glide.d_.b.h;
import glide.d_.b.j;
import glide.d_.b.n;
import glide.d_.b.u.a;
import glide.d_.b.u.p;
import glide.d_.b.w.l;
import glide.d_.b.w.q;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class Npth {
    private static boolean sInit;

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            n.n().i(attachUserData, crashType);
        }
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            n.n().c(attachUserData, crashType);
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        n.n().f(map);
    }

    public static void checkInnerNpth(boolean z) {
        q.B(z);
    }

    public static void dumpHprof(String str) {
        q.A(str);
    }

    public static void enableALogCollector(String str, b bVar, c cVar) {
        q.m(str, bVar, cVar);
    }

    public static void enableAnrInfo(boolean z) {
        q.w(z);
    }

    public static void enableLoopMonitor(boolean z) {
        q.r(z);
    }

    public static void enableNativeDump(boolean z) {
        q.D(z);
    }

    public static void enableThreadsBoost() {
        n.d(1);
    }

    public static ConfigManager getConfigManager() {
        return n.z();
    }

    public static boolean hasCrash() {
        return q.P();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return q.Q();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return q.R();
    }

    public static synchronized void init(@NonNull Application application, @NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        synchronized (Npth.class) {
            if (sInit) {
                return;
            }
            sInit = true;
            q.c(application, context, z, z2, z3, z4, j);
            n.h(application, context, iCommonParams);
            Map<String, Object> b = n.b().b();
            MonitorCrash init = MonitorCrash.init(context, String.valueOf(glide.d_.b.u.q.a(b.get("aid"), 4444)), glide.d_.b.u.q.a(b.get("update_version_code"), 0), String.valueOf(b.get("app_version")));
            if (init != null) {
                init.config().setDeviceId(n.b().f()).setChannel(String.valueOf(b.get("channel")));
            }
        }
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            init(context, iCommonParams, true, false, false);
        }
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z, boolean z2, boolean z3) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z, z2, z3);
        }
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z2, z3, z4, 0L);
        }
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        Application application;
        Context context2 = context;
        synchronized (Npth.class) {
            if (n.y() != null) {
                application = n.y();
            } else if (context2 instanceof Application) {
                application = (Application) context2;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("初始化时传入的Application还未attach, 请在init时传入attachBaseContext的参数, 并在init之前手动调用Npth.setApplication(Application).");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application == null) {
                    throw new IllegalArgumentException("初始化时传入了baseContext, 导致无法获取Application实例, 请在init之前手动调用Npth.setApplication(Application).");
                }
                if (application.getBaseContext() != null) {
                    context2 = application.getBaseContext();
                }
            }
            init(application, context2, iCommonParams, z, z2, z3, z4, j);
        }
    }

    public static synchronized void initMiniApp(@NonNull Context context, @NonNull ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            n.m(true);
            init(context, iCommonParams, true, false, true, true);
        }
    }

    public static synchronized void initMiniApp(@NonNull Context context, @NonNull ICommonParams iCommonParams, int i, String str) {
        synchronized (Npth.class) {
            n.m(true);
            n.o(i, str);
            init(context, iCommonParams, true, true, true, true);
        }
    }

    public static boolean isANREnable() {
        return q.C();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static boolean isJavaCrashEnable() {
        return q.x();
    }

    public static boolean isNativeCrashEnable() {
        return q.E();
    }

    public static boolean isRunning() {
        return q.N();
    }

    public static boolean isStopUpload() {
        return q.S();
    }

    public static void openANRMonitor() {
        q.J();
    }

    public static void openJavaCrashMonitor() {
        q.H();
    }

    public static boolean openNativeCrashMonitor() {
        return q.M();
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        q.f(iCrashCallback, crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        q.g(iOOMCallback);
    }

    public static void registerSdk(int i, String str) {
        n.e(i, str);
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            n.n().j(crashType, attachUserData);
        }
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            n.n().d(crashType, attachUserData);
        }
    }

    @Keep
    public static void reportDartError(String str) {
        p.a("reportDartError " + str);
        q.l(str);
    }

    @Keep
    public static void reportDartError(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable IUploadCallback iUploadCallback) {
        p.a("reportDartError " + str);
        q.o(str, map, map2, iUploadCallback);
    }

    @Keep
    public static void reportDartError(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable IUploadCallback iUploadCallback) {
        p.a("reportDartError " + str);
        q.p(str, map, map2, map3, iUploadCallback);
    }

    @Deprecated
    public static void reportError(String str) {
        q.v(str);
    }

    @Deprecated
    public static void reportError(@NonNull Throwable th) {
        q.q(th);
    }

    public static void setAlogFlushAddr(long j) {
        q.b(j);
    }

    public static void setAlogFlushV2Addr(long j) {
        q.t(j);
    }

    public static void setAlogLogDirAddr(long j) {
        q.z(j);
    }

    public static void setAlogWriteAddr(long j) {
    }

    public static void setAnrInfoFileObserver(String str, j jVar) {
        q.n(str, jVar);
    }

    public static void setApplication(Application application) {
        n.f(application);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            n.n().c(attachUserData, crashType);
        }
    }

    public static void setBusiness(String str) {
        if (str != null) {
            n.l(str);
        }
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        n.n().e(iCrashFilter);
    }

    public static void setCurProcessName(String str) {
        a.d(str);
    }

    public static void setEncryptImpl(@NonNull h hVar) {
        q.i(hVar);
    }

    public static void setLogcatImpl(l lVar) {
        q.k(lVar);
    }

    public static void setRequestIntercept(glide.d_.b.t.j jVar) {
        q.j(jVar);
    }

    public static void stopAnr() {
        q.O();
    }

    public static void stopUpload() {
        q.T();
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        q.u(iCrashCallback, crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        q.h(iOOMCallback, crashType);
    }
}
