package com.bytedance.android.livesdk.feed.c;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.aj;
import com.bytedance.android.livesdk.feed.c.b;
import com.bytedance.android.livesdk.feed.k.c;
import com.bytedance.android.livesdk.feed.k.e;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: FeedDataManagerImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements b {
    Map<c, C0099a> a;
    BehaviorSubject<Boolean> b;
    PublishSubject<c> c;
    PublishSubject<Boolean> d;
    private com.bytedance.android.live.core.a.b<c, FeedItem> e;
    private List<e> f;
    private List<b.a> g;
    private boolean h;

    public a(com.bytedance.android.live.core.a.b<c, FeedItem> bVar) {
        com.bytedance.android.live.core.a.b<c, FeedItem> bVar2 = (com.bytedance.android.live.core.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.a.b.class, "com.byted.broadcast.lite");
        this.a = new ConcurrentHashMap();
        this.b = BehaviorSubject.createDefault(false);
        this.c = PublishSubject.create();
        this.d = PublishSubject.create();
        this.f = new LinkedList();
        this.g = new aj();
        this.e = bVar2;
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void b(c cVar, String str) {
        C0099a c0099a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (cVar != null && (c0099a = (C0099a) ZeusTransformUtils.preCheckCast(this.a.get(cVar), C0099a.class, "com.byted.broadcast.lite")) != null) {
            c0099a.a.a(str);
        }
        Iterator<b.a> it = this.g.iterator();
        while (it.hasNext()) {
            b.a aVar = (b.a) ZeusTransformUtils.preCheckCast(it.next(), b.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                aVar.onItemRemove(str);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.h
    public FeedItem a(c cVar, String str) {
        C0099a c0099a = (C0099a) ZeusTransformUtils.preCheckCast(this.a.get(cVar), C0099a.class, "com.byted.broadcast.lite");
        if (c0099a != null) {
            return c0099a.a.b(str);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void update(c cVar, String str) {
        com.bytedance.android.livesdk.feed.repository.b a = a(cVar);
        if (a != null) {
            a.update(str);
        }
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public com.bytedance.android.livesdk.feed.repository.b a(c cVar) {
        C0099a c0099a = (C0099a) ZeusTransformUtils.preCheckCast(this.a.get(cVar), C0099a.class, "com.byted.broadcast.lite");
        if (c0099a != null) {
            return c0099a.a;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.b.onNext(true);
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void a(String str, List<FeedItem> list, com.bytedance.android.live.base.model.feed.a aVar, boolean z) {
        List<FeedItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.notEmpty(this.f)) {
            Iterator<e> it = this.f.iterator();
            while (it.hasNext()) {
                ((e) ZeusTransformUtils.preCheckCast(it.next(), e.class, "com.byted.broadcast.lite")).onItemFilter(str, list2, aVar, z);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void a(e eVar) {
        this.f.add((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void b(e eVar) {
        this.f.remove((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void a(c cVar, com.bytedance.android.livesdk.feed.repository.b bVar) {
        com.bytedance.android.livesdk.feed.repository.b bVar2 = (com.bytedance.android.livesdk.feed.repository.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.repository.b.class, "com.byted.broadcast.lite");
        if (cVar == null || bVar2 == null) {
            return;
        }
        C0099a c0099a = (C0099a) ZeusTransformUtils.preCheckCast(this.a.get(cVar), C0099a.class, "com.byted.broadcast.lite");
        if (c0099a == null) {
            c0099a = new C0099a(bVar2);
            this.a.put(cVar, c0099a);
            this.c.onNext(cVar);
        }
        if (c0099a.a != bVar2) {
            C0099a.a(c0099a, bVar2);
        }
        C0099a.b(c0099a);
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public boolean b(c cVar, com.bytedance.android.livesdk.feed.repository.b bVar) {
        com.bytedance.android.livesdk.feed.repository.b bVar2 = (com.bytedance.android.livesdk.feed.repository.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.repository.b.class, "com.byted.broadcast.lite");
        if (cVar == null || bVar2 == null) {
            return false;
        }
        C0099a c0099a = (C0099a) ZeusTransformUtils.preCheckCast(this.a.get(cVar), C0099a.class, "com.byted.broadcast.lite");
        if (c0099a != null) {
            C0099a.c(c0099a);
            if (c0099a.b <= 0) {
                this.a.remove(cVar);
            }
        }
        return c0099a == null || c0099a.b == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FeedDataManagerImpl.java */
    /* renamed from: com.bytedance.android.livesdk.feed.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0099a {
        private com.bytedance.android.livesdk.feed.repository.b a;
        private int b;

        static /* synthetic */ com.bytedance.android.livesdk.feed.repository.b a(C0099a c0099a, com.bytedance.android.livesdk.feed.repository.b bVar) {
            com.bytedance.android.livesdk.feed.repository.b bVar2 = (com.bytedance.android.livesdk.feed.repository.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.repository.b.class, "com.byted.broadcast.lite");
            c0099a.a = bVar2;
            return bVar2;
        }

        static /* synthetic */ int b(C0099a c0099a) {
            int i = c0099a.b;
            c0099a.b = i + 1;
            return i;
        }

        static /* synthetic */ int c(C0099a c0099a) {
            int i = c0099a.b;
            c0099a.b = i - 1;
            return i;
        }

        private C0099a(com.bytedance.android.livesdk.feed.repository.b bVar) {
            this.a = (com.bytedance.android.livesdk.feed.repository.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.repository.b.class, "com.byted.broadcast.lite");
            this.b = 0;
        }
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void a(b.a aVar) {
        this.g.add((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.feed.c.b
    public void b(b.a aVar) {
        this.g.remove((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"));
    }
}
