package com.bytedance.android.livesdk.chatroom.viewmodule.digg.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.BezierEvaluator;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.DiggABHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.SEvaluator;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.random.d;
import kotlin.u;

/* compiled from: BottomSelfDiggView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J.\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015J>\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015J\u0006\u0010\u001b\u001a\u00020\u0010J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u001a\u0012\b\u0012\u00060\u000bR\u00020\u00000\nj\f\u0012\b\u0012\u00060\u000bR\u00020\u0000`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint", "Landroid/graphics/Paint;", "runningAnimations", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation;", "Lkotlin/collections/ArrayList;", "showSelfCount", "", "animate", "", "selfBitmap", "Landroid/graphics/Bitmap;", "iconBitmap", "startPointOnScreen", "Landroid/graphics/PointF;", "controlPointOnScreen", "endPointOnScreen", "animateOptimally", "consecutiveDiggCount", "extraControlPoint", "clear", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "RunningAnimation", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BottomSelfDiggView extends View {

    @Deprecated
    public static final a a = new a(null);
    private static final int e = an.a(42.0f);
    private static final int f = an.a(32.0f);
    private static final int g = an.a(29.0f);
    private static final int h = an.a(26.0f);
    private final Paint b;
    private final ArrayList<b> c;
    private int d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BottomSelfDiggView(android.content.Context r3, android.util.AttributeSet r4) {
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
            java.lang.String r0 = "attributeSet"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r4 = 1
            r3.setAntiAlias(r4)
            r2.b = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.BottomSelfDiggView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void a(Bitmap bitmap, Bitmap bitmap2, PointF pointF, PointF pointF2, PointF pointF3) {
        l.d(bitmap, "selfBitmap");
        l.d(bitmap2, "iconBitmap");
        l.d(pointF, "startPointOnScreen");
        l.d(pointF2, "controlPointOnScreen");
        l.d(pointF3, "endPointOnScreen");
        this.c.add(new b(this, true, bitmap, bitmap2, pointF, pointF2, pointF3, null));
    }

    public final void a(int i, Bitmap bitmap, Bitmap bitmap2, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        l.d(bitmap, "selfBitmap");
        l.d(bitmap2, "iconBitmap");
        l.d(pointF, "startPointOnScreen");
        l.d(pointF2, "controlPointOnScreen");
        l.d(pointF3, "endPointOnScreen");
        l.d(pointF4, "extraControlPoint");
        boolean z = true;
        if (i == 1) {
            this.d = d.a_.a(2, 5);
        }
        if (Math.abs(i - this.d) < 2) {
            this.d += d.a_.a(2, 5);
        } else {
            z = false;
        }
        this.c.add(new b(this, z, bitmap, bitmap2, pointF, pointF2, pointF3, pointF4));
    }

    public final void a() {
        Iterator<b> it = this.c.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).g();
            it.remove();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
            float f2 = 0;
            if (bVar.getB().width() > f2) {
                this.b.setAlpha(bVar.getF());
                if (!bVar.getI().isRecycled()) {
                    canvas.drawBitmap(bVar.getI(), (Rect) null, bVar.getB(), this.b);
                }
            }
            if (bVar.getC().width() > f2) {
                this.b.setAlpha(bVar.getG());
                if (!bVar.getJ().isRecycled()) {
                    canvas.drawBitmap(bVar.getJ(), (Rect) null, bVar.getC(), this.b);
                }
            }
        }
    }

    /* compiled from: BottomSelfDiggView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\fJ\u0006\u0010*\u001a\u00020+J \u0010,\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J2\u0010-\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010.\u001a\u00020\u000eH\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010%\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u001a\u0010'\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 ¨\u0006/"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation;", "", "showSelf", "", "selfBitmap", "Landroid/graphics/Bitmap;", "iconBitmap", "startPoint", "Landroid/graphics/PointF;", "controlPoint", "endPoint", "extraControlPoint", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView;ZLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;)V", "animatorSet", "Landroid/animation/AnimatorSet;", "iconAlpha", "", "getIconAlpha", "()I", "setIconAlpha", "(I)V", "getIconBitmap", "()Landroid/graphics/Bitmap;", "iconRectF", "Landroid/graphics/RectF;", "getIconRectF", "()Landroid/graphics/RectF;", "iconScale", "", "getIconScale", "()F", "setIconScale", "(F)V", "selfAlpha", "getSelfAlpha", "setSelfAlpha", "getSelfBitmap", "selfRectF", "getSelfRectF", "selfScale", "getSelfScale", "setSelfScale", "clear", "", "createAndStartAnim", "createAndStartOptimizationAnim", "createAvatarIconSwitchAnim", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class b {
        final /* synthetic */ BottomSelfDiggView a;
        private final RectF b;
        private final RectF c;
        private float d;
        private float e;
        private int f;
        private int g;
        private final AnimatorSet h;
        private final Bitmap i;
        private final Bitmap j;

        public b(BottomSelfDiggView bottomSelfDiggView, boolean z, Bitmap bitmap, Bitmap bitmap2, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
            AnimatorSet a2;
            kotlin.jvm.internal.l.d(bitmap, "selfBitmap");
            kotlin.jvm.internal.l.d(bitmap2, "iconBitmap");
            kotlin.jvm.internal.l.d(pointF, "startPoint");
            kotlin.jvm.internal.l.d(pointF2, "controlPoint");
            kotlin.jvm.internal.l.d(pointF3, "endPoint");
            this.a = bottomSelfDiggView;
            this.i = bitmap;
            this.j = bitmap2;
            this.b = new RectF();
            this.c = new RectF();
            this.d = 1.0f;
            this.f = (int) 153.0d;
            if (DiggABHelper.a.d()) {
                a2 = a(z, pointF2, pointF, pointF3, pointF4);
            } else {
                a2 = a(pointF2, pointF, pointF3);
            }
            this.h = a2;
        }

        /* renamed from: h, reason: from getter */
        public final Bitmap getI() {
            return this.i;
        }

        /* renamed from: i, reason: from getter */
        public final Bitmap getJ() {
            return this.j;
        }

        /* renamed from: a, reason: from getter */
        public final RectF getB() {
            return this.b;
        }

        /* renamed from: b, reason: from getter */
        public final RectF getC() {
            return this.c;
        }

        public final void a(float f2) {
            this.d = f2;
        }

        /* renamed from: c, reason: from getter */
        public final float getD() {
            return this.d;
        }

        public final void b(float f2) {
            this.e = f2;
        }

        /* renamed from: d, reason: from getter */
        public final float getE() {
            return this.e;
        }

        public final void a(int i2) {
            this.f = i2;
        }

        /* renamed from: e, reason: from getter */
        public final int getF() {
            return this.f;
        }

        public final void b(int i2) {
            this.g = i2;
        }

        /* renamed from: f, reason: from getter */
        public final int getG() {
            return this.g;
        }

        private final AnimatorSet a(PointF pointF, PointF pointF2, PointF pointF3) {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofObject = ValueAnimator.ofObject((TypeEvaluator) ZeusTransformUtils.preCheckCast(new BezierEvaluator(pointF), TypeEvaluator.class, "com.byted.broadcast.lite"), pointF2, pointF3);
            a unused = BottomSelfDiggView.a;
            ofObject.setDuration(1400L);
            ofObject.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(pointF, pointF2, pointF3), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofObject.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new C0082b(pointF, pointF2, pointF3), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.15f);
            a unused2 = BottomSelfDiggView.a;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(pointF, pointF2, pointF3), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.15f, 1.0f);
            a unused3 = BottomSelfDiggView.a;
            ofFloat2.setDuration(100L);
            ofFloat2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(pointF, pointF2, pointF3), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            a unused4 = BottomSelfDiggView.a;
            ofFloat2.setStartDelay(200L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            a unused5 = BottomSelfDiggView.a;
            ofFloat3.setDuration(150L);
            a unused6 = BottomSelfDiggView.a;
            ofFloat3.setStartDelay(675L);
            ofFloat3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new e(pointF, pointF2, pointF3), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 0.8f);
            a unused7 = BottomSelfDiggView.a;
            ofFloat4.setDuration(150L);
            a unused8 = BottomSelfDiggView.a;
            ofFloat4.setStartDelay(725L);
            ofFloat4.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofFloat4.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new f(pointF, pointF2, pointF3), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofInt = ValueAnimator.ofInt(NormalGiftView.ALPHA_255, 0);
            ofInt.setDuration(525L);
            ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new g(pointF, pointF2, pointF3), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofInt.setStartDelay(875L);
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofObject, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.start();
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartAnim$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;

            a(PointF pointF, PointF pointF2, PointF pointF3) {
                this.b = pointF;
                this.c = pointF2;
                this.d = pointF3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type android.graphics.PointF");
                }
                PointF pointF = (PointF) ZeusTransformUtils.preCheckCast(animatedValue, PointF.class, "com.byted.broadcast.lite");
                RectF b = b.this.getB();
                float f = pointF.x;
                a unused = BottomSelfDiggView.a;
                float f2 = 2;
                b.left = f - ((BottomSelfDiggView.f * b.this.getD()) / f2);
                float f3 = pointF.y;
                a unused2 = BottomSelfDiggView.a;
                b.top = f3 - ((BottomSelfDiggView.f * b.this.getD()) / f2);
                float f4 = b.left;
                a unused3 = BottomSelfDiggView.a;
                b.right = f4 + (BottomSelfDiggView.f * b.this.getD());
                float f5 = b.top;
                a unused4 = BottomSelfDiggView.a;
                b.bottom = f5 + (BottomSelfDiggView.f * b.this.getD());
                RectF c = b.this.getC();
                float f6 = pointF.x;
                a unused5 = BottomSelfDiggView.a;
                c.left = f6 - ((BottomSelfDiggView.e * b.this.getE()) / f2);
                float f7 = pointF.y;
                a unused6 = BottomSelfDiggView.a;
                c.top = f7 - ((BottomSelfDiggView.e * b.this.getE()) / f2);
                float f8 = c.left;
                a unused7 = BottomSelfDiggView.a;
                c.right = f8 + (BottomSelfDiggView.e * b.this.getE());
                float f9 = c.top;
                a unused8 = BottomSelfDiggView.a;
                c.bottom = f9 + (BottomSelfDiggView.e * b.this.getE());
                b.this.a.invalidate();
            }
        }

        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartAnim$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$2"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.BottomSelfDiggView$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0082b extends AnimatorListenerAdapter {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;

            C0082b(PointF pointF, PointF pointF2, PointF pointF3) {
                this.b = pointF;
                this.c = pointF2;
                this.d = pointF3;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                b.this.a.c.remove(b.this);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartAnim$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;

            c(PointF pointF, PointF pointF2, PointF pointF3) {
                this.b = pointF;
                this.c = pointF2;
                this.d = pointF3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartAnim$1$3$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$4"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;

            d(PointF pointF, PointF pointF2, PointF pointF3) {
                this.b = pointF;
                this.c = pointF2;
                this.d = pointF3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartAnim$1$4$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$5"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;

            e(PointF pointF, PointF pointF2, PointF pointF3) {
                this.b = pointF;
                this.c = pointF2;
                this.d = pointF3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartAnim$1$5$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$6"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;

            f(PointF pointF, PointF pointF2, PointF pointF3) {
                this.b = pointF;
                this.c = pointF2;
                this.d = pointF3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.b(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartAnim$1$6$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$7"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;

            g(PointF pointF, PointF pointF2, PointF pointF3) {
                this.b = pointF;
                this.c = pointF2;
                this.d = pointF3;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.b(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }

        private final AnimatorSet a(boolean z, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
            AnimatorSet animatorSet;
            long a2 = kotlin.random.d.a_.a(500L, 1000L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            ValueAnimator ofObject = ValueAnimator.ofObject((TypeEvaluator) ZeusTransformUtils.preCheckCast(new SEvaluator(), TypeEvaluator.class, "com.byted.broadcast.lite"), pointF2, pointF3);
            a unused = BottomSelfDiggView.a;
            ofObject.setDuration(2000L);
            ofObject.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new h(pointF2, pointF3, z, a2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofObject.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new i(pointF2, pointF3, z, a2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            arrayList.add(ofObject);
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.15f);
                a unused2 = BottomSelfDiggView.a;
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
                ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new j(pointF2, pointF3, z, a2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                arrayList.add(ofFloat);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.15f, 1.0f);
                a unused3 = BottomSelfDiggView.a;
                ofFloat2.setDuration(100L);
                ofFloat2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
                ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new k(pointF2, pointF3, z, a2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                a unused4 = BottomSelfDiggView.a;
                ofFloat2.setStartDelay(200L);
                arrayList.add(ofFloat2);
                AnimatorSet j2 = j();
                j2.setStartDelay(a2);
                arrayList.add(j2);
                long a3 = a2 + kotlin.random.d.a_.a(100, 200);
                ValueAnimator ofInt = ValueAnimator.ofInt(153, 0);
                a unused5 = BottomSelfDiggView.a;
                ofInt.setDuration(2000 - a3);
                ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new DecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
                animatorSet = animatorSet2;
                ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new l(a3, this, pointF2, pointF3, z, a2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                ofInt.setStartDelay(a3);
                arrayList.add(ofInt);
            } else {
                animatorSet = animatorSet2;
                this.d = 0.0f;
                this.f = 0;
                this.e = 0.0f;
                this.g = 153;
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
                ofFloat3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new m(pointF2, pointF3, z, a2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                arrayList.add(ofFloat3);
                ValueAnimator ofInt2 = ValueAnimator.ofInt(153, 0);
                ofInt2.setStartDelay(1500L);
                ofInt2.setDuration(500L);
                ofInt2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new n(pointF2, pointF3, z, a2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
                arrayList.add(ofInt2);
            }
            AnimatorSet animatorSet3 = animatorSet;
            animatorSet3.playTogether((Collection<Animator>) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
            animatorSet3.start();
            return animatorSet3;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartOptimizationAnim$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$8"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ boolean d;
            final /* synthetic */ long e;

            h(PointF pointF, PointF pointF2, boolean z, long j) {
                this.b = pointF;
                this.c = pointF2;
                this.d = z;
                this.e = j;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type android.graphics.PointF");
                }
                PointF pointF = (PointF) ZeusTransformUtils.preCheckCast(animatedValue, PointF.class, "com.byted.broadcast.lite");
                RectF b = b.this.getB();
                float f = pointF.x;
                a unused = BottomSelfDiggView.a;
                float f2 = 2;
                b.left = f - ((BottomSelfDiggView.h * b.this.getD()) / f2);
                float f3 = pointF.y;
                a unused2 = BottomSelfDiggView.a;
                b.top = f3 - ((BottomSelfDiggView.h * b.this.getD()) / f2);
                float f4 = b.left;
                a unused3 = BottomSelfDiggView.a;
                b.right = f4 + (BottomSelfDiggView.h * b.this.getD());
                float f5 = b.top;
                a unused4 = BottomSelfDiggView.a;
                b.bottom = f5 + (BottomSelfDiggView.h * b.this.getD());
                RectF c = b.this.getC();
                float f6 = pointF.x;
                a unused5 = BottomSelfDiggView.a;
                c.left = f6 - ((BottomSelfDiggView.g * b.this.getE()) / f2);
                float f7 = pointF.y;
                a unused6 = BottomSelfDiggView.a;
                c.top = f7 - ((BottomSelfDiggView.g * b.this.getE()) / f2);
                float f8 = c.left;
                a unused7 = BottomSelfDiggView.a;
                c.right = f8 + (BottomSelfDiggView.g * b.this.getE());
                float f9 = c.top;
                a unused8 = BottomSelfDiggView.a;
                c.bottom = f9 + (BottomSelfDiggView.g * b.this.getE());
                b.this.a.invalidate();
            }
        }

        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartOptimizationAnim$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$9"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class i extends AnimatorListenerAdapter {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ boolean d;
            final /* synthetic */ long e;

            i(PointF pointF, PointF pointF2, boolean z, long j) {
                this.b = pointF;
                this.c = pointF2;
                this.d = z;
                this.e = j;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                b.this.a.c.remove(b.this);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartOptimizationAnim$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$10"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class j implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ boolean d;
            final /* synthetic */ long e;

            j(PointF pointF, PointF pointF2, boolean z, long j) {
                this.b = pointF;
                this.c = pointF2;
                this.d = z;
                this.e = j;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartOptimizationAnim$1$3$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$11"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class k implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ boolean d;
            final /* synthetic */ long e;

            k(PointF pointF, PointF pointF2, boolean z, long j) {
                this.b = pointF;
                this.c = pointF2;
                this.d = z;
                this.e = j;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartOptimizationAnim$1$5$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$12"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class l implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ long a;
            final /* synthetic */ b b;
            final /* synthetic */ PointF c;
            final /* synthetic */ PointF d;
            final /* synthetic */ boolean e;
            final /* synthetic */ long f;

            l(long j, b bVar, PointF pointF, PointF pointF2, boolean z, long j2) {
                this.a = j;
                this.b = bVar;
                this.c = pointF;
                this.d = pointF2;
                this.e = z;
                this.f = j2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = this.b;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.b(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartOptimizationAnim$1$6$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$13"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class m implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ boolean d;
            final /* synthetic */ long e;

            m(PointF pointF, PointF pointF2, boolean z, long j) {
                this.b = pointF;
                this.c = pointF2;
                this.d = z;
                this.e = j;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.b(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAndStartOptimizationAnim$1$7$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$14"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class n implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;
            final /* synthetic */ boolean d;
            final /* synthetic */ long e;

            n(PointF pointF, PointF pointF2, boolean z, long j) {
                this.b = pointF;
                this.c = pointF2;
                this.d = z;
                this.e = j;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.b(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }

        private final AnimatorSet j() {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.3f);
            ofFloat.setDuration(100L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new o(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofInt = ValueAnimator.ofInt(153, 0);
            ofInt.setDuration(150L);
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new p(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            AnimatorSet animatorSet2 = new AnimatorSet();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 1.1f);
            ofFloat2.setDuration(100L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new q(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.1f, 0.9f);
            ofFloat3.setDuration(100L);
            ofFloat3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new r(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.1f, 1.0f);
            ofFloat4.setDuration(200L);
            ofFloat4.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new s(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorSet2.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, "com.byted.broadcast.lite"));
            ValueAnimator ofInt2 = ValueAnimator.ofInt(0, 153);
            ofInt2.setDuration(100L);
            ofInt2.setStartDelay(100L);
            ofInt2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new t(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(animatorSet2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt2, Animator.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAvatarIconSwitchAnim$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$15"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class o implements ValueAnimator.AnimatorUpdateListener {
            o() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAvatarIconSwitchAnim$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$16"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class p implements ValueAnimator.AnimatorUpdateListener {
            p() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.a(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAvatarIconSwitchAnim$1$3$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$17", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$20"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class q implements ValueAnimator.AnimatorUpdateListener {
            q() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.b(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAvatarIconSwitchAnim$1$3$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$18", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$21"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class r implements ValueAnimator.AnimatorUpdateListener {
            r() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.b(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAvatarIconSwitchAnim$1$3$3$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$19", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$22"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class s implements ValueAnimator.AnimatorUpdateListener {
            s() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                bVar.b(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: BottomSelfDiggView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$createAvatarIconSwitchAnim$1$4$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$RunningAnimation$$special$$inlined$apply$lambda$23"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class t implements ValueAnimator.AnimatorUpdateListener {
            t() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.b(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue());
            }
        }

        public final void g() {
            this.h.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BottomSelfDiggView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/BottomSelfDiggView$Companion;", "", "()V", "AVATAR_BITMAP_SIZE", "", "AVATAR_BITMAP_SIZE_OPTIMIZATION", "CROSS_SCALE_DURATION", "", "ICON_ALPHA_DURATION_OPTIMIZATION", "ICON_BITMAP_SIZE", "ICON_BITMAP_SIZE_OPTIMIZATION", "ICON_CROSS_SCALE_DELAY", "SELF_CROSS_SCALE_DELAY", "SELF_ICON_SHOW_1_DURATION", "SELF_ICON_SHOW_2_DURATION", "TOTAL_DURATION", "TOTAL_DURATION_OPTIMIZATION", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
