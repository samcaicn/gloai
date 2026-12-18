package com.bytedance.bdinstall;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.a_.b;
import com.bytedance.bdinstall.i_;
import com.bytedance.geckox.utils.GeckoSDK;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstallDispatcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ag implements Handler.Callback {
    private static final com.bytedance.bdinstall.l_.r<a> k = new com.bytedance.bdinstall.l_.r<a>() { // from class: com.bytedance.bdinstall.ag.1
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a create(Object... objArr) {
            return new a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };
    private final ai a;
    private final com.bytedance.bdinstall.f_.m b;
    private final Handler c;
    private final com.bytedance.bdinstall.a_.b d;
    private r e;
    private final AtomicBoolean f;
    private ar g;
    private c h;
    private long i;
    private com.bytedance.bdinstall.b_.b j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(ai aiVar, com.bytedance.bdinstall.f_.m mVar, com.bytedance.bdinstall.a_.b bVar, r rVar) {
        com.bytedance.bdinstall.a_.b bVar2 = (com.bytedance.bdinstall.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.bdinstall.a_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = new AtomicBoolean(false);
        this.a = aiVar;
        this.b = mVar;
        this.d = bVar2;
        this.c = new Handler(t.a(aiVar.b()), this);
        this.e = rVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        b(this.e, z);
        d();
    }

    public void a(com.bytedance.bdinstall.b_.b bVar) {
        this.j = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(r rVar, boolean z) {
        if (this.e.equals(rVar)) {
            return false;
        }
        this.e = rVar;
        this.b.a(rVar, z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(r rVar, boolean z, boolean z2) {
        if (!a(rVar, z2) && !z) {
            q.c("the env is the same with before,ignore." + rVar);
            return false;
        }
        this.c.removeMessages(1235);
        if (this.c.hasMessages(GeckoSDK.GECKO_AID)) {
            this.c.removeMessages(GeckoSDK.GECKO_AID);
            Handler handler = this.c;
            handler.sendMessage(handler.obtainMessage(GeckoSDK.GECKO_AID, true));
        } else {
            ar arVar = new ar(this.a, this.b, rVar, this.d);
            b(arVar);
            this.g = arVar;
            if (this.a.D() && this.f.get()) {
                a(new c(this.a, rVar));
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        q.a("dispatcher#activeManually");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.i < 900000 || !com.bytedance.bdinstall.l_.l.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        this.i = currentTimeMillis;
        a(new c(this.a, this.e));
    }

    private void d() {
        if (this.a.D()) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.bdinstall.ag.2
                @Override // java.lang.Runnable
                public void run() {
                    if (ag.this.f.compareAndSet(false, true)) {
                        ag agVar = ag.this;
                        agVar.a(new c(agVar.a, ag.this.e));
                    }
                }
            };
            this.d.a(new b.a(this, runnable) { // from class: com.bytedance.bdinstall.ag.3
                final /* synthetic */ Runnable a;
                final /* synthetic */ ag b;

                {
                    Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.b = this;
                    this.a = runnable2;
                }

                @Override // com.bytedance.bdinstall.a_.b.a
                public void a() {
                    this.b.d.a(null);
                    q.a("dispatcher#active onResume");
                    t.c(this.b.a.b(), this.a);
                }
            });
            if (this.a.J()) {
                q.a("dispatcher#active isActive");
                runnable.run();
            } else if (this.d.b()) {
                q.a("dispatcher#active isActive");
                runnable.run();
            }
        }
    }

    private void b(r rVar, boolean z) {
        t.a(String.valueOf(this.a.a()), new Runnable() { // from class: com.bytedance.bdinstall.ag.4
            @Override // java.lang.Runnable
            public void run() {
                ag.this.b.k();
            }
        });
        if (this.b.e()) {
            ar arVar = new ar(this.a, this.b, rVar, this.d);
            com.bytedance.bdinstall.b_.b bVar = this.j;
            if (bVar != null) {
                bVar.b(new com.bytedance.bdinstall.b_.a_.a(this.b.d()));
            }
            if (z || this.b.j() || this.b.m() || this.b.n()) {
                arVar.l();
            }
            a(arVar);
            this.g = arVar;
            return;
        }
        this.c.removeMessages(GeckoSDK.GECKO_AID);
        Handler handler = this.c;
        handler.sendMessageDelayed(handler.obtainMessage(GeckoSDK.GECKO_AID, Boolean.valueOf(z)), 1000L);
    }

    private void a(final i iVar) {
        t.a(String.valueOf(this.a.a()), new Runnable() { // from class: com.bytedance.bdinstall.ag.5
            @Override // java.lang.Runnable
            public void run() {
                if (ag.this.a.U()) {
                    a.InterfaceC0039a m = iVar.m();
                    if (m != null) {
                        iVar.a((a.InterfaceC0039a) null);
                        ((a) ZeusTransformUtils.preCheckCast(ag.k.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ag.this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(m);
                        if (q.a()) {
                            q.b("remove observer " + iVar + ", " + m);
                        }
                    }
                    i.a k2 = iVar.k();
                    ag.this.a(k2, iVar);
                    if (iVar.i()) {
                        if (q.a()) {
                            q.a("worker ends after init " + iVar);
                            return;
                        }
                        return;
                    }
                    if (!k2.a && iVar.e() && k2.b == 1) {
                        a.InterfaceC0039a interfaceC0039a = new a.InterfaceC0039a() { // from class: com.bytedance.bdinstall.ag.5.1
                            @Override // com.bytedance.bdinstall.ag.a.InterfaceC0039a
                            public void a() {
                                if (ag.this.c.hasMessages(1235, iVar)) {
                                    ag.this.c.removeMessages(1235, iVar);
                                    ag.this.c.obtainMessage(1235, iVar).sendToTarget();
                                    if (q.a()) {
                                        q.a("on net ready. do " + iVar + " again");
                                    }
                                }
                                iVar.a((a.InterfaceC0039a) null);
                                ((a) ZeusTransformUtils.preCheckCast(ag.k.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ag.this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(this);
                                q.b("remove observer " + iVar + ", " + this);
                            }
                        };
                        iVar.a(interfaceC0039a);
                        ((a) ZeusTransformUtils.preCheckCast(ag.k.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ag.this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(interfaceC0039a);
                    }
                    ag.this.c.sendMessageDelayed(ag.this.c.obtainMessage(1235, iVar), k2.c);
                    return;
                }
                i.a k3 = iVar.k();
                ag.this.a(k3, iVar);
                if (!iVar.i()) {
                    ag.this.c.sendMessageDelayed(ag.this.c.obtainMessage(1235, iVar), k3.c);
                } else if (q.a()) {
                    q.a("worker ends after init " + iVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(i.a aVar, i iVar) {
        if (iVar != null && aVar.a) {
            iVar.a(aVar.d);
            iVar.a(aVar.a);
            iVar.g();
        } else {
            if (iVar == null || aVar.b != 4) {
                return;
            }
            iVar.a(aVar.d);
            iVar.a(aVar.a);
            iVar.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar) {
        q.a("dispatcher#activeImmediately");
        this.f.set(true);
        c cVar2 = this.h;
        if (cVar2 != null && cVar != null) {
            cVar2.h();
            this.c.removeMessages(1235, this.h);
        }
        this.h = cVar;
        b(cVar);
    }

    private void b(i iVar) {
        a(iVar, false);
    }

    private void a(i iVar, boolean z) {
        Handler handler = this.c;
        if (handler == null || iVar == null) {
            return;
        }
        handler.removeMessages(1235, iVar);
        Message obtainMessage = this.c.obtainMessage(1235, iVar.l());
        if (z && Looper.myLooper() == this.c.getLooper()) {
            handleMessage(obtainMessage);
        } else {
            this.c.sendMessage(obtainMessage);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1234) {
            b(this.e, ((Boolean) ZeusTransformUtils.preCheckCast(message.obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            return false;
        }
        if (i != 1235) {
            return false;
        }
        i iVar = (i) ZeusTransformUtils.preCheckCast(message.obj, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (c(iVar) || iVar.i()) {
            return false;
        }
        a(iVar);
        return false;
    }

    private boolean c(i iVar) {
        if (!this.a.y() || this.d.a()) {
            return false;
        }
        if (q.a()) {
            q.a("skip work " + iVar + " cause user set silent in bg.");
        }
        Handler handler = this.c;
        handler.sendMessageDelayed(handler.obtainMessage(1235, iVar), iVar.j());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        ar arVar = this.g;
        if (arVar != null) {
            a((i) arVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InstallDispatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private final Set<WeakReference<InterfaceC0039a>> a;
        private final AtomicBoolean b;
        private final Context c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: InstallDispatcher.java */
        /* renamed from: com.bytedance.bdinstall.ag$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface InterfaceC0039a {
            void a();
        }

        public a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = Collections.synchronizedSet(new HashSet());
            this.b = new AtomicBoolean(false);
            this.c = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public synchronized void a(InterfaceC0039a interfaceC0039a) {
            this.a.add(new WeakReference<>((InterfaceC0039a) ZeusTransformUtils.wrapperContextForParams(interfaceC0039a, InterfaceC0039a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            a();
        }

        private void a() {
            if (this.b.compareAndSet(false, true)) {
                try {
                    ZeusTransformUtils.registerReceiver(this.c, new PluginBroadcastReceiver() { // from class: com.bytedance.bdinstall.ag.a.1
                        private boolean b = true;

                        public void onReceive(Context context, Intent intent) {
                            if (this.b) {
                                this.b = false;
                                return;
                            }
                            if (intent == null) {
                                q.a("intent is null when receive net change event");
                            } else {
                                if (!intent.getBooleanExtra("noConnectivity", false)) {
                                    if (com.bytedance.bdinstall.l_.l.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.c, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                                        a.this.b();
                                        return;
                                    }
                                    return;
                                }
                                q.a("no connectivity");
                            }
                        }
                    }, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void b() {
            t.a(new Runnable() { // from class: com.bytedance.bdinstall.ag.a.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = new ArrayList(a.this.a).iterator();
                    while (it.hasNext()) {
                        InterfaceC0039a interfaceC0039a = (InterfaceC0039a) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(it.next(), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(), InterfaceC0039a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (interfaceC0039a != null) {
                            interfaceC0039a.a();
                        }
                    }
                }
            });
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
        
            r0.remove();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized void b(com.bytedance.bdinstall.ag.a.InterfaceC0039a r5) {
            /*
                r4 = this;
                monitor-enter(r4)
                java.lang.Class<com.bytedance.bdinstall.ag$a$a> r0 = com.bytedance.bdinstall.ag.a.InterfaceC0039a.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)     // Catch: java.lang.Throwable -> L40
                com.bytedance.bdinstall.ag$a$a r5 = (com.bytedance.bdinstall.ag.a.InterfaceC0039a) r5     // Catch: java.lang.Throwable -> L40
                java.util.Set<java.lang.ref.WeakReference<com.bytedance.bdinstall.ag$a$a>> r0 = r4.a     // Catch: java.lang.Throwable -> L40
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L40
            L11:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L40
                if (r1 == 0) goto L3e
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L40
                java.lang.Class<java.lang.ref.WeakReference> r2 = java.lang.ref.WeakReference.class
                java.lang.String r3 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)     // Catch: java.lang.Throwable -> L40
                java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L40
                if (r1 != 0) goto L2b
                r0.remove()     // Catch: java.lang.Throwable -> L40
                goto L11
            L2b:
                java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L40
                java.lang.Class<com.bytedance.bdinstall.ag$a$a> r2 = com.bytedance.bdinstall.ag.a.InterfaceC0039a.class
                java.lang.String r3 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)     // Catch: java.lang.Throwable -> L40
                com.bytedance.bdinstall.ag$a$a r1 = (com.bytedance.bdinstall.ag.a.InterfaceC0039a) r1     // Catch: java.lang.Throwable -> L40
                if (r1 != r5) goto L11
                r0.remove()     // Catch: java.lang.Throwable -> L40
            L3e:
                monitor-exit(r4)
                return
            L40:
                r5 = move-exception
                monitor-exit(r4)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.ag.a.b(com.bytedance.bdinstall.ag$a$a):void");
        }
    }
}
