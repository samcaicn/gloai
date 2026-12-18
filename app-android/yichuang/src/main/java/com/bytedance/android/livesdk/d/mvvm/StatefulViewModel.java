package com.bytedance.android.livesdk.d.mvvm;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ViewModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0002\u0010\u0006J\r\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\nJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016R&\u0010\b\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u0001@DX\u0084\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00018\u00018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/arch/mvvm/StatefulViewModel;", "D", "S", "Lcom/bytedance/android/livesdk/arch/mvvm/AbsViewModel;", "Lcom/bytedance/android/livesdk/arch/data/IDataModel;", "initialState", "(Ljava/lang/Object;)V", "value", "currentState", "getCurrentState", "()Ljava/lang/Object;", "setCurrentState", "Ljava/lang/Object;", "stateChangedSubject", "Lio/reactivex/subjects/BehaviorSubject;", "kotlin.jvm.PlatformType", "tag", "", "getTag", "()Ljava/lang/String;", "state", "stateChanged", "Lio/reactivex/Observable;", "subscribe", "Lio/reactivex/disposables/Disposable;", "view", "Lcom/bytedance/android/livesdk/arch/mvvm/IView;", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.d.a_.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class StatefulViewModel<D, S> extends AbsViewModel<D> {
    private S a;
    private BehaviorSubject<S> b;

    public StatefulViewModel(S s) {
        this.a = s;
        BehaviorSubject<S> createDefault = BehaviorSubject.createDefault(s);
        l.b(createDefault, "BehaviorSubject.createDefault(initialState)");
        this.b = createDefault;
    }

    public final S b() {
        return this.a;
    }

    public final void a(S s) {
        this.a = s;
        this.b.onNext(s);
    }

    public S c() {
        return this.a;
    }

    public Observable<S> d() {
        return (Observable) ZeusTransformUtils.preCheckCast(this.b, Observable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ViewModels.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0003H\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "D", "S", "it", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.d.a_.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<S> {
        final /* synthetic */ StatefulViewModel a;
        final /* synthetic */ IView b;

        a(StatefulViewModel statefulViewModel, IView iView) {
            IView iView2 = (IView) ZeusTransformUtils.wrapperContextForParams(iView, IView.class, "com.byted.broadcast.lite");
            this.a = statefulViewModel;
            this.b = iView2;
        }

        public final void accept(S s) {
            this.b.a(this.a.a());
        }
    }

    public Disposable a(IView<D> iView) {
        IView iView2 = (IView) ZeusTransformUtils.wrapperContextForParams(iView, IView.class, "com.byted.broadcast.lite");
        l.d(iView2, "view");
        Disposable subscribe = this.b.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(this, iView2), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "stateChangedSubject.subs…ibe { view.render(data) }");
        return subscribe;
    }
}
