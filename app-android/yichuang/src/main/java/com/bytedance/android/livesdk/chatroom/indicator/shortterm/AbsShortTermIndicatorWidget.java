package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.Plan;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.d.mvvm.ISubscriberHelper;
import com.bytedance.android.livesdk.d.mvvm.IView;
import com.bytedance.android.livesdk.d.mvvm.SubscriberHelper;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.ShortTermIcon;
import com.bytedance.android.livesdkapi.sti.ShortTermIndicatorEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.CompletableSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ai;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: AbsShortTermIndicatorWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u00020\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0006J\u0011\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0096\u0001J\u0011\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0096\u0001J\t\u0010(\u001a\u00020$H\u0096\u0001J\t\u0010)\u001a\u00020$H\u0096\u0001J\b\u0010*\u001a\u00020$H\u0002J\u001e\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0.H\u0002J\u001c\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00032\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0003H&J$\u00103\u001a\u00020$2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u00106\u001a\u00020$2\u0006\u00107\u001a\u000202H\u0004J \u00108\u001a\u00020$2\u0006\u00107\u001a\u0002022\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH&J\u001f\u0010;\u001a\u00020$2\u0010\u0010<\u001a\f\u0012\u0006\b\u0001\u0012\u00020>\u0018\u00010=H\u0017¢\u0006\u0002\u0010?J\u001f\u0010@\u001a\u00020$2\u0010\u0010<\u001a\f\u0012\u0006\b\u0001\u0012\u00020>\u0018\u00010=H\u0016¢\u0006\u0002\u0010?J\b\u0010A\u001a\u00020$H\u0016J\u001e\u0010B\u001a\u00020$2\u0006\u0010,\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0.H&J\u0016\u0010C\u001a\u00020$2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\b\u0010E\u001a\u00020FH\u0014J\r\u0010G\u001a\u00020$*\u00020&H\u0096\u0001J\r\u0010H\u001a\u00020$*\u00020&H\u0096\u0001R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006I"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/AbsShortTermIndicatorWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomRecyclableWidget;", "Lcom/bytedance/android/livesdk/arch/mvvm/IView;", "", "Lcom/bytedance/android/livesdkapi/sti/ShortTermIcon;", "Lcom/bytedance/android/livesdk/arch/mvvm/ISubscriberHelper;", "()V", "currentPlan", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/Plan;", "defaultIconSize", "", "executionQueue", "Ljava/util/Queue;", "getExecutionQueue", "()Ljava/util/Queue;", "iconLayout", "Landroid/widget/FrameLayout;", "getIconLayout", "()Landroid/widget/FrameLayout;", "setIconLayout", "(Landroid/widget/FrameLayout;)V", "iconSpacing", "getIconSpacing", "()I", "setIconSpacing", "(I)V", "lastTik", "", "latestState", "manager", "Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/ShortTermIndicatorManager;", "tag", "", "getTag", "()Ljava/lang/String;", "addLifetimeTasks", "", "d", "Lio/reactivex/disposables/Disposable;", "addStateTasks", "clearLifetimeTasks", "clearStateTasks", "execute", "executePlan", "plan", "finish", "Lkotlin/Function0;", "layout", "Landroid/graphics/Rect;", "views", "Landroid/view/View;", "makePlan", "oldState", "newState", "measure", "view", "moveTo", "x", "y", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "processPlan", "render", "data", "rightAligned", "", "bindLifetime", "bindState", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsShortTermIndicatorWidget extends RoomRecyclableWidget implements ISubscriberHelper, IView<List<? extends ShortTermIcon>> {
    protected FrameLayout a;
    private ShortTermIndicatorManager b;
    private Plan d;
    private int f;
    private int g;
    private long i;
    private final /* synthetic */ SubscriberHelper j = new SubscriberHelper();
    private final Queue<Plan> c = (Queue) ZeusTransformUtils.preCheckCast(new LinkedList(), Queue.class, "com.byted.broadcast.lite");
    private List<ShortTermIcon> e = s.a();

    public abstract void a(View view, int i2, int i3);

    public abstract void a(Plan plan, Function0<ab> function0);

    @Override // com.bytedance.android.livesdk.d.mvvm.ISubscriberHelper
    public void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(disposable2, "d");
        this.j.a(disposable2);
    }

    public abstract void a(List<ShortTermIcon> list, List<ShortTermIcon> list2);

    public abstract String b();

    public abstract List<Rect> b(List<? extends View> list);

    public void b(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(disposable2, "$this$bindLifetime");
        this.j.b(disposable2);
    }

    public boolean f() {
        return false;
    }

    public void j() {
        this.j.a();
    }

    public void k() {
        this.j.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function0<ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            AbsShortTermIndicatorWidget.this.d = (Plan) ZeusTransformUtils.preCheckCast((Object) null, Plan.class, "com.byted.broadcast.lite");
            AbsShortTermIndicatorWidget.this.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Long> {
        final /* synthetic */ Function0 a;

        b(Function0 function0) {
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            this.a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function1<Animator, ab> {
        final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Function0 function0) {
            super(1);
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Animator animator) {
            kotlin.jvm.internal.l.d(animator, "it");
            this.a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/Animator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends m implements Function1<Animator, ab> {
        final /* synthetic */ AbsShortTermIndicatorWidget a;
        final /* synthetic */ View b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(AbsShortTermIndicatorWidget absShortTermIndicatorWidget, View view, Function0 function0) {
            super(1);
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = absShortTermIndicatorWidget;
            this.b = view;
            this.c = function02;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Animator) ZeusTransformUtils.preCheckCast(obj, Animator.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Animator animator) {
            kotlin.jvm.internal.l.d(animator, "it");
            this.a.c().removeView(this.b);
            this.c.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Long> {
        final /* synthetic */ Function0 a;

        h(Function0 function0) {
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            this.a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* synthetic */ class j extends kotlin.jvm.internal.j implements Function0<ab> {
        j(CompletableSubject completableSubject) {
            super(0, completableSubject);
        }

        public final String getName() {
            return "onComplete";
        }

        public final kotlin.c.d getOwner() {
            return x.b(CompletableSubject.class);
        }

        public final String getSignature() {
            return "onComplete()V";
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            ((CompletableSubject) ZeusTransformUtils.preCheckCast(this.receiver, CompletableSubject.class, "com.byted.broadcast.lite")).onComplete();
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<Boolean> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            View view = AbsShortTermIndicatorWidget.this.contentView;
            if (view != null) {
                kotlin.jvm.internal.l.b(bool, "it");
                view.setVisibility(bool.booleanValue() ? 4 : 0);
            }
        }
    }

    public static final /* synthetic */ void a(AbsShortTermIndicatorWidget absShortTermIndicatorWidget, List list) {
        absShortTermIndicatorWidget.e = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.d.mvvm.IView
    public /* synthetic */ void a(List<? extends ShortTermIcon> list) {
        a2((List<ShortTermIcon>) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"));
    }

    public final FrameLayout c() {
        FrameLayout frameLayout = this.a;
        if (frameLayout == null) {
            kotlin.jvm.internal.l.c("iconLayout");
        }
        return frameLayout;
    }

    public final Queue<Plan> d() {
        return this.c;
    }

    public final void a(int i2) {
        this.g = i2;
    }

    /* renamed from: e, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_icon_layout, "id", "short_term_icon_layout"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById…d.short_term_icon_layout)");
        this.a = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById, FrameLayout.class, "com.byted.broadcast.lite");
        this.f = (int) bs.b(this.context, 36.0f);
        this.g = (int) bs.b(this.context, 6.0f);
        if (f()) {
            FrameLayout frameLayout = this.a;
            if (frameLayout == null) {
                kotlin.jvm.internal.l.c("iconLayout");
            }
            ae.c((View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite"), 8388613);
        }
    }

    public void b(Object[] objArr) {
        Disposable a2;
        ShortTermIndicatorManager shortTermIndicatorManager;
        this.c.add(new Plan.Pause(500L));
        RoomContext roomContext = this.h;
        if (roomContext != null) {
            Object c2 = roomContext.k().c();
            if (!ZeusTransformUtils.instanceOf(c2, ShortTermIndicatorManager.class)) {
                c2 = null;
            }
            this.b = (ShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(c2, ShortTermIndicatorManager.class, "com.byted.broadcast.lite");
            if (((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_preview_coupon_id", 0L), Long.class, "com.byted.broadcast.lite")).longValue() > 0 && (shortTermIndicatorManager = this.b) != null) {
                shortTermIndicatorManager.b(ShortTermIndicatorConfig.ElementType.CommerceRaffleTicket.typeId);
            }
            ShortTermIndicatorManager shortTermIndicatorManager2 = this.b;
            if (shortTermIndicatorManager2 != null && (a2 = shortTermIndicatorManager2.a((IView) ZeusTransformUtils.preCheckCast(this, IView.class, "com.byted.broadcast.lite"))) != null) {
                b(a2);
            }
            Disposable subscribe = roomContext.d().b().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(subscribe, "dataContext.isKeyboardOp…se View.VISIBLE\n        }");
            b(subscribe);
            Disposable fromAction = Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new l(), Action.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(fromAction, "Disposables.fromAction {…tate = listOf()\n        }");
            b(fromAction);
        }
    }

    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l implements Action {
        l() {
        }

        public final void run() {
            AbsShortTermIndicatorWidget.this.d().clear();
            AbsShortTermIndicatorWidget.this.d = (Plan) ZeusTransformUtils.preCheckCast((Object) null, Plan.class, "com.byted.broadcast.lite");
            AbsShortTermIndicatorWidget.this.c().removeAllViews();
            AbsShortTermIndicatorWidget.a(AbsShortTermIndicatorWidget.this, s.a());
        }
    }

    public void a_() {
        k();
        j();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(List<ShortTermIcon> list) {
        List<ShortTermIcon> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "data");
        com.bytedance.android.livesdk.log.j.b().b(b(), "render: data=" + list2);
        k();
        a(this.e, list2);
        this.e = list2;
        m();
    }

    private final void b(Plan plan, Function0<ab> function0) {
        float offset;
        List<Rect> b2;
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(plan, Plan.Lazy.class)) {
            b((Plan) ZeusTransformUtils.preCheckCast(((Plan.Lazy) ZeusTransformUtils.preCheckCast(plan, Plan.Lazy.class, "com.byted.broadcast.lite")).a().invoke(), Plan.class, "com.byted.broadcast.lite"), function02);
            ab abVar = ab.a;
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.Pause.class)) {
            Disposable subscribe = Observable.timer(((Plan.Pause) ZeusTransformUtils.preCheckCast(plan, Plan.Pause.class, "com.byted.broadcast.lite")).getMilliseconds(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(function02), Consumer.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(subscribe, "Observable.timer(plan.mi…                        }");
            b(subscribe);
            ab abVar2 = ab.a;
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.j.class)) {
            this.i = System.currentTimeMillis();
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.Tok.class)) {
            long currentTimeMillis = System.currentTimeMillis() - this.i;
            if (currentTimeMillis < ((Plan.Tok) ZeusTransformUtils.preCheckCast(plan, Plan.Tok.class, "com.byted.broadcast.lite")).getMinGapMs()) {
                Disposable subscribe2 = Observable.timer(((Plan.Tok) ZeusTransformUtils.preCheckCast(plan, Plan.Tok.class, "com.byted.broadcast.lite")).getMinGapMs() - currentTimeMillis, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(function02), Consumer.class, "com.byted.broadcast.lite"));
                kotlin.jvm.internal.l.b(subscribe2, "Observable.timer(plan.mi…                        }");
                b(subscribe2);
                ab abVar3 = ab.a;
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.Parallel.class)) {
            Iterable<Plan> a2 = ((Plan.Parallel) ZeusTransformUtils.preCheckCast(plan, Plan.Parallel.class, "com.byted.broadcast.lite")).a();
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(a2, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator<Plan> it = a2.iterator();
            while (it.hasNext()) {
                Plan plan2 = (Plan) ZeusTransformUtils.preCheckCast(it.next(), Plan.class, "com.byted.broadcast.lite");
                CompletableSubject create = CompletableSubject.create();
                kotlin.jvm.internal.l.b(create, "CompletableSubject.create()");
                b(plan2, (Function0) ZeusTransformUtils.preCheckCast(new j(create), Function0.class, "com.byted.broadcast.lite"));
                collection.add(create);
            }
            Completable a3 = com.bytedance.android.live.core.rxutils.c.a.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
            if (function02 != null) {
                function02 = new com.bytedance.android.livesdk.chatroom.indicator.shortterm.a(function02);
            }
            Disposable subscribe3 = a3.subscribe((Action) ZeusTransformUtils.preCheckCast(function02, Action.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(subscribe3, "CompletableCompat.merge(sources).subscribe(finish)");
            b(subscribe3);
            ab abVar4 = ab.a;
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.PreserveWidth.class)) {
            ViewGroup.LayoutParams layoutParams = ((Plan.PreserveWidth) ZeusTransformUtils.preCheckCast(plan, Plan.PreserveWidth.class, "com.byted.broadcast.lite")).getRightmostView().getLayoutParams();
            if (!ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
                layoutParams = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = ((Plan.PreserveWidth) ZeusTransformUtils.preCheckCast(plan, Plan.PreserveWidth.class, "com.byted.broadcast.lite")).getWidth();
                ((Plan.PreserveWidth) ZeusTransformUtils.preCheckCast(plan, Plan.PreserveWidth.class, "com.byted.broadcast.lite")).getRightmostView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                ab abVar5 = ab.a;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.Notify.class)) {
            ShortTermIndicatorManager shortTermIndicatorManager = this.b;
            if (shortTermIndicatorManager != null) {
                shortTermIndicatorManager.notify(((Plan.Notify) ZeusTransformUtils.preCheckCast(plan, Plan.Notify.class, "com.byted.broadcast.lite")).getEvent());
                ab abVar6 = ab.a;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.Place.class)) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(((Plan.Place) ZeusTransformUtils.preCheckCast(plan, Plan.Place.class, "com.byted.broadcast.lite")).a(), Iterable.class, "com.byted.broadcast.lite");
            Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                collection2.add(((ShortTermIcon) ZeusTransformUtils.preCheckCast(it2.next(), ShortTermIcon.class, "com.byted.broadcast.lite")).getView());
            }
            List<? extends View> list = (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
            FrameLayout frameLayout = this.a;
            if (frameLayout == null) {
                kotlin.jvm.internal.l.c("iconLayout");
            }
            Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(RangesKt.until(0, frameLayout.getChildCount()), Iterable.class, "com.byted.broadcast.lite");
            FrameLayout frameLayout2 = this.a;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.l.c("iconLayout");
            }
            Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it3 = iterable2.iterator();
            while (it3.hasNext()) {
                collection3.add(frameLayout2.getChildAt(((ai) ZeusTransformUtils.preCheckCast(it3, ai.class, "com.byted.broadcast.lite")).nextInt()));
            }
            List list2 = (List) ZeusTransformUtils.preCheckCast(collection3, List.class, "com.byted.broadcast.lite");
            List a4 = s.a((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite"));
            List a5 = s.a((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite"));
            if (n.a()) {
                if (!(s.o((Iterable) ZeusTransformUtils.preCheckCast(a5, Iterable.class, "com.byted.broadcast.lite")).size() == a5.size())) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Duplicate icon views detected".toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(a4, Iterable.class, "com.byted.broadcast.lite");
            FrameLayout frameLayout3 = this.a;
            if (frameLayout3 == null) {
                kotlin.jvm.internal.l.c("iconLayout");
            }
            Iterator it4 = iterable3.iterator();
            while (it4.hasNext()) {
                frameLayout3.removeView((View) ZeusTransformUtils.preCheckCast(it4.next(), View.class, "com.byted.broadcast.lite"));
            }
            if (f()) {
                b2 = s.d(b(list));
            } else {
                b2 = b(list);
            }
            Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(a5, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it5.hasNext()) {
                View view = (View) ZeusTransformUtils.preCheckCast(it5.next(), View.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(view, "it");
                ViewParent parent = view.getParent();
                if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
                }
                FrameLayout frameLayout4 = this.a;
                if (frameLayout4 == null) {
                    kotlin.jvm.internal.l.c("iconLayout");
                }
                frameLayout4.addView(view);
            }
            Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(s.b((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite"), (Iterable) ZeusTransformUtils.preCheckCast(b2, Iterable.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it6.hasNext()) {
                kotlin.n nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(it6.next(), kotlin.n.class, "com.byted.broadcast.lite");
                View view2 = (View) ZeusTransformUtils.preCheckCast(nVar.c(), View.class, "com.byted.broadcast.lite");
                Rect rect = (Rect) ZeusTransformUtils.preCheckCast(nVar.d(), Rect.class, "com.byted.broadcast.lite");
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                a(view2, rect.left, rect.top);
            }
            Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(((Plan.Place) ZeusTransformUtils.preCheckCast(plan, Plan.Place.class, "com.byted.broadcast.lite")).a(), Iterable.class, "com.byted.broadcast.lite");
            Collection collection4 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable4) {
                if (a5.contains(((ShortTermIcon) ZeusTransformUtils.preCheckCast(obj, ShortTermIcon.class, "com.byted.broadcast.lite")).getView())) {
                    collection4.add(obj);
                }
            }
            List list3 = (List) ZeusTransformUtils.preCheckCast(collection4, List.class, "com.byted.broadcast.lite");
            ShortTermIndicatorManager shortTermIndicatorManager2 = this.b;
            if (shortTermIndicatorManager2 != null) {
                Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it7.hasNext()) {
                    ShortTermIcon shortTermIcon = (ShortTermIcon) ZeusTransformUtils.preCheckCast(it7.next(), ShortTermIcon.class, "com.byted.broadcast.lite");
                    shortTermIndicatorManager2.notify((ShortTermIndicatorEvent) ZeusTransformUtils.preCheckCast(new ShortTermIndicatorEvent.Added(shortTermIcon), ShortTermIndicatorEvent.class, "com.byted.broadcast.lite"));
                    ShortTermIndicatorUtils.a(shortTermIcon, ((Plan.Place) ZeusTransformUtils.preCheckCast(plan, Plan.Place.class, "com.byted.broadcast.lite")).a().indexOf(shortTermIcon));
                }
                ab abVar7 = ab.a;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.Shift.class)) {
            if (f()) {
                offset = -((Plan.Shift) ZeusTransformUtils.preCheckCast(plan, Plan.Shift.class, "com.byted.broadcast.lite")).getOffset();
            } else {
                offset = ((Plan.Shift) ZeusTransformUtils.preCheckCast(plan, Plan.Shift.class, "com.byted.broadcast.lite")).getOffset();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (Math.signum(offset) * this.g) + offset, offset);
            kotlin.jvm.internal.l.b(ofFloat, "animator");
            ofFloat.setDuration(480L);
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            if (true ^ ((Collection) ZeusTransformUtils.preCheckCast(((Plan.Shift) ZeusTransformUtils.preCheckCast(plan, Plan.Shift.class, "com.byted.broadcast.lite")).a(), Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new i(plan), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.core.utils.c_.b((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new c(function02), Function1.class, "com.byted.broadcast.lite"));
            Disposable fromAction = Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new d(ofFloat), Action.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(fromAction, "Disposables.fromAction { animator.cancel() }");
            b(fromAction);
            ofFloat.start();
            ab abVar8 = ab.a;
            return;
        }
        if (ZeusTransformUtils.instanceOf(plan, Plan.Scale.class)) {
            View view3 = ((Plan.Scale) ZeusTransformUtils.preCheckCast(plan, Plan.Scale.class, "com.byted.broadcast.lite")).getIcon().getView();
            Rect rect2 = ((Plan.Scale) ZeusTransformUtils.preCheckCast(plan, Plan.Scale.class, "com.byted.broadcast.lite")).getRect();
            ViewParent parent2 = view3.getParent();
            if (ZeusTransformUtils.instanceOf(parent2, ViewGroup.class)) {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view3);
            }
            FrameLayout frameLayout5 = this.a;
            if (frameLayout5 == null) {
                kotlin.jvm.internal.l.c("iconLayout");
            }
            frameLayout5.addView(view3);
            int width = rect2.width();
            int height = rect2.height();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            kotlin.jvm.internal.l.b(ofFloat2, "animator");
            ofFloat2.setDuration(250L);
            ofFloat2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.uicomponent.b_.b(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new e(view3, rect2, width, height), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.core.utils.c_.b((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new f(this, view3, function02), Function1.class, "com.byted.broadcast.lite"));
            Disposable fromAction2 = Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new g(ofFloat2), Action.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(fromAction2, "Disposables.fromAction { animator.cancel() }");
            b(fromAction2);
            ofFloat2.start();
            ab abVar9 = ab.a;
            return;
        }
        if (!ZeusTransformUtils.instanceOf(plan, Plan.Scroll.class)) {
            throw new kotlin.l();
        }
        a(plan, (Function0<ab>) function02);
        ab abVar10 = ab.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ Plan a;

        i(Plan plan) {
            this.a = plan;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.b(valueAnimator, "anim");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(((Plan.Shift) ZeusTransformUtils.preCheckCast(this.a, Plan.Shift.class, "com.byted.broadcast.lite")).a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((ShortTermIcon) ZeusTransformUtils.preCheckCast(it.next(), ShortTermIcon.class, "com.byted.broadcast.lite")).getView().setTranslationX(floatValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements Action {
        final /* synthetic */ ValueAnimator a;

        d(ValueAnimator valueAnimator) {
            this.a = valueAnimator;
        }

        public final void run() {
            this.a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;
        final /* synthetic */ Rect b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        e(View view, Rect rect, int i, int i2) {
            this.a = view;
            this.b = rect;
            this.c = i;
            this.d = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.b(valueAnimator, "anim");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            this.a.setScaleX(floatValue);
            this.a.setScaleY(floatValue);
            float f = 1;
            float f2 = 2;
            this.a.setTranslationX(this.b.left + ((this.c * (floatValue - f)) / f2));
            this.a.setTranslationY(this.b.top + ((this.d * (f - floatValue)) / f2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsShortTermIndicatorWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Action {
        final /* synthetic */ ValueAnimator a;

        g(ValueAnimator valueAnimator) {
            this.a = valueAnimator;
        }

        public final void run() {
            this.a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        Plan plan;
        if (this.d == null && (plan = (Plan) ZeusTransformUtils.preCheckCast(this.c.poll(), Plan.class, "com.byted.broadcast.lite")) != null) {
            this.d = plan;
            b(plan, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(View view) {
        kotlin.jvm.internal.l.d(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i2 = layoutParams != null ? layoutParams.width : this.f;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int i3 = layoutParams2 != null ? layoutParams2.height : this.f;
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(view2.getWidth(), Integer.MIN_VALUE), 0, i2);
        View view3 = this.contentView;
        kotlin.jvm.internal.l.b(view3, "contentView");
        view.measure(childMeasureSpec, ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(view3.getHeight(), Integer.MIN_VALUE), 0, i3));
    }
}
