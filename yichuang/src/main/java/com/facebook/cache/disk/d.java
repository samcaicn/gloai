package com.facebook.cache.disk;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.a.a;
import com.facebook.cache.a.c;
import com.facebook.cache.a.j;
import com.facebook.cache.disk.c;
import com.facebook.common.h.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: DiskStorageCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements h, com.facebook.common.a.a {
    private static final Class<?> b = d.class;
    private static final long c = TimeUnit.HOURS.toMillis(2);
    private static final long d = TimeUnit.MINUTES.toMillis(30);
    final Set<String> a;
    private final long e;
    private final long f;
    private final CountDownLatch g;
    private long h;
    private final com.facebook.cache.a.c i;
    private long j;
    private final long k;
    private final com.facebook.common.h.a l;
    private final c m;
    private final g n;
    private final com.facebook.cache.a.a o;
    private final boolean p;
    private final a q;
    private final com.facebook.common.time.a r;
    private final Object s;
    private boolean t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskStorageCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private boolean a = false;
        private long b = -1;
        private long c = -1;

        a() {
        }

        public synchronized boolean a() {
            return this.a;
        }

        public synchronized void b() {
            this.a = false;
            this.c = -1L;
            this.b = -1L;
        }

        public synchronized void a(long j, long j2) {
            this.c = j2;
            this.b = j;
            this.a = true;
        }

        public synchronized void b(long j, long j2) {
            if (this.a) {
                this.b += j;
                this.c += j2;
            }
        }

        public synchronized long c() {
            return this.b;
        }

        public synchronized long d() {
            return this.c;
        }
    }

    /* compiled from: DiskStorageCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public final long a;
        public final long b;
        public final long c;

        public b(long j, long j2, long j3) {
            this.a = j;
            this.b = j2;
            this.c = j3;
        }
    }

    public d(c cVar, g gVar, b bVar, com.facebook.cache.a.c cVar2, com.facebook.cache.a.a aVar, @Nullable com.facebook.common.a.b bVar2, Context context, Executor executor, boolean z) {
        c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.cache.a.c cVar4 = (com.facebook.cache.a.c) ZeusTransformUtils.wrapperContextForParams(cVar2, com.facebook.cache.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.cache.a.a aVar2 = (com.facebook.cache.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.cache.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.a.b bVar3 = (com.facebook.common.a.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.facebook.common.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.s = new Object();
        this.e = bVar.b;
        this.f = bVar.c;
        this.h = bVar.c;
        this.l = com.facebook.common.h.a.a();
        this.m = cVar3;
        this.n = gVar2;
        this.j = -1L;
        this.i = cVar4;
        this.k = bVar.a;
        this.o = aVar2;
        this.q = new a();
        this.r = com.facebook.common.time.c.b();
        this.p = z;
        this.a = new HashSet();
        if (bVar3 != null) {
            bVar3.a(this);
        }
        if (z) {
            this.g = new CountDownLatch(1);
            executor2.execute(new Runnable() { // from class: com.facebook.cache.disk.d.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (d.this.s) {
                        d.this.h();
                    }
                    d.this.t = true;
                    d.this.g.countDown();
                }
            });
        } else {
            this.g = new CountDownLatch(0);
        }
    }

    @Override // com.facebook.cache.disk.h
    public com.facebook.a.a a(com.facebook.cache.a.d dVar) {
        com.facebook.a.a aVar;
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i a2 = i.a().a(dVar2);
        try {
            synchronized (this.s) {
                List<String> a3 = com.facebook.cache.a.e.a(dVar2);
                String str = null;
                aVar = null;
                for (int i = 0; i < a3.size(); i++) {
                    str = (String) ZeusTransformUtils.preCheckCast(a3.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    a2.a(str);
                    aVar = this.m.a(str, dVar2);
                    if (aVar != null) {
                        break;
                    }
                }
                if (aVar == null) {
                    this.i.b(a2);
                    this.a.remove(str);
                } else {
                    this.i.a(a2);
                    this.a.add(str);
                }
            }
            return aVar;
        } catch (IOException e) {
            this.o.a(a.EnumC0114a.GENERIC_IO, b, "getResource", e);
            a2.a(e);
            this.i.e(a2);
            return null;
        } finally {
            a2.b();
        }
    }

    private c.b a(String str, com.facebook.cache.a.d dVar) throws IOException {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f();
        return this.m.insert(str, dVar2);
    }

    private com.facebook.a.a a(c.b bVar, com.facebook.cache.a.d dVar, String str) throws IOException {
        com.facebook.a.a a2;
        c.b bVar2 = (c.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.s) {
            a2 = bVar2.a(dVar2);
            this.a.add(str);
            this.q.b(a2.b(), 1L);
        }
        return a2;
    }

    @Override // com.facebook.cache.disk.h
    public com.facebook.a.a insert(com.facebook.cache.a.d dVar, j jVar) throws IOException {
        String b2;
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i a2 = i.a().a(dVar2);
        this.i.c(a2);
        synchronized (this.s) {
            b2 = com.facebook.cache.a.e.b(dVar2);
        }
        a2.a(b2);
        try {
            try {
                c.b a3 = a(b2, dVar2);
                try {
                    a3.a(jVar2, dVar2);
                    com.facebook.a.a a4 = a(a3, dVar2, b2);
                    a2.a(a4.b()).b(this.q.c());
                    this.i.d(a2);
                    return a4;
                } finally {
                    if (!a3.a()) {
                        com.facebook.common.d.a_.c(b, "Failed to delete temp file");
                    }
                }
            } catch (IOException e) {
                a2.a(e);
                this.i.f(a2);
                com.facebook.common.d.a_.b(b, "Failed inserting a file into the cache", (Throwable) e);
                throw e;
            }
        } finally {
            a2.b();
        }
    }

    @Override // com.facebook.cache.disk.h
    public void b(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.s) {
            try {
                List<String> a2 = com.facebook.cache.a.e.a(dVar2);
                for (int i = 0; i < a2.size(); i++) {
                    String str = (String) ZeusTransformUtils.preCheckCast(a2.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.m.b(str);
                    this.a.remove(str);
                }
            } catch (IOException e) {
                this.o.a(a.EnumC0114a.DELETE_FILE, b, "delete: " + e.getMessage(), e);
            }
        }
    }

    private void f() throws IOException {
        synchronized (this.s) {
            boolean h = h();
            g();
            long c2 = this.q.c();
            if (c2 > this.h && !h) {
                this.q.b();
                h();
            }
            long j = this.h;
            if (c2 > j) {
                a((j * 9) / 10, c.a.CACHE_FULL);
            }
        }
    }

    private void a(long j, c.a aVar) throws IOException {
        try {
            Collection<c.a> a2 = a(this.m.e());
            long c2 = this.q.c();
            long j2 = c2 - j;
            int i = 0;
            Iterator<c.a> it = a2.iterator();
            long j3 = 0;
            while (it.hasNext()) {
                c.a aVar2 = (c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (j3 > j2) {
                    break;
                }
                long a3 = this.m.a(aVar2);
                this.a.remove(aVar2.a());
                if (a3 > 0) {
                    i++;
                    j3 += a3;
                    i c3 = i.a().a(aVar2.a()).a(aVar).a(a3).b(c2 - j3).c(j);
                    this.i.g(c3);
                    c3.b();
                }
            }
            this.q.b(-j3, -i);
            this.m.b();
        } catch (IOException e) {
            this.o.a(a.EnumC0114a.EVICTION, b, "evictAboveSize: " + e.getMessage(), e);
            throw e;
        }
    }

    private Collection<c.a> a(Collection<c.a> collection) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long a2 = this.r.a() + c;
        ArrayList arrayList = new ArrayList(collection2.size());
        ArrayList arrayList2 = new ArrayList(collection2.size());
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            c.a aVar = (c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar.b() > a2) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.n.a());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private void g() {
        if (this.l.a(this.m.a() ? a.EnumC0116a.EXTERNAL : a.EnumC0116a.INTERNAL, this.f - this.q.c())) {
            this.h = this.e;
        } else {
            this.h = this.f;
        }
    }

    @Override // com.facebook.cache.disk.h
    public long a() {
        return this.q.c();
    }

    @Override // com.facebook.cache.disk.h
    public long b() {
        return this.q.d();
    }

    public void c() {
        synchronized (this.s) {
            try {
                this.m.c();
                this.a.clear();
                this.i.a();
            } catch (IOException | NullPointerException e) {
                this.o.a(a.EnumC0114a.EVICTION, b, "clearAll: " + e.getMessage(), e);
            }
            this.q.b();
        }
    }

    @Override // com.facebook.cache.disk.h
    public boolean c(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.s) {
            List<String> a2 = com.facebook.cache.a.e.a(dVar2);
            for (int i = 0; i < a2.size(); i++) {
                if (this.a.contains((String) ZeusTransformUtils.preCheckCast(a2.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.facebook.cache.disk.h
    public boolean d(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this.s) {
            if (c(dVar2)) {
                return true;
            }
            try {
                List<String> a2 = com.facebook.cache.a.e.a(dVar2);
                for (int i = 0; i < a2.size(); i++) {
                    String str = (String) ZeusTransformUtils.preCheckCast(a2.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (this.m.b(str, dVar2)) {
                        this.a.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // com.facebook.common.a.a
    public void d() {
        synchronized (this.s) {
            h();
            long c2 = this.q.c();
            long j = this.k;
            if (j > 0 && c2 > 0 && c2 >= j) {
                double d2 = 1.0d - (j / c2);
                if (d2 > 0.02d) {
                    a(d2);
                }
            }
        }
    }

    @Override // com.facebook.common.a.a
    public void e() {
        c();
    }

    private void a(double d2) {
        synchronized (this.s) {
            try {
                this.q.b();
                h();
                long c2 = this.q.c();
                a(c2 - ((long) (d2 * c2)), c.a.CACHE_MANAGER_TRIMMED);
            } catch (IOException e) {
                this.o.a(a.EnumC0114a.EVICTION, b, "trimBy: " + e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        long a2 = this.r.a();
        if (this.q.a()) {
            long j = this.j;
            if (j != -1 && a2 - j <= d) {
                return false;
            }
        }
        return i();
    }

    private boolean i() {
        Set<String> hashSet;
        Set<String> set;
        long j;
        long a2 = this.r.a();
        long j2 = c + a2;
        if (this.p && this.a.isEmpty()) {
            hashSet = this.a;
        } else {
            hashSet = this.p ? new HashSet<>() : null;
        }
        try {
            Iterator<c.a> it = this.m.e().iterator();
            long j3 = 0;
            long j4 = -1;
            int i = 0;
            boolean z = false;
            int i2 = 0;
            int i3 = 0;
            while (it.hasNext()) {
                Iterator<c.a> it2 = it;
                boolean z2 = z;
                c.a aVar = (c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                i2++;
                j3 += aVar.d();
                if (aVar.b() > j2) {
                    i3++;
                    i = (int) (i + aVar.d());
                    j = j2;
                    j4 = Math.max(aVar.b() - a2, j4);
                    z = true;
                } else {
                    j = j2;
                    if (this.p) {
                        hashSet.add(aVar.a());
                    }
                    z = z2;
                }
                it = it2;
                j2 = j;
            }
            if (z) {
                this.o.a(a.EnumC0114a.READ_INVALID_ENTRY, b, "Future timestamp found in " + i3 + " files , with a total size of " + i + " bytes, and a maximum time delta of " + j4 + "ms", null);
            }
            long j5 = i2;
            if (this.q.d() != j5 || this.q.c() != j3) {
                if (this.p && (set = this.a) != hashSet) {
                    set.clear();
                    this.a.addAll(hashSet);
                }
                this.q.a(j3, j5);
            }
            this.j = a2;
            return true;
        } catch (IOException e) {
            this.o.a(a.EnumC0114a.GENERIC_IO, b, "calcFileCacheSize: " + e.getMessage(), e);
            return false;
        }
    }
}
