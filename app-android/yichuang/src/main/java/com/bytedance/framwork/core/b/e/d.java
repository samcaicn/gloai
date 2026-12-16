package com.bytedance.framwork.core.b.e;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.b.f.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: ThreadWithHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    static final f.a<c, Runnable> a = new f.a<c, Runnable>() { // from class: com.bytedance.framwork.core.b.e.d.1
        @Override // com.bytedance.framwork.core.b.f.f.a
        public /* synthetic */ boolean a(c cVar, Runnable runnable) {
            return a2((c) ZeusTransformUtils.preCheckCast(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Runnable) ZeusTransformUtils.preCheckCast(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public boolean a2(c cVar, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return runnable2 == null ? cVar == null || cVar.a == null || cVar.a.getCallback() == null : (cVar == null || cVar.a == null || !runnable2.equals(cVar.a.getCallback())) ? false : true;
        }
    };
    static final f.a<Message, Runnable> b = new f.a<Message, Runnable>() { // from class: com.bytedance.framwork.core.b.e.d.2
        @Override // com.bytedance.framwork.core.b.f.f.a
        public /* synthetic */ boolean a(Message message, Runnable runnable) {
            return a2((Message) ZeusTransformUtils.preCheckCast(message, Message.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Runnable) ZeusTransformUtils.preCheckCast(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public boolean a2(Message message, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return runnable2 == null ? message == null || message.getCallback() == null : message != null && runnable2.equals(message.getCallback());
        }
    };
    private final HandlerThread c;
    private volatile Handler f;
    private final Queue<c> d = new ConcurrentLinkedQueue();
    private final Queue<Message> e = new ConcurrentLinkedQueue();
    private final Object g = new Object();

    public d(String str) {
        this.c = new b(str);
    }

    public void a() {
        this.c.start();
    }

    private Message c(Runnable runnable) {
        return Message.obtain(this.f, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final boolean a(Runnable runnable) {
        return a(c((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), 0L);
    }

    public final boolean a(Runnable runnable, long j) {
        return a(c((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), j);
    }

    public final void b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!this.d.isEmpty() || !this.e.isEmpty()) {
            f.a(this.d, runnable2, a);
            f.a(this.e, runnable2, b);
        }
        if (this.f != null) {
            this.f.removeCallbacks(runnable2);
        }
    }

    public final boolean a(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j);
    }

    public final boolean b(Message message, long j) {
        if (this.f == null) {
            synchronized (this.g) {
                if (this.f == null) {
                    this.d.add(new c(message, j));
                    return true;
                }
            }
        }
        return this.f.sendMessageAtTime(message, j);
    }

    /* compiled from: ThreadWithHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class b extends HandlerThread {
        b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (d.this.g) {
                d.this.f = new Handler();
            }
            d.this.f.post(new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* compiled from: ThreadWithHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
            a();
        }

        void a() {
            while (!d.this.d.isEmpty()) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(d.this.d.poll(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (d.this.f != null) {
                    d.this.f.sendMessageAtTime(cVar.a, cVar.b);
                }
            }
        }

        void b() {
            while (!d.this.e.isEmpty()) {
                if (d.this.f != null) {
                    d.this.f.sendMessageAtFrontOfQueue((Message) ZeusTransformUtils.preCheckCast(d.this.e.poll(), Message.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadWithHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        Message a;
        long b;

        c(Message message, long j) {
            this.a = message;
            this.b = j;
        }
    }
}
