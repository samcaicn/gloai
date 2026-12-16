package f.h.b.a.c;

import android.content.Context;
import android.database.sqlite.SQLiteFullException;
import android.text.TextUtils;
import f.h.b.a.c.a;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LogSender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f extends Thread {
    public final Context a;
    public final Object b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f1351c;

    /* renamed from: d, reason: collision with root package name */
    public final e f1352d;

    /* renamed from: e, reason: collision with root package name */
    public long f1353e;

    /* renamed from: f, reason: collision with root package name */
    public long f1354f;
    public long g;
    public d h;
    public final LinkedList<b> i;
    public int j;

    public f(Context context, d dVar, LinkedList<b> linkedList, AtomicBoolean atomicBoolean) {
        super("LogSender");
        this.b = new Object();
        this.f1353e = -1L;
        this.f1354f = 0L;
        this.g = 120000L;
        this.h = dVar;
        this.a = context;
        this.i = linkedList;
        this.f1351c = atomicBoolean;
        this.f1352d = e.d(context);
    }

    public void a() {
        synchronized (this.b) {
            this.b.notify();
        }
    }

    public final boolean b(a aVar, String str, byte[] bArr) {
        if (bArr == null || bArr.length <= 0 || aVar == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return aVar.e(str, bArr);
    }

    public final void c() {
        a.b g;
        if (f()) {
            return;
        }
        Map<String, a> b = this.h.b();
        if (b != null && !b.isEmpty()) {
            for (String str : b.keySet()) {
                if (f()) {
                    break;
                }
                a aVar = b.get(str);
                if (aVar != null && (g = aVar.g()) != null) {
                    this.f1352d.f(str, g.c(), g.f());
                }
            }
        }
        this.f1352d.f(null, -1, 864000000L);
    }

    public final boolean d() {
        if (f()) {
            return false;
        }
        synchronized (this.i) {
            if (f()) {
                return false;
            }
            b poll = this.i.isEmpty() ? null : this.i.poll();
            boolean z = this.i.isEmpty() ? false : true;
            if (poll != null) {
                try {
                    if (this.f1352d.b(poll.f1345e, poll.b) >= Long.MAX_VALUE) {
                        this.f1352d.i();
                    }
                } catch (SQLiteFullException unused) {
                    this.f1352d.i();
                }
            }
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015c  */
    /* JADX WARN: Type inference failed for: r26v0, types: [f.h.b.a.c.f] */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e() {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.h.b.a.c.f.e():boolean");
    }

    public final boolean f() {
        return this.f1351c.get();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        d.e("LogSender", "LogSender start");
        while (!f()) {
            boolean d2 = d();
            if (f()) {
                break;
            }
            boolean z = e() || d2;
            if (f()) {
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
        d.e("LogSender", "LogSender quit");
    }
}
