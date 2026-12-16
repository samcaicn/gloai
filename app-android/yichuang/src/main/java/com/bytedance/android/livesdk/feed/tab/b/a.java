package com.bytedance.android.livesdk.feed.tab.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;

/* compiled from: BaseFeedTabRepository.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements com.bytedance.android.livesdk.feed.repository.a {
    private d a;
    private e b;

    public a(d dVar, e eVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        this.a = dVar2;
        this.b = eVar2;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.a
    public Observable<List<com.bytedance.android.livesdk.feed.k.f>> b() {
        return Observable.concat(Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$iBiLfak0I_m5R8sAAOz3xlFD9zo
            public final void subscribe(ObservableEmitter observableEmitter) {
                a.this.b(observableEmitter);
            }
        }), Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$Qc6MJsfOcaliefv168QQEv6NBqw
            public final void subscribe(ObservableEmitter observableEmitter) {
                a.this.a(observableEmitter);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ObservableEmitter observableEmitter) throws Exception {
        final ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        this.a.a().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$bwI0gezNaJIeylDS-AHIShAx9AE
            public final void accept(Object obj) {
                a.b(observableEmitter2, (List) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$s_4rzQSMvwizlLAK5FB5zdfBDXU
            public final void accept(Object obj) {
                a.b(observableEmitter2, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(ObservableEmitter observableEmitter, List list) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        observableEmitter2.onNext((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        observableEmitter2.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(ObservableEmitter observableEmitter, Throwable th) throws Exception {
        ((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite")).onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ObservableEmitter observableEmitter) throws Exception {
        final ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        this.b.a().map(new Function() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$GT1chRiNkR5orjEkQoPj3v1Mj5U
            public final Object apply(Object obj) {
                List b;
                b = a.this.b((com.bytedance.android.live.network.response.a) obj);
                return b;
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$zDPq7aznc6gPhSJyyJDNFrltkuM
            public final Object apply(Object obj) {
                List b;
                b = a.this.b((List) obj);
                return b;
            }
        }).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$TSgKyV7B2bVWzKYNaJN9p6Q3GWQ
            public final void accept(Object obj) {
                a.a(observableEmitter2, (List) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$J_KjMREC8rOOC4wdSsM6kUy_eWU
            public final void accept(Object obj) {
                a.a(observableEmitter2, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List b(com.bytedance.android.live.network.response.a aVar) throws Exception {
        if (aVar.c != 0) {
            this.a.a((com.bytedance.android.livesdk.feed.k.g) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.livesdk.feed.k.g.class, "com.byted.broadcast.lite"));
        }
        return aVar.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List b(List list) throws Exception {
        List<com.bytedance.android.livesdk.feed.k.f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.a.a(list2)) {
            return list2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ObservableEmitter observableEmitter, List list) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        observableEmitter2.onNext((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        observableEmitter2.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ObservableEmitter observableEmitter, Throwable th) throws Exception {
        ((ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite")).onComplete();
    }

    @Override // com.bytedance.android.livesdk.feed.repository.a
    public Observable<List<com.bytedance.android.livesdk.feed.k.f>> c() {
        return this.b.a().map(new Function() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$EdAlnHbB2ogfnYLw5_RQTFFwZ6I
            public final Object apply(Object obj) {
                List a;
                a = a.this.a((com.bytedance.android.live.network.response.a) obj);
                return a;
            }
        }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$a$olAFecfOaWJ2_Ns_u-4ZEATHK0o
            public final void accept(Object obj) {
                a.this.a((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a(com.bytedance.android.live.network.response.a aVar) throws Exception {
        if (aVar.c != 0) {
            this.a.a((com.bytedance.android.livesdk.feed.k.g) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.livesdk.feed.k.g.class, "com.byted.broadcast.lite"));
        }
        return aVar.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) throws Exception {
        this.a.a((List<com.bytedance.android.livesdk.feed.k.f>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.feed.repository.a
    public List<com.bytedance.android.livesdk.feed.k.f> d() {
        return this.a.b();
    }

    @Override // com.bytedance.android.livesdk.feed.repository.a
    public com.bytedance.android.livesdk.feed.k.f a(long j) {
        return this.a.a(j);
    }

    @Override // com.bytedance.android.livesdk.feed.repository.a
    public boolean b(long j) {
        com.bytedance.android.livesdk.feed.k.f a = a(j);
        return a != null && a.a() > 0;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.a
    public com.bytedance.android.livesdk.feed.k.g e() {
        return this.a.c();
    }
}
