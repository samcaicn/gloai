package com.tencent.liteav.videobase.frame;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.k;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class h<T extends k> {
    public final Deque<T> a = new LinkedList();
    public volatile boolean c = false;
    private final g<T> d = (g<T>) new g<T>() { // from class: com.tencent.liteav.videobase.frame.h.1
        @Override // com.tencent.liteav.videobase.frame.g
        public final void a(T t) {
            h.this.b.release();
            synchronized (h.this) {
                if (h.this.c) {
                    return;
                }
                h.this.a.addFirst(t);
            }
        }
    };
    public final Semaphore b = new Semaphore(1);

    public final T a() {
        T a;
        this.b.acquire();
        synchronized (this) {
            if (!this.a.isEmpty()) {
                a = this.a.removeFirst();
            } else {
                a = a(this.d);
            }
        }
        if (a.retain() != 1) {
            LiteavLog.e("LimitedFramePool", "invalid reference count for %s", a);
        }
        return a;
    }

    public abstract T a(g<T> gVar);

    public final void b() {
        ArrayList arrayList;
        this.c = true;
        synchronized (this) {
            arrayList = new ArrayList(this.a);
            this.a.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
