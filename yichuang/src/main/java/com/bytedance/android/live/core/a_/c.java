package com.bytedance.android.live.core.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c<K, V> implements a<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private Map<K, V> f3285a;

    /* renamed from: b, reason: collision with root package name */
    private int f3286b;

    /* renamed from: c, reason: collision with root package name */
    private int f3287c;

    public int b(V v) {
        return 1;
    }

    public c() {
        this(8);
    }

    public c(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        try {
            this.f3285a = new d(i);
            this.f3286b = i;
        } catch (OutOfMemoryError unused) {
            this.f3285a = new d(10);
            this.f3286b = 10;
        }
    }

    @Override // com.bytedance.android.live.core.a_.a
    public final V a(K k) {
        synchronized (this) {
            V v = this.f3285a.get(k);
            if (v != null) {
                return v;
            }
            return null;
        }
    }

    @Override // com.bytedance.android.live.core.a_.a
    public final void a(K k, V v) {
        synchronized (this) {
            V put = this.f3285a.put(k, v);
            int b2 = this.f3287c + b(v);
            this.f3287c = b2;
            if (put != null) {
                this.f3287c = b2 - b(put);
            }
            a(this.f3286b);
        }
    }

    @Override // com.bytedance.android.live.core.a_.a
    public final void delete(K k) {
        synchronized (this) {
            V remove = this.f3285a.remove(k);
            if (remove != null) {
                this.f3287c -= b(remove);
            }
        }
    }

    public final synchronized void a() {
        a(-1);
    }

    public String b() {
        return c.class.getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(int i) {
        while (this.f3287c > i && !this.f3285a.isEmpty()) {
            if (this.f3287c < 0 || (this.f3285a.isEmpty() && this.f3287c != 0)) {
                throw new IllegalStateException(b() + ".getValueSize() is reporting inconsistent results");
            }
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(this.f3285a.entrySet().iterator().next(), Map.Entry.class, "com.byted.broadcast.lite");
            this.f3285a.remove(entry.getKey());
            this.f3287c -= b(entry.getValue());
        }
    }

    public final synchronized String toString() {
        StringBuilder sb;
        sb = new StringBuilder();
        Iterator<Map.Entry<K, V>> it = this.f3285a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            sb.append(",");
        }
        sb.append("maxMemory=");
        sb.append(this.f3286b);
        sb.append(",");
        sb.append("memorySize=");
        sb.append(this.f3287c);
        return sb.toString();
    }
}
