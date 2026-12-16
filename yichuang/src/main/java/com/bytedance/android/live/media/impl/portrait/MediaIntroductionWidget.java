package com.bytedance.android.live.media.impl.portrait;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.media.impl.ParentTouchScrollView;
import com.bytedance.android.live.media.impl.portrait.IIntroductionView;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: MediaIntroductionWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001.B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\u0012\u0010 \u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001f\u0010#\u001a\u00020\u00192\u0010\u0010$\u001a\f\u0012\u0006\b\u0001\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0002\u0010'J\u001f\u0010(\u001a\u00020\u00192\u0010\u0010$\u001a\f\u0012\u0006\b\u0001\u0012\u00020&\u0018\u00010%H\u0016¢\u0006\u0002\u0010'J\b\u0010)\u001a\u00020\u0019H\u0016J\b\u0010*\u001a\u00020\u0019H\u0002J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u001eH\u0002J\b\u0010-\u001a\u00020\u0019H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/android/live/media/impl/portrait/MediaIntroductionWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView;", "Landroid/view/View$OnClickListener;", "()V", "anchorInfoView", "Landroid/widget/TextView;", "animator", "Landroid/animation/ValueAnimator;", "callbackList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView$Callback;", "getCallbackList", "()Ljava/util/ArrayList;", "setCallbackList", "(Ljava/util/ArrayList;)V", "detailContent", "Lcom/bytedance/android/live/media/impl/ParentTouchScrollView;", "gesture", "Landroidx/core/view/GestureDetectorCompat;", "introView", "llContent", "Landroid/widget/LinearLayout;", "titleView", "bindData", "", "dispatchEvent", "event", "Landroid/view/MotionEvent;", "getLayoutId", "", "hideIntroduction", "onClick", v.a, "Landroid/view/View;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "setScrollViewBottom", "setVisibility", "visibility", "showIntroduction", "MyGestureListener", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MediaIntroductionWidget extends LiveRecyclableWidget implements View.OnClickListener, IIntroductionView {
    private ParentTouchScrollView a;
    private ValueAnimator b;
    private TextView c;
    private TextView d;
    private TextView e;
    private LinearLayout f;
    private final GestureDetectorCompat g = new GestureDetectorCompat(this.context, (GestureDetector.OnGestureListener) ZeusTransformUtils.preCheckCast(new a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite")), GestureDetector.OnGestureListener.class, "com.byted.broadcast.lite"));
    private ArrayList<IIntroductionView.a> h = new ArrayList<>();

    /* compiled from: MediaIntroductionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<ab> {
        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            MediaIntroductionWidget.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaIntroductionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function0<Integer> {
        d() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            TextView textView = MediaIntroductionWidget.this.e;
            int height = textView != null ? textView.getHeight() : 0;
            LinearLayout linearLayout = MediaIntroductionWidget.this.f;
            return (height + (linearLayout != null ? linearLayout.getHeight() : 0)) - ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 54.0f));
        }
    }

    public void a(Object[] objArr) {
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_detail_title, "id", "media_detail_title")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_detail_introduction, "id", "media_detail_introduction")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_anchor_info, "id", "media_anchor_info")), TextView.class, "com.byted.broadcast.lite");
        this.f = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ll_content, "id", "ll_content")), LinearLayout.class, "com.byted.broadcast.lite");
        findViewById(ZeusTransformUtils.mapRes(R.id.media_detail_back, "id", "media_detail_back")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ParentTouchScrollView parentTouchScrollView = (ParentTouchScrollView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_detail_content, "id", "media_detail_content")), ParentTouchScrollView.class, "com.byted.broadcast.lite");
        this.a = parentTouchScrollView;
        if (parentTouchScrollView != null) {
            parentTouchScrollView.setTopFading(0.5f);
        }
    }

    public void b(Object[] objArr) {
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void a_() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.h.clear();
        View view = this.contentView;
        l.b(view, "contentView");
        view.setAlpha(1.0f);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_media_introduction, "layout", "ttlive_media_introduction");
    }

    public final ArrayList<IIntroductionView.a> d() {
        return this.h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == null || v.getId() != ZeusTransformUtils.mapRes(R.id.media_detail_back, "id", "media_detail_back")) {
            return;
        }
        c();
    }

    @Override // com.bytedance.android.live.media.impl.portrait.IIntroductionView
    public void c() {
        a(8);
    }

    @Override // com.bytedance.android.live.media.impl.portrait.IIntroductionView
    public void b() {
        a(0);
        View view = this.contentView;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        this.b = ValueAnimator.ofFloat(0.0f, 1.0f);
        UIUtils.setViewVisibility(findViewById(ZeusTransformUtils.mapRes(R.id.media_detail_back, "id", "media_detail_back")), 4);
        this.contentView.post((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: MediaIntroductionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = MediaIntroductionWidget.this.contentView;
            l.b(view, "contentView");
            final int height = view.getHeight();
            ValueAnimator valueAnimator = MediaIntroductionWidget.this.b;
            if (valueAnimator != null) {
                valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.media.impl.portrait.MediaIntroductionWidget.f.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        View view2 = MediaIntroductionWidget.this.contentView;
                        l.b(view2, "contentView");
                        l.b(valueAnimator2, "animation");
                        Object animatedValue = valueAnimator2.getAnimatedValue();
                        if (animatedValue == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Float");
                        }
                        view2.setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
                        View view3 = MediaIntroductionWidget.this.contentView;
                        float f = height;
                        Object animatedValue2 = valueAnimator2.getAnimatedValue();
                        if (animatedValue2 != null) {
                            UIUtils.updateLayout(view3, -3, (int) (f * ((Float) ZeusTransformUtils.preCheckCast(animatedValue2, Float.class, "com.byted.broadcast.lite")).floatValue()));
                            return;
                        }
                        throw new u("null cannot be cast to non-null type kotlin.Float");
                    }
                }, ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator2 = MediaIntroductionWidget.this.b;
            if (valueAnimator2 != null) {
                valueAnimator2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.media.impl.portrait.MediaIntroductionWidget.f.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        l.d(animation, "animation");
                        UIUtils.updateLayout(MediaIntroductionWidget.this.contentView, -3, height);
                        UIUtils.setViewVisibility(MediaIntroductionWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.media_detail_back, "id", "media_detail_back")), 0);
                    }
                }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator3 = MediaIntroductionWidget.this.b;
            if (valueAnimator3 != null) {
                valueAnimator3.setDuration(200L);
            }
            ValueAnimator valueAnimator4 = MediaIntroductionWidget.this.b;
            if (valueAnimator4 != null) {
                valueAnimator4.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            }
            ValueAnimator valueAnimator5 = MediaIntroductionWidget.this.b;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
        }
    }

    private final void a(int i) {
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(i);
        }
        if (i == 0) {
            ParentTouchScrollView parentTouchScrollView = this.a;
            if ((parentTouchScrollView != null ? parentTouchScrollView.getParent() : null) == null) {
                View view2 = this.contentView;
                if (view2 == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) ZeusTransformUtils.preCheckCast(view2, ViewGroup.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"));
            }
            View view3 = this.contentView;
            if (view3 != null) {
                view3.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new e(), View.OnTouchListener.class, "com.byted.broadcast.lite"));
            }
            e();
        } else {
            ParentTouchScrollView parentTouchScrollView2 = this.a;
            if (parentTouchScrollView2 != null) {
                parentTouchScrollView2.scrollTo(0, 0);
            }
            View view4 = this.contentView;
            if (view4 == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view4, ViewGroup.class, "com.byted.broadcast.lite")).removeView((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"));
            View view5 = this.contentView;
            if (view5 != null) {
                view5.setOnTouchListener(null);
            }
        }
        ParentTouchScrollView parentTouchScrollView3 = this.a;
        if (parentTouchScrollView3 != null) {
            parentTouchScrollView3.setVisibility(i);
        }
        Iterator<IIntroductionView.a> it = this.h.iterator();
        while (it.hasNext()) {
            IIntroductionView.a aVar = (IIntroductionView.a) ZeusTransformUtils.preCheckCast(it.next(), IIntroductionView.a.class, "com.byted.broadcast.lite");
            if (i == 0) {
                if (aVar != null) {
                    aVar.b();
                }
            } else if (aVar != null) {
                aVar.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaIntroductionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            MediaIntroductionWidget mediaIntroductionWidget = MediaIntroductionWidget.this;
            l.b(motionEvent, "event");
            mediaIntroductionWidget.a(motionEvent);
            return true;
        }
    }

    private final void e() {
        String str;
        User owner;
        String str2 = null;
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room != null ? room.getTitle() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast((room == null || (owner = room.getOwner()) == null) ? null : owner.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
            }
        } else {
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(room != null ? room.getTitle() : null, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        if (room != null && (str = room.introduction) != null) {
            str2 = n.a(str, "\n", "\n\n", false, 4, (Object) null);
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.post((Runnable) ZeusTransformUtils.preCheckCast(new b(), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaIntroductionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MediaIntroductionWidget.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MotionEvent motionEvent) {
        this.g.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        ParentTouchScrollView parentTouchScrollView = this.a;
        if (parentTouchScrollView != null) {
            parentTouchScrollView.setGetContentBottom((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: MediaIntroductionWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J,\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/media/impl/portrait/MediaIntroductionWidget$MyGestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "cb", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "callback", "getCallback", "()Lkotlin/jvm/functions/Function0;", "setCallback", "onDown", "", "e", "Landroid/view/MotionEvent;", "onScroll", "e1", "e2", "distanceX", "", "distanceY", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends GestureDetector.SimpleOnGestureListener {
        private Function0<ab> a;

        public a(Function0<ab> function0) {
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e) {
            Function0<ab> function0 = this.a;
            if (function0 == null) {
                return true;
            }
            function0.invoke();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            Function0<ab> function0 = this.a;
            if (function0 == null) {
                return true;
            }
            function0.invoke();
            return true;
        }
    }
}
