package com.bytedance.android.livesdk.rank.entrance.repository;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdk.rank.RankEntranceSingleInfo;
import com.bytedance.android.livesdk.rank.entrance.RankContext;
import com.bytedance.android.livesdk.rank.entrance.datasource.RankEntranceApiSource;
import com.bytedance.android.livesdk.rank.entrance.datasource.RankEntranceMsgSource;
import com.bytedance.android.livesdk.rank.entrance.widget.VerticalRankEntranceItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: AllRankEntranceRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010 \u001a\u00020\u0016H\u0002J\b\u0010!\u001a\u00020\u0016H\u0014J\"\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\u00102\u0006\u0010#\u001a\u00020\u0011H\u0002J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\n0\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000Rz\u0010\u000e\u001an\u00120\u0012.\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012 \r*\u0016\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012\u0018\u00010\u00100\u0010 \r*6\u00120\u0012.\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012 \r*\u0016\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012\u0018\u00010\u00100\u0010\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00110\u00110\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/repository/AllRankEntranceRepository;", "Landroidx/lifecycle/ViewModel;", "rankContext", "Lcom/bytedance/android/livesdk/rank/entrance/RankContext;", "(Lcom/bytedance/android/livesdk/rank/entrance/RankContext;)V", "apiSource", "Lcom/bytedance/android/livesdk/rank/entrance/datasource/RankEntranceApiSource;", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "defaultVerticalEntrance", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "defaultVerticalEntranceSubject", "Lio/reactivex/subjects/BehaviorSubject;", "kotlin.jvm.PlatformType", "entrances", "Lio/reactivex/Observable;", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "", "entrancesSubject", "fetchOnce", "Lkotlin/Function0;", "", "globalEntrances", "getGlobalEntrances", "()Lio/reactivex/Observable;", "msgSource", "Lcom/bytedance/android/livesdk/rank/entrance/datasource/RankEntranceMsgSource;", "getRankContext", "()Lcom/bytedance/android/livesdk/rank/entrance/RankContext;", "verticalEntrances", "getVerticalEntrances", "fetch", "onCleared", "splitEntrance", "entrance", "updateDefaultEntrance", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AllRankEntranceRepository extends ViewModel {
    private final RankEntranceApiSource a;
    private final RankEntranceMsgSource b;
    private CompositeDisposable c;
    private final Function0<ab> d;
    private final BehaviorSubject<RankEntranceInfo> e;
    private final Observable<n<RankEntranceInfo, Iterable<VerticalRankEntranceItem>>> f;
    private VerticalRankEntranceItem g;
    private final BehaviorSubject<VerticalRankEntranceItem> h;
    private final Observable<RankEntranceInfo> i;
    private final Observable<VerticalRankEntranceItem> j;
    private final RankContext k;

    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "it", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T, R> implements Function<T, R> {
        b() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((RankEntranceInfo) ZeusTransformUtils.preCheckCast(obj, RankEntranceInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final n<RankEntranceInfo, Iterable<VerticalRankEntranceItem>> a(RankEntranceInfo rankEntranceInfo) {
            l.d(rankEntranceInfo, "it");
            AllRankEntranceRepository.this.b(rankEntranceInfo);
            return AllRankEntranceRepository.this.a(rankEntranceInfo);
        }
    }

    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/disposables/Disposable;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements Consumer<Disposable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Disposable) ZeusTransformUtils.preCheckCast(obj, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Disposable disposable) {
            AllRankEntranceRepository.this.d.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends m implements Function1<RankEntranceInfo, ab> {
        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((RankEntranceInfo) ZeusTransformUtils.preCheckCast(obj, RankEntranceInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(RankEntranceInfo rankEntranceInfo) {
            l.d(rankEntranceInfo, "it");
            AllRankEntranceRepository.this.e.onNext(rankEntranceInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e<T> implements Consumer<RankEntranceInfo> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((RankEntranceInfo) ZeusTransformUtils.preCheckCast(obj, RankEntranceInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(RankEntranceInfo rankEntranceInfo) {
            AllRankEntranceRepository.this.e.onNext(rankEntranceInfo);
        }
    }

    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "it", "Lkotlin/Pair;", "", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f<T, R> implements Function<T, R> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final RankEntranceInfo a(n<? extends RankEntranceInfo, ? extends Iterable<VerticalRankEntranceItem>> nVar) {
            l.d(nVar, "it");
            return (RankEntranceInfo) ZeusTransformUtils.preCheckCast(nVar.a(), RankEntranceInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g<T> implements Consumer<Long> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Long l) {
            VerticalRankEntranceItem verticalRankEntranceItem = AllRankEntranceRepository.this.g;
            if (verticalRankEntranceItem != null) {
                AllRankEntranceRepository.this.h.onNext(verticalRankEntranceItem);
            }
        }
    }

    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "it", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h<T, R> implements Function<T, R> {
        public static final h a = new h();

        h() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Iterable<VerticalRankEntranceItem> a(n<? extends RankEntranceInfo, ? extends Iterable<VerticalRankEntranceItem>> nVar) {
            l.d(nVar, "it");
            return (Iterable) ZeusTransformUtils.preCheckCast(nVar.b(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [U] */
    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "it", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i<T, R, U> implements Function<T, Iterable<? extends U>> {
        public static final i a = new i();

        i() {
        }

        public final Iterable<VerticalRankEntranceItem> a(Iterable<VerticalRankEntranceItem> iterable) {
            Iterable<VerticalRankEntranceItem> iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iterable2, "it");
            return iterable2;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Iterable) ZeusTransformUtils.preCheckCast(obj, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public AllRankEntranceRepository(RankContext rankContext) {
        l.d(rankContext, "rankContext");
        this.k = rankContext;
        this.a = new RankEntranceApiSource();
        this.b = new RankEntranceMsgSource(rankContext.getD());
        this.c = new CompositeDisposable();
        this.d = (Function0) ZeusTransformUtils.preCheckCast(new a(new AtomicBoolean(false), this), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BehaviorSubject<RankEntranceInfo> create = BehaviorSubject.create();
        l.b(create, "BehaviorSubject.create<RankEntranceInfo>()");
        this.e = create;
        Observable<n<RankEntranceInfo, Iterable<VerticalRankEntranceItem>>> doOnSubscribe = create.map((Function) ZeusTransformUtils.preCheckCast(new b(), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doOnSubscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f = doOnSubscribe;
        BehaviorSubject<VerticalRankEntranceItem> create2 = BehaviorSubject.create();
        l.b(create2, "BehaviorSubject.create<VerticalRankEntranceItem>()");
        this.h = create2;
        Observable<RankEntranceInfo> map = doOnSubscribe.map((Function) ZeusTransformUtils.preCheckCast(f.a, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        l.b(map, "entrances.map { it.first }");
        this.i = map;
        Observable<VerticalRankEntranceItem> merge = Observable.merge((ObservableSource) ZeusTransformUtils.preCheckCast(doOnSubscribe.map((Function) ZeusTransformUtils.preCheckCast(h.a, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).flatMapIterable((Function) ZeusTransformUtils.preCheckCast(i.a, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), ObservableSource.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ObservableSource) ZeusTransformUtils.preCheckCast(create2, ObservableSource.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        l.b(merge, "Observable.merge(\n      …EntranceSubject\n        )");
        this.j = merge;
    }

    public final Observable<RankEntranceInfo> a() {
        return this.i;
    }

    public final Observable<VerticalRankEntranceItem> b() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.k.getD().a().a(), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        n a2 = t.a(Long.valueOf(room.getRoomId()), room.getOwnerUserId());
        long longValue = ((Number) ZeusTransformUtils.preCheckCast(a2.c(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
        String str = (String) ZeusTransformUtils.preCheckCast(a2.d(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RankEntranceApiSource rankEntranceApiSource = this.a;
        l.b(str, "anchorId");
        k.a(k.a(rankEntranceApiSource.a(longValue, str), (Function1) ZeusTransformUtils.preCheckCast(new d(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), this.c);
        k.a(this.b.a().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n<RankEntranceInfo, Iterable<VerticalRankEntranceItem>> a(RankEntranceInfo rankEntranceInfo) {
        boolean b2;
        Iterable b3;
        b2 = com.bytedance.android.livesdk.rank.entrance.repository.b.b();
        b3 = com.bytedance.android.livesdk.rank.entrance.repository.b.b(rankEntranceInfo, b2);
        com.bytedance.android.livesdk.rank.entrance.repository.b.b(rankEntranceInfo);
        return t.a(rankEntranceInfo, b3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(RankEntranceInfo rankEntranceInfo) {
        boolean b2;
        List<RankEntranceSingleInfo> list;
        Iterable b3;
        b2 = com.bytedance.android.livesdk.rank.entrance.repository.b.b();
        if (b2) {
            list = rankEntranceInfo.defaultPagesNoShop;
        } else {
            list = rankEntranceInfo.defaultPages;
        }
        if (list == null) {
            list = s.a();
        }
        b3 = com.bytedance.android.livesdk.rank.entrance.repository.b.b((Iterable<? extends RankEntranceSingleInfo>) ZeusTransformUtils.wrapperContextForParams((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        VerticalRankEntranceItem verticalRankEntranceItem = (VerticalRankEntranceItem) ZeusTransformUtils.preCheckCast(s.f(b3), VerticalRankEntranceItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.g != null || verticalRankEntranceItem == null) {
            return;
        }
        this.g = verticalRankEntranceItem;
        k.a(Observable.interval(rankEntranceInfo.deltaTime, TimeUnit.HOURS.toSeconds(1L), TimeUnit.SECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), this.c);
    }

    public void onCleared() {
        this.c.dispose();
        this.e.onComplete();
        this.h.onComplete();
    }

    /* compiled from: UtilityKotlinExtentions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/live/core/utils/UtilityKotlinExtentionsKt$callOnce$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.e.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends m implements Function0<ab> {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ AllRankEntranceRepository b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AtomicBoolean atomicBoolean, AllRankEntranceRepository allRankEntranceRepository) {
            super(0);
            this.a = atomicBoolean;
            this.b = allRankEntranceRepository;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            if (this.a.getAndSet(true)) {
                return;
            }
            this.b.c();
        }
    }
}
