package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.k;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Timed;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.u;

/* compiled from: STIDebugHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/STIDebugHelper;", "", "()V", "setup", "", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "rootView", "Landroid/view/ViewGroup;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "interactionLayout", "Landroid/widget/RelativeLayout;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class STIDebugHelper {
    public static final STIDebugHelper a = new STIDebugHelper();

    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u008f\u0001\u0010\u0002\u001a\u008a\u0001\u0012\u0014\u0012\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u0004\u0012(\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00010\u0001 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00040\u0004 \u0005*D\u0012\u0014\u0012\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u0004\u0012(\u0012&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00010\u0001 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Lio/reactivex/schedulers/Timed;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<n<? extends Timed<ab>, ? extends Timed<ab>>> {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ View c;

        a(ViewGroup viewGroup, ViewGroup viewGroup2, View view) {
            this.a = viewGroup;
            this.b = viewGroup2;
            this.c = view;
        }

        public /* synthetic */ void accept(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
        }

        public final void a(n<Timed<ab>, Timed<ab>> nVar) {
            Timed timed = (Timed) ZeusTransformUtils.preCheckCast(nVar.c(), Timed.class, "com.byted.broadcast.lite");
            if (((Timed) ZeusTransformUtils.preCheckCast(nVar.d(), Timed.class, "com.byted.broadcast.lite")).time(TimeUnit.MILLISECONDS) - (timed != null ? timed.time(TimeUnit.MILLISECONDS) : 0L) < 500) {
                e.b((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"), 2147483392);
                View findViewById = this.b.findViewById(ZeusTransformUtils.mapRes(R.id.task_indicator_container, "id", "task_indicator_container"));
                l.b(findViewById, "rootView.findViewById(R.…task_indicator_container)");
                e.b(findViewById, 2139029759);
                View findViewById2 = this.b.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_container, "id", "activity_indicator_container"));
                l.b(findViewById2, "rootView.findViewById(R.…vity_indicator_container)");
                e.b(findViewById2, 2147450624);
                this.c.setVisibility(0);
                au.a("短触调试已开启");
            }
        }
    }

    private STIDebugHelper() {
    }

    @JvmStatic
    public static final void a(RoomContext roomContext, ViewGroup viewGroup, LifecycleOwner lifecycleOwner, RelativeLayout relativeLayout) {
        View b2;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(roomContext, "dataContext");
        l.d(viewGroup, "rootView");
        l.d(relativeLayout, "interactionLayout");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.short_term_indicator_container, "id", "short_term_indicator_container")), ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup2 != null) {
            final CompositeDisposable compositeDisposable = new CompositeDisposable();
            b2 = e.b(roomContext, viewGroup, compositeDisposable);
            if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
                lifecycle.addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(new LifecycleObserver() { // from class: com.bytedance.android.livesdk.chatroom.indicator.shortterm.STIDebugHelper$setup$1
                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        compositeDisposable.dispose();
                    }
                }, LifecycleObserver.class, "com.byted.broadcast.lite"));
            }
            b2.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            relativeLayout.addView(b2, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            View view = new View(context);
            PublishSubject create = PublishSubject.create();
            l.b(create, "PublishSubject.create<Unit>()");
            Observable observeOn = create.timestamp().observeOn(AndroidSchedulers.mainThread());
            l.b(observeOn, "subject.timestamp().obse…dSchedulers.mainThread())");
            Disposable subscribe = k.a(observeOn).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(viewGroup2, viewGroup, b2), Consumer.class, "com.byted.broadcast.lite"));
            l.b(subscribe, "subject.timestamp().obse…)\n            }\n        }");
            e.a(subscribe, compositeDisposable);
            b2.setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(b.a, View.OnLongClickListener.class, "com.byted.broadcast.lite"));
            view.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new c(create), View.OnTouchListener.class, "com.byted.broadcast.lite"));
            viewGroup2.post((Runnable) ZeusTransformUtils.preCheckCast(new d(viewGroup2, view), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnLongClickListener {
        public static final b a = new b();

        b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            l.b(view, "it");
            view.setVisibility(8);
            return true;
        }
    }

    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnTouchListener {
        final /* synthetic */ PublishSubject a;

        c(PublishSubject publishSubject) {
            this.a = publishSubject;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            l.b(motionEvent, "event");
            if (motionEvent.getAction() != 0) {
                return false;
            }
            this.a.onNext(ab.a);
            return false;
        }
    }

    /* compiled from: STIDebugHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements Runnable {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;

        d(ViewGroup viewGroup, View view) {
            this.a = viewGroup;
            this.b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent = this.a.getParent();
            if (parent == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).addView(this.b, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new ViewGroup.MarginLayoutParams(this.a.getWidth(), this.a.getHeight()), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }
}
