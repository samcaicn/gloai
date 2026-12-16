package com.bytedance.android.live.liveinteract.multianchor.manager;

import com.bytedance.android.live.liveinteract.multianchor.manager.c;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.utils.c.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: AnchorLinkAutoMatchManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    private static a f5634a;
    private Disposable e;
    private boolean f = false;

    /* renamed from: c, reason: collision with root package name */
    private int f5636c = 60;
    private int d = 3;

    /* renamed from: b, reason: collision with root package name */
    private final List<c.a> f5635b = new LinkedList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(d dVar) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public boolean d() {
        return false;
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f5634a == null) {
                f5634a = new a();
            }
            aVar = f5634a;
        }
        return aVar;
    }

    private a() {
    }

    public void a(final long j, boolean z) {
        com.bytedance.android.live.linkpk.c.h().aX = z;
        com.bytedance.android.live.linkpk.c.h().O = 1;
        this.f = true;
        Iterator<c.a> it = this.f5635b.iterator();
        while (it.hasNext() && !((c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, "com.byted.broadcast.lite")).a()) {
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
            this.e = null;
        }
        this.e = b.a(0L, this.d, TimeUnit.SECONDS).take(this.f5636c + 1).map(new Function() { // from class: com.bytedance.android.live.liveinteract.multianchor.f.-$$Lambda$a$ropKPQ0pOPNZh_gjcKkolTFZHH8
            public final Object apply(Object obj) {
                Long a2;
                a2 = a.this.a((Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.f.-$$Lambda$a$HezVDX5bovwNjPZa6xmN2QIMKMY
            public final void accept(Object obj) {
                a.this.a(j, (Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long a(Long l) throws Exception {
        return Long.valueOf(this.f5636c - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, Long l) throws Exception {
        a(j, l.longValue());
    }

    public void b() {
        if (this.f) {
            this.f = false;
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
                this.e = null;
            }
            ((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).cancelMatchAnchorLink().subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.f.-$$Lambda$a$VXqjeQEGtr91VOa_eyXgLFgYCD0
                public final void accept(Object obj) {
                    a.a((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.f.-$$Lambda$a$7o0X3p67f9_iZjO8K-2dUvQ3rBw
                public final void accept(Object obj) {
                    a.a((Throwable) obj);
                }
            });
            Iterator<c.a> it = this.f5635b.iterator();
            while (it.hasNext() && !((c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, "com.byted.broadcast.lite")).c()) {
            }
        }
    }

    public boolean c() {
        return this.f;
    }

    private void a(long j, final long j2) {
        final int i = j2 == ((long) this.f5636c) ? 1 : 0;
        final long currentTimeMillis = System.currentTimeMillis();
        if (i == 1) {
            com.bytedance.android.live.linkpk.c.h().aV = System.currentTimeMillis();
        }
        ((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).autoMatchAnchorLink(j, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.f.-$$Lambda$a$ZZH0Gf2GTPdCCbu152vEfC1e4aY
            public final void accept(Object obj) {
                a.this.a(i, j2, (com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.f.-$$Lambda$a$ep7lruFzY0R_KDZ-x7ITcPaagtw
            public final void accept(Object obj) {
                a.this.a(currentTimeMillis, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, long j, com.bytedance.android.live.network.response.b bVar) throws Exception {
        if (bVar.statusCode == 0) {
            com.bytedance.android.live.liveinteract.multianchor.g.a aVar = (com.bytedance.android.live.liveinteract.multianchor.g.a) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.live.liveinteract.multianchor.g.a.class, "com.byted.broadcast.lite");
            if (i == 1 && bVar.extra != null && ((com.bytedance.android.live.liveinteract.multianchor.g.d) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.multianchor.g.d.class, "com.byted.broadcast.lite")).f5655a != null) {
                com.bytedance.android.live.linkpk.c.h().d(((com.bytedance.android.live.liveinteract.multianchor.g.d) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.multianchor.g.d.class, "com.byted.broadcast.lite")).f5655a.f5654a);
            }
            if (aVar.f5650b == null) {
                if (j == 0) {
                    this.f = false;
                    Iterator<c.a> it = this.f5635b.iterator();
                    while (it.hasNext() && !((c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, "com.byted.broadcast.lite")).b()) {
                    }
                    return;
                }
                Iterator<c.a> it2 = this.f5635b.iterator();
                while (it2.hasNext()) {
                    if (((c.a) ZeusTransformUtils.preCheckCast(it2.next(), c.a.class, "com.byted.broadcast.lite")).a(aVar, i == 1)) {
                        return;
                    }
                }
                return;
            }
            this.f = false;
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
                this.e = null;
            }
            if (bVar.extra != null && ((com.bytedance.android.live.liveinteract.multianchor.g.d) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.multianchor.g.d.class, "com.byted.broadcast.lite")).f5655a != null) {
                com.bytedance.android.live.linkpk.c.h().d(((com.bytedance.android.live.liveinteract.multianchor.g.d) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.multianchor.g.d.class, "com.byted.broadcast.lite")).f5655a.f5654a);
            }
            Iterator<c.a> it3 = this.f5635b.iterator();
            while (it3.hasNext() && !((c.a) ZeusTransformUtils.preCheckCast(it3.next(), c.a.class, "com.byted.broadcast.lite")).a(aVar)) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th, long j) {
        this.f = false;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
            this.e = null;
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
            Iterator<c.a> it = this.f5635b.iterator();
            while (it.hasNext()) {
                c.a aVar = (c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, "com.byted.broadcast.lite");
                if (aVar.a((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")) || aVar.b()) {
                    return;
                }
            }
        }
    }
}
