package com.bytedance.framwork.core.e.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.e.c.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: ThreadWithHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    static final d.a<C0064c, Runnable> a = new d.a<C0064c, Runnable>() { // from class: com.bytedance.framwork.core.e.b.c.1
        @Override // com.bytedance.framwork.core.e.c.d.a
        public /* synthetic */ boolean a(C0064c c0064c, Runnable runnable) {
            return a2((C0064c) ZeusTransformUtils.preCheckCast(c0064c, C0064c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Runnable) ZeusTransformUtils.preCheckCast(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public boolean a2(C0064c c0064c, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return runnable2 == null ? c0064c == null || c0064c.a == null || c0064c.a.getCallback() == null : (c0064c == null || c0064c.a == null || !runnable2.equals(c0064c.a.getCallback())) ? false : true;
        }
    };
    static final d.a<Message, Runnable> b = new d.a<Message, Runnable>() { // from class: com.bytedance.framwork.core.e.b.c.2
        @Override // com.bytedance.framwork.core.e.c.d.a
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
    private final Queue<C0064c> d = new ConcurrentLinkedQueue();
    private final Queue<Message> e = new ConcurrentLinkedQueue();
    private final Object g = new Object();

    public c(String str) {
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
            d.a(this.d, runnable2, a);
            d.a(this.e, runnable2, b);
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
                    this.d.add(new C0064c(message, j));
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
            synchronized (c.this.g) {
                c.this.f = new Handler();
            }
            c.this.f.post(new a());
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
            while (!c.this.d.isEmpty()) {
                C0064c c0064c = (C0064c) ZeusTransformUtils.preCheckCast(c.this.d.poll(), C0064c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (c.this.f != null) {
                    c.this.f.sendMessageAtTime(c0064c.a, c0064c.b);
                }
            }
        }

        void b() {
            while (!c.this.e.isEmpty()) {
                if (c.this.f != null) {
                    c.this.f.sendMessageAtFrontOfQueue((Message) ZeusTransformUtils.preCheckCast(c.this.e.poll(), Message.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadWithHandler.java */
    /* renamed from: com.bytedance.framwork.core.e.b.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0064c {
        Message a;
        long b;

        C0064c(Message message, long j) {
            this.a = message;
            this.b = j;
        }
    }
}
