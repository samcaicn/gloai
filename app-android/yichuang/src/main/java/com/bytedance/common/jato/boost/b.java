package com.bytedance.common.jato.boost;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.boost.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: PriorityManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static volatile int a = -1;
    private static boolean b;
    private static volatile boolean c;
    private static Map<Integer, Integer> d = new ConcurrentHashMap();

    public static void a(int i) {
        a(-1, i);
    }

    public static void a(int i, int i2) {
        int threadPriority;
        try {
            int i3 = 0;
            if (d.get(Integer.valueOf(i)) == null) {
                if (i != -1) {
                    threadPriority = Process.getThreadPriority(i);
                } else {
                    threadPriority = Process.getThreadPriority(0);
                }
                i3 = threadPriority;
                d.put(Integer.valueOf(i), Integer.valueOf(i3));
            }
            if (i3 != i2) {
                if (i != -1) {
                    Process.setThreadPriority(i, i2);
                } else {
                    Process.setThreadPriority(i2);
                }
            }
        } catch (Throwable th) {
            Jato.getListener().onErrorInfo("error when set priority", th);
        }
    }

    public static synchronized void a() {
        synchronized (b.class) {
            if (c && a != -1) {
                Jato.resetCoreBind(a);
                Jato.resetPriority(a);
                c = false;
            }
        }
    }

    public static synchronized void a(Application application, ExecutorService executorService, int i) {
        synchronized (b.class) {
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!c && a != -1) {
                c = true;
                Jato.bindBigCore(a);
                a(a, i);
            } else {
                if (b) {
                    return;
                }
                b = true;
                application2.registerActivityLifecycleCallbacks(new AnonymousClass1(application2, executorService2, i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PriorityManager.java */
    /* renamed from: com.bytedance.common.jato.boost.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ Application a;
        final /* synthetic */ ExecutorService b;
        final /* synthetic */ int c;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        AnonymousClass1(Application application, ExecutorService executorService, int i) {
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = application2;
            this.b = executorService2;
            this.c = i;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            this.a.unregisterActivityLifecycleCallbacks(this);
            this.b.execute(new Runnable() { // from class: com.bytedance.common.jato.boost.b.1.1
                @Override // java.lang.Runnable
                public void run() {
                    CpusetManager.init();
                    c.a(new c.a() { // from class: com.bytedance.common.jato.boost.b.1.1.1
                        @Override // com.bytedance.common.jato.boost.c.a
                        public void a(int i) {
                            try {
                                int unused = b.a = i;
                                boolean unused2 = b.c = true;
                                Jato.bindBigCore(i);
                                b.a(i, AnonymousClass1.this.c);
                                Jato.getListener().onDebugInfo("success promote RenderThread priority to -20: " + i + " " + Process.getThreadPriority(i));
                            } catch (Throwable th) {
                                Jato.getListener().onErrorInfo("error when promote RenderThread priority to -20", th);
                            }
                        }

                        @Override // com.bytedance.common.jato.boost.c.a
                        public void a(Throwable th) {
                            Jato.getListener().onErrorInfo("error when fetch RenderThread tid", th);
                        }
                    });
                }
            });
        }
    }

    public static void b() {
        try {
            if (d.get(-1) == null) {
                return;
            }
            Process.setThreadPriority(0, ((Integer) ZeusTransformUtils.preCheckCast(d.get(-1), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        } catch (Throwable th) {
            Jato.getListener().onErrorInfo("error when reset priority", th);
        }
    }

    public static void b(int i) {
        try {
            if (d.get(Integer.valueOf(i)) == null) {
                return;
            }
            Process.setThreadPriority(i, ((Integer) ZeusTransformUtils.preCheckCast(d.get(Integer.valueOf(i)), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        } catch (Throwable th) {
            Jato.getListener().onErrorInfo("error when reset priority", th);
        }
    }
}
