package com.ss.ugc.live.a.a;

import android.os.Handler;
import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: GiftResourceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f implements a<String> {
    private static f a;
    private final e c;

    /* renamed from: d, reason: collision with root package name */
    private final List<b> f1213d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Deque<c> f1214e = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    private int f1216g = 0;
    private int h = 0;
    private final Map<Long, g> b = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final Handler f1215f = new Handler(Looper.getMainLooper());

    static /* synthetic */ int d(f fVar) {
        int i = fVar.f1216g;
        fVar.f1216g = i - 1;
        return i;
    }

    static /* synthetic */ int e(f fVar) {
        int i = fVar.h;
        fVar.h = i + 1;
        return i;
    }

    @Override // com.ss.ugc.live.a.a.a
    public /* synthetic */ void a(c cVar, String str) {
        a2(cVar, (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
    }

    public static void a(e eVar) {
        if (a != null) {
            return;
        }
        a = new f(eVar);
    }

    public static f a() {
        f fVar = a;
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalStateException("GiftResourceManager is not initialized");
    }

    private f(e eVar) {
        this.c = eVar;
    }

    public void a(c cVar, d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (cVar == null) {
            return;
        }
        if (b(cVar)) {
            if (dVar2 == null) {
                return;
            }
            dVar2.a(cVar.a(), f(cVar));
            return;
        }
        long a2 = cVar.a();
        if (this.b.containsKey(Long.valueOf(a2))) {
            if (cVar.h()) {
                c b = ((g) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(a2)), g.class, "com.byted.broadcast.lite")).b();
                if (b != null && this.f1214e.contains(b)) {
                    this.f1214e.remove(b);
                }
                cVar.j();
                this.f1214e.addFirst(cVar);
            }
            if (dVar2 == null) {
                return;
            }
            ((g) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(a2)), g.class, "com.byted.broadcast.lite")).a(dVar2);
            return;
        }
        g gVar = new g(cVar);
        if (dVar2 != null) {
            gVar.a(dVar2);
        }
        this.b.put(Long.valueOf(a2), gVar);
        cVar.j();
        if (cVar.h()) {
            this.f1214e.addFirst(cVar);
        } else {
            this.f1214e.add(cVar);
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.f1216g >= this.c.e() || this.f1214e.isEmpty()) {
            return;
        }
        if (this.c.f() > 0 && this.h >= this.c.f()) {
            e();
            this.h = 0;
        } else {
            this.f1216g++;
            c((c) ZeusTransformUtils.preCheckCast(this.f1214e.poll(), c.class, "com.byted.broadcast.lite"));
        }
    }

    private void e() {
        this.f1214e.iterator();
        while (this.f1214e.peek() != null) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(this.f1214e.poll(), c.class, "com.byted.broadcast.lite");
            g gVar = (g) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(cVar.a())), g.class, "com.byted.broadcast.lite");
            if (gVar != null) {
                Iterator<d> it = gVar.a().iterator();
                while (it.hasNext()) {
                    ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite")).a(cVar.a());
                }
                this.b.remove(Long.valueOf(cVar.a()));
            }
        }
    }

    public String a(c cVar) {
        if (cVar == null) {
            return null;
        }
        if (b(cVar)) {
            return f(cVar);
        }
        long a2 = cVar.a();
        if (!this.b.containsKey(Long.valueOf(a2))) {
            this.b.put(Long.valueOf(a2), new g(cVar));
            cVar.j();
            c(cVar);
        }
        return null;
    }

    public boolean b(c cVar) {
        if (cVar == null) {
            return false;
        }
        return new File(com.ss.ugc.live.a.a.e.b.a(this.c.a().a(cVar)) + ".fetched").exists();
    }

    public void b() {
        this.b.clear();
    }

    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2 == null || this.f1213d.contains(bVar2)) {
            return;
        }
        this.f1213d.add(bVar2);
    }

    public com.ss.ugc.live.a.a.a.b c() {
        return this.c.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(c cVar) {
        this.c.b().a(cVar, this.c).a(cVar, this);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(final c cVar, String str) {
        try {
            new File(com.ss.ugc.live.a.a.e.b.a(this.c.a().a(cVar)) + ".fetched").createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.f1215f.post(new Runnable() { // from class: com.ss.ugc.live.a.a.f.1
            @Override // java.lang.Runnable
            public void run() {
                f.this.d(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(c cVar) {
        long a2 = cVar.a();
        String f2 = f(cVar);
        g gVar = (g) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(a2)), g.class, "com.byted.broadcast.lite");
        if (gVar != null) {
            Iterator<d> it = gVar.a().iterator();
            while (it.hasNext()) {
                ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite")).a(cVar.a(), f2);
            }
        }
        this.b.remove(Long.valueOf(a2));
        Iterator<b> it2 = this.f1213d.iterator();
        while (it2.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, "com.byted.broadcast.lite")).a(cVar.a(), cVar);
        }
        this.f1216g--;
        this.h = 0;
        d();
    }

    @Override // com.ss.ugc.live.a.a.a
    public void a(final c cVar, final com.ss.ugc.live.a.a.c.a aVar) {
        this.f1215f.post(new Runnable() { // from class: com.ss.ugc.live.a.a.f.2
            @Override // java.lang.Runnable
            public void run() {
                g gVar = (g) ZeusTransformUtils.preCheckCast(f.this.b.get(Long.valueOf(cVar.a())), g.class, "com.byted.broadcast.lite");
                if (gVar != null) {
                    if (cVar.i() < Math.max(cVar.d().length, f.this.c.c()) - 1) {
                        f.this.e(cVar);
                        return;
                    } else {
                        Iterator<d> it = gVar.a().iterator();
                        while (it.hasNext()) {
                            ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite")).a(aVar);
                        }
                    }
                }
                f.this.b.remove(Long.valueOf(cVar.a()));
                Iterator it2 = f.this.f1213d.iterator();
                while (it2.hasNext()) {
                    ((b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, "com.byted.broadcast.lite")).a(aVar);
                }
                f.d(f.this);
                f.e(f.this);
                f.this.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final c cVar) {
        this.f1215f.postDelayed(new Runnable() { // from class: com.ss.ugc.live.a.a.f.3
            @Override // java.lang.Runnable
            public void run() {
                cVar.j();
                f.this.c(cVar);
            }
        }, this.c.d());
    }

    @Override // com.ss.ugc.live.a.a.a
    public void a(final c cVar, final int i) {
        this.f1215f.post(new Runnable() { // from class: com.ss.ugc.live.a.a.f.4
            @Override // java.lang.Runnable
            public void run() {
                g gVar = (g) ZeusTransformUtils.preCheckCast(f.this.b.get(Long.valueOf(cVar.a())), g.class, "com.byted.broadcast.lite");
                if (gVar == null) {
                    return;
                }
                Iterator<d> it = gVar.a().iterator();
                while (it.hasNext()) {
                    ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite")).a(i);
                }
            }
        });
    }

    private String f(c cVar) {
        String a2 = com.ss.ugc.live.a.a.e.b.a(this.c.a().a(cVar));
        if (cVar.g()) {
            return a2;
        }
        try {
            return a2 + com.ss.ugc.live.a.a.e.a.a(cVar.b());
        } catch (Exception e2) {
            e2.printStackTrace();
            return a2;
        }
    }
}
