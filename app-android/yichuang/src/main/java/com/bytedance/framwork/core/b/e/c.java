package com.bytedance.framwork.core.b.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: LogEventManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static long d = 30000;
    CopyOnWriteArraySet<b> a;
    private d b;
    private volatile boolean c;
    private final Runnable e;

    /* compiled from: LogEventManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class a {
        static final c a = new c();
    }

    private c() {
        this.c = true;
        this.e = new Runnable() { // from class: com.bytedance.framwork.core.b.e.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Iterator<b> it = c.this.a.iterator();
                    while (it.hasNext()) {
                        ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onTimeEvent(System.currentTimeMillis());
                    }
                    if (c.this.c) {
                        c.this.b.a(this, c.d);
                    }
                } catch (OutOfMemoryError unused) {
                }
            }
        };
        this.a = new CopyOnWriteArraySet<>();
        d dVar = new d("LogSendManager-Thread");
        this.b = dVar;
        dVar.a();
    }

    public static c a() {
        return a.a;
    }

    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar2 != null) {
            try {
                this.a.add(bVar2);
                if (this.c) {
                    this.b.b(this.e);
                    this.b.a(this.e, d);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
