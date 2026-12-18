package com.bytedance.android.livesdk.feed.q;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.base.model.user.l;
import com.bytedance.android.live.core.rxutils.n;
import com.bytedance.android.livesdk.feed.k_;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FeedTabViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends n {
    private BehaviorSubject<List<com.bytedance.android.livesdk.feed.k_.f>> a;
    private PublishSubject<Integer> b;
    private com.bytedance.android.livesdk.feed.repository.a c;
    private k<com.bytedance.android.livesdk.feed.k_.f> d;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(List list) throws Exception {
    }

    public c(com.bytedance.android.livesdk.feed.repository.a aVar, k<com.bytedance.android.livesdk.feed.k_.f> kVar, com.bytedance.android.livesdk.feed.g_.a aVar2) {
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        k<com.bytedance.android.livesdk.feed.k_.f> kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.g_.a aVar4 = (com.bytedance.android.livesdk.feed.g_.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.g_.a.class, "com.byted.broadcast.lite");
        this.a = BehaviorSubject.create();
        this.b = PublishSubject.create();
        this.c = aVar3;
        this.d = kVar2;
        a(aVar4.a().map(new Function() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$g4o0DzRhTpS-QCHNW-PHVZDqzvI
            public final Object apply(Object obj) {
                h.a c;
                c = ((l) obj).c();
                return c;
            }
        }).filter(new Predicate() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$CUn3RyELzcuofERT4WR20Hn1vy8
            public final boolean test(Object obj) {
                boolean b;
                b = c.b((h.a) obj);
                return b;
            }
        }).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$76Lm8hHq8kUOmKy6HHYt7FwekIs
            public final void accept(Object obj) {
                c.this.a((h.a) obj);
            }
        }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE));
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(h.a aVar) throws Exception {
        return aVar == h.a.a || aVar == h.a.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h.a aVar) throws Exception {
        c();
    }

    public List<com.bytedance.android.livesdk.feed.k_.f> a() {
        return this.c.d();
    }

    public String b() {
        String str = this.c.e() != null ? this.c.e().a : null;
        return (!TextUtils.isEmpty(str) || Lists.isEmpty(this.c.d()) || this.c.d().get(0) == null) ? str : ((com.bytedance.android.livesdk.feed.k_.f) ZeusTransformUtils.preCheckCast(this.c.d().get(0), com.bytedance.android.livesdk.feed.k_.f.class, "com.byted.broadcast.lite")).e();
    }

    public void c() {
        a(this.c.b().filter(new Predicate() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$36vmt5rH__Vz1DofjD8wi88aNxA
            public final boolean test(Object obj) {
                boolean e;
                e = c.e((List) obj);
                return e;
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$H9PDkNox1ge_4x0JGF4-mHHgCzQ
            public final Object apply(Object obj) {
                List d;
                d = c.d((List) obj);
                return d;
            }
        }).filter(new Predicate() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$yxG5rzf7gewAOSWuFLlZVk1p2fo
            public final boolean test(Object obj) {
                boolean c;
                c = c.this.c((List) obj);
                return c;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$KflPTilY0P4oyx72ACv-kTjy9l4
            public final void accept(Object obj) {
                c.this.b((List) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$VvqqG4p1Gn3YnU1vezOYJFSWuCA
            public final void accept(Object obj) {
                Logger.throwException((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean e(List list) throws Exception {
        return !Lists.isEmpty((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List d(List list) throws Exception {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.feed.k_.f fVar = (com.bytedance.android.livesdk.feed.k_.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.feed.k_.f.class, "com.byted.broadcast.lite");
            if (fVar != null && fVar.l()) {
                arrayList.add(fVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c(List list) throws Exception {
        return !this.d.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.preCheckCast(this.a.getValue(), List.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list) throws Exception {
        this.a.onNext((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public void d() {
        a(this.c.c().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$GKY39UaDghSJGpn0UgXCXhVD1e4
            public final void accept(Object obj) {
                c.a((List) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$c$VB5nFxkSPtxA7YdWburT-ZLP0Gk
            public final void accept(Object obj) {
                com.bytedance.android.live.core.b_.a.b("Tab Request", (Throwable) obj);
            }
        }));
    }
}
