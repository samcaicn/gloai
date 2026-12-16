package WV;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1039fc implements EW {
    public final ReentrantReadWriteLock a = new ReentrantReadWriteLock(false);
    public HashMap b = new HashMap();
    public final AtomicInteger c = new AtomicInteger();
    public ArrayList d = new ArrayList();
    public int e;
    public EW f;

    @Override // WV.EW
    public final void a(int i, int i2, int i3, int i4, String str) {
        f(3, str, i, i2, i3, i4);
    }

    @Override // WV.EW
    public final void b(String str, boolean z) {
        f(1, str, z ? 1 : 0, 0, 0, 0);
    }

    @Override // WV.EW
    public final void c(int i, int i2, int i3, int i4, String str) {
        f(2, str, i, i2, i3, i4);
    }

    @Override // WV.EW
    public final void d(long j, String str) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.a;
        reentrantReadWriteLock.readLock().lock();
        try {
            EW ew = this.f;
            if (ew != null) {
                ew.d(j, str);
                return;
            }
            reentrantReadWriteLock.readLock().unlock();
            reentrantReadWriteLock.writeLock().lock();
            try {
                if (this.f == null) {
                    if (this.d.size() < 256) {
                        this.d.add(new C0974ec(j, str));
                    } else {
                        this.e++;
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                    return;
                }
                reentrantReadWriteLock.readLock().lock();
                reentrantReadWriteLock.writeLock().unlock();
                try {
                    this.f.d(j, str);
                } finally {
                }
            } catch (Throwable th) {
                reentrantReadWriteLock.writeLock().unlock();
                throw th;
            }
        } finally {
        }
    }

    @Override // WV.EW
    public final void e(int i, String str) {
        f(4, str, i, 0, 0, 0);
    }

    public final void f(int i, String str, int i2, int i3, int i4, int i5) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.a;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (this.f != null) {
                i(i, str, i2, i3, i4, i5);
                return;
            }
            C0910dc c0910dc = (C0910dc) this.b.get(str);
            AtomicInteger atomicInteger = this.c;
            if (c0910dc == null) {
                reentrantReadWriteLock.readLock().unlock();
                reentrantReadWriteLock.writeLock().lock();
                try {
                    if (this.f == null) {
                        C0910dc c0910dc2 = (C0910dc) this.b.get(str);
                        if (c0910dc2 == null) {
                            if (this.b.size() >= 256) {
                                atomicInteger.incrementAndGet();
                                return;
                            } else {
                                C0910dc c0910dc3 = new C0910dc(i, i3, i4, i5, str);
                                this.b.put(str, c0910dc3);
                                c0910dc2 = c0910dc3;
                            }
                        }
                        if (!c0910dc2.a(i2)) {
                            atomicInteger.incrementAndGet();
                        }
                        return;
                    }
                    reentrantReadWriteLock.readLock().lock();
                    try {
                        i(i, str, i2, i3, i4, i5);
                        return;
                    } finally {
                    }
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            if (!c0910dc.a(i2)) {
                atomicInteger.incrementAndGet();
            }
        } finally {
        }
    }

    public final void g(int i, Map map) {
        boolean z;
        int size;
        int size2 = map.size();
        int i2 = 0;
        for (C0910dc c0910dc : map.values()) {
            EW ew = this.f;
            synchronized (c0910dc) {
                try {
                    int i3 = c0910dc.a;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    for (int i4 = 0; i4 < c0910dc.f.size(); i4++) {
                                        ew.e(((Integer) c0910dc.f.get(i4)).intValue(), c0910dc.b);
                                    }
                                }
                            } else {
                                for (int i5 = 0; i5 < c0910dc.f.size(); i5++) {
                                    ew.a(((Integer) c0910dc.f.get(i5)).intValue(), c0910dc.c, c0910dc.d, c0910dc.e, c0910dc.b);
                                }
                            }
                        } else {
                            for (int i6 = 0; i6 < c0910dc.f.size(); i6++) {
                                ew.c(((Integer) c0910dc.f.get(i6)).intValue(), c0910dc.c, c0910dc.d, c0910dc.e, c0910dc.b);
                            }
                        }
                    } else {
                        for (int i7 = 0; i7 < c0910dc.f.size(); i7++) {
                            int intValue = ((Integer) c0910dc.f.get(i7)).intValue();
                            String str = c0910dc.b;
                            if (intValue != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ew.b(str, z);
                        }
                    }
                    size = c0910dc.f.size();
                    c0910dc.f.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 += size;
        }
        Log.i("cr_CachingUmaRecorder", "Flushed " + i2 + " samples from " + size2 + " histograms, " + i + " samples were dropped.");
    }

    public final void h(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0974ec c0974ec = (C0974ec) it.next();
            this.f.d(c0974ec.b, c0974ec.a);
        }
        Log.i("cr_CachingUmaRecorder", "Flushed " + list.size() + " user action samples, " + i + " samples were dropped.");
    }

    public final void i(int i, String str, int i2, int i3, int i4, int i5) {
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.f.e(i2, str);
                        return;
                    }
                    throw new UnsupportedOperationException(AbstractC0657Zi.a(i, "Unknown histogram type "));
                }
                this.f.a(i2, i3, i4, i5, str);
                return;
            }
            this.f.c(i2, i3, i4, i5, str);
            return;
        }
        EW ew = this.f;
        if (i2 == 0) {
            z = false;
        }
        ew.b(str, z);
    }

    public final void j(EW ew) {
        HashMap hashMap;
        int i;
        ReentrantReadWriteLock reentrantReadWriteLock = this.a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f = ew;
            ArrayList arrayList = null;
            int i2 = 0;
            if (!this.b.isEmpty()) {
                hashMap = this.b;
                this.b = new HashMap();
                i = this.c.getAndSet(0);
            } else {
                hashMap = null;
                i = 0;
            }
            if (!this.d.isEmpty()) {
                arrayList = this.d;
                this.d = new ArrayList();
                int i3 = this.e;
                this.e = 0;
                i2 = i3;
            }
            reentrantReadWriteLock.readLock().lock();
            reentrantReadWriteLock.writeLock().unlock();
            if (hashMap != null) {
                try {
                    g(i, hashMap);
                } catch (Throwable th) {
                    reentrantReadWriteLock.readLock().unlock();
                    throw th;
                }
            }
            if (arrayList != null) {
                h(i2, arrayList);
            }
            reentrantReadWriteLock.readLock().unlock();
        } catch (Throwable th2) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th2;
        }
    }
}
