package com.bytedance.android.live.effect.soundeffect;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: AudioWaveView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\"\u001a\u00020\tH\u0002J\u0006\u0010#\u001a\u00020\fJ\u0006\u0010$\u001a\u00020\fJ\u000e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u000eJ\u0018\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\tH\u0014J\u0006\u0010*\u001a\u00020!J\u0006\u0010+\u001a\u00020!R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animatorStop", "", "lastData", "", "random", "Ljava/util/Random;", "waveAnimatorList", "Ljava/util/ArrayList;", "Landroid/animation/ValueAnimator;", "waveAnimatorTime", "", "waveCorner", "waveCount", "waveEndColor", "waveList", "Landroid/view/View;", "waveMargin", "waveMaxHeight", "waveMinHeight", "waveStartColor", "waveWidth", "addWaves", "", "getViewAnimatorHeight", "hasAnimatorData", "isAnimatorStop", "onDataReceived", "data", "onVisibilityChanged", "changedView", "visibility", "startAnimation", "stopAnimation", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudioWaveView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4037a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<View> f4038b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<ValueAnimator> f4039c;
    private volatile short[] d;
    private Random e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private long n;
    private boolean o;

    /* compiled from: AudioWaveView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView$Companion;", "", "()V", "DEFAULT_WAVE_ANIMATOR", "", "DEFAULT_WAVE_CORNER", "", "DEFAULT_WAVE_COUNT", "", "DEFAULT_WAVE_END_COLOR", "", "DEFAULT_WAVE_MAX_HEIGHT", "DEFAULT_WAVE_MIN_HEIGHT", "DEFAULT_WAVE_START_COLOR", "DEFAULT_WAVE_WIDTH", "WaveAnimatorListener", "WaveUpdateListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: AudioWaveView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView$Companion$WaveUpdateListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "animatorView", "Landroid/view/View;", "(Landroid/view/View;)V", "getAnimatorView", "()Landroid/view/View;", "onAnimationUpdate", "", "animation", "Landroid/animation/ValueAnimator;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class b implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a, reason: collision with root package name */
            private final View f4042a;

            public b(View view) {
                l.d(view, "animatorView");
                this.f4042a = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                l.d(animation, "animation");
                View view = this.f4042a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Object animatedValue = animation.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                layoutParams.height = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
                view.requestLayout();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: AudioWaveView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView$Companion$WaveAnimatorListener;", "Landroid/animation/AnimatorListenerAdapter;", "waveView", "Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView;", "animator", "Landroid/animation/ValueAnimator;", "(Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView;Landroid/animation/ValueAnimator;)V", "getAnimator", "()Landroid/animation/ValueAnimator;", "getWaveView", "()Lcom/bytedance/android/live/effect/soundeffect/AudioWaveView;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.effect.soundeffect.AudioWaveView$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0107a extends AnimatorListenerAdapter {

            /* renamed from: a, reason: collision with root package name */
            private final AudioWaveView f4040a;

            /* renamed from: b, reason: collision with root package name */
            private final ValueAnimator f4041b;

            public C0107a(AudioWaveView audioWaveView, ValueAnimator valueAnimator) {
                l.d(audioWaveView, "waveView");
                l.d(valueAnimator, "animator");
                this.f4040a = audioWaveView;
                this.f4041b = valueAnimator;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                l.d(animation, "animation");
                if (this.f4040a.getO()) {
                    return;
                }
                ValueAnimator valueAnimator = this.f4041b;
                int viewAnimatorHeight = this.f4040a.getViewAnimatorHeight();
                valueAnimator.setIntValues(this.f4040a.g, viewAnimatorHeight);
                valueAnimator.setDuration((this.f4040a.n * viewAnimatorHeight) / this.f4040a.f);
                valueAnimator.start();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AudioWaveView(android.content.Context r3, android.util.AttributeSet r4) {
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
            r0 = 0
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.soundeffect.AudioWaveView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AudioWaveView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4, r5, r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3.f4038b = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r3.f4039c = r6
            java.util.Random r6 = new java.util.Random
            r6.<init>()
            r3.e = r6
            r6 = 1
            r3.o = r6
            if (r5 == 0) goto Lfc
            int[] r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave
            android.content.res.TypedArray r5 = r4.obtainStyledAttributes(r5, r6)
            if (r5 == 0) goto Lfc
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_max_height
            java.lang.String r0 = "styleable"
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_max_height"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r1 = 1103101952(0x41c00000, float:24.0)
            float r1 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r1)
            float r6 = r5.getDimension(r6, r1)
            int r6 = (int) r6
            r3.f = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_min_height
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_min_height"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r1 = 1082130432(0x40800000, float:4.0)
            float r2 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r1)
            float r6 = r5.getDimension(r6, r2)
            int r6 = (int) r6
            r3.g = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_margin
            java.lang.String r2 = "ttlive_chat_audio_wave_wave_margin"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r2)
            float r1 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r1)
            float r6 = r5.getDimension(r6, r1)
            int r6 = (int) r6
            r3.h = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_width
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_width"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r1 = 1073741824(0x40000000, float:2.0)
            float r1 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r1)
            float r6 = r5.getDimension(r6, r1)
            int r6 = (int) r6
            r3.i = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_corner
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_corner"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = com.bytedance.common.utility.UIUtils.dip2Px(r4, r1)
            float r6 = r5.getDimension(r6, r1)
            int r6 = (int) r6
            r3.j = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_start_color
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_start_color"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            java.lang.String r1 = "#FF6397"
            int r1 = android.graphics.Color.parseColor(r1)
            int r6 = r5.getColor(r6, r1)
            r3.k = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_end_color
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_end_color"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            java.lang.String r1 = "#FF307A"
            int r1 = android.graphics.Color.parseColor(r1)
            int r6 = r5.getColor(r6, r1)
            r3.l = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_count
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_count"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r1 = 13
            int r6 = r5.getInt(r6, r1)
            r3.m = r6
            int r6 = com.byted.broadcast.lite.R.styleable.ttlive_chat_audio_wave_wave_animator_time
            java.lang.String r1 = "ttlive_chat_audio_wave_wave_animator_time"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r1)
            r0 = 300(0x12c, double:1.48E-321)
            int r1 = (int) r0
            int r6 = r5.getInt(r6, r1)
            long r0 = (long) r6
            r3.n = r0
            r5.recycle()
        Lfc:
            r3.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.soundeffect.AudioWaveView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int red = Color.red(this.k);
        float red2 = (Color.red(this.l) - red) / this.m;
        int green = Color.green(this.k);
        float green2 = (Color.green(this.l) - green) / this.m;
        int blue = Color.blue(this.k);
        float blue2 = Color.blue(this.l) - blue;
        int i = this.m;
        float f = blue2 / i;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            View view = new View(context2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.i, this.g);
            int i4 = this.h;
            layoutParams.setMargins(i4 >> 1, i2, i4 >> 1, i2);
            view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(this.j);
            float f2 = i3;
            gradientDrawable.setColor(Color.rgb(((int) (red2 * f2)) + red, ((int) (green2 * f2)) + green, ((int) (f2 * f)) + blue));
            view.setBackground((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, "com.byted.broadcast.lite"));
            this.f4038b.add(view);
            addView(view);
            ArrayList<ValueAnimator> arrayList = this.f4039c;
            ValueAnimator ofInt = ValueAnimator.ofInt(1, 2);
            ofInt.setRepeatCount(1);
            ofInt.setRepeatMode(2);
            ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a.b(view), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            l.b(ofInt, "this");
            ofInt.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a.C0107a(this, ofInt), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            arrayList.add(ofInt);
            i3++;
            context2 = context2;
            i2 = 0;
        }
    }

    public final void a(short[] sArr) {
        l.d(sArr, "data");
        this.d = sArr;
    }

    public final void a() {
        this.o = false;
        Iterator<ValueAnimator> it = this.f4039c.iterator();
        while (it.hasNext()) {
            ValueAnimator valueAnimator = (ValueAnimator) ZeusTransformUtils.preCheckCast(it.next(), ValueAnimator.class, "com.byted.broadcast.lite");
            int viewAnimatorHeight = getViewAnimatorHeight();
            valueAnimator.setIntValues(this.g, viewAnimatorHeight);
            valueAnimator.setDuration((this.n * viewAnimatorHeight) / this.f);
            valueAnimator.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getViewAnimatorHeight() {
        if (this.d != null) {
            short[] sArr = this.d;
            if (sArr == null) {
                l.a();
            }
            if (!(sArr.length == 0)) {
                if (this.d == null) {
                    l.a();
                }
                Random random = this.e;
                if (this.d == null) {
                    l.a();
                }
                float abs = (3 * Math.abs(r0[random.nextInt(r2.length)])) / 32767;
                double d = abs;
                if (d > 0.6d) {
                    return this.f;
                }
                if (d < 0.1d) {
                    return this.g;
                }
                return RangesKt.coerceAtMost((int) (((r0 - r2) * abs) + this.g), this.f);
            }
        }
        return this.g;
    }

    public final void b() {
        ArrayList<ValueAnimator> arrayList = this.f4039c;
        if (arrayList == null) {
            return;
        }
        Iterator<ValueAnimator> it = arrayList.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) ZeusTransformUtils.preCheckCast(it.next(), ValueAnimator.class, "com.byted.broadcast.lite")).cancel();
        }
        this.o = true;
        this.d = (short[]) null;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int visibility) {
        l.d(changedView, "changedView");
        if (visibility != 0) {
            b();
        }
    }
}
