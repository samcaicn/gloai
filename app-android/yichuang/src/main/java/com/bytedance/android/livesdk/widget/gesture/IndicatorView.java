package com.bytedance.android.livesdk.widget.gesture;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: IndicatorView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0012\b&\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000eH\u0016J\u001c\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0002J\b\u0010(\u001a\u00020$H\u0016J\b\u0010)\u001a\u00020$H\u0016J\b\u0010*\u001a\u00020$H\u0016J\b\u0010+\u001a\u00020$H\u0016J\b\u0010,\u001a\u00020-H&J\b\u0010.\u001a\u00020\bH\u0002J\b\u0010/\u001a\u00020\u000eH&J\b\u00100\u001a\u00020\u000eH&J\b\u00101\u001a\u00020\u000eH&J\b\u00102\u001a\u00020$H\u0016J\b\u00103\u001a\u00020$H\u0016J\b\u00104\u001a\u00020$H\u0014J\b\u00105\u001a\u00020$H\u0014J\u0010\u00106\u001a\u00020$2\u0006\u00107\u001a\u00020\u000eH\u0004J\u0010\u00108\u001a\u00020$2\u0006\u00107\u001a\u00020\u000eH&J\b\u00109\u001a\u00020$H\u0016J\b\u0010:\u001a\u00020$H\u0002J\u0010\u0010;\u001a\u00020$2\u0006\u00107\u001a\u00020\u000eH\u0002J\u0010\u0010<\u001a\u00020$2\u0006\u00107\u001a\u00020\u000eH\u0002J\b\u0010=\u001a\u00020$H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012¨\u0006?"}, d2 = {"Lcom/bytedance/android/livesdk/widget/gesture/IndicatorView;", "Landroid/widget/LinearLayout;", "Lcom/bytedance/android/livesdk/widget/gesture/IIndicatorView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "animator", "Landroid/view/ViewPropertyAnimator;", "currentValue", "", "getCurrentValue", "()F", "setCurrentValue", "(F)V", "icon", "Landroid/widget/ImageView;", "iconIdx", "mTimerSubscriber", "Lio/reactivex/disposables/Disposable;", "percent", "getPercent", "setPercent", "progressBar", "Landroid/widget/ProgressBar;", "stepValue", "getStepValue", "setStepValue", "afterUserAction", "", "newValue", "alpha", "", "target", "listener", "Landroid/animation/AnimatorListenerAdapter;", "beforeUserAction", "decrease", "delayFadeOut", "fadeIn", "getIconArray", "", "getLayoutId", "getMaxValue", "getMinValue", "getSystemValue", "hide", "increase", "onDetachedFromWindow", "onFinishInflate", "onValueUpdated", "value", "setValue", "tryCancelFadeOutTimer", "tryFadeIn", "updateIcon", "updateProgressBar", "updateStatus", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.widget.gesture.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class IndicatorView extends LinearLayout implements IIndicatorView {
    public static final a b = new a(null);
    private float a;
    private float c;
    private float d;
    private ImageView e;
    private ProgressBar f;
    private Disposable g;
    private ViewPropertyAnimator h;
    private int i;

    public IndicatorView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, 0, 12, null);
    }

    public abstract int[] getIconArray();

    public abstract float getMaxValue();

    public abstract float getMinValue();

    public abstract float getSystemValue();

    public abstract void setValue(float value);

    /* compiled from: IndicatorView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.gesture.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Long l) {
            IndicatorView.this.a(0, (AnimatorListenerAdapter) ZeusTransformUtils.preCheckCast(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.widget.gesture.d.b.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    IndicatorView.this.d();
                }
            }, AnimatorListenerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: IndicatorView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.gesture.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            l.d(th, "throwable");
            Logger.e(th.getMessage());
        }
    }

    public static final /* synthetic */ ProgressBar a(IndicatorView indicatorView) {
        ProgressBar progressBar = indicatorView.f;
        if (progressBar == null) {
            l.c("progressBar");
        }
        return progressBar;
    }

    public /* synthetic */ IndicatorView(Context context, AttributeSet attributeSet, int i, int i2, int i3, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public IndicatorView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r5, r0)
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Class<android.util.AttributeSet> r5 = android.util.AttributeSet.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r5, r0)
            android.util.AttributeSet r3 = (android.util.AttributeSet) r3
            java.lang.String r5 = "ctx"
            kotlin.jvm.internal.l.d(r2, r5)
            r1.<init>(r2, r3, r4)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.a = r3
            int r3 = r1.getLayoutId()
            java.lang.Class<android.view.ViewGroup> r4 = android.view.ViewGroup.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r0)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r2, r3, r4, r0)
            android.view.ViewPropertyAnimator r2 = r1.animate()
            java.lang.String r3 = "animate()"
            kotlin.jvm.internal.l.b(r2, r3)
            r1.h = r2
            float r2 = r1.getMaxValue()
            r3 = 10
            float r3 = (float) r3
            float r2 = r2 / r3
            r1.c = r2
            r3 = 0
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L4c
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r1.c = r2
        L4c:
            r2 = -1
            r1.i = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.gesture.IndicatorView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    /* compiled from: IndicatorView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/widget/gesture/IndicatorView$Companion;", "", "()V", "ANIM_DURATION", "", "DELAY_DURATION", "INVALID_VALUE", "", "STEP_COUNT", "", "TAG", "", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.gesture.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* renamed from: getCurrentValue, reason: from getter */
    public final float getA() {
        return this.a;
    }

    public final void setCurrentValue(float f) {
        this.a = f;
    }

    /* renamed from: getStepValue, reason: from getter */
    public final float getC() {
        return this.c;
    }

    public final void setStepValue(float f) {
        this.c = f;
    }

    /* renamed from: getPercent, reason: from getter */
    public final float getD() {
        return this.d;
    }

    public final void setPercent(float f) {
        this.d = f;
    }

    private final int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_brightness_volume_indicator_layout, "layout", "ttlive_brightness_volume_indicator_layout");
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.indicator_icon, "id", "indicator_icon"));
        l.b(findViewById, "findViewById(R.id.indicator_icon)");
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.progress_bar, "id", "progress_bar"));
        l.b(findViewById2, "findViewById(R.id.progress_bar)");
        this.f = (ProgressBar) ZeusTransformUtils.preCheckCast(findViewById2, ProgressBar.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void g() {
        c(getSystemValue());
        d(getSystemValue());
    }

    public void h() {
        Logger.d("IndicatorView", "fadeIn, isVisible=" + getVisibility() + ", alpha=" + getAlpha());
        setVisibility(0);
        a(this, 1, null, 2, null);
    }

    public void i() {
        Disposable disposable = this.g;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        disposable.dispose();
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IIndicatorView
    public void c() {
        Logger.d("IndicatorView", "fadeOut, isVisible=" + getVisibility() + ", alpha=" + getAlpha());
        this.g = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void a(IndicatorView indicatorView, int i, AnimatorListenerAdapter animatorListenerAdapter, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: alpha");
        }
        if ((i2 & 2) != 0) {
            animatorListenerAdapter = (AnimatorListenerAdapter) ZeusTransformUtils.preCheckCast((Object) null, AnimatorListenerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        indicatorView.a(i, animatorListenerAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, AnimatorListenerAdapter animatorListenerAdapter) {
        this.h.setDuration(200L).alpha(i).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(animatorListenerAdapter, Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).start();
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IIndicatorView
    public void d() {
        setAlpha(0.0f);
        setVisibility(4);
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IIndicatorView
    public void e() {
        Logger.d("IndicatorView", "increase, isVisible=" + getVisibility() + ", alpha=" + getAlpha() + ", currentValue=" + this.a);
        a();
        float f = this.a + this.c;
        if (f > getMaxValue()) {
            f = getMaxValue();
        }
        a(f);
    }

    @Override // com.bytedance.android.livesdk.widget.gesture.IIndicatorView
    public void f() {
        Logger.d("IndicatorView", "decrease, isVisible=" + getVisibility() + ", alpha=" + getAlpha() + ", currentValue=" + this.a);
        a();
        float f = this.a - this.c;
        if (f < getMinValue()) {
            f = getMinValue();
        }
        a(f);
    }

    public void a() {
        b();
        i();
        this.a = getSystemValue();
        g();
    }

    public boolean a(float f) {
        if (f == this.a) {
            return false;
        }
        setValue(f);
        this.a = f;
        return true;
    }

    private final void b() {
        if (isShown()) {
            return;
        }
        h();
    }

    public final void b(float f) {
        c(f);
        d(f);
    }

    private final void c(float f) {
        if (getIconArray().length == 0) {
            return;
        }
        if (getIconArray().length == 1) {
            ImageView imageView = this.e;
            if (imageView == null) {
                l.c("icon");
            }
            imageView.setImageResource(getIconArray()[0]);
            return;
        }
        float maxValue = (getMaxValue() - getMinValue()) / (getIconArray().length - 1);
        int i = f > getMinValue() ? 1 : 0;
        if (f > maxValue) {
            while (f > maxValue) {
                f -= maxValue;
                i++;
            }
        }
        if (this.i == i || i >= getIconArray().length) {
            return;
        }
        this.i = i;
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            l.c("icon");
        }
        imageView2.setImageResource(getIconArray()[i]);
        Logger.d("IndicatorView", "updateIcon, icon index=" + i);
    }

    private final void d(float f) {
        this.d = (100 * f) / getMaxValue();
        ProgressBar progressBar = this.f;
        if (progressBar == null) {
            l.c("progressBar");
        }
        progressBar.post((Runnable) ZeusTransformUtils.preCheckCast(new d(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndicatorView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.widget.gesture.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (Build.VERSION.SDK_INT >= 24) {
                IndicatorView.a(IndicatorView.this).setProgress((int) IndicatorView.this.getD(), true);
            } else {
                IndicatorView.a(IndicatorView.this).setProgress((int) IndicatorView.this.getD());
            }
            Logger.d("IndicatorView", "updateProgressBar, progress=" + IndicatorView.a(IndicatorView.this).getProgress());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        this.h.cancel();
    }
}
