package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTermIndicatorUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent;
import com.bytedance.android.livesdkapi.sti.framework.ICommonTemplateFeature;
import com.bytedance.android.livesdkapi.sti.framework.ICustomIconTemplate;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.android.livesdkapi.sti.framework.IIconService;
import com.bytedance.android.livesdkapi.sti.framework.ITiltedIconTemplate;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplate;
import com.bytedance.android.livesdkapi.sti.framework.Instantiable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;

/* compiled from: IconServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\b\u0010B\u001a\u00020CH\u0016J\u001f\u0010D\u001a\u00020C2\b\u0010E\u001a\u0004\u0018\u00018\u00002\u0006\u0010F\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010GJ\b\u0010H\u001a\u00020CH\u0016J\u0010\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u000202H\u0002J)\u0010K\u001a\u0002HL\"\f\b\u0001\u0010L*\u00020\u0010*\u00020M2\f\u0010N\u001a\b\u0012\u0004\u0012\u0002HL0OH\u0016¢\u0006\u0002\u0010PJ\b\u0010Q\u001a\u00020CH\u0016J\u0018\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\tH\u0002J \u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\\H\u0016J\u0010\u0010^\u001a\u00020;2\u0006\u0010Y\u001a\u00020ZH\u0016J\u0016\u0010_\u001a\u00020C2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+J\b\u0010`\u001a\u000202H\u0016J\u0015\u0010a\u001a\u00020C2\u0006\u0010b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010cJ\u0006\u0010d\u001a\u00020CJ\u0006\u0010e\u001a\u00020CJ\u0010\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020hH\u0003J\b\u0010i\u001a\u00020CH\u0016JP\u0010j\u001a\u00020C2\u0006\u0010k\u001a\u00020\t2\b\u0010l\u001a\u0004\u0018\u00018\u00002\b\u0010m\u001a\u0004\u0018\u00010\t2%\u0010n\u001a!\u0012\u0013\u0012\u00110\t¢\u0006\f\bp\u0012\b\bq\u0012\u0004\b\b(r\u0012\u0006\u0012\u0004\u0018\u00010s\u0018\u00010oH\u0016¢\u0006\u0002\u0010tJ\f\u0010u\u001a\u000202*\u00020\u0004H\u0016J\f\u0010v\u001a\u000202*\u00020\u0004H\u0016J\f\u0010w\u001a\u000202*\u00020\u0004H\u0016J\f\u0010x\u001a\u000202*\u00020\u0004H\u0016R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00028\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@RX\u0096.¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001bR\u0016\u0010!\u001a\u0004\u0018\u00010\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010(\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001e\u0010,\u001a\u00020+2\u0006\u0010\u0013\u001a\u00020+@RX\u0096.¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/IconServiceImpl;", "STATE", "", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconService;", "Lio/reactivex/disposables/Disposable;", "model", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;", "(Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;)V", "_countDownMs", "", "Ljava/lang/Long;", "_countDownObservable", "Lio/reactivex/Observable;", "_currentState", "Ljava/lang/Object;", "_currentView", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "_onDisposed", "Lio/reactivex/subjects/CompletableSubject;", "<set-?>", "Landroid/content/Context;", "context", "getContext", "()Landroid/content/Context;", "countDownDisposable", "countDownMs", "getCountDownMs", "()Ljava/lang/Long;", "countDownObservable", "getCountDownObservable", "()Lio/reactivex/Observable;", "countDownSec", "getCountDownSec", "currentIcon", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "getCurrentIcon", "()Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "currentState", "getCurrentState", "()Ljava/lang/Object;", "currentView", "getCurrentView", "()Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "dataContext", "getDataContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "disposable", "Lio/reactivex/disposables/CompositeDisposable;", "isFirstStateApplied", "", "isInitialized", "getModel", "()Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel;", "onDisposed", "Lio/reactivex/Completable;", "getOnDisposed", "()Lio/reactivex/Completable;", "pendingEntryView", "Lcom/bytedance/android/livesdkapi/sti/framework/IIconModel$EntryView;", "rootView", "Landroid/widget/FrameLayout;", "shouldSuppressEntryAnimation", "stateDisposable", "stiManager", "Lcom/bytedance/android/livesdkapi/sti/IShortTermIndicatorManager;", "activateIcon", "", "applyStateInternal", "prevState", "curState", "(Ljava/lang/Object;Ljava/lang/Object;)V", "clearCountDown", "clearCountDownInternal", "clearLabel", "createIconTemplate", "T", "Lcom/bytedance/android/livesdkapi/sti/framework/Instantiable;", "templateClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "dispose", "getEntryViewAnimation", "Landroid/animation/Animator;", "target", "Landroid/view/View;", "displayDuration", "imageViewOf", "Landroid/widget/ImageView;", "resId", "", "widthDp", "", "heightDp", "inflateEntryView", "initialize", "isDisposed", "moveToState", "state", "(Ljava/lang/Object;)V", "onPause", "onResume", "onStiEvent", "event", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "performClick", "startCountDown", "milliseconds", "nextState", "interval", "transformer", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "sec", "", "(JLjava/lang/Object;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "bindModel", "bindState", "unbindModel", "unbindState", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class IconServiceImpl<STATE> implements IIconService<STATE>, Disposable {
    private Context a;
    private final CompletableSubject b;
    private final Completable c;
    private final CompositeDisposable d;
    private boolean e;
    private RoomContext f;
    private IShortTermIndicatorManager g;
    private FrameLayout h;
    private boolean i;
    private STATE j;
    private final CompositeDisposable k;
    private IconTemplate l;
    private IIconModel.EntryView m;
    private boolean n;
    private Disposable o;
    private Observable<Long> p;
    private Long q;
    private final IIconModel<STATE> r;

    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0015\u0010\u0004\u001a\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "STATE", "", "p1", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class a extends j implements Function1<ShortTermIndicatorEvent, ab> {
        a(IconServiceImpl iconServiceImpl) {
            super(1, iconServiceImpl);
        }

        public final String getName() {
            return "onStiEvent";
        }

        public final kotlin.c.d getOwner() {
            return x.b(IconServiceImpl.class);
        }

        public final String getSignature() {
            return "onStiEvent(Lcom/bytedance/android/livesdkapi/sti/ShortTermIndicatorEvent;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(obj, ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(ShortTermIndicatorEvent shortTermIndicatorEvent) {
            l.d(shortTermIndicatorEvent, "p1");
            ((IconServiceImpl) ZeusTransformUtils.preCheckCast(this.receiver, IconServiceImpl.class, "com.byted.broadcast.lite")).a(shortTermIndicatorEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "STATE", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function1<Animator, ab> {
        final /* synthetic */ IconServiceImpl a;
        final /* synthetic */ FrameLayout b;
        final /* synthetic */ IIconModel.EntryView c;
        final /* synthetic */ Disposable d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(IconServiceImpl iconServiceImpl, FrameLayout frameLayout, IIconModel.EntryView entryView, Disposable disposable) {
            super(1);
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            this.a = iconServiceImpl;
            this.b = frameLayout;
            this.c = entryView;
            this.d = disposable2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Animator animator) {
            l.d(animator, "it");
            this.b.removeView(this.c.getView());
            this.a.e().onEntryEvent(this.c, IIconModel.EntryEvent.End);
            this.a.unbindModel(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "STATE", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function1<Animator, ab> {
        final /* synthetic */ IconServiceImpl a;
        final /* synthetic */ boolean b;
        final /* synthetic */ FrameLayout c;
        final /* synthetic */ IconTemplate d;
        final /* synthetic */ Disposable e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(IconServiceImpl iconServiceImpl, boolean z, FrameLayout frameLayout, IconTemplate iconTemplate, Disposable disposable) {
            super(1);
            IconTemplate iconTemplate2 = (IconTemplate) ZeusTransformUtils.wrapperContextForParams(iconTemplate, IconTemplate.class, "com.byted.broadcast.lite");
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            this.a = iconServiceImpl;
            this.b = z;
            this.c = frameLayout;
            this.d = iconTemplate2;
            this.e = disposable2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Animator animator) {
            l.d(animator, "it");
            if (this.b) {
                this.c.removeView(this.d.getView());
            }
            this.a.unbindModel(this.e);
        }
    }

    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u000e\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "STATE", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<Long> {
        final /* synthetic */ IconServiceImpl a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ Object c;

        g(IconServiceImpl iconServiceImpl, Function1 function1, Object obj) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = iconServiceImpl;
            this.b = function12;
            this.c = obj;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Long l) {
            this.a.q = l;
            long b = kotlin.b_.a.b(((float) l.longValue()) / 1000);
            IconTemplate l2 = this.a.getL();
            if (ZeusTransformUtils.instanceOf(l2, ICommonTemplateFeature.class)) {
                ((ICommonTemplateFeature) ZeusTransformUtils.preCheckCast(l2, ICommonTemplateFeature.class, "com.byted.broadcast.lite")).setLabel((String) ZeusTransformUtils.preCheckCast(this.b.invoke(Long.valueOf(Math.max(b, 0L))), String.class, "com.byted.broadcast.lite"));
            }
            if (l != null && l.longValue() == 0) {
                Object obj = this.c;
                if (obj == null) {
                    this.a.a(true);
                } else {
                    this.a.moveToState(obj);
                }
            }
        }
    }

    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "STATE", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class h extends j implements Function0<ab> {
        h(PublishSubject publishSubject) {
            super(0, publishSubject);
        }

        public final String getName() {
            return "onComplete";
        }

        public final kotlin.c.d getOwner() {
            return x.b(PublishSubject.class);
        }

        public final String getSignature() {
            return "onComplete()V";
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            ((PublishSubject) ZeusTransformUtils.preCheckCast(this.receiver, PublishSubject.class, "com.byted.broadcast.lite")).onComplete();
        }
    }

    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\b\b\u0000\u0010\u0003*\u00020\u00042\u0015\u0010\u0005\u001a\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t¢\u0006\u0002\b\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "STATE", "", "p1", "", "Lkotlin/ParameterName;", "name", "p0", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class i extends j implements Function1<Long, String> {
        public static final i a = new i();

        i() {
            super(1);
        }

        public final String getName() {
            return "second2SimpleString";
        }

        public final kotlin.c.d getOwner() {
            return x.b(br.class);
        }

        public final String getSignature() {
            return "second2SimpleString(J)Ljava/lang/String;";
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).longValue());
        }

        public final String a(long j) {
            return br.a(j);
        }
    }

    public IconServiceImpl(IIconModel<STATE> iIconModel) {
        IIconModel<STATE> iIconModel2 = (IIconModel) ZeusTransformUtils.wrapperContextForParams(iIconModel, IIconModel.class, "com.byted.broadcast.lite");
        l.d(iIconModel2, "model");
        this.r = iIconModel2;
        CompletableSubject create = CompletableSubject.create();
        l.b(create, "CompletableSubject.create()");
        this.b = create;
        this.c = (Completable) ZeusTransformUtils.preCheckCast(create, Completable.class, "com.byted.broadcast.lite");
        this.d = new CompositeDisposable();
        this.j = (STATE) iIconModel2.getInitialState();
        this.k = new CompositeDisposable();
        Disposable disposed = Disposables.disposed();
        l.b(disposed, "Disposables.disposed()");
        this.o = disposed;
        Observable<Long> empty = Observable.empty();
        l.b(empty, "Observable.empty()");
        this.p = empty;
    }

    public final IIconModel<STATE> e() {
        return this.r;
    }

    public /* synthetic */ ViewModel getDataContext() {
        return (ViewModel) ZeusTransformUtils.preCheckCast(b(), ViewModel.class, "com.byted.broadcast.lite");
    }

    public Context getContext() {
        Context context = this.a;
        if (context == null) {
            l.c("context");
        }
        return context;
    }

    /* renamed from: a, reason: from getter */
    public final Completable getC() {
        return this.c;
    }

    public RoomContext b() {
        RoomContext roomContext = this.f;
        if (roomContext == null) {
            l.c("dataContext");
        }
        return roomContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[EDGE_INSN: B:17:0x0053->B:18:0x0053 BREAK  A[LOOP:0: B:5:0x001b->B:21:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[LOOP:0: B:5:0x001b->B:21:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.livesdkapi.sti.ShortTermIcon f() {
        /*
            r6 = this;
            com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager r0 = r6.g
            if (r0 != 0) goto L9
            java.lang.String r1 = "stiManager"
            kotlin.jvm.internal.l.c(r1)
        L9:
            java.util.List r0 = r0.getIcons()
            java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L52
            java.lang.Object r1 = r0.next()
            java.lang.Class<com.bytedance.android.livesdkapi.sti.ShortTermIcon> r3 = com.bytedance.android.livesdkapi.sti.ShortTermIcon.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
            com.bytedance.android.livesdkapi.sti.ShortTermIcon r3 = (com.bytedance.android.livesdkapi.sti.ShortTermIcon) r3
            int r4 = r3.getTypeId()
            com.bytedance.android.livesdkapi.sti.framework.IIconModel<STATE> r5 = r6.r
            int r5 = r5.getTypeId()
            if (r4 != r5) goto L4e
            android.view.View r3 = r3.getView()
            android.widget.FrameLayout r4 = r6.h
            if (r4 != 0) goto L46
            java.lang.String r5 = "rootView"
            kotlin.jvm.internal.l.c(r5)
        L46:
            boolean r3 = kotlin.jvm.internal.l.a(r3, r4)
            if (r3 == 0) goto L4e
            r3 = 1
            goto L4f
        L4e:
            r3 = 0
        L4f:
            if (r3 == 0) goto L1b
            goto L53
        L52:
            r1 = 0
        L53:
            java.lang.Class<com.bytedance.android.livesdkapi.sti.ShortTermIcon> r0 = com.bytedance.android.livesdkapi.sti.ShortTermIcon.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r0, r2)
            com.bytedance.android.livesdkapi.sti.ShortTermIcon r0 = (com.bytedance.android.livesdkapi.sti.ShortTermIcon) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl.f():com.bytedance.android.livesdkapi.sti.ShortTermIcon");
    }

    public STATE getCurrentState() {
        return this.j;
    }

    /* renamed from: getCurrentView, reason: from getter */
    public IconTemplate getL() {
        return this.l;
    }

    public final void a(Context context, RoomContext roomContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(roomContext, "dataContext");
        if (isDisposed()) {
            return;
        }
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = roomContext;
        IShortTermIndicatorManager iShortTermIndicatorManager = (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(roomContext.k().c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        if (iShortTermIndicatorManager != null) {
            this.g = iShortTermIndicatorManager;
            if (iShortTermIndicatorManager == null) {
                l.c("stiManager");
            }
            Disposable subscribe = iShortTermIndicatorManager.getNotification().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.e((Function1) ZeusTransformUtils.preCheckCast(new a((IconServiceImpl) ZeusTransformUtils.preCheckCast(this, IconServiceImpl.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"));
            l.b(subscribe, "stiManager.getNotificati…).subscribe(::onStiEvent)");
            bindModel(subscribe);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.h = frameLayout;
            if (frameLayout == null) {
                l.c("rootView");
            }
            frameLayout.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new ViewGroup.MarginLayoutParams(this.r.getIconWidth(), this.r.getIconHeight()), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout frameLayout2 = this.h;
            if (frameLayout2 == null) {
                l.c("rootView");
            }
            frameLayout2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            this.e = true;
            this.r.onCreate((IIconService) ZeusTransformUtils.preCheckCast(this, IIconService.class, "com.byted.broadcast.lite"));
            if (this.i) {
                return;
            }
            a((Object) null, this.j);
        }
    }

    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u000e\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "STATE", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IconServiceImpl.this.performClick();
        }
    }

    public void dispose() {
        ShortTermIcon f2;
        if (this.e && !isDisposed()) {
            this.r.onDestroy();
        }
        if (this.e && (f2 = f()) != null) {
            IShortTermIndicatorManager iShortTermIndicatorManager = this.g;
            if (iShortTermIndicatorManager == null) {
                l.c("stiManager");
            }
            iShortTermIndicatorManager.remove(f2);
        }
        a(false);
        this.k.dispose();
        this.d.dispose();
        this.b.onComplete();
    }

    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    public boolean bindModel(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "$this$bindModel");
        return this.d.add(disposable2);
    }

    public boolean bindState(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "$this$bindState");
        return this.k.add(disposable2);
    }

    public boolean unbindModel(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "$this$unbindModel");
        return this.d.delete(disposable2);
    }

    public boolean unbindState(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        l.d(disposable2, "$this$unbindState");
        return this.k.delete(disposable2);
    }

    private final void a(STATE state, STATE state2) {
        if (isDisposed()) {
            return;
        }
        IconTemplate iconTemplate = this.l;
        ShortTermIcon f2 = f();
        IconTemplate viewForState = this.r.getViewForState(state2);
        ShortTermIcon shortTermIcon = (ShortTermIcon) ZeusTransformUtils.preCheckCast((Object) null, ShortTermIcon.class, "com.byted.broadcast.lite");
        this.n = ShortTermIndicatorUtils.b.a(((Number) ZeusTransformUtils.preCheckCast(b().C().c(), Number.class, "com.byted.broadcast.lite")).longValue(), String.valueOf(this.r.getTypeId()), ((Boolean) ZeusTransformUtils.preCheckCast(b().c().a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        if (viewForState != null) {
            IIconModel.EntryView entryViewForState = this.m == null ? this.r.getEntryViewForState(state2, state) : null;
            if (entryViewForState == null) {
                int typeId = this.r.getTypeId();
                FrameLayout frameLayout = this.h;
                if (frameLayout == null) {
                    l.c("rootView");
                }
                shortTermIcon = new ShortTermIcon(typeId, (View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite"), 0L, (String) null, 8, (kotlin.jvm.internal.g) null);
            } else {
                this.m = entryViewForState;
                if (this.n) {
                    int typeId2 = this.r.getTypeId();
                    FrameLayout frameLayout2 = this.h;
                    if (frameLayout2 == null) {
                        l.c("rootView");
                    }
                    shortTermIcon = new ShortTermIcon(typeId2, (View) ZeusTransformUtils.preCheckCast(frameLayout2, View.class, "com.byted.broadcast.lite"), 0L, (String) null, 8, (kotlin.jvm.internal.g) null);
                } else {
                    long displayDuration = entryViewForState.getDisplayDuration() + 300 + 700;
                    int typeId3 = this.r.getTypeId();
                    FrameLayout frameLayout3 = this.h;
                    if (frameLayout3 == null) {
                        l.c("rootView");
                    }
                    shortTermIcon = new ShortTermIcon(typeId3, (View) ZeusTransformUtils.preCheckCast(frameLayout3, View.class, "com.byted.broadcast.lite"), displayDuration, (String) null, 8, (kotlin.jvm.internal.g) null);
                }
            }
        }
        if (!l.a(viewForState, iconTemplate)) {
            if (iconTemplate != null) {
                FrameLayout frameLayout4 = this.h;
                if (frameLayout4 == null) {
                    l.c("rootView");
                }
                frameLayout4.removeView(iconTemplate.getView());
            }
            if (viewForState != null) {
                FrameLayout frameLayout5 = this.h;
                if (frameLayout5 == null) {
                    l.c("rootView");
                }
                frameLayout5.addView(viewForState.getView());
            }
        }
        this.l = viewForState;
        if ((f2 == null) ^ (shortTermIcon == null)) {
            if (f2 != null) {
                IShortTermIndicatorManager iShortTermIndicatorManager = this.g;
                if (iShortTermIndicatorManager == null) {
                    l.c("stiManager");
                }
                iShortTermIndicatorManager.remove(f2);
            }
            if (shortTermIcon != null) {
                IShortTermIndicatorManager iShortTermIndicatorManager2 = this.g;
                if (iShortTermIndicatorManager2 == null) {
                    l.c("stiManager");
                }
                iShortTermIndicatorManager2.add(shortTermIcon);
            }
        }
        this.r.applyState(state, state2, viewForState);
        this.i = true;
    }

    public void moveToState(STATE state) {
        l.d(state, "state");
        a(false);
        STATE state2 = this.j;
        this.j = state;
        this.k.clear();
        a(state2, state);
    }

    public void activateIcon() {
        ShortTermIcon f2 = f();
        if (f2 != null) {
            IShortTermIndicatorManager iShortTermIndicatorManager = this.g;
            if (iShortTermIndicatorManager == null) {
                l.c("stiManager");
            }
            iShortTermIndicatorManager.activate(f2);
        }
    }

    public void performClick() {
        ShortTermIcon f2 = f();
        if (f2 != null) {
            IShortTermIndicatorManager iShortTermIndicatorManager = this.g;
            if (iShortTermIndicatorManager == null) {
                l.c("stiManager");
            }
            ShortTermIndicatorUtils.b(f2, iShortTermIndicatorManager.indexOf(f2));
        }
        this.r.onClick();
    }

    public ImageView imageViewOf(int resId, float widthDp, float heightDp) {
        AppCompatImageView appCompatImageView = new AppCompatImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        appCompatImageView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(ay.b(widthDp), ay.b(heightDp)), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        appCompatImageView.setImageResource(resId);
        return (ImageView) ZeusTransformUtils.preCheckCast(appCompatImageView, ImageView.class, "com.byted.broadcast.lite");
    }

    public IIconModel.EntryView inflateEntryView(int resId) {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), resId, (ViewGroup) ZeusTransformUtils.preCheckCast((FrameLayout) ZeusTransformUtils.preCheckCast(b().g().a(), FrameLayout.class, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(cont…(resId, animLayer, false)");
        return new IIconModel.EntryView(inflate, 0L, false, 6, (kotlin.jvm.internal.g) null);
    }

    public <T extends IconTemplate & Instantiable> T createIconTemplate(Class<T> templateClass) {
        l.d(templateClass, "templateClass");
        if (templateClass.isAssignableFrom(ICustomIconTemplate.class)) {
            return (T) ((IconTemplate) ZeusTransformUtils.preCheckCast(new CustomIconTemplate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, 0, 6, null), IconTemplate.class, "com.byted.broadcast.lite"));
        }
        if (templateClass.isAssignableFrom(ITiltedIconTemplate.class)) {
            return (T) ((IconTemplate) ZeusTransformUtils.preCheckCast(new TiltedIconTemplate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, 0, 6, null), IconTemplate.class, "com.byted.broadcast.lite"));
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("templateClass " + templateClass + " is not supported"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public Observable<Long> getCountDownObservable() {
        return this.p;
    }

    /* renamed from: getCountDownMs, reason: from getter */
    public Long getQ() {
        return this.q;
    }

    public Long getCountDownSec() {
        Long q = getQ();
        if (q != null) {
            return Long.valueOf(kotlin.b_.a.b(((float) ((Number) ZeusTransformUtils.preCheckCast(q, Number.class, "com.byted.broadcast.lite")).longValue()) / 1000));
        }
        return null;
    }

    public void startCountDown(long milliseconds, STATE nextState, Long interval, Function1<? super Long, String> transformer) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(transformer, Function1.class, "com.byted.broadcast.lite");
        long longValue = interval != null ? interval.longValue() : 500L;
        if (function1 == null) {
            function1 = (Function1) ZeusTransformUtils.preCheckCast(i.a, Function1.class, "com.byted.broadcast.lite");
        }
        a(false);
        PublishSubject create = PublishSubject.create();
        l.b(create, "PublishSubject.create<Long>()");
        com.bytedance.android.live.core.rxutils.e eVar = new com.bytedance.android.live.core.rxutils.e((Observer) ZeusTransformUtils.preCheckCast(create, Observer.class, "com.byted.broadcast.lite"), (Function0) ZeusTransformUtils.preCheckCast(new h(create), Function0.class, "com.byted.broadcast.lite"));
        bindState((Disposable) ZeusTransformUtils.preCheckCast(eVar, Disposable.class, "com.byted.broadcast.lite"));
        this.o = (Disposable) ZeusTransformUtils.preCheckCast(eVar, Disposable.class, "com.byted.broadcast.lite");
        Disposable subscribe = create.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(this, function1, nextState), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "subject.subscribe {\n    …}\n            }\n        }");
        bindModel(subscribe);
        this.q = Long.valueOf(milliseconds);
        k.a(milliseconds, longValue).observeOn(AndroidSchedulers.mainThread()).subscribe((Observer) ZeusTransformUtils.preCheckCast(eVar, Observer.class, "com.byted.broadcast.lite"));
        this.p = (Observable) ZeusTransformUtils.preCheckCast(create, Observable.class, "com.byted.broadcast.lite");
    }

    public void clearCountDown() {
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        this.o.dispose();
        Disposable disposed = Disposables.disposed();
        l.b(disposed, "Disposables.disposed()");
        this.o = disposed;
        Observable<Long> empty = Observable.empty();
        l.b(empty, "Observable.empty()");
        this.p = empty;
        this.q = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, "com.byted.broadcast.lite");
        if (z) {
            IconTemplate l = getL();
            if (ZeusTransformUtils.instanceOf(l, ICommonTemplateFeature.class)) {
                ((ICommonTemplateFeature) ZeusTransformUtils.preCheckCast(l, ICommonTemplateFeature.class, "com.byted.broadcast.lite")).setLabel((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ShortTermIndicatorEvent shortTermIndicatorEvent) {
        IIconModel.EntryView entryView;
        if (!l.a(shortTermIndicatorEvent.getIcon(), f())) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(shortTermIndicatorEvent, ShortTermIndicatorEvent.InsertionStarted.class)) {
            if (this.n) {
                return;
            }
            IconTemplate iconTemplate = this.l;
            IIconModel.EntryView entryView2 = this.m;
            if (iconTemplate == null || entryView2 == null) {
                return;
            }
            this.m = (IIconModel.EntryView) ZeusTransformUtils.preCheckCast((Object) null, IIconModel.EntryView.class, "com.byted.broadcast.lite");
            ViewParent parent = entryView2.getView().getParent();
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, ViewGroup.class) ? parent : null, ViewGroup.class, "com.byted.broadcast.lite");
            if (viewGroup != null) {
                viewGroup.removeView(entryView2.getView());
            }
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(b().g().a(), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                int b2 = ay.b(12);
                int b3 = ay.b(60);
                int[] iArr = {0, 0};
                frameLayout.getLocationOnScreen(iArr);
                ae.a(frameLayout, entryView2.getView(), (Integer) null, (Integer) null, Integer.valueOf(b2 - iArr[0]), Integer.valueOf((((ShortTermIndicatorEvent.InsertionStarted) ZeusTransformUtils.preCheckCast(shortTermIndicatorEvent, ShortTermIndicatorEvent.InsertionStarted.class, "com.byted.broadcast.lite")).getFinalPositionOnScreen().top + b3) - iArr[1]), (Integer) null, (Integer) null, (Integer) null, 230, (Object) null);
                this.r.onEntryEvent(entryView2, IIconModel.EntryEvent.Start);
                Animator a2 = a(entryView2.getView(), entryView2.getDisplayDuration());
                Disposable fromAction = Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new e(a2), Action.class, "com.byted.broadcast.lite"));
                l.b(fromAction, "Disposables.fromAction { entryAnim.end() }");
                bindModel(fromAction);
                com.bytedance.android.live.core.utils.c_.b(a2, (Function1) ZeusTransformUtils.preCheckCast(new c(this, frameLayout, entryView2, fromAction), Function1.class, "com.byted.broadcast.lite")).start();
                boolean z = iconTemplate.getView().getParent() == null;
                if (z) {
                    ae.a(frameLayout, iconTemplate.getView(), (Integer) null, (Integer) null, Integer.valueOf(((ShortTermIndicatorEvent.InsertionStarted) ZeusTransformUtils.preCheckCast(shortTermIndicatorEvent, ShortTermIndicatorEvent.InsertionStarted.class, "com.byted.broadcast.lite")).getFinalPositionOnScreen().left - iArr[0]), Integer.valueOf(((ShortTermIndicatorEvent.InsertionStarted) ZeusTransformUtils.preCheckCast(shortTermIndicatorEvent, ShortTermIndicatorEvent.InsertionStarted.class, "com.byted.broadcast.lite")).getFinalPositionOnScreen().top - iArr[1]), (Integer) null, (Integer) null, 51, 102, (Object) null);
                }
                Animator entryAnimation = iconTemplate.getEntryAnimation(entryView2.getDisplayDuration() + 300);
                Disposable fromAction2 = Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new f(entryAnimation), Action.class, "com.byted.broadcast.lite"));
                l.b(fromAction2, "Disposables.fromAction { iconAnim.end() }");
                bindModel(fromAction2);
                com.bytedance.android.live.core.utils.c_.b(entryAnimation, (Function1) ZeusTransformUtils.preCheckCast(new d(this, z, frameLayout, iconTemplate, fromAction2), Function1.class, "com.byted.broadcast.lite"));
                entryAnimation.start();
                return;
            }
            return;
        }
        if (!ZeusTransformUtils.instanceOf(shortTermIndicatorEvent, ShortTermIndicatorEvent.Added.class) || (entryView = this.m) == null) {
            return;
        }
        this.m = (IIconModel.EntryView) ZeusTransformUtils.preCheckCast((Object) null, IIconModel.EntryView.class, "com.byted.broadcast.lite");
        this.r.onEntryEvent(entryView, IIconModel.EntryEvent.Skip);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "STATE", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements Action {
        final /* synthetic */ Animator a;

        e(Animator animator) {
            this.a = animator;
        }

        public final void run() {
            this.a.end();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IconServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "STATE", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Action {
        final /* synthetic */ Animator a;

        f(Animator animator) {
            this.a = animator;
        }

        public final void run() {
            this.a.end();
        }
    }

    private final Animator a(View view, long j) {
        float a2 = ay.a(-24);
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, ae.a(view)), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), 0, ae.b(view)));
        int measuredWidth = view.getMeasuredWidth();
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", a2 - measuredWidth, 0.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        AnimatorSet a3 = com.bytedance.android.live.core.utils.c_.a(view, new float[]{1.0f, 1.05f, 0.0f});
        a3.setStartDelay(j + 300);
        a3.setDuration(250L);
        a3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(a3, Animator.class, "com.byted.broadcast.lite"));
        return (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
    }

    public final void c() {
        this.r.onResume();
    }

    public final void d() {
        this.r.onPause();
    }
}
