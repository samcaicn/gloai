package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.helper;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: GiftImageMaskHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u0015J\u0006\u0010\u001d\u001a\u00020\u0015J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper;", "", "giftIconMaskView", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/GiftIconMaskView;", "giftImageIcon", "Landroid/view/View;", "(Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/GiftIconMaskView;Landroid/view/View;)V", "getGiftIconMaskView", "()Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/GiftIconMaskView;", "getGiftImageIcon", "()Landroid/view/View;", "mGiftImageMaskBigAnim", "Landroid/animation/AnimatorSet;", "getMGiftImageMaskBigAnim", "()Landroid/animation/AnimatorSet;", "setMGiftImageMaskBigAnim", "(Landroid/animation/AnimatorSet;)V", "mGiftImageMaskNormalAnim", "getMGiftImageMaskNormalAnim", "setMGiftImageMaskNormalAnim", "bindBitmap", "", "bitmap", "Landroid/graphics/Bitmap;", "getNewBitmap", "newWidth", "", "newHeight", "releaseAnim", "showMaskAnim", "showMaskNormalAnim", "showMaskShaderAinm", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftImageMaskHelper {
    public static final a a = new a(null);
    private AnimatorSet b;
    private AnimatorSet c;
    private final GiftIconMaskView d;
    private final View e;

    public GiftImageMaskHelper(GiftIconMaskView giftIconMaskView, View view) {
        l.d(giftIconMaskView, "giftIconMaskView");
        l.d(view, "giftImageIcon");
        this.d = giftIconMaskView;
        this.e = view;
    }

    /* renamed from: c, reason: from getter */
    public final GiftIconMaskView getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final View getE() {
        return this.e;
    }

    /* compiled from: GiftImageMaskHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper$Companion;", "", "()V", "IMAGE_LENGTH", "", "SCALE_RATE", "SCALE_TIME", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(Bitmap bitmap) {
        l.d(bitmap, "bitmap");
        int dip2Px = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 52.0f);
        this.d.a(a(com.bytedance.android.livesdk.gift.effect.c.a.a.b(bitmap), dip2Px, dip2Px));
    }

    public final void a() {
        if (this.b == null) {
            this.b = new AnimatorSet();
        }
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
            animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(this.d, "scaleX", 1.0f, 1.12f), Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(this.d, "scaleY", 1.0f, 1.12f), Animator.class, "com.byted.broadcast.lite"));
            animatorSet.setDuration(200L);
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorSet.start();
        }
    }

    /* compiled from: GiftImageMaskHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper$showMaskAnim$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            GiftImageMaskHelper.this.getD().setVisibility(0);
            GiftImageMaskHelper.this.getE().setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            GiftImageMaskHelper.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        this.d.setRepeatCount(1);
        this.d.setShaderMode(1);
        this.d.a();
        this.d.setOnShaderAinmatorListener((GiftIconMaskView.b) ZeusTransformUtils.preCheckCast(new d(), GiftIconMaskView.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GiftImageMaskHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper$showMaskShaderAinm$1", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/view/v2/GiftIconMaskView$OnShaderAinmatorListener;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements GiftIconMaskView.b {
        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView.b
        public void a(Animator animator) {
        }

        d() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView.b
        public void b(Animator animator) {
            GiftImageMaskHelper.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (this.c == null) {
            this.c = new AnimatorSet();
        }
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
            animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(this.d, "scaleX", 1.12f, 1.0f), Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(this.d, "scaleY", 1.12f, 1.0f), Animator.class, "com.byted.broadcast.lite"));
            animatorSet.setDuration(200L);
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorSet.start();
        }
    }

    /* compiled from: GiftImageMaskHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/GiftImageMaskHelper$showMaskNormalAnim$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            GiftImageMaskHelper.this.getD().setVisibility(8);
            GiftImageMaskHelper.this.getE().setVisibility(0);
        }
    }

    public final void b() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        this.d.b();
        AnimatorSet animatorSet3 = this.c;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.c;
        if (animatorSet4 != null) {
            animatorSet4.removeAllListeners();
        }
    }

    public final Bitmap a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(i / width, i2 / height);
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
