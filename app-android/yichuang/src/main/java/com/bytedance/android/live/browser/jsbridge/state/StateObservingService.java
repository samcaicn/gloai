package com.bytedance.android.live.browser.jsbridge.state;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.observable.CurrentUserState;
import com.bytedance.android.live.browser.jsbridge.state.observable.TargetFollowState;
import com.bytedance.android.live.browser.jsbridge.state.p001b.AdLogState;
import com.bytedance.android.live.browser.jsbridge.state.p001b.LogState;
import com.bytedance.android.live.browser.jsbridge.state.p001b.NetworkState;
import com.bytedance.android.live.browser.jsbridge.state.p001b.SettingState;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;

/* compiled from: StateObservingService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0006H\u0007J\u001a\u0010\f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0011J\u001a\u0010\u0012\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService;", "()V", "_states", "", "", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseState;", "states", "", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IState;", "getStates", "()Ljava/util/Map;", "register", "Lio/reactivex/Observable;", "", "T", "state", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseStaticState;", "unregister", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StateObservingService implements IStateObservingService {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, BaseState<?>> f2705a = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateObservingService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "it", "Lio/reactivex/disposables/Disposable;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<Disposable> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseState f2707b;

        a(BaseState baseState) {
            this.f2707b = baseState;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Disposable) ZeusTransformUtils.preCheckCast(obj, Disposable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Disposable disposable) {
            StateObservingService.this.f2705a.put(this.f2707b.a(), this.f2707b);
        }
    }

    public StateObservingService() {
        com.bytedance.ies.sdk.widgets.a aVar = null;
        a((BaseState) ZeusTransformUtils.preCheckCast(new CurrentUserState(aVar, 1, aVar), BaseState.class, "com.byted.broadcast.lite")).subscribe();
        a((BaseStaticState) ZeusTransformUtils.preCheckCast(new NetworkState(), BaseStaticState.class, "com.byted.broadcast.lite"));
        a((BaseStaticState) ZeusTransformUtils.preCheckCast(new LogState(), BaseStaticState.class, "com.byted.broadcast.lite"));
        a((BaseStaticState) ZeusTransformUtils.preCheckCast(new AdLogState(), BaseStaticState.class, "com.byted.broadcast.lite"));
        a((BaseState) ZeusTransformUtils.preCheckCast(new TargetFollowState(), BaseState.class, "com.byted.broadcast.lite")).subscribe();
        a((BaseStaticState) ZeusTransformUtils.preCheckCast(new SettingState(), BaseStaticState.class, "com.byted.broadcast.lite"));
    }

    public Map<String, IStateObservingService.b> a() {
        return this.f2705a;
    }

    public final <T> void a(BaseStaticState<T> baseStaticState) {
        l.d(baseStaticState, "state");
        this.f2705a.put(baseStaticState.a(), baseStaticState);
    }

    public final synchronized <T> Observable<ab> a(BaseState<T> baseState) {
        Observable<ab> doOnDispose;
        l.d(baseState, "state");
        doOnDispose = Observable.empty().doOnSubscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(baseState), Consumer.class, "com.byted.broadcast.lite")).doOnDispose((Action) ZeusTransformUtils.preCheckCast(new b(baseState), Action.class, "com.byted.broadcast.lite"));
        l.b(doOnDispose, "Observable.empty<Unit>()…ster(state)\n            }");
        return doOnDispose;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateObservingService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Action {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseState f2709b;

        b(BaseState baseState) {
            this.f2709b = baseState;
        }

        public final void run() {
            BaseState baseState = this.f2709b;
            if (!ZeusTransformUtils.instanceOf(baseState, BaseObservableState.class)) {
                baseState = null;
            }
            BaseObservableState baseObservableState = (BaseObservableState) ZeusTransformUtils.preCheckCast(baseState, BaseObservableState.class, "com.byted.broadcast.lite");
            if (baseObservableState != null) {
                baseObservableState.b();
            }
            StateObservingService.this.b(this.f2709b);
        }
    }

    public final synchronized <T> void b(BaseState<T> baseState) {
        l.d(baseState, "state");
        if (l.a((BaseState) ZeusTransformUtils.preCheckCast(this.f2705a.get(baseState.a()), BaseState.class, "com.byted.broadcast.lite"), baseState)) {
            this.f2705a.remove(baseState.a());
        }
    }
}
