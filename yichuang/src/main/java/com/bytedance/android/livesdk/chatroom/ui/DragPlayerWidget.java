package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.common.LiveGestureController;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: DragPlayerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017J\u001d\u0010\u001c\u001a\u00020\u00142\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010 J\u001d\u0010!\u001a\u00020\u00142\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010 J\b\u0010\"\u001a\u00020\u0014H\u0016J\u0018\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/DragPlayerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "dragRange", "Landroid/graphics/Rect;", "mDragTipImage", "Landroid/widget/ImageView;", "mShowTipImageDisposable", "Lio/reactivex/disposables/Disposable;", "mTopShadow", "Landroid/view/View;", "mVideoView", "mVideoViewContainer", "Landroid/widget/FrameLayout;", "mVideoViewParent", "Landroid/view/ViewGroup;", "scaleX", "", "scaleY", "dismissDragPlayer", "", "dismissDragPlayerWithAnimation", "dragVideoEvent", "Lcom/bytedance/android/livesdk/chatroom/ui/DragVideoEvent;", "getLayoutId", "", "onEvent", "event", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "setTranslation", "x", "y", "showDragTipImage", "showDragVideoView", "showDragVideoViewWithAnimation", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DragPlayerWidget extends LiveRecyclableWidget {
    private View a;
    private ViewGroup b;
    private Rect c;
    private float d = 1.0f;
    private float e = 1.0f;
    private FrameLayout f;
    private View g;
    private ImageView h;
    private Disposable i;

    /* compiled from: DragPlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/livesdk/chatroom/ui/DragVideoEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<DragVideoEvent> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((DragVideoEvent) ZeusTransformUtils.preCheckCast(obj, DragVideoEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(DragVideoEvent dragVideoEvent) {
            if (dragVideoEvent != null) {
                DragPlayerWidget.this.a(dragVideoEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DragPlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Integer> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(DragPlayerWidget.f(DragPlayerWidget.this), View.class, "com.byted.broadcast.lite"), 8);
        }
    }

    public static final /* synthetic */ View a(DragPlayerWidget dragPlayerWidget) {
        View view = dragPlayerWidget.g;
        if (view == null) {
            kotlin.jvm.internal.l.c("mTopShadow");
        }
        return view;
    }

    public static final /* synthetic */ FrameLayout b(DragPlayerWidget dragPlayerWidget) {
        FrameLayout frameLayout = dragPlayerWidget.f;
        if (frameLayout == null) {
            kotlin.jvm.internal.l.c("mVideoViewContainer");
        }
        return frameLayout;
    }

    public static final /* synthetic */ ImageView f(DragPlayerWidget dragPlayerWidget) {
        ImageView imageView = dragPlayerWidget.h;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mDragTipImage");
        }
        return imageView;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_drag_player, "layout", "ttlive_layout_drag_player");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.video_view_container, "id", "video_view_container"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById….id.video_view_container)");
        this.f = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.top_shadow, "id", "top_shadow"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById(R.id.top_shadow)");
        this.g = findViewById2;
        View findViewById3 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.drag_tip_image, "id", "drag_tip_image"));
        kotlin.jvm.internal.l.b(findViewById3, "contentView.findViewById(R.id.drag_tip_image)");
        this.h = (ImageView) ZeusTransformUtils.preCheckCast(findViewById3, ImageView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 8);
        LiveGestureController.a.a(false);
        if (this.containerView != null) {
            this.containerView.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new c(), View.OnTouchListener.class, "com.byted.broadcast.lite"));
        }
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(DragVideoEvent.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: DragPlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007¨\u0006\u0017"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/DragPlayerWidget$onLoad$1", "Landroid/view/View$OnTouchListener;", "offsetX", "", "getOffsetX", "()I", "setOffsetX", "(I)V", "offsetY", "getOffsetY", "setOffsetY", "orgX", "getOrgX", "setOrgX", "orgY", "getOrgY", "setOrgY", "onTouch", "", v.a, "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnTouchListener {
        private int b;
        private int c;
        private int d;
        private int e;

        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            kotlin.jvm.internal.l.d(v, v.a);
            kotlin.jvm.internal.l.d(event, "event");
            Log.i("DragPlayerWidget", "event=" + event.getAction());
            LiveGestureController.a.a(true);
            int action = event.getAction();
            if (action == 0) {
                this.b = (int) event.getX();
                this.c = (int) event.getY();
            } else if (action == 1) {
                UIUtils.setViewVisibility(DragPlayerWidget.a(DragPlayerWidget.this), 8);
                DragPlayerWidget.b(DragPlayerWidget.this).setAlpha(0.75f);
                LiveGestureController.a.a(false);
            } else if (action == 2) {
                UIUtils.setViewVisibility(DragPlayerWidget.a(DragPlayerWidget.this), 0);
                DragPlayerWidget.b(DragPlayerWidget.this).setAlpha(0.5f);
                this.d = ((int) event.getX()) - this.b;
                this.e = ((int) event.getY()) - this.c;
                DragPlayerWidget dragPlayerWidget = DragPlayerWidget.this;
                ViewGroup viewGroup = dragPlayerWidget.containerView;
                kotlin.jvm.internal.l.b(viewGroup, "containerView");
                float x = viewGroup.getX() + this.d;
                ViewGroup viewGroup2 = DragPlayerWidget.this.containerView;
                kotlin.jvm.internal.l.b(viewGroup2, "containerView");
                dragPlayerWidget.a(x, viewGroup2.getY() + this.e);
            } else if (action == 3) {
                UIUtils.setViewVisibility(DragPlayerWidget.a(DragPlayerWidget.this), 8);
                DragPlayerWidget.b(DragPlayerWidget.this).setAlpha(0.75f);
            }
            return true;
        }
    }

    public final void a(DragVideoEvent dragVideoEvent) {
        if (dragVideoEvent != null) {
            if (dragVideoEvent.getA()) {
                b(dragVideoEvent);
            } else {
                d(dragVideoEvent);
            }
        }
    }

    private final void b(DragVideoEvent dragVideoEvent) {
        if (dragVideoEvent.getF()) {
            AnimationSet animationSet = new AnimationSet(true);
            this.d = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 100.0f) / (dragVideoEvent.getB() != null ? Integer.valueOf(r3.getWidth()) : null).intValue();
            this.e = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 144.0f) / (dragVideoEvent.getB() != null ? Integer.valueOf(r3.getHeight()) : null).intValue();
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, this.d, 1.0f, this.e);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, dragVideoEvent.getC(), 0.0f, dragVideoEvent.getD());
            animationSet.addAnimation((Animation) ZeusTransformUtils.preCheckCast(scaleAnimation, Animation.class, "com.byted.broadcast.lite"));
            animationSet.addAnimation((Animation) ZeusTransformUtils.preCheckCast(translateAnimation, Animation.class, "com.byted.broadcast.lite"));
            animationSet.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f));
            animationSet.setDuration(300L);
            animationSet.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new g(dragVideoEvent), Animation.AnimationListener.class, "com.byted.broadcast.lite"));
            View b2 = dragVideoEvent.getB();
            if (b2 != null) {
                b2.startAnimation((Animation) ZeusTransformUtils.preCheckCast(animationSet, Animation.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        c(dragVideoEvent);
    }

    /* compiled from: DragPlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/DragPlayerWidget$showDragVideoViewWithAnimation$1", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Animation.AnimationListener {
        final /* synthetic */ DragVideoEvent b;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        g(DragVideoEvent dragVideoEvent) {
            this.b = dragVideoEvent;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            View b = this.b.getB();
            if (b != null) {
                b.setAnimation((Animation) ZeusTransformUtils.preCheckCast((Object) null, Animation.class, "com.byted.broadcast.lite"));
            }
            DragPlayerWidget.this.c(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DragPlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Runnable {
        final /* synthetic */ DragVideoEvent b;

        f(DragVideoEvent dragVideoEvent) {
            this.b = dragVideoEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DragPlayerWidget.this.a = this.b.getB();
            if (DragPlayerWidget.this.containerView != null) {
                View view = DragPlayerWidget.this.a;
                if ((view != null ? view.getParent() : null) != null) {
                    DragPlayerWidget dragPlayerWidget = DragPlayerWidget.this;
                    View view2 = dragPlayerWidget.a;
                    ViewParent parent = view2 != null ? view2.getParent() : null;
                    if (parent != null) {
                        dragPlayerWidget.b = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                        View view3 = DragPlayerWidget.this.a;
                        ViewParent parent2 = view3 != null ? view3.getParent() : null;
                        if (parent2 == null) {
                            throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup");
                        }
                        ((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite")).removeView(DragPlayerWidget.this.a);
                    } else {
                        throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                }
                if (this.b.getC() > 0 && this.b.getD() > 0) {
                    DragPlayerWidget.this.a(this.b.getC(), this.b.getD());
                }
                DragPlayerWidget.this.c = this.b.getE();
                DragPlayerWidget.b(DragPlayerWidget.this).addView(DragPlayerWidget.this.a);
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(DragPlayerWidget.this.containerView, View.class, "com.byted.broadcast.lite"), 0);
                DragPlayerWidget.this.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(DragVideoEvent dragVideoEvent) {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.post((Runnable) ZeusTransformUtils.preCheckCast(new f(dragVideoEvent), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Disposable disposable;
        Disposable disposable2 = this.i;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.i) != null) {
            disposable.dispose();
        }
        ImageView imageView = this.h;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mDragTipImage");
        }
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"), 0);
        this.i = Observable.just(0).delay(5L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(float f2, float f3) {
        int i = (int) f2;
        int i2 = (int) f3;
        if (this.containerView != null) {
            Rect rect = this.c;
            if (rect != null) {
                if (rect == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (i < rect.left) {
                    Rect rect2 = this.c;
                    if (rect2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    i = rect2.left;
                }
                ViewGroup viewGroup = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup, "containerView");
                int width = viewGroup.getWidth() + i;
                Rect rect3 = this.c;
                if (rect3 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (width > rect3.right) {
                    Rect rect4 = this.c;
                    if (rect4 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    int i3 = rect4.right;
                    ViewGroup viewGroup2 = this.containerView;
                    kotlin.jvm.internal.l.b(viewGroup2, "containerView");
                    i = i3 - viewGroup2.getWidth();
                }
                Rect rect5 = this.c;
                if (rect5 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (i2 < rect5.top) {
                    Rect rect6 = this.c;
                    if (rect6 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    i2 = rect6.top;
                }
                ViewGroup viewGroup3 = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup3, "containerView");
                int height = viewGroup3.getHeight() + i2;
                Rect rect7 = this.c;
                if (rect7 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (height > rect7.bottom) {
                    Rect rect8 = this.c;
                    if (rect8 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    int i4 = rect8.bottom;
                    ViewGroup viewGroup4 = this.containerView;
                    kotlin.jvm.internal.l.b(viewGroup4, "containerView");
                    i2 = i4 - viewGroup4.getHeight();
                }
            }
            ViewGroup viewGroup5 = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup5, "containerView");
            viewGroup5.setTranslationX(i);
            ViewGroup viewGroup6 = this.containerView;
            kotlin.jvm.internal.l.b(viewGroup6, "containerView");
            viewGroup6.setTranslationY(i2);
        }
    }

    private final void d(DragVideoEvent dragVideoEvent) {
        c();
        if (!dragVideoEvent.getF() || this.a == null || this.containerView == null) {
            return;
        }
        AnimationSet animationSet = new AnimationSet(true);
        float f2 = this.d;
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, 1.0f, f2, 1.0f);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.a();
        }
        float translationX = viewGroup.getTranslationX();
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.l.a();
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(translationX, 0.0f, viewGroup2.getTranslationY(), 0.0f);
        animationSet.addAnimation((Animation) ZeusTransformUtils.preCheckCast(scaleAnimation, Animation.class, "com.byted.broadcast.lite"));
        animationSet.addAnimation((Animation) ZeusTransformUtils.preCheckCast(translateAnimation, Animation.class, "com.byted.broadcast.lite"));
        animationSet.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f));
        animationSet.setDuration(300L);
        animationSet.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new b(), Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        View view = this.a;
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        view.startAnimation((Animation) ZeusTransformUtils.preCheckCast(animationSet, Animation.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: DragPlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/DragPlayerWidget$dismissDragPlayerWithAnimation$1", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            View view = DragPlayerWidget.this.a;
            if (view != null) {
                view.setAnimation((Animation) ZeusTransformUtils.preCheckCast((Object) null, Animation.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DragPlayerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = DragPlayerWidget.this.a;
            if ((view != null ? view.getParent() : null) != null) {
                View view2 = DragPlayerWidget.this.a;
                ViewParent parent = view2 != null ? view2.getParent() : null;
                if (parent == null) {
                    throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(DragPlayerWidget.this.a);
            }
            ViewGroup viewGroup = DragPlayerWidget.this.b;
            if (viewGroup != null) {
                viewGroup.addView(DragPlayerWidget.this.a);
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(DragPlayerWidget.this.containerView, View.class, "com.byted.broadcast.lite"), 8);
            LiveGestureController.a.a(false);
        }
    }

    private final void c() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        Disposable disposable;
        c();
        Disposable disposable2 = this.i;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.i) != null) {
            disposable.dispose();
        }
        LiveGestureController.a.a(false);
    }
}
