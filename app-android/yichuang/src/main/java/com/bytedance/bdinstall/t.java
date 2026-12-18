package com.bytedance.bdinstall;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: ExecutorUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class t {
    private static Map<String, Executor> a = new ConcurrentHashMap(4);
    private static Map<String, ExecutorService> b = new ConcurrentHashMap(4);
    private static Map<String, Looper> c = new ConcurrentHashMap(4);
    private static Map<String, Handler> d = new ConcurrentHashMap(4);
    private static final com.bytedance.bdinstall.l_.r<Executor> e = new com.bytedance.bdinstall.l_.r<Executor>() { // from class: com.bytedance.bdinstall.t.1
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Executor create(Object... objArr) {
            return new PThreadPoolExecutor(0, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new DefaultThreadFactory("xecutorUtil$1"));
        }
    };
    private static final com.bytedance.bdinstall.l_.r<ExecutorService> f = new com.bytedance.bdinstall.l_.r<ExecutorService>() { // from class: com.bytedance.bdinstall.t.2
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExecutorService create(Object... objArr) {
            return new PThreadPoolExecutor(0, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, 5L, TimeUnit.SECONDS, new SynchronousQueue(), new DefaultThreadFactory("xecutorUtil$2"));
        }
    };
    private static final com.bytedance.bdinstall.l_.r<Looper> g = new com.bytedance.bdinstall.l_.r<Looper>() { // from class: com.bytedance.bdinstall.t.3
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Looper create(Object... objArr) {
            try {
                HandlerThread handlerThread = new HandlerThread("bd_install");
                handlerThread.start();
                return handlerThread.getLooper();
            } catch (Exception unused) {
                return Looper.getMainLooper();
            }
        }
    };
    private static final com.bytedance.bdinstall.l_.r<Handler> h = new com.bytedance.bdinstall.l_.r<Handler>() { // from class: com.bytedance.bdinstall.t.4
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Handler create(Object... objArr) {
            return new Handler((Looper) ZeusTransformUtils.preCheckCast(t.g.get(new Object[0]), Looper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };

    private static Executor c(String str) {
        if (str == null) {
            return (Executor) ZeusTransformUtils.preCheckCast(e.get(new Object[0]), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Executor executor = (Executor) ZeusTransformUtils.preCheckCast(a.get(str), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return executor == null ? (Executor) ZeusTransformUtils.preCheckCast(e.get(new Object[0]), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : executor;
    }

    private static ExecutorService d(String str) {
        if (str == null) {
            return (ExecutorService) ZeusTransformUtils.preCheckCast(glide.get(new Object[0]), ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        ExecutorService executorService = (ExecutorService) ZeusTransformUtils.preCheckCast(b.get(str), ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return executorService == null ? (ExecutorService) ZeusTransformUtils.preCheckCast(glide.get(new Object[0]), ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : executorService;
    }

    public static Looper a(String str) {
        if (str == null) {
            return (Looper) ZeusTransformUtils.preCheckCast(g.get(new Object[0]), Looper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Looper looper = (Looper) ZeusTransformUtils.preCheckCast(c.get(str), Looper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return looper == null ? (Looper) ZeusTransformUtils.preCheckCast(g.get(new Object[0]), Looper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : looper;
    }

    public static Handler a() {
        return b(a(d));
    }

    public static Handler b(String str) {
        if (str == null) {
            return (Handler) ZeusTransformUtils.preCheckCast(h.get(new Object[0]), Handler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Handler handler = (Handler) ZeusTransformUtils.preCheckCast(d.get(str), Handler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (handler != null) {
            return handler;
        }
        Looper a2 = a(str);
        if (a2 != null) {
            Handler handler2 = new Handler(a2);
            d.put(str, handler2);
            return handler2;
        }
        q.c("getLooper return null");
        return handler;
    }

    public static void a(String str, Runnable runnable) {
        c(str).execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void b(String str, Runnable runnable) {
        d(str).execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static <T> Future<T> a(String str, Callable<T> callable) {
        return d(str).submit((Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static <T> Future<T> a(Callable<T> callable) {
        return a(a(b), (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void c(String str, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Looper.myLooper() == a(str)) {
            runnable2.run();
            return;
        }
        Handler b2 = b(str);
        if (b2 == null) {
            b2 = (Handler) ZeusTransformUtils.preCheckCast(h.get(new Object[0]), Handler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        b2.post(runnable2);
    }

    public static void a(Runnable runnable) {
        c(a(d), (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, s sVar) {
        if (sVar == null) {
            return;
        }
        Executor executor = sVar.a;
        if (executor != null) {
            a.put(str, executor);
        }
        ExecutorService executorService = sVar.b;
        if (executorService != null) {
            b.put(str, executorService);
        }
        Looper looper = sVar.c;
        if (looper != null) {
            c.put(str, looper);
        }
    }

    private static String a(Map map) {
        Set keySet;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || map2.size() == 0 || (keySet = map2.keySet()) == null || keySet.size() <= 0) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(keySet.iterator().next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
