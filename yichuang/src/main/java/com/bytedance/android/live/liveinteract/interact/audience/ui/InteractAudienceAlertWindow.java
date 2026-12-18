package com.bytedance.android.live.liveinteract.interact.audience.ui;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: InteractAudienceAlertWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010#\u001a\u00020$2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\b\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020$H\u0014J\b\u0010'\u001a\u00020$H\u0014J\u000e\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\fJ\u000e\u0010*\u001a\u00020$2\u0006\u0010)\u001a\u00020\fJ\u0016\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tJ\u0006\u0010.\u001a\u00020$J\u0006\u0010/\u001a\u00020$J\u000e\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020\tR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00062"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/ui/InteractAudienceAlertWindow;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "acceptListener", "Landroid/view/View$OnClickListener;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "hasAnim", "", "getHasAnim", "()Z", "setHasAnim", "(Z)V", "isLoading", "setLoading", "url", "", "user", "Lcom/bytedance/android/live/base/model/user/User;", "getUser", "()Lcom/bytedance/android/live/base/model/user/User;", "setUser", "(Lcom/bytedance/android/live/base/model/user/User;)V", "bindUserInfo", "", "init", "onAttachedToWindow", "onDetachedFromWindow", "setAcceptClickListener", "listener", "setCloseListener", "showAddAnim", "from", "to", "showRemoveAnim", "showReplaceAnim", "startVerticalAnim", "translateY", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.ui.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceAlertWindow extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private User f5495a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5496b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5497c;
    private final String d;
    private CompositeDisposable e;
    private View.OnClickListener f;
    private HashMap g;

    public View b(int i) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: getUser, reason: from getter */
    public final User getF5495a() {
        return this.f5495a;
    }

    public final void setUser(User user) {
        this.f5495a = user;
    }

    /* renamed from: getHasAnim, reason: from getter */
    public final boolean getF5496b() {
        return this.f5496b;
    }

    public final void setHasAnim(boolean z) {
        this.f5496b = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF5497c() {
        return this.f5497c;
    }

    public final void setLoading(boolean z) {
        this.f5497c = z;
    }

    /* renamed from: getCompositeDisposable, reason: from getter */
    public final CompositeDisposable getE() {
        return this.e;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        l.d(compositeDisposable, "<set-?>");
        this.e = compositeDisposable;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InteractAudienceAlertWindow(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.lang.String r3 = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/interact_alert_bg.webp"
            r2.d = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.e = r3
            r2.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.ui.InteractAudienceAlertWindow.<init>(android.content.Context):void");
    }

    private final void d() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_interact_audience_alert, "layout", "ttlive_view_interact_audience_alert"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public final void a(User user) {
        String str;
        this.f5495a = user;
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.apply_lottie, "id", "apply_lottie")), LottieAnimationView.class, "com.byted.broadcast.lite")).setAnimation("connect_loading.json");
        com.bytedance.android.livesdk.chatroom.utils.l.b((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.avatar, "id", CJOuterPayManager.KEY_AVATAR)), HSImageView.class, "com.byted.broadcast.lite"), user != null ? user.getAvatarThumb() : null);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.nickname, "id", "nickname")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "nickname");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(user != null ? user.getNickName() : null, CharSequence.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.accept, "id", "accept")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(user), View.OnClickListener.class, "com.byted.broadcast.lite"));
        InteractAudienceAnchorLog interactAudienceAnchorLog = InteractAudienceAnchorLog.f5395a;
        if (user == null || (str = user.getId()) == null) {
            str = "";
        }
        interactAudienceAnchorLog.a(str, true, null, "seat", true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractAudienceAlertWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.ui.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ User f5499b;

        a(User user) {
            this.f5499b = user;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            InteractAudienceAlertWindow.this.getE().add(Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.interact.audience.ui.a.a.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    com.bytedance.android.live.liveinteract.plantform.a.d a2;
                    if (a.this.f5499b == null || (a2 = com.bytedance.android.live.liveinteract.plantform.a.d.a_.a()) == null) {
                        return;
                    }
                    a2.permit(a.this.f5499b);
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
            InteractAudienceAlertWindow.this.setLoading(true);
            j jVar = j.a;
            User user = this.f5499b;
            if (user == null || (str = user.getId()) == null) {
                str = "";
            }
            j.a(jVar, str, "anchor", (List) null, "seat", false, 16, (Object) null);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(InteractAudienceAlertWindow.this.b(ZeusTransformUtils.mapRes(R.id.accept, "id", "accept")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "accept");
            textView.setVisibility(4);
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(InteractAudienceAlertWindow.this.b(ZeusTransformUtils.mapRes(R.id.loading, "id", "loading")), LinearLayout.class, "com.byted.broadcast.lite");
            l.b(linearLayout, "loading");
            linearLayout.setVisibility(0);
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(InteractAudienceAlertWindow.this.b(ZeusTransformUtils.mapRes(R.id.close, "id", ILivePushWrapper.ClickTypeWrapper.CLOSE)), ImageView.class, "com.byted.broadcast.lite");
            l.b(imageView, ILivePushWrapper.ClickTypeWrapper.CLOSE);
            imageView.setVisibility(4);
            View.OnClickListener onClickListener = InteractAudienceAlertWindow.this.f;
            if (onClickListener != null) {
                onClickListener.onClick((View) ZeusTransformUtils.preCheckCast(InteractAudienceAlertWindow.this, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void setAcceptClickListener(View.OnClickListener listener) {
        View.OnClickListener onClickListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(listener, View.OnClickListener.class, "com.byted.broadcast.lite");
        l.d(onClickListener, "listener");
        this.f = onClickListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        z.a((ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.border, "id", "border")), HSImageView.class, "com.byted.broadcast.lite"), this.d, ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.clear();
    }

    public final void setCloseListener(View.OnClickListener listener) {
        View.OnClickListener onClickListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(listener, View.OnClickListener.class, "com.byted.broadcast.lite");
        l.d(onClickListener, "listener");
        ((ImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.close, "id", ILivePushWrapper.ClickTypeWrapper.CLOSE)), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener(onClickListener);
    }

    public final void a(int i, int i2) {
        if (this.f5496b) {
            return;
        }
        ValueAnimator duration = ValueAnimator.ofInt(i, i2).setDuration(300L);
        duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        l.b(duration, "animator");
        duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.b(0.25f, 0.1f, 0.25f, 0.1f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration.start();
        this.f5496b = true;
    }

    /* compiled from: InteractAudienceAlertWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.ui.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.d(valueAnimator, "animation");
            ViewGroup.LayoutParams layoutParams = InteractAudienceAlertWindow.this.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            layoutParams2.rightMargin = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            InteractAudienceAlertWindow.this.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    public final void b() {
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        l.b(duration, "animator");
        duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.b(0.25f, 0.1f, 0.25f, 0.1f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration.start();
    }

    /* compiled from: InteractAudienceAlertWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.ui.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.d(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            InteractAudienceAlertWindow.this.setAlpha(floatValue);
            InteractAudienceAlertWindow.this.setScaleX(floatValue);
            InteractAudienceAlertWindow.this.setScaleY(floatValue);
            if (floatValue == 0.0f) {
                ViewParent parent = InteractAudienceAlertWindow.this.getParent();
                if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                if (viewGroup != null) {
                    viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(InteractAudienceAlertWindow.this, View.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    public final void c() {
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        l.b(duration, "animator");
        duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.b(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration.start();
    }

    /* compiled from: InteractAudienceAlertWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "animation", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.ui.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.d(valueAnimator, "animation");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            InteractAudienceAlertWindow.this.setAlpha(floatValue);
            if (floatValue == 0.0f) {
                ViewParent parent = InteractAudienceAlertWindow.this.getParent();
                if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                if (viewGroup != null) {
                    viewGroup.removeView((View) ZeusTransformUtils.preCheckCast(InteractAudienceAlertWindow.this, View.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    public final void a(int i) {
        if (getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        int i2 = ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).bottomMargin;
        ValueAnimator duration = ValueAnimator.ofInt(i2, i2 + i).setDuration(300L);
        duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new e(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        l.b(duration, "animator");
        duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.b(0.25f, 0.1f, 0.25f, 0.1f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration.start();
    }

    /* compiled from: InteractAudienceAlertWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.ui.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = InteractAudienceAlertWindow.this.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            layoutParams2.bottomMargin = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            InteractAudienceAlertWindow.this.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }
}
