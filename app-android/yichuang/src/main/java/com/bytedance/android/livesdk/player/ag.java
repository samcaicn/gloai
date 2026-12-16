package com.bytedance.android.livesdk.player;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.livesdk.player.ae;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PlayerTaskManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ag {
    private static final String a = "ag";
    private static final String b = ag.class.getSimpleName() + "-Thread";
    private static final ae.c c = new ae.c() { // from class: com.bytedance.android.livesdk.player.ag.1
        @Override // com.bytedance.android.livesdk.player.ae.c
        public void a() {
            Logger.e(ag.a, "Task count exceeded, rejection triggered. ");
            if (ag.e != null) {
                ag.e.a();
            }
        }
    };
    private static volatile ag d;
    private static volatile ae.c e;
    private boolean f = false;
    private Executor g;
    private Handler h;

    public static ag a() {
        if (d == null) {
            synchronized (ag.class) {
                if (d == null) {
                    d = new ag();
                    d.b();
                }
            }
        }
        return d;
    }

    private static void a(ag agVar) {
        if (!agVar.f) {
            throw new IllegalStateException("PlayerTaskManager: Must call init() before use.");
        }
    }

    private static Runnable b(Handler handler, Callable callable, int i) {
        return new Runnable(handler, (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i) { // from class: com.bytedance.android.livesdk.player.ag.2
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
                    } catch (Exception e2) {
                        Logger.e(ag.a, e2.getMessage());
                        return;
                    }
                }
                Message obtainMessage = handler2.obtainMessage(this.c);
                try {
                    obtainMessage.obj = this.b.call();
                } catch (Exception e3) {
                    obtainMessage.obj = e3;
                }
                this.a.sendMessage(obtainMessage);
            }
        };
    }

    private ag() {
    }

    public void a(Handler handler, Callable callable, int i) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(this);
        this.g.execute(b(handler, callable2, i));
    }

    public void a(Callable callable) {
        a((Handler) null, (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(this);
        Handler handler = this.h;
        if (handler != null) {
            handler.post(runnable2);
        }
    }

    public synchronized void a(Executor executor) {
        this.g = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = new Handler(Looper.getMainLooper());
        this.f = true;
    }

    public synchronized void b() {
        a(64);
    }

    public synchronized void a(int i) {
        a(i, b);
    }

    public synchronized void a(int i, String str) {
        a(i, str, c);
    }

    public synchronized void a(int i, String str, ae.c cVar) {
        a(new ae.a().a(i).a(str).a((ae.c) ZeusTransformUtils.wrapperContextForParams(cVar, ae.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
    }
}
