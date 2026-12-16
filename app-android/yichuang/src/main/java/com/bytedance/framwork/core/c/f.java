package com.bytedance.framwork.core.c;

import android.content.Context;
import android.database.sqlite.SQLiteFullException;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.c.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LogSender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class f extends Thread {
    private final Context a;
    private final Object b;
    private final AtomicBoolean c;
    private final e d;
    private long e;
    private long f;
    private long g;
    private d h;
    private final LinkedList<b> i;
    private int j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, d dVar, LinkedList<b> linkedList, AtomicBoolean atomicBoolean) {
        super("LogSender");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new Object();
        this.e = -1L;
        this.f = 0L;
        this.g = AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS;
        this.h = dVar;
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = wrapperContext;
        this.i = linkedList;
        this.c = atomicBoolean;
        this.d = e.a(wrapperContext);
    }

    private void b() {
        a.b b;
        if (e()) {
            return;
        }
        Map<String, a> a = this.h.a();
        if (a != null && !a.isEmpty()) {
            Iterator<String> it = a.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (e()) {
                    break;
                }
                a aVar = (a) ZeusTransformUtils.preCheckCast(a.get(str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar != null && (b = aVar.b()) != null) {
                    this.d.a(str, b.c(), b.f());
                }
            }
        }
        this.d.a(null, -1, 864000000L);
    }

    private boolean c() {
        if (e()) {
            return false;
        }
        synchronized (this.i) {
            if (e()) {
                return false;
            }
            b bVar = this.i.isEmpty() ? null : (b) ZeusTransformUtils.preCheckCast(this.i.poll(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            boolean z = this.i.isEmpty() ? false : true;
            if (bVar != null) {
                try {
                    if (this.d.a(bVar.f, bVar.b) >= Long.MAX_VALUE) {
                        this.d.b();
                    }
                } catch (SQLiteFullException unused) {
                    this.d.b();
                }
            }
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0172  */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.bytedance.framwork.core.c.f] */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d() {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.c.f.d():boolean");
    }

    private boolean a(a aVar, String str, byte[] bArr) {
        if (bArr == null || bArr.length <= 0 || aVar == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return aVar.a(str, bArr);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        d.a("LogSender", "LogSender start");
        while (!e()) {
            boolean c = c();
            if (e()) {
                break;
            }
            boolean z = d() || c;
            if (e()) {
                break;
            }
            if (!z) {
                synchronized (this.b) {
                    try {
                        long j = this.g;
                        if (j == 0) {
                            this.b.wait();
                        } else {
                            this.b.wait(j);
                        }
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
        d.a("LogSender", "LogSender quit");
    }

    private boolean e() {
        return this.c.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        synchronized (this.b) {
            this.b.notify();
        }
    }
}
