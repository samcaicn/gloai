package com.bytedance.ies.d.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: TaskManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static a a;
    private static final Executor b = new PThreadScheduledThreadPoolExecutor(4, new DefaultThreadFactory("d/TaskManager"));
    private static Handler c;
    private boolean d = false;
    private Executor e;

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (a == null) {
                a = new a();
            }
            aVar = a;
        }
        return aVar;
    }

    private static Runnable b(Handler handler, Callable callable, int i) {
        return new Runnable(handler, (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i) { // from class: com.bytedance.ies.d.a.a.1
            final /* synthetic */ Handler a;
            final /* synthetic */ Callable b;
            final /* synthetic */ int c;

            {
                this.b = (Callable) ZeusTransformUtils.wrapperContextForParams(r4, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Handler handler2 = this.a;
                if (handler2 == null) {
                    try {
                        this.b.call();
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                Message obtainMessage = handler2.obtainMessage(this.c);
                try {
                    obtainMessage.obj = this.b.call();
                } catch (Exception e2) {
                    obtainMessage.obj = e2;
                }
                this.a.sendMessage(obtainMessage);
            }
        };
    }

    /* compiled from: TaskManager.java */
    /* renamed from: com.bytedance.ies.d.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0067a {
        private Executor a;

        public Executor a() {
            return this.a;
        }

        public C0067a a(Executor executor) {
            Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (executor2 == null) {
                executor2 = a.b;
            }
            this.a = executor2;
            return this;
        }
    }

    public void a(C0067a c0067a) {
        this.e = c0067a.a();
        c = new Handler(Looper.getMainLooper());
        this.d = true;
    }

    private static void a(a aVar) {
        if (!aVar.d) {
            throw new IllegalStateException("TaskManager not init");
        }
    }

    public void a(Handler handler, Callable callable, int i) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(this);
        this.e.execute(b(handler, callable2, i));
    }
}
