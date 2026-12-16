package com.facebook.drawee.a;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: DeferredReleaser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static a a;
    private final Runnable d = new Runnable() { // from class: com.facebook.drawee.a.a.1
        @Override // java.lang.Runnable
        public void run() {
            a.c();
            Iterator it = a.this.b.iterator();
            while (it.hasNext()) {
                ((InterfaceC0118a) ZeusTransformUtils.preCheckCast(it.next(), InterfaceC0118a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
            }
            a.this.b.clear();
        }
    };
    private final Set<InterfaceC0118a> b = new HashSet();
    private final Handler c = new Handler(Looper.getMainLooper());

    /* compiled from: DeferredReleaser.java */
    /* renamed from: com.facebook.drawee.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0118a {
        void f();
    }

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

    public void a(InterfaceC0118a interfaceC0118a) {
        InterfaceC0118a interfaceC0118a2 = (InterfaceC0118a) ZeusTransformUtils.wrapperContextForParams(interfaceC0118a, InterfaceC0118a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c();
        if (this.b.add(interfaceC0118a2) && this.b.size() == 1) {
            this.c.post(this.d);
        }
    }

    public void b(InterfaceC0118a interfaceC0118a) {
        InterfaceC0118a interfaceC0118a2 = (InterfaceC0118a) ZeusTransformUtils.wrapperContextForParams(interfaceC0118a, InterfaceC0118a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c();
        this.b.remove(interfaceC0118a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        h.b(Looper.getMainLooper().getThread() == Thread.currentThread());
    }
}
