package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: ComboBottomAnimationView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboBottomAnimationView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bottomBgHeight", "", "disposable", "Lio/reactivex/disposables/Disposable;", "inLevel1", "", "inLevel2", "startBgAnimation", "onComboChanged", "", "combo", "release", "updateInterval", "interval", "", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ComboBottomAnimationView extends FrameLayout {
    public static final a a = new a(null);
    private Disposable b;
    private boolean c;
    private boolean d;
    private boolean e;
    private float f;
    private HashMap g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ComboBottomAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements Action {
        public static final e a = new e();

        e() {
        }

        public final void run() {
        }
    }

    public ComboBottomAnimationView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ComboBottomAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            final LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ComboBottomAnimationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(ComboBottomAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_bottom_effect_container, "id", "combo_bottom_effect_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.addView((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite"));
            }
            ComboBottomAnimationView.this.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.ComboBottomAnimationView.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    lottieAnimationView.setAnimation("combo/ttlive_gift_combo_bottom_effect.json");
                    lottieAnimationView.addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.gift.platform.core.ui.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.ComboBottomAnimationView.c.1.1
                        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation) {
                            FrameLayout frameLayout2;
                            super.onAnimationEnd(animation);
                            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(ComboBottomAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_bottom_effect_container, "id", "combo_bottom_effect_container")), FrameLayout.class, "com.byted.broadcast.lite");
                            if ((frameLayout3 != null ? frameLayout3.indexOfChild((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite")) : -1) < 0 || (frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(ComboBottomAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_bottom_effect_container, "id", "combo_bottom_effect_container")), FrameLayout.class, "com.byted.broadcast.lite")) == null) {
                                return;
                            }
                            frameLayout2.removeView((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite"));
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation, boolean isReverse) {
                            FrameLayout frameLayout2;
                            super.onAnimationEnd(animation, isReverse);
                            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(ComboBottomAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_bottom_effect_container, "id", "combo_bottom_effect_container")), FrameLayout.class, "com.byted.broadcast.lite");
                            if ((frameLayout3 != null ? frameLayout3.indexOfChild((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite")) : -1) < 0 || (frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(ComboBottomAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_bottom_effect_container, "id", "combo_bottom_effect_container")), FrameLayout.class, "com.byted.broadcast.lite")) == null) {
                                return;
                            }
                            frameLayout2.removeView((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite"));
                        }
                    }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
            lottieAnimationView.playAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ComboBottomAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ ComboBottomAnimationView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ComboBottomAnimationView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_base_gift_combo_bottom_animation_view
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_base_gift_combo_bottom_animation_view"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.ComboBottomAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: ComboBottomAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboBottomAnimationView$Companion;", "", "()V", "LOTTIE_RES", "", "MAX_BG_ANIMATION_COMBO", "", "MIN_BG_ANIMATION_COMBO", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(int i) {
        View b2;
        if (i < 188) {
            Disposable disposable = this.b;
            if (disposable != null) {
                disposable.dispose();
            }
            this.c = false;
            this.d = false;
            this.e = false;
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_bottom_effect_container, "id", "combo_bottom_effect_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            View b3 = b(ZeusTransformUtils.mapRes(R.id.combo_bottom_bg, "id", "combo_bottom_bg"));
            if (b3 != null) {
                b3.setVisibility(4);
            }
            View b4 = b(ZeusTransformUtils.mapRes(R.id.combo_bottom_bg, "id", "combo_bottom_bg"));
            if (b4 != null) {
                b4.setTranslationY(0.0f);
                return;
            }
            return;
        }
        if (188 <= i && 520 >= i) {
            if (!this.e && (b2 = b(ZeusTransformUtils.mapRes(R.id.combo_bottom_bg, "id", "combo_bottom_bg"))) != null) {
                b2.post((Runnable) ZeusTransformUtils.preCheckCast(new b(b2, this), Runnable.class, "com.byted.broadcast.lite"));
            }
            float f = this.f;
            float f2 = f - (((i - 188) / 332) * f);
            View b5 = b(ZeusTransformUtils.mapRes(R.id.combo_bottom_bg, "id", "combo_bottom_bg"));
            if (b5 != null) {
                b5.setTranslationY(f2);
            }
        }
        boolean z = this.c;
        if (!z && i >= 520) {
            this.c = true;
            a(3000L);
        } else {
            if (!z || this.d || i < 1314) {
                return;
            }
            this.d = true;
            a(2000L);
        }
    }

    /* compiled from: ComboBottomAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboBottomAnimationView$onComboChanged$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ ComboBottomAnimationView b;

        b(View view, ComboBottomAnimationView comboBottomAnimationView) {
            this.a = view;
            this.b = comboBottomAnimationView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.e = true;
            this.b.f = this.a.getHeight();
            this.a.setTranslationY(this.b.f);
            this.a.setVisibility(0);
        }
    }

    public final void a() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_bottom_effect_container, "id", "combo_bottom_effect_container")), FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.c = false;
        this.d = false;
        View b2 = b(ZeusTransformUtils.mapRes(R.id.combo_bottom_bg, "id", "combo_bottom_bg"));
        if (b2 != null) {
            b2.setVisibility(4);
        }
        View b3 = b(ZeusTransformUtils.mapRes(R.id.combo_bottom_bg, "id", "combo_bottom_bg"));
        if (b3 != null) {
            b3.setTranslationY(0.0f);
        }
    }

    private final void a(long j) {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = com.bytedance.android.livesdk.utils.c.b.a(0L, j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"), (Action) ZeusTransformUtils.preCheckCast(e.a, Action.class, "com.byted.broadcast.lite"));
    }
}
