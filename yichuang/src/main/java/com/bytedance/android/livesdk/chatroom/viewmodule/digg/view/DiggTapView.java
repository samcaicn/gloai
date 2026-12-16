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
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.utils.FollowMoveDownStyleUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.BezierEvaluator;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DiggTapView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\rJ\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "paint", "Landroid/graphics/Paint;", "runningAnimations", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation;", "animate", "", "bitmap", "Landroid/graphics/Bitmap;", "startPointOnScreen", "Landroid/graphics/PointF;", "endPointOnScreen", "isAnchor", "", "clear", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "RunningAnimation", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DiggTapView extends View {

    @Deprecated
    public static final a a = new a(null);
    private static final int d = an.a(42.0f);
    private final Paint b;
    private final ConcurrentLinkedQueue<b> c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DiggTapView(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.<init>(r3, r4)
            android.graphics.Paint r3 = new android.graphics.Paint
            r4 = 1
            r3.<init>(r4)
            r2.b = r3
            java.util.concurrent.ConcurrentLinkedQueue r3 = new java.util.concurrent.ConcurrentLinkedQueue
            r3.<init>()
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTapView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void a(Bitmap bitmap, PointF pointF, PointF pointF2, boolean z) {
        l.d(bitmap, "bitmap");
        l.d(pointF, "startPointOnScreen");
        l.d(pointF2, "endPointOnScreen");
        this.c.add(new b(this, bitmap, pointF, pointF2, z));
    }

    public final void a() {
        Iterator<b> it = this.c.iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).d();
            it.remove();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
            if (!bVar.getG().isRecycled()) {
                canvas.save();
                this.b.setAlpha(bVar.getC());
                if (bVar.getD() != 0.0f) {
                    canvas.rotate(bVar.getD(), bVar.getB().centerX(), bVar.getB().centerY());
                }
                canvas.drawBitmap(bVar.getG(), (Rect) null, bVar.getB(), this.b);
                canvas.restore();
            }
        }
    }

    /* compiled from: DiggTapView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002J\b\u0010#\u001a\u00020\u000bH\u0002J\u0018\u0010$\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0013H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation;", "", "bitmap", "Landroid/graphics/Bitmap;", "startPointOnScreen", "Landroid/graphics/PointF;", "endPointOnScreen", "isAnchor", "", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView;Landroid/graphics/Bitmap;Landroid/graphics/PointF;Landroid/graphics/PointF;Z)V", "animatorSet", "Landroid/animation/AnimatorSet;", "getBitmap", "()Landroid/graphics/Bitmap;", "<set-?>", "", "currentAlpha", "getCurrentAlpha", "()I", "", "currentRotation", "getCurrentRotation", "()F", "()Z", "isFollowMoveDownStyle", "rectF", "Landroid/graphics/RectF;", "getRectF", "()Landroid/graphics/RectF;", "clear", "", "createDisappearAnimatorSet", "createFlowAnimatorSet", "startPointF", "endPointF", "createShakeAnimatorSet", "createZoomOutAnimatorSet", "updateScale", "scale", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class b {
        final /* synthetic */ DiggTapView a;
        private final RectF b;
        private int c;
        private float d;
        private final boolean e;
        private final AnimatorSet f;
        private final Bitmap g;
        private final PointF h;
        private final PointF i;
        private final boolean j;

        public b(DiggTapView diggTapView, Bitmap bitmap, PointF pointF, PointF pointF2, boolean z) {
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            kotlin.jvm.internal.l.d(pointF, "startPointOnScreen");
            kotlin.jvm.internal.l.d(pointF2, "endPointOnScreen");
            this.a = diggTapView;
            this.g = bitmap;
            this.h = pointF;
            this.i = pointF2;
            this.j = z;
            RectF rectF = new RectF();
            this.b = rectF;
            this.c = NormalGiftView.ALPHA_255;
            this.e = FollowMoveDownStyleUtils.a.a() && !z;
            float f2 = pointF.x;
            a unused = DiggTapView.a;
            rectF.left = f2 - (DiggTapView.d / 2);
            float f3 = pointF.y;
            a unused2 = DiggTapView.a;
            rectF.top = f3 - (DiggTapView.d / 2);
            float f4 = pointF.x;
            a unused3 = DiggTapView.a;
            rectF.right = f4 + (DiggTapView.d / 2);
            float f5 = pointF.y;
            a unused4 = DiggTapView.a;
            rectF.bottom = f5 + (DiggTapView.d / 2);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(f(), Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(a(pointF, pointF2), Animator.class, "com.byted.broadcast.lite"));
            animatorSet.start();
            this.f = animatorSet;
        }

        /* renamed from: e, reason: from getter */
        public final Bitmap getG() {
            return this.g;
        }

        /* renamed from: a, reason: from getter */
        public final RectF getB() {
            return this.b;
        }

        /* renamed from: b, reason: from getter */
        public final int getC() {
            return this.c;
        }

        /* renamed from: c, reason: from getter */
        public final float getD() {
            return this.d;
        }

        private final AnimatorSet a(PointF pointF, PointF pointF2) {
            if (this.e) {
                pointF2.x = pointF.x;
                pointF2.y = pointF.y - 100;
                AnimatorSet c2 = c(pointF, pointF2);
                a unused = DiggTapView.a;
                c2.setStartDelay(200L);
                return c2;
            }
            AnimatorSet b = b(pointF, pointF2);
            a unused2 = DiggTapView.a;
            b.setStartDelay(500L);
            return b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(float f2) {
            RectF rectF = this.b;
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            a unused = DiggTapView.a;
            float f3 = (DiggTapView.d * f2) / 2;
            rectF.left = centerX - f3;
            rectF.top = centerY - f3;
            rectF.right = centerX + f3;
            rectF.bottom = centerY + f3;
        }

        private final AnimatorSet f() {
            long j2;
            long j3;
            AnimatorSet animatorSet = new AnimatorSet();
            Animator[] animatorArr = new Animator[2];
            AnimatorSet animatorSet2 = new AnimatorSet();
            Animator[] animatorArr2 = new Animator[2];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.5f);
            if (this.e) {
                a unused = DiggTapView.a;
                j2 = 100;
            } else {
                a unused2 = DiggTapView.a;
                j2 = 150;
            }
            ofFloat.setDuration(j2);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new f(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorArr2[0] = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.5f, 1.36f, 1.4f);
            if (this.e) {
                a unused3 = DiggTapView.a;
                j3 = 150;
            } else {
                a unused4 = DiggTapView.a;
                j3 = 200;
            }
            ofFloat2.setDuration(j3);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new g(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorArr2[1] = (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite");
            animatorSet2.playSequentially(animatorArr2);
            animatorArr[0] = (Animator) ZeusTransformUtils.preCheckCast(animatorSet2, Animator.class, "com.byted.broadcast.lite");
            AnimatorSet animatorSet3 = new AnimatorSet();
            Animator[] animatorArr3 = new Animator[2];
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, -8.0f);
            boolean z = this.e;
            a unused5 = DiggTapView.a;
            ofFloat3.setDuration(z ? 100L : 150L);
            ofFloat3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new h(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorArr3[0] = (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite");
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(-8.0f, 3.0f, 0.0f);
            boolean z2 = this.e;
            a unused6 = DiggTapView.a;
            ofFloat4.setDuration(z2 ? 150L : 200L);
            ofFloat4.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new i(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorArr3[1] = (Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, "com.byted.broadcast.lite");
            animatorSet3.playSequentially(animatorArr3);
            animatorArr[1] = (Animator) ZeusTransformUtils.preCheckCast(animatorSet3, Animator.class, "com.byted.broadcast.lite");
            animatorSet.playTogether(animatorArr);
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createShakeAnimatorSet$1$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class f implements ValueAnimator.AnimatorUpdateListener {
            f() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
                    b.this.a.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createShakeAnimatorSet$1$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$2", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$4"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class g implements ValueAnimator.AnimatorUpdateListener {
            g() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    bVar.a(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
                    b.this.a.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createShakeAnimatorSet$1$2$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$5", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$7"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class h implements ValueAnimator.AnimatorUpdateListener {
            h() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    bVar.d = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    b.this.a.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createShakeAnimatorSet$1$2$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$6", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$8"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class i implements ValueAnimator.AnimatorUpdateListener {
            i() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    bVar.d = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    b.this.a.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        private final AnimatorSet b(PointF pointF, PointF pointF2) {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofObject = ValueAnimator.ofObject((TypeEvaluator) ZeusTransformUtils.preCheckCast(new BezierEvaluator(new PointF(this.i.x, this.h.y)), TypeEvaluator.class, "com.byted.broadcast.lite"), pointF, pointF2);
            a unused = DiggTapView.a;
            ofObject.setDuration(1500L);
            ofObject.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofObject.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofObject.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new C0085b(pointF, pointF2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofInt = ValueAnimator.ofInt(NormalGiftView.ALPHA_255, 153);
            a unused2 = DiggTapView.a;
            ofInt.setDuration(250L);
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ValueAnimator ofInt2 = ValueAnimator.ofInt(153, 0);
            ofInt2.setDuration(1250L);
            ofInt2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofInt2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            a unused3 = DiggTapView.a;
            ofInt2.setStartDelay(250L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.5f);
            a unused4 = DiggTapView.a;
            ofFloat.setDuration(250L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new e(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofObject, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "animator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createFlowAnimatorSet$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$9"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            a(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                kotlin.jvm.internal.l.b(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type android.graphics.PointF");
                }
                PointF pointF = (PointF) ZeusTransformUtils.preCheckCast(animatedValue, PointF.class, "com.byted.broadcast.lite");
                RectF b = b.this.getB();
                float width = b.width() / 2;
                b.left = pointF.x - width;
                b.top = pointF.y - width;
                b.right = pointF.x + width;
                b.bottom = pointF.y + width;
                b.this.a.invalidate();
            }
        }

        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createFlowAnimatorSet$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$10"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.DiggTapView$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0085b extends AnimatorListenerAdapter {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            C0085b(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                kotlin.jvm.internal.l.d(animation, "animation");
                b.this.a.c.remove(b.this);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createFlowAnimatorSet$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$11"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            c(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.c = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createFlowAnimatorSet$1$3$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$12"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            d(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.c = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createFlowAnimatorSet$1$4$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$13"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            e(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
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

        private final AnimatorSet c(PointF pointF, PointF pointF2) {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofObject = ValueAnimator.ofObject((TypeEvaluator) ZeusTransformUtils.preCheckCast(new BezierEvaluator(new PointF(this.i.x, this.h.y)), TypeEvaluator.class, "com.byted.broadcast.lite"), pointF, pointF2);
            a unused = DiggTapView.a;
            ofObject.setDuration(150L);
            ofObject.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofObject.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new j(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofObject.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new k(pointF, pointF2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.8f);
            a unused2 = DiggTapView.a;
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new l(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ValueAnimator ofInt = ValueAnimator.ofInt(NormalGiftView.ALPHA_255, 153);
            a unused3 = DiggTapView.a;
            ofInt.setDuration(75L);
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new m(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ValueAnimator ofInt2 = ValueAnimator.ofInt(153, 0);
            ofInt2.setDuration(75L);
            ofInt2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new n(pointF, pointF2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofInt2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            a unused4 = DiggTapView.a;
            ofInt2.setStartDelay(75L);
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofObject, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt2, Animator.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "animator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createZoomOutAnimatorSet$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$14"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class j implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            j(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                kotlin.jvm.internal.l.b(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type android.graphics.PointF");
                }
                PointF pointF = (PointF) ZeusTransformUtils.preCheckCast(animatedValue, PointF.class, "com.byted.broadcast.lite");
                RectF b = b.this.getB();
                float f = 300;
                b.top = pointF.y - f;
                b.bottom = pointF.y + f;
                b.this.a.invalidate();
            }
        }

        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createZoomOutAnimatorSet$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$15"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class k extends AnimatorListenerAdapter {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            k(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                kotlin.jvm.internal.l.d(animation, "animation");
                b.this.a.c.remove(b.this);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createZoomOutAnimatorSet$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$16"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class l implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            l(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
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
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createZoomOutAnimatorSet$1$3$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$17"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class m implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            m(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.c = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiggTapView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$createZoomOutAnimatorSet$1$4$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$RunningAnimation$$special$$inlined$apply$lambda$18"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class n implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ PointF b;
            final /* synthetic */ PointF c;

            n(PointF pointF, PointF pointF2) {
                this.b = pointF;
                this.c = pointF2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                b bVar = b.this;
                kotlin.jvm.internal.l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Int");
                }
                bVar.c = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            }
        }

        public final void d() {
            this.f.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiggTapView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/DiggTapView$Companion;", "", "()V", "BITMAP_SIZE", "", "FLOW_ALPHA_FIRST_DURATION", "", "FLOW_DELAY", "FLOW_SCALE_DURATION", "FLOW_TOTAL_DURATION", "SHAKE_1_DURATION", "SHAKE_1_DURATION_V2", "SHAKE_2_DURATION", "SHAKE_2_DURATION_V2", "ZOOM_OUT_DELAY", "ZOOM_OUT_FIRST_DURATION", "ZOOM_OUT_TOTAL_DURATION", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
