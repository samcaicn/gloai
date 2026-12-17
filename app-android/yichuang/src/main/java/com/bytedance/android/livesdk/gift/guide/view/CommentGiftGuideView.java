package com.bytedance.android.livesdk.gift.guide.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.gift.guide.model.CommentGiftGuideModel;
import com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: CommentGiftGuideView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0014J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\b\u0010\"\u001a\u00020\u0018H\u0014J\u0012\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010'\u001a\u00020\u0018H\u0002J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u001eH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/gift/guide/view/CommentGiftGuideView;", "Lcom/bytedance/android/live/gift/BaseCommentGiftGuideView;", "Landroidx/lifecycle/LifecycleOwner;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animator", "Landroid/animation/Animator;", "disposable", "Lio/reactivex/disposables/Disposable;", "enable", "", "isShow", "lifeCycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "startTime", "", "viewModel", "Lcom/bytedance/android/livesdk/gift/guide/viewmodel/CommentGiftGuideViewModel;", "checkAnimator", "", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "onAttachedToWindow", "onCommentChanged", "comment", "", "onCommentGiftGuideModelChanged", "mode", "Lcom/bytedance/android/livesdk/gift/guide/model/CommentGiftGuideModel;", "onDetachedFromWindow", "registerOnSendGiftListener", "listener", "Ljava/lang/Runnable;", "setGuideEnable", "startEnterAnimation", "startExitAnimation", "endType", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.guide.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentGiftGuideView extends com.bytedance.android.live.gift.BaseCommentGiftGuideView implements LifecycleOwner {
    public static final a a = new a(null);
    private final LifecycleRegistry b;
    private final CommentGiftGuideViewModel c;
    private Animator d;
    private Disposable e;
    private boolean f;
    private long g;
    private boolean h;
    private HashMap i;

    /* JADX WARN: Multi-variable type inference failed */
    public View a(int i) {
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.i.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: CommentGiftGuideView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "model", "Lcom/bytedance/android/livesdk/gift/guide/model/CommentGiftGuideModel;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<CommentGiftGuideModel> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(obj, CommentGiftGuideModel.class, "com.byted.broadcast.lite"));
        }

        public final void a(CommentGiftGuideModel commentGiftGuideModel) {
            CommentGiftGuideView.this.a(commentGiftGuideModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentGiftGuideView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.b.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            CommentGiftGuideView.this.b("time_up");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentGiftGuideView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.b.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ CommentGiftGuideView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CommentGiftGuideView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            java.lang.Class<androidx.fragment.app.FragmentActivity> r4 = androidx.fragment.app.FragmentActivity.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            androidx.lifecycle.ViewModelProvider r4 = androidx.lifecycle.ViewModelProviders.of(r4)
            java.lang.Class<com.bytedance.android.livesdk.gift.guide.c.a> r5 = com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel.class
            androidx.lifecycle.ViewModel r4 = r4.get(r5)
            java.lang.String r5 = "ViewModelProviders.of(co…ideViewModel::class.java)"
            kotlin.jvm.internal.l.b(r4, r5)
            java.lang.Class<com.bytedance.android.livesdk.gift.guide.c.a> r5 = com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.gift.guide.c.a r4 = (com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel) r4
            r2.c = r4
            r4 = 1
            r2.f = r4
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_comment_gift_guide_view
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_comment_gift_guide_view"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            androidx.lifecycle.LifecycleRegistry r3 = new androidx.lifecycle.LifecycleRegistry
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r4 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            androidx.lifecycle.LifecycleOwner r4 = (androidx.lifecycle.LifecycleOwner) r4
            r3.<init>(r4)
            r2.b = r3
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.CREATED
            r3.markState(r4)
            int r3 = com.byted.broadcast.lite.R.id.gift_info_bg
            java.lang.String r4 = "id"
            java.lang.String r5 = "gift_info_bg"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.a(r3)
            if (r3 == 0) goto L8b
            com.bytedance.android.livesdk.gift.guide.b.a$1 r4 = new com.bytedance.android.livesdk.gift.guide.b.a$1
            r4.<init>()
            java.lang.Class<android.view.View$OnClickListener> r5 = android.view.View.OnClickListener.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.view.View$OnClickListener r4 = (android.view.View.OnClickListener) r4
            r3.setOnClickListener(r4)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.guide.view.CommentGiftGuideView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: CommentGiftGuideView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/guide/view/CommentGiftGuideView$Companion;", "", "()V", "AUTO_DISMISS_DURATION", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public void a(String str) {
        if (this.f && str != null) {
            this.c.a(str);
        }
    }

    public void a(Runnable runnable) {
        this.c.a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public void setGuideEnable(boolean enable) {
        this.f = enable;
        if (enable) {
            return;
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        b("unmatched");
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.markState(Lifecycle.State.STARTED);
        this.c.a().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommentGiftGuideModel commentGiftGuideModel) {
        if (commentGiftGuideModel != null) {
            if (commentGiftGuideModel.getA()) {
                b();
                l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_icon_view, "id", "gift_icon_view")), HSImageView.class, "com.byted.broadcast.lite"), commentGiftGuideModel.getD());
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gift_diamond, "id", "gift_diamond")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "gift_diamond");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(commentGiftGuideModel.getF()), CharSequence.class, "com.byted.broadcast.lite"));
                DiamondConfig e2 = commentGiftGuideModel.getE();
                Integer valueOf = e2 != null ? Integer.valueOf(e2.getB()) : null;
                if (valueOf != null && valueOf.intValue() == 2) {
                    HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.coin_icon, "id", "coin_icon")), HSImageView.class, "com.byted.broadcast.lite");
                    DiamondConfig e3 = commentGiftGuideModel.getE();
                    l.a((ImageView) hSImageView, e3 != null ? e3.getD() : null);
                } else {
                    DiamondConfig e4 = commentGiftGuideModel.getE();
                    if (e4 != null) {
                        ImageModel valueOf2 = Integer.valueOf(e4.getC());
                        ImageModel imageModel = ((Number) ZeusTransformUtils.preCheckCast(valueOf2, Number.class, "com.byted.broadcast.lite")).intValue() > 0 ? valueOf2 : null;
                        if (imageModel != null) {
                            ((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.coin_icon, "id", "coin_icon")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(((Number) ZeusTransformUtils.preCheckCast(imageModel, Number.class, "com.byted.broadcast.lite")).intValue());
                        }
                    }
                }
                setTranslationX(getWidth());
                ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.comment_gift_guide_container, "id", "comment_gift_guide_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(commentGiftGuideModel.getC(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.comment_gift_guide_animation_view, "id", "comment_gift_guide_animation_view")), HSImageView.class, "com.byted.broadcast.lite");
                    if (hSImageView2 != null) {
                        hSImageView2.setVisibility(8);
                    }
                } else {
                    HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.comment_gift_guide_animation_view, "id", "comment_gift_guide_animation_view")), HSImageView.class, "com.byted.broadcast.lite");
                    if (hSImageView3 != null) {
                        hSImageView3.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse(commentGiftGuideModel.getC())).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j(), com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
                    }
                    HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.comment_gift_guide_animation_view, "id", "comment_gift_guide_animation_view")), HSImageView.class, "com.byted.broadcast.lite");
                    if (hSImageView4 != null) {
                        hSImageView4.setVisibility(0);
                    }
                }
                l.a((HSImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.comment_gift_guide_background, "id", "comment_gift_guide_background")), HSImageView.class, "com.byted.broadcast.lite"), commentGiftGuideModel.getB());
                postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, "com.byted.broadcast.lite"), 100L);
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gift_id", String.valueOf(commentGiftGuideModel.getG()));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gift_price", String.valueOf(commentGiftGuideModel.getF()));
                h.a().a("gift_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s()});
                return;
            }
            b("unmatched");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentGiftGuideView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/gift/guide/view/CommentGiftGuideView$onCommentGiftGuideModelChanged$1$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CommentGiftGuideView.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(this, "translationX", getWidth(), 0.0f), Animator.class, "com.byted.broadcast.lite");
        this.d = animator;
        if (animator != null) {
            animator.setDuration(200L);
            if (Build.VERSION.SDK_INT >= 21) {
                animator.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            }
            animator.start();
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = Observable.timer(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"));
        this.g = System.currentTimeMillis();
        this.h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        if (this.h) {
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
            }
            this.h = false;
            b();
            Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(this, "translationX", 0.0f, getWidth()), Animator.class, "com.byted.broadcast.lite");
            this.d = animator;
            if (animator != null) {
                animator.setDuration(200L);
                if (Build.VERSION.SDK_INT >= 21) {
                    animator.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.4f, 0.8f, 0.74f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
                }
                animator.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new f(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
                animator.start();
            }
            CommentGiftGuideModel commentGiftGuideModel = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.c.a().getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
            if (commentGiftGuideModel != null) {
                commentGiftGuideModel.a(false);
            }
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            CommentGiftGuideModel commentGiftGuideModel2 = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.c.a().getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
            map.put("gift_id", String.valueOf(commentGiftGuideModel2 != null ? commentGiftGuideModel2.getG() : 0L));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            CommentGiftGuideModel commentGiftGuideModel3 = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.c.a().getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
            map2.put("gift_price", (commentGiftGuideModel3 != null ? Integer.valueOf(commentGiftGuideModel3.getF()) : 0L).toString());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(((float) (System.currentTimeMillis() - this.g)) / 1000.0f));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("end_type", str);
            h.a().a("gift_guide_end", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s()});
        }
    }

    /* compiled from: CommentGiftGuideView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/guide/view/CommentGiftGuideView$startExitAnimation$1$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/SimpleAnimatorListenerImpl;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "isReverse", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.b.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends com.bytedance.android.livesdk.gift.platform.core.ui.a {
        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation, boolean isReverse) {
            super.onAnimationStart(animation, isReverse);
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(CommentGiftGuideView.this.a(ZeusTransformUtils.mapRes(R.id.comment_gift_guide_container, "id", "comment_gift_guide_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            if (constraintLayout != null) {
                constraintLayout.setVisibility(4);
            }
        }
    }

    private final void b() {
        Animator animator = this.d;
        if (animator != null) {
            if (!animator.isRunning()) {
                animator = null;
            }
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.markState(Lifecycle.State.DESTROYED);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        CommentGiftGuideModel commentGiftGuideModel = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.c.a().getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
        if (commentGiftGuideModel != null && commentGiftGuideModel.getA()) {
            b("user_pack_up");
        }
        this.c.a().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(this.b, Lifecycle.class, "com.byted.broadcast.lite");
    }
}
