package com.bytedance.common.jato;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.b;
import com.bytedance.common.jato.boost.CpusetManager;
import com.bytedance.common.jato.boost.MemoryManager;
import com.bytedance.common.jato.boost.TextureOpt;
import com.bytedance.common.jato.fdio.FDIOCollector;
import com.bytedance.common.jato.fdio.FDIOPreloaderManager;
import com.bytedance.common.jato.gfx.BufferBarrier;
import com.bytedance.common.jato.gfx.GLBoost;
import com.bytedance.common.jato.jit.JitSuspend;
import com.bytedance.common.jato.shrinker.MemTrim;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Jato {
    public static final String JATO_VERSION_LITE = "lite";
    public static final String JATO_VERSION_SHARED = "shared";
    public static final String JATO_VERSION_STATIC = "static";
    private static final int VERSION_CODE_S = 31;
    private static b sConfig;
    private static Context sContext;
    private static boolean sInitialized;
    private static ExecutorService sInnerExecutorService;
    private static boolean sIsDebug;
    private static c sListener;
    private static List<c> sListenerList;
    private static ExecutorService sWorkExecutorService;

    @Deprecated
    public static void preloadCpusetInfo() {
    }

    public static synchronized void init(Context context, boolean z, c cVar, ExecutorService executorService) {
        synchronized (Jato.class) {
            init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
        }
    }

    public static synchronized void init(Context context, boolean z, c cVar, ExecutorService executorService, a aVar) {
        synchronized (Jato.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long currentTimeMillis = System.currentTimeMillis();
            if (sListenerList == null) {
                sListenerList = new CopyOnWriteArrayList();
            }
            sListenerList.add(cVar2);
            if (sInitialized) {
                return;
            }
            sIsDebug = z;
            sWorkExecutorService = executorService2;
            sInitialized = true;
            sContext = context2;
            sConfig = b.a.a();
            if (ZeusTransformUtils.instanceOf(context2, Application.class)) {
                com.bytedance.common.jato.b.a.a().a((Application) ZeusTransformUtils.preCheckCast(context2, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (aVar != null) {
                e.a(context2, aVar);
                e.a(System.currentTimeMillis() - currentTimeMillis);
            }
            if (sConfig.d) {
                sWorkExecutorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CpusetManager.init();
                    }
                });
            }
        }
    }

    public static void optimizeLaunchLock(Application application, boolean z, boolean z2) {
        com.bytedance.common.jato.a.a.a.a((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, z2);
    }

    public static void stopOptimizeLaunchLock() {
        com.bytedance.common.jato.a.a.a.a();
    }

    public static void optimizeLaunchIO() {
        if (Build.VERSION.SDK_INT <= 22) {
            return;
        }
        com.bytedance.common.jato.fdio.a.a.a();
    }

    public static void stopOptimizeLaunchIO() {
        if (Build.VERSION.SDK_INT <= 22) {
            return;
        }
        com.bytedance.common.jato.fdio.a.a.a(false);
    }

    public static void startFDIOCollect(String str, boolean z) {
        FDIOCollector collector = FDIOPreloaderManager.getCollector(str);
        if (collector != null) {
            collector.a(str, false);
            collector.a(z);
        }
    }

    public static void startFDIOPreload(String str, boolean z) {
        com.bytedance.common.jato.fdio.b preloader = FDIOPreloaderManager.getPreloader(str);
        if (preloader != null) {
            preloader.a(str, z);
        }
    }

    public static void endFDIOOperator(String str, boolean z) {
        com.bytedance.common.jato.fdio.b andRemove = FDIOPreloaderManager.getAndRemove(str);
        if (andRemove != null) {
            andRemove.b(z);
        }
    }

    public static void initScheduler(final int i) {
        ExecutorService executorService = sWorkExecutorService;
        if (executorService == null || sContext == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.12
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.scheduler.a.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Jato.sContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
            }
        });
    }

    public static void shrinkVM() {
        shrinkVM(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O, Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O);
    }

    public static void shrinkVM(final int i, final int i2) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.16
            @Override // java.lang.Runnable
            public void run() {
                Shrinker.getInstance().doShrink(i, i2);
            }
        });
    }

    public static void shrinkWebviewNative() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.17
            @Override // java.lang.Runnable
            public void run() {
                Shrinker.getInstance().shrinkWebviewNative();
            }
        });
    }

    public static void setPriority(int i) {
        com.bytedance.common.jato.boost.b.a(i);
    }

    public static void setPriority(int i, int i2) {
        com.bytedance.common.jato.boost.b.a(i, i2);
    }

    public static void resetPriority() {
        com.bytedance.common.jato.boost.b.b();
    }

    public static void resetPriority(int i) {
        com.bytedance.common.jato.boost.b.b(i);
    }

    public static void boostRenderThread(Application application, int i, ExecutorService executorService) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (executorService2 == null || application2 == null) {
            return;
        }
        com.bytedance.common.jato.boost.b.a(application2, executorService2, i);
    }

    public static void resetRenderThread() {
        com.bytedance.common.jato.boost.b.a();
    }

    public static void bindBigCore() {
        CpusetManager.bindBigCore();
    }

    public static void bindLittleCore() {
        CpusetManager.bindLittleCore();
    }

    public static void resetCoreBind() {
        CpusetManager.resetCoreBind();
    }

    public static void bindBigCore(int i) {
        CpusetManager.bindBigCore(i);
    }

    public static void bindLittleCore(int i) {
        CpusetManager.bindLittleCore(i);
    }

    public static void resetCoreBind(int i) {
        CpusetManager.resetCoreBind(i);
    }

    public static void pagePreFault(final int i, final boolean z, final boolean z2) {
        ExecutorService executorService;
        final int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i2 >= 31 || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.18
            @Override // java.lang.Runnable
            public void run() {
                String str = null;
                try {
                    str = (String) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDeclaredMethod("get", String.class).invoke(null, "ro.board.platform"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                } catch (Exception unused) {
                }
                if (str != null) {
                    String lowerCase = str.toLowerCase();
                    if (lowerCase.startsWith("kirin9") || lowerCase.startsWith("msm8") || lowerCase.startsWith("sdm8") || lowerCase.startsWith("sm8")) {
                        return;
                    }
                }
                MemoryManager.a(i2, i, z, z2);
            }
        });
    }

    public static void initBoostFramework(Context context) {
        ExecutorService executorService;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable(context2) { // from class: com.bytedance.common.jato.Jato.19
            final /* synthetic */ Context a;

            {
                this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.boost.a_.a.a(this.a, Jato.getListener());
            }
        });
    }

    public static void tryCpuBoost(final long j) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.20
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.boost.a_.a a = com.bytedance.common.jato.boost.a_.a.a();
                if (a != null) {
                    a.a(j);
                }
            }
        });
    }

    public static void tryGpuBoost(final long j) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.21
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.boost.a_.a a = com.bytedance.common.jato.boost.a_.a.a();
                if (a != null) {
                    a.b(j);
                }
            }
        });
    }

    public static void releaseBoost() {
        com.bytedance.common.jato.boost.a_.a a;
        if (!isInited() || sWorkExecutorService == null || (a = com.bytedance.common.jato.boost.a_.a.a()) == null) {
            return;
        }
        a.b();
    }

    public static void disableClassVerify() {
        if (isInited()) {
            com.bytedance.common.jato.dex.a.a(sContext);
            com.bytedance.common.jato.dex.a.a();
        }
    }

    public static void enableClassVerify() {
        if (isInited()) {
            com.bytedance.common.jato.dex.a.b();
        }
    }

    public static void requestBlockGc(final long j) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.22
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.gcblocker.b.a().a(j);
            }
        });
    }

    public static void startBlockGc(final String str) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.gcblocker.b.a().a(str);
            }
        });
    }

    public static void stopBlockGc(final String str) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.gcblocker.b.a().b(str);
            }
        });
    }

    public static void keepBuffers() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.4
            @Override // java.lang.Runnable
            public void run() {
                BufferBarrier.a();
                BufferBarrier.c();
            }
        });
    }

    public static void releaseBuffers() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.5
            @Override // java.lang.Runnable
            public void run() {
                BufferBarrier.d();
            }
        });
    }

    public static void tryBoostLinkerOpen() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.6
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.common.jato.scheduler.b.a();
            }
        });
    }

    public static void trimDexMap() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.7
            @Override // java.lang.Runnable
            public void run() {
                MemTrim.trimVdex();
            }
        });
    }

    public static void glPrioPromote(final String str) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.8
            @Override // java.lang.Runnable
            public void run() {
                GLBoost.a(str);
            }
        });
    }

    public static void disableJit() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.9
            @Override // java.lang.Runnable
            public void run() {
                JitSuspend.a();
                JitSuspend.b();
            }
        });
    }

    public static void enableJit() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.10
            @Override // java.lang.Runnable
            public void run() {
                JitSuspend.c();
            }
        });
    }

    public static void enableJitDump(final int i) {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.11
            @Override // java.lang.Runnable
            public void run() {
                JitSuspend.a();
                JitSuspend.a(i);
            }
        });
    }

    public static void optTextureBufferQueue() {
        ExecutorService executorService;
        if (!isInited() || (executorService = sWorkExecutorService) == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.Jato.13
            @Override // java.lang.Runnable
            public void run() {
                TextureOpt.a();
            }
        });
    }

    public static synchronized boolean isInited() {
        boolean z;
        synchronized (Jato.class) {
            z = sInitialized;
        }
        return z;
    }

    public static ExecutorService getWorkExecutorService() {
        return sWorkExecutorService;
    }

    public static ExecutorService getInnerExecutorService() {
        if (sInnerExecutorService == null) {
            synchronized (Jato.class) {
                if (sInnerExecutorService == null) {
                    sInnerExecutorService = PThreadExecutorsUtils.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bytedance.common.jato.Jato.14
                        @Override // java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            return new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "jato_inner_thread");
                        }
                    });
                }
            }
        }
        return sInnerExecutorService;
    }

    public static Context getContext() {
        return sContext;
    }

    public static synchronized c getListener() {
        c cVar;
        synchronized (Jato.class) {
            if (sListener == null) {
                sListener = new c() { // from class: com.bytedance.common.jato.Jato.15
                    @Override // com.bytedance.common.jato.c
                    public void onDebugInfo(String str) {
                        if (!Jato.isDebug() || Jato.sListenerList == null) {
                            return;
                        }
                        Iterator it = Jato.sListenerList.iterator();
                        while (it.hasNext()) {
                            c cVar2 = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (cVar2 != null) {
                                cVar2.onDebugInfo(str);
                            }
                        }
                    }

                    @Override // com.bytedance.common.jato.c
                    public void onErrorInfo(String str, Throwable th) {
                        if (Jato.sListenerList != null) {
                            Iterator it = Jato.sListenerList.iterator();
                            while (it.hasNext()) {
                                c cVar2 = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (cVar2 != null) {
                                    cVar2.onErrorInfo(str, th);
                                }
                            }
                        }
                    }
                };
            }
            cVar = sListener;
        }
        return cVar;
    }

    public static boolean isDebug() {
        return sIsDebug;
    }

    public static b getConfig() {
        return sConfig;
    }
}
