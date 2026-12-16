package com.tencent.liteav.videobase.frame;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.k;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class a<T extends k> {
    private static final long a = TimeUnit.SECONDS.toMillis(1);
    private final Map<InterfaceC0019a, Deque<T>> c = new HashMap();
    private volatile boolean d = false;
    private final com.tencent.liteav.base.b.a e = new com.tencent.liteav.base.b.a(a);
    private final g<T> f = new g(this) { // from class: com.tencent.liteav.videobase.frame.b
        private final a a;

        {
            this.a = this;
        }

        @Override // com.tencent.liteav.videobase.frame.g
        public final void a(k kVar) {
            a.a(this.a, kVar);
        }
    };
    private final String b = null;

    /* renamed from: com.tencent.liteav.videobase.frame.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface InterfaceC0019a {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(a aVar, k kVar) {
        if (kVar == 0) {
            return;
        }
        synchronized (aVar.c) {
            if (aVar.d) {
                aVar.a((a) kVar);
                return;
            }
            Deque<T> b = aVar.b(aVar.b((a) kVar));
            kVar.updateLastUsedTimestamp(SystemClock.elapsedRealtime());
            b.addFirst(kVar);
            aVar.c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c() {
        T peekLast;
        if (this.e.a()) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            synchronized (this.c) {
                for (Deque<T> deque : this.c.values()) {
                    while (!deque.isEmpty() && ((peekLast = deque.peekLast()) == null || elapsedRealtime - peekLast.getLastUsedTimestamp() >= a)) {
                        deque.pollLast();
                        arrayList.add(peekLast);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((a<T>) it.next());
            }
        }
    }

    public abstract T a(g<T> gVar, InterfaceC0019a interfaceC0019a);

    public abstract void a(T t);

    public abstract InterfaceC0019a b(T t);

    public void b() {
        this.d = true;
        a();
    }

    public void finalize() {
        super.finalize();
        if (this.d) {
            return;
        }
        LiteavLog.e("FramePool", "%s must call destroy() before finalize()!\n%s", getClass().getName(), this.b);
    }

    private Deque<T> b(InterfaceC0019a interfaceC0019a) {
        Deque<T> deque = this.c.get(interfaceC0019a);
        if (deque != null) {
            return deque;
        }
        LinkedList linkedList = new LinkedList();
        this.c.put(interfaceC0019a, linkedList);
        return linkedList;
    }

    @NonNull
    public final T a(InterfaceC0019a interfaceC0019a) {
        T removeFirst;
        synchronized (this.c) {
            Deque<T> b = b(interfaceC0019a);
            removeFirst = !b.isEmpty() ? b.removeFirst() : null;
        }
        c();
        if (removeFirst == null) {
            removeFirst = a(this.f, interfaceC0019a);
        }
        if (removeFirst.retain() != 1) {
            LiteavLog.e("FramePool", "invalid reference count for %s", removeFirst);
        }
        return removeFirst;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.c) {
            Iterator<Deque<T>> it = this.c.values().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next());
            }
            this.c.clear();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a((a<T>) it2.next());
        }
    }
}
