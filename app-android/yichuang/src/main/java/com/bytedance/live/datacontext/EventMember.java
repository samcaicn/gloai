package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.aa;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import kotlin.u;

/* compiled from: Event.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001 B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118WX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/live/datacontext/EventMember;", "T", "", "Lcom/bytedance/live/datacontext/IEventMember;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/live/datacontext/EventMemberConfig;", "(Lcom/bytedance/live/datacontext/EventMemberConfig;)V", "eventObservable", "Lio/reactivex/subjects/PublishSubject;", "kotlin.jvm.PlatformType", "eventSubject", "Lio/reactivex/subjects/Subject;", "interceptors", "Lcom/bytedance/live/datacontext/EventMember$InterceptorSet;", "getInterceptors", "()Lcom/bytedance/live/datacontext/EventMember$InterceptorSet;", "onEvent", "Lio/reactivex/Observable;", "onEvent$annotations", "()V", "()Lio/reactivex/Observable;", "relayObserver", "Lio/reactivex/Observer;", "getRelayObserver", "()Lio/reactivex/Observer;", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "onClear", "", UGCMonitor.TYPE_POST, Api.KEY_V1, "(Ljava/lang/Object;)V", "InterceptorSet", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class EventMember<T> implements IEventMember<T> {
    private final Subject<T> a;
    private final CompositeDisposable b;
    private final a<T> c;
    private final PublishSubject<T> d;
    private final Observable<T> e;
    private final Observer<T> f;
    private final EventMemberConfig<T> g;

    public EventMember(EventMemberConfig<T> eventMemberConfig) {
        Observable flatMap;
        l.d(eventMemberConfig, MetadataParser.ParserState.START_CONFIG);
        this.g = eventMemberConfig;
        PublishSubject create = PublishSubject.create();
        l.b(create, "PublishSubject.create()");
        Subject<T> subject = (Subject) ZeusTransformUtils.preCheckCast(create, Subject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = subject;
        this.b = new CompositeDisposable();
        this.c = new a<>();
        if (eventMemberConfig.getA()) {
            flatMap = subject.concatMap((Function) ZeusTransformUtils.preCheckCast(new l((Function1) ZeusTransformUtils.preCheckCast(new b(a()), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            flatMap = subject.flatMap((Function) ZeusTransformUtils.preCheckCast(new l((Function1) ZeusTransformUtils.preCheckCast(new c(a()), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        PublishSubject<T> publishSubject = (PublishSubject) ZeusTransformUtils.preCheckCast((eventMemberConfig.getC() != null ? flatMap.observeOn(eventMemberConfig.getC()) : flatMap).subscribeWith((Observer) ZeusTransformUtils.preCheckCast(PublishSubject.create(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), PublishSubject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = publishSubject;
        eventMemberConfig.getA().subscribe((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.c.a.m.1
            public final void run() {
                EventMember.this.d();
            }
        }, Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        l.b(publishSubject, "eventObservable");
        this.e = (Observable) ZeusTransformUtils.preCheckCast(publishSubject, Observable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.live.datacontext.IEventMember
    public /* synthetic */ IInterceptorSet b() {
        return (IInterceptorSet) ZeusTransformUtils.preCheckCast(a(), IInterceptorSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public a<T> a() {
        return this.c;
    }

    /* compiled from: Event.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0015\u0010\u0004\u001a\u0011H\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "T", "", "p1", "Lkotlin/ParameterName;", "name", Api.KEY_V1, "invoke", "(Ljava/lang/Object;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final /* synthetic */ class b extends j implements Function1<T, Observable<T>> {
        b(a aVar) {
            super(1, aVar);
        }

        public final String getName() {
            return "filterEventAsync";
        }

        public final kotlin.c.d getOwner() {
            return x.b(a.class);
        }

        public final String getSignature() {
            return "filterEventAsync(Ljava/lang/Object;)Lio/reactivex/Observable;";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Observable<T> invoke(T t) {
            l.d(t, "p1");
            return ((a) ZeusTransformUtils.preCheckCast(this.receiver, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((a) t);
        }
    }

    /* compiled from: Event.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0015\u0010\u0004\u001a\u0011H\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007¢\u0006\u0004\b\b\u0010\t"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "T", "", "p1", "Lkotlin/ParameterName;", "name", Api.KEY_V1, "invoke", "(Ljava/lang/Object;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.m$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final /* synthetic */ class c extends j implements Function1<T, Observable<T>> {
        c(a aVar) {
            super(1, aVar);
        }

        public final String getName() {
            return "filterEventAsync";
        }

        public final kotlin.c.d getOwner() {
            return x.b(a.class);
        }

        public final String getSignature() {
            return "filterEventAsync(Ljava/lang/Object;)Lio/reactivex/Observable;";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Observable<T> invoke(T t) {
            l.d(t, "p1");
            return ((a) ZeusTransformUtils.preCheckCast(this.receiver, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((a) t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        this.g.c().invoke(this);
        this.a.onComplete();
        this.b.dispose();
        a().dispose();
    }

    @Override // com.bytedance.live.datacontext.IEventMember
    public Observable<T> c() {
        return this.e;
    }

    /* compiled from: Event.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0015\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/live/datacontext/EventMember$relayObserver$1", "Lio/reactivex/Observer;", "onComplete", "", LynxVideoManagerLite.EVENT_ON_ERROR, "e", "", "onNext", "t", "(Ljava/lang/Object;)V", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.m$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Observer<T> {
        public void onComplete() {
        }

        public void onError(Throwable e) {
            l.d(e, "e");
        }

        d() {
        }

        public void onSubscribe(Disposable d) {
            Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(disposable, "d");
            EventMember.this.a.onSubscribe(disposable);
            EventMember.this.b.add(disposable);
        }

        public void onNext(T t) {
            l.d(t, "t");
            EventMember.this.a.onNext(t);
        }
    }

    @Override // com.bytedance.live.datacontext.IEventMember
    public void a(T t) {
        l.d(t, Api.KEY_V1);
        this.a.onNext(t);
    }

    /* compiled from: Event.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0004J&\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00028\u0001`\u000eH\u0016J,\u0010\u000f\u001a\u00020\u000b2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\rj\b\u0012\u0004\u0012\u00028\u0001`\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\rj\b\u0012\u0004\u0012\u00028\u0001`\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00172\u0006\u0010\u0018\u001a\u00028\u0001¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0006H\u0016J$\u0010\u001b\u001a\u00020\u000b2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\rj\b\u0012\u0004\u0012\u00028\u0001`\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/live/datacontext/EventMember$InterceptorSet;", "T", "Lcom/bytedance/live/datacontext/IInterceptorSet;", "Lio/reactivex/disposables/Disposable;", "()V", "_isDisposed", "", "interceptorStorage", "Ljava/util/LinkedList;", "Lcom/bytedance/live/datacontext/EventMember$InterceptorSet$InterceptorData;", "add", "", "interceptor", "Lkotlin/Function1;", "Lcom/bytedance/live/datacontext/SyncInterceptor;", "addAsync", "Lio/reactivex/Single;", "Lcom/bytedance/live/datacontext/AsyncInterceptor;", "count", "", "Lcom/bytedance/live/datacontext/Interceptor;", "dispose", "filterEventAsync", "Lio/reactivex/Observable;", Api.KEY_V1, "(Ljava/lang/Object;)Lio/reactivex/Observable;", "isDisposed", "remove", "InterceptorData", "datacontext_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a<T> implements IInterceptorSet<T>, Disposable {
        private final LinkedList<InterceptorData> a = new LinkedList<>();
        private boolean b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Event.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0004\"\b\b\u0001\u0010\u0004*\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u0002H\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u0007H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "", "kotlin.jvm.PlatformType", "T", "", "it", "Lkotlin/Function1;", "Lio/reactivex/Single;", "apply"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.c.a.m$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class b<T, R> implements Function<T, ObservableSource<? extends R>> {
            final /* synthetic */ Object a;

            b(Object obj) {
                this.a = obj;
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((Function1) ZeusTransformUtils.preCheckCast(obj, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final Observable<Boolean> a(Function1<? super T, ? extends Single<Boolean>> function1) {
                Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.d(function12, "it");
                return ((Single) ZeusTransformUtils.preCheckCast(function12.invoke(this.a), Single.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toObservable();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Event.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "", "intercept", "test", "(Ljava/lang/Boolean;)Z"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.c.a.m$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class c<T> implements Predicate<Boolean> {
            public static final c a = new c();

            c() {
            }

            public /* synthetic */ boolean test(Object obj) {
                return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final boolean a(Boolean bool) {
                l.d(bool, "intercept");
                return !bool.booleanValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Event.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u0001H\u0002H\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u0001H\u0002H\u0002\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0002*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "T", "kotlin.jvm.PlatformType", "", "proceed", "", "apply", "(Ljava/lang/Boolean;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.c.a.m$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class d<T, R> implements Function<T, ObservableSource<? extends R>> {
            final /* synthetic */ Object a;

            d(Object obj) {
                this.a = obj;
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final Observable<T> a(Boolean bool) {
                l.d(bool, "proceed");
                if (bool.booleanValue()) {
                    return Observable.just(this.a);
                }
                return Observable.empty();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Event.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/live/datacontext/EventMember$InterceptorSet$InterceptorData;", "", "obj", "isAsync", "", "(Ljava/lang/Object;Z)V", "()Z", "getObj", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "datacontext_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.c.a.m$a$a, reason: collision with other inner class name and from toString */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final /* data */ class InterceptorData {

            /* renamed from: a, reason: from toString */
            private final Object obj;

            /* renamed from: b, reason: from toString */
            private final boolean isAsync;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!ZeusTransformUtils.instanceOf(other, InterceptorData.class)) {
                    return false;
                }
                InterceptorData interceptorData = (InterceptorData) ZeusTransformUtils.preCheckCast(other, InterceptorData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return l.a(this.obj, interceptorData.obj) && this.isAsync == interceptorData.isAsync;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public int hashCode() {
                Object obj = this.obj;
                int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
                boolean z = this.isAsync;
                int i = z;
                if (z != 0) {
                    i = 1;
                }
                return hashCode + i;
            }

            public String toString() {
                return "InterceptorData(obj=" + this.obj + ", isAsync=" + this.isAsync + ")";
            }

            public InterceptorData(Object obj, boolean z) {
                l.d(obj, "obj");
                this.obj = obj;
                this.isAsync = z;
            }

            /* renamed from: a, reason: from getter */
            public final Object getObj() {
                return this.obj;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getIsAsync() {
                return this.isAsync;
            }
        }

        /* renamed from: isDisposed, reason: from getter */
        public boolean getB() {
            return this.b;
        }

        public void dispose() {
            this.a.clear();
            this.b = true;
        }

        @Override // com.bytedance.live.datacontext.IInterceptorSet
        public void a(Function1<? super T, Boolean> function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(function12, "interceptor");
            if (this.b) {
                return;
            }
            this.a.addLast(new InterceptorData(function12, false));
        }

        @Override // com.bytedance.live.datacontext.IInterceptorSet
        public void b(Function1<? super T, ?> function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(function12, "interceptor");
            if (this.b) {
                return;
            }
            Iterator<InterceptorData> descendingIterator = this.a.descendingIterator();
            while (descendingIterator.hasNext()) {
                if (((InterceptorData) ZeusTransformUtils.preCheckCast(descendingIterator.next(), InterceptorData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getObj() == function12) {
                    descendingIterator.remove();
                    return;
                }
            }
        }

        public final Observable<T> a(T t) {
            Object preCheckCast;
            if (this.a.isEmpty()) {
                Observable<T> just = Observable.just(t);
                l.b(just, "Observable.just(event)");
                return just;
            }
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                InterceptorData interceptorData = (InterceptorData) ZeusTransformUtils.preCheckCast(it.next(), InterceptorData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (interceptorData.getIsAsync()) {
                    Object obj = interceptorData.getObj();
                    if (obj == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.live.datacontext.AsyncInterceptor<T> /* = (T) -> io.reactivex.Single<kotlin.Boolean> */");
                    }
                    preCheckCast = ZeusTransformUtils.preCheckCast(aa.b(obj, 1), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                } else {
                    preCheckCast = ZeusTransformUtils.preCheckCast(new e(interceptorData), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                collection.add((Function1) preCheckCast);
            }
            Observable<T> flatMapObservable = Observable.fromIterable((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).concatMap((Function) ZeusTransformUtils.preCheckCast(new b(t), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 2).onErrorReturnItem(false).all((Predicate) ZeusTransformUtils.preCheckCast(c.a, Predicate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).flatMapObservable((Function) ZeusTransformUtils.preCheckCast(new d(t), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            l.b(flatMapObservable, "Observable.fromIterable(…      }\n                }");
            return flatMapObservable;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Event.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0004\"\b\b\u0001\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "Lio/reactivex/Single;", "", "kotlin.jvm.PlatformType", "T", "", "e", "invoke", "(Ljava/lang/Object;)Lio/reactivex/Single;"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.c.a.m$a$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class e extends m implements Function1<T, Single<Boolean>> {
            final /* synthetic */ InterceptorData a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(InterceptorData interceptorData) {
                super(1);
                this.a = interceptorData;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Single<Boolean> invoke(T t) {
                Object obj = this.a.getObj();
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.live.datacontext.SyncInterceptor<T> /* = (T) -> kotlin.Boolean */");
                }
                Single<Boolean> just = Single.just(((Function1) ZeusTransformUtils.preCheckCast(aa.b(obj, 1), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invoke(t));
                l.b(just, "Single.just((it.obj as SyncInterceptor<T>)(e))");
                return just;
            }
        }
    }
}
