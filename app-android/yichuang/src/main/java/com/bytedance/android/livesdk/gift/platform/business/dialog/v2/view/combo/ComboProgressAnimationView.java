package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ComboProgressAnimationView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0001&B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0016J\u0006\u0010\u001b\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u0016J\u0006\u0010\u001d\u001a\u00020\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0002J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0016H\u0002R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboProgressAnimationView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "combo", "comboCountAnimator", "Landroid/animation/AnimatorSet;", "isLast", "", "isSpecialComboAnimating", "maxEffectComboCount", "progressBarAnimator", "showSpecialCombo", "specialComboAnimator", "specialComboY", "", "checkComboCountAnimator", "", "checkProgressBarAnimator", "checkSpecialComboAnimator", "onComboChange", "onLongClick", "onLongClickFinish", "onSingleClick", "release", "startComboCountAnimation", "startComboCountExitAnimation", "duration", "", "startProgressBarEnterAnimation", "startProgressBarExitAnimation", "startSpecialComboAnimation", "startSpecialComboExitAnimation", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ComboProgressAnimationView extends FrameLayout {
    public static final a a = new a(null);
    private int b;
    private AnimatorSet c;
    private AnimatorSet d;
    private AnimatorSet e;
    private boolean f;
    private boolean g;
    private float h;
    private boolean i;
    private int j;
    private HashMap k;

    public ComboProgressAnimationView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public View b(int i) {
        if (this.k == null) {
            this.k = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.k.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ ComboProgressAnimationView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ComboProgressAnimationView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            java.lang.String r0 = "id"
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r1, r2)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r1 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r1, r2)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.d(r5, r1)
            r4.<init>(r5, r6, r7)
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r5)
            int r7 = com.byted.broadcast.lite.R.layout.ttlive_base_gift_combo_progress
            java.lang.String r1 = "layout"
            java.lang.String r3 = "ttlive_base_gift_combo_progress"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r1, r3)
            java.lang.Class<android.view.ViewGroup> r1 = android.view.ViewGroup.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r1, r2)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r6, r7, r1, r2)
            com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager r6 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager.inst()
            java.lang.String r7 = "GiftManager.inst()"
            kotlin.jvm.internal.l.b(r6, r7)
            java.util.List r6 = r6.getGiftComboInfo()
            int r6 = r6.size()
            if (r6 <= 0) goto L65
            com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager r1 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager.inst()
            kotlin.jvm.internal.l.b(r1, r7)
            java.util.List r7 = r1.getGiftComboInfo()
            int r6 = r6 + (-1)
            java.lang.Object r6 = r7.get(r6)
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.core.c.a> r7 = com.bytedance.android.livesdk.gift.platform.core.model.a.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r2)
            com.bytedance.android.livesdk.gift.platform.core.c.a r6 = (com.bytedance.android.livesdk.gift.platform.core.model.a) r6
            int r6 = r6.a
            r4.j = r6
        L65:
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch: java.lang.Exception -> Lbb
            java.lang.String r6 = "font/ttlive_base_gift_combo_font.ttf"
            android.graphics.Typeface r5 = android.graphics.Typeface.createFromAsset(r5, r6)     // Catch: java.lang.Exception -> Lbb
            int r6 = com.byted.broadcast.lite.R.id.combo_count_tv_1     // Catch: java.lang.Exception -> Lbb
            java.lang.String r7 = "combo_count_tv_1"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r7)     // Catch: java.lang.Exception -> Lbb
            android.view.View r6 = r4.b(r6)     // Catch: java.lang.Exception -> Lbb
            java.lang.Class<android.widget.TextView> r7 = android.widget.TextView.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r2)     // Catch: java.lang.Exception -> Lbb
            android.widget.TextView r6 = (android.widget.TextView) r6     // Catch: java.lang.Exception -> Lbb
            if (r6 == 0) goto L88
            r6.setTypeface(r5)     // Catch: java.lang.Exception -> Lbb
        L88:
            int r6 = com.byted.broadcast.lite.R.id.combo_count_tv_2     // Catch: java.lang.Exception -> Lbb
            java.lang.String r7 = "combo_count_tv_2"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r7)     // Catch: java.lang.Exception -> Lbb
            android.view.View r6 = r4.b(r6)     // Catch: java.lang.Exception -> Lbb
            java.lang.Class<android.widget.TextView> r7 = android.widget.TextView.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r2)     // Catch: java.lang.Exception -> Lbb
            android.widget.TextView r6 = (android.widget.TextView) r6     // Catch: java.lang.Exception -> Lbb
            if (r6 == 0) goto La1
            r6.setTypeface(r5)     // Catch: java.lang.Exception -> Lbb
        La1:
            int r6 = com.byted.broadcast.lite.R.id.combo_count_tv_3     // Catch: java.lang.Exception -> Lbb
            java.lang.String r7 = "combo_count_tv_3"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r0, r7)     // Catch: java.lang.Exception -> Lbb
            android.view.View r6 = r4.b(r6)     // Catch: java.lang.Exception -> Lbb
            java.lang.Class<android.widget.TextView> r7 = android.widget.TextView.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r2)     // Catch: java.lang.Exception -> Lbb
            android.widget.TextView r6 = (android.widget.TextView) r6     // Catch: java.lang.Exception -> Lbb
            if (r6 == 0) goto Ld9
            r6.setTypeface(r5)     // Catch: java.lang.Exception -> Lbb
            goto Ld9
        Lbb:
            r5 = move-exception
            r5.printStackTrace()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "load font asset exception: "
            r6.append(r7)
            java.lang.String r5 = r5.getMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = "ComboProgressAnimationView"
            com.bytedance.android.live.core.b_.a.e(r6, r5)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.ComboProgressAnimationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: ComboProgressAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboProgressAnimationView$Companion;", "", "()V", "MAX_COMBO_COUNT_TRANSLATE_Y", "", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a() {
        j();
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout != null) {
            constraintLayout.setScaleY(1.0f);
        }
        if (this.b > this.j) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                hSImageView.setTranslationY(this.h);
            }
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView2 != null) {
                hSImageView2.setScaleX(1.0f);
            }
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView3 != null) {
                hSImageView3.setScaleY(1.0f);
            }
            i();
        }
        f();
        a(this.g ? 100L : 1800L);
        Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("vibrator");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.os.Vibrator");
        }
        ((Vibrator) ZeusTransformUtils.preCheckCast(systemService, Vibrator.class, "com.byted.broadcast.lite")).vibrate(50L);
    }

    public final void b() {
        j();
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout != null) {
            constraintLayout.setScaleY(1.0f);
        }
        if (this.b > this.j) {
            l();
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                hSImageView.setTranslationY(this.h);
            }
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView2 != null) {
                hSImageView2.setScaleX(1.0f);
            }
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView3 != null) {
                hSImageView3.setScaleY(1.0f);
            }
        }
        GiftManager inst = GiftManager.inst();
        l.b(inst, "GiftManager.inst()");
        List<com.bytedance.android.livesdk.gift.platform.core.model.a> giftComboInfo = inst.getGiftComboInfo();
        l.b(giftComboInfo, "GiftManager.inst().giftComboInfo");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(giftComboInfo, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            GiftManager inst2 = GiftManager.inst();
            l.b(inst2, "GiftManager.inst()");
            if (((com.bytedance.android.livesdk.gift.platform.core.model.a) ZeusTransformUtils.preCheckCast(inst2.getGiftComboInfo().get(i), com.bytedance.android.livesdk.gift.platform.core.model.a.class, "com.byted.broadcast.lite")).a == this.b) {
                Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("vibrator");
                if (systemService == null) {
                    throw new u("null cannot be cast to non-null type android.os.Vibrator");
                }
                ((Vibrator) ZeusTransformUtils.preCheckCast(systemService, Vibrator.class, "com.byted.broadcast.lite")).vibrate(50L);
            }
        }
    }

    public final void c() {
        f();
        a(1800L);
        if (this.f || this.i) {
            i();
        }
    }

    public final void a(int i) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        int i2 = this.b;
        if (i2 == i) {
            return;
        }
        if (i2 > i) {
            this.i = false;
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                hSImageView.setScaleX(0.0f);
            }
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView2 != null) {
                hSImageView2.setScaleY(0.0f);
            }
        }
        this.b = i;
        if (i == 0) {
            return;
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_count_tv_1, "id", "combo_count_tv_1")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_count_tv_2, "id", "combo_count_tv_2")), TextView.class, "com.byted.broadcast.lite");
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_count_tv_3, "id", "combo_count_tv_3")), TextView.class, "com.byted.broadcast.lite");
        if (textView3 != null) {
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (i == 1) {
            e();
        }
        this.g = false;
        GiftManager inst = GiftManager.inst();
        l.b(inst, "GiftManager.inst()");
        List<com.bytedance.android.livesdk.gift.platform.core.model.a> giftComboInfo = inst.getGiftComboInfo();
        l.b(giftComboInfo, "GiftManager.inst().giftComboInfo");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(giftComboInfo, Collection.class, "com.byted.broadcast.lite")).size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            GiftManager inst2 = GiftManager.inst();
            l.b(inst2, "GiftManager.inst()");
            com.bytedance.android.livesdk.gift.platform.core.model.a aVar = (com.bytedance.android.livesdk.gift.platform.core.model.a) ZeusTransformUtils.preCheckCast(inst2.getGiftComboInfo().get(i3), com.bytedance.android.livesdk.gift.platform.core.model.a.class, "com.byted.broadcast.lite");
            if (i == aVar.a) {
                this.g = true;
                GiftManager inst3 = GiftManager.inst();
                l.b(inst3, "GiftManager.inst()");
                boolean z = i3 == inst3.getGiftComboInfo().size() - 1;
                this.i = z;
                if (!z && (constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_count_container, "id", "combo_count_container")), ConstraintLayout.class, "com.byted.broadcast.lite")) != null) {
                    constraintLayout2.setVisibility(8);
                }
                x.a((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), aVar.b, (z.a) ZeusTransformUtils.preCheckCast(new b(), z.a.class, "com.byted.broadcast.lite"));
            } else {
                i3++;
            }
        }
        if (!this.g && (constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_count_container, "id", "combo_count_container")), ConstraintLayout.class, "com.byted.broadcast.lite")) != null) {
            constraintLayout.setVisibility(0);
        }
        g();
    }

    /* compiled from: ComboProgressAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboProgressAnimationView$onComboChange$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements z.a {
        public void a(ImageModel imageModel) {
        }

        b() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            GiftManager inst = GiftManager.inst();
            l.b(inst, "GiftManager.inst()");
            if (inst.getGiftComboInfo().size() > 0) {
                int i3 = ComboProgressAnimationView.this.b;
                GiftManager inst2 = GiftManager.inst();
                l.b(inst2, "GiftManager.inst()");
                if (i3 < ((com.bytedance.android.livesdk.gift.platform.core.model.a) ZeusTransformUtils.preCheckCast(inst2.getGiftComboInfo().get(0), com.bytedance.android.livesdk.gift.platform.core.model.a.class, "com.byted.broadcast.lite")).a) {
                    return;
                }
            }
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(ComboProgressAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(hSImageView != null ? hSImageView.getLayoutParams() : null, ViewGroup.LayoutParams.class)) {
                float f = i / i2;
                HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(ComboProgressAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
                ViewGroup.LayoutParams layoutParams = hSImageView2 != null ? hSImageView2.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.width = (int) (layoutParams.height * f);
                }
                HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(ComboProgressAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
                if (hSImageView3 != null) {
                    hSImageView3.setLayoutParams(layoutParams);
                }
            }
            float f2 = new Random().nextInt(10) % 2 == 0 ? -5.0f : 5.0f;
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(ComboProgressAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView4 != null) {
                hSImageView4.setRotation(f2);
            }
            ComboProgressAnimationView.this.h();
        }

        public void a(ImageModel imageModel, Exception exc) {
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(ComboProgressAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_count_container, "id", "combo_count_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
        }
    }

    public final void d() {
        this.b = 0;
        this.f = false;
        this.g = false;
        this.i = false;
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView != null) {
            hSImageView.setScaleX(0.0f);
        }
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView2 != null) {
            hSImageView2.setScaleY(0.0f);
        }
        j();
        k();
        l();
    }

    private final void e() {
        AnimatorSet animatorSet;
        j();
        this.c = new AnimatorSet();
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout != null) {
            constraintLayout.setPivotY(bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 110.0f));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite"), "scaleY", 0.2f, 1.0f);
        AnimatorSet animatorSet2 = this.c;
        if (animatorSet2 != null) {
            animatorSet2.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet3 = this.c;
        if (animatorSet3 != null) {
            animatorSet3.setDuration(200L);
        }
        if (Build.VERSION.SDK_INT >= 21 && (animatorSet = this.c) != null) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet4 = this.c;
        if (animatorSet4 != null) {
            animatorSet4.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet5 = this.c;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    /* compiled from: ComboProgressAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboProgressAnimationView$startProgressBarEnterAnimation$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/SimpleAnimatorListenerImpl;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.bytedance.android.livesdk.gift.platform.core.ui.a {
        c() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            super.onAnimationStart(animation);
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(ComboProgressAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            ComboProgressAnimationView.this.f();
            ComboProgressAnimationView.this.a(1800L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        AnimatorSet animatorSet;
        j();
        this.c = new AnimatorSet();
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout != null) {
            constraintLayout.setPivotY(((ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite")) != null ? r5.getHeight() : 0.0f);
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_progress_bar_container, "id", "combo_progress_bar_container")), ConstraintLayout.class, "com.byted.broadcast.lite"), "scaleY", 1.0f, 0.2f);
        AnimatorSet animatorSet2 = this.c;
        if (animatorSet2 != null) {
            animatorSet2.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        }
        if (Build.VERSION.SDK_INT >= 21 && (animatorSet = this.c) != null) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.66f, 0.0f, 0.86f, 0.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet3 = this.c;
        if (animatorSet3 != null) {
            animatorSet3.setDuration(1800L);
        }
        AnimatorSet animatorSet4 = this.c;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    private final void g() {
        float f;
        View b2;
        k();
        GiftManager inst = GiftManager.inst();
        l.b(inst, "GiftManager.inst()");
        int size = inst.getGiftComboInfo().size();
        GiftManager inst2 = GiftManager.inst();
        l.b(inst2, "GiftManager.inst()");
        List<com.bytedance.android.livesdk.gift.platform.core.model.a> giftComboInfo = inst2.getGiftComboInfo();
        l.b(giftComboInfo, "GiftManager.inst().giftComboInfo");
        int size2 = ((Collection) ZeusTransformUtils.preCheckCast(giftComboInfo, Collection.class, "com.byted.broadcast.lite")).size();
        int i = 0;
        while (true) {
            f = 1.0f;
            if (i >= size2) {
                break;
            }
            GiftManager inst3 = GiftManager.inst();
            l.b(inst3, "GiftManager.inst()");
            if (this.b >= ((com.bytedance.android.livesdk.gift.platform.core.model.a) ZeusTransformUtils.preCheckCast(inst3.getGiftComboInfo().get(i), com.bytedance.android.livesdk.gift.platform.core.model.a.class, "com.byted.broadcast.lite")).a) {
                int i2 = size - 1;
                i++;
            } else if (i == 0) {
                f = this.b / r6.a;
            } else {
                GiftManager inst4 = GiftManager.inst();
                l.b(inst4, "GiftManager.inst()");
                com.bytedance.android.livesdk.gift.platform.core.model.a aVar = (com.bytedance.android.livesdk.gift.platform.core.model.a) ZeusTransformUtils.preCheckCast(inst4.getGiftComboInfo().get(i - 1), com.bytedance.android.livesdk.gift.platform.core.model.a.class, "com.byted.broadcast.lite");
                f = (this.b - aVar.a) / (r6.a - aVar.a);
            }
        }
        if (size > 0 && (b2 = b(ZeusTransformUtils.mapRes(R.id.combo_count_bg, "id", "combo_count_bg"))) != null) {
            int i3 = this.b;
            GiftManager inst5 = GiftManager.inst();
            l.b(inst5, "GiftManager.inst()");
            com.bytedance.android.livesdk.gift.platform.core.model.a aVar2 = (com.bytedance.android.livesdk.gift.platform.core.model.a) ZeusTransformUtils.preCheckCast(inst5.getGiftComboInfo().get(size - 1), com.bytedance.android.livesdk.gift.platform.core.model.a.class, "com.byted.broadcast.lite");
            b2.setVisibility(i3 >= (aVar2 != null ? aVar2.a : 0) ? 4 : 0);
        }
        float b3 = bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 38.0f) * f;
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_count_container, "id", "combo_count_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        if (constraintLayout != null) {
            constraintLayout.setTranslationY(-b3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j) {
        AnimatorSet animatorSet;
        k();
        this.d = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((ConstraintLayout) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.combo_count_container, "id", "combo_count_container")), ConstraintLayout.class, "com.byted.broadcast.lite"), "translationY", bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 32.0f));
        AnimatorSet animatorSet2 = this.d;
        if (animatorSet2 != null) {
            animatorSet2.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        }
        if (Build.VERSION.SDK_INT >= 21 && (animatorSet = this.d) != null) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.66f, 0.0f, 0.86f, 0.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet3 = this.d;
        if (animatorSet3 != null) {
            animatorSet3.setDuration(j);
        }
        AnimatorSet animatorSet4 = this.d;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        l();
        this.e = new AnimatorSet();
        this.h = this.i ? bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 36.0f) : 0.0f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), "translationY", bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 90.0f), this.h);
        l.b(ofFloat, "animator1");
        ofFloat.setDuration(150L);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.3f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.3f));
        l.b(ofPropertyValuesHolder, "animator2");
        ofPropertyValuesHolder.setDuration(250L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofPropertyValuesHolder, Animator.class, "com.byted.broadcast.lite"));
        ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), PropertyValuesHolder.ofFloat("scaleX", 1.3f, 0.9f), PropertyValuesHolder.ofFloat("scaleY", 1.3f, 0.9f));
        l.b(ofPropertyValuesHolder2, "animator3");
        ofPropertyValuesHolder2.setDuration(200L);
        ObjectAnimator ofPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), PropertyValuesHolder.ofFloat("scaleX", 0.9f, 1.02f), PropertyValuesHolder.ofFloat("scaleY", 0.9f, 1.02f));
        l.b(ofPropertyValuesHolder3, "animator4");
        ofPropertyValuesHolder3.setDuration(250L);
        ObjectAnimator ofPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), PropertyValuesHolder.ofFloat("scaleX", 1.02f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.02f, 1.0f));
        l.b(ofPropertyValuesHolder4, "animator5");
        ofPropertyValuesHolder4.setDuration(250L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially((Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofPropertyValuesHolder2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofPropertyValuesHolder3, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofPropertyValuesHolder4, Animator.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), "alpha", 1.0f, 1.0f);
        l.b(ofFloat2, "animator6");
        ofFloat2.setDuration(300L);
        ObjectAnimator ofPropertyValuesHolder5 = ObjectAnimator.ofPropertyValuesHolder((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.0f));
        l.b(ofPropertyValuesHolder5, "animator7");
        ofPropertyValuesHolder5.setDuration(150L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofPropertyValuesHolder5, Animator.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        if (this.i) {
            AnimatorSet animatorSet4 = this.e;
            if (animatorSet4 != null) {
                animatorSet4.playSequentially((Animator) ZeusTransformUtils.preCheckCast(animatorSet2, Animator.class, "com.byted.broadcast.lite"));
            }
        } else {
            AnimatorSet animatorSet5 = this.e;
            if (animatorSet5 != null) {
                animatorSet5.playSequentially((Animator) ZeusTransformUtils.preCheckCast(animatorSet2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(animatorSet3, Animator.class, "com.byted.broadcast.lite"));
            }
        }
        AnimatorSet animatorSet6 = this.e;
        if (animatorSet6 != null) {
            animatorSet6.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet7 = this.e;
        if (animatorSet7 != null) {
            animatorSet7.start();
        }
    }

    /* compiled from: ComboProgressAnimationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboProgressAnimationView$startSpecialComboAnimation$1", "Lcom/bytedance/android/livesdk/gift/platform/core/ui/SimpleAnimatorListenerImpl;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "isReverse", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends com.bytedance.android.livesdk.gift.platform.core.ui.a {
        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation, boolean isReverse) {
            super.onAnimationStart(animation, isReverse);
            ComboProgressAnimationView.this.f = true;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(ComboProgressAnimationView.this.b(ZeusTransformUtils.mapRes(R.id.combo_count_container, "id", "combo_count_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            if (ComboProgressAnimationView.this.i) {
                return;
            }
            ComboProgressAnimationView.this.f = false;
        }
    }

    private final void i() {
        AnimatorSet animatorSet;
        l();
        this.e = new AnimatorSet();
        if (this.i) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), "translationY", this.h, bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 90.0f));
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), PropertyValuesHolder.ofFloat("scaleX", 0.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f));
            AnimatorSet animatorSet2 = this.e;
            if (animatorSet2 != null) {
                animatorSet2.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofPropertyValuesHolder, Animator.class, "com.byted.broadcast.lite"));
            }
            if (Build.VERSION.SDK_INT >= 21 && (animatorSet = this.e) != null) {
                animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.66f, 0.0f, 0.86f, 0.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            }
            AnimatorSet animatorSet3 = this.e;
            if (animatorSet3 != null) {
                animatorSet3.setDuration(1800L);
            }
        } else {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), "translationY", 0.0f, bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 50.0f));
            ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder((HSImageView) ZeusTransformUtils.preCheckCast(b(ZeusTransformUtils.mapRes(R.id.special_combo_iv, "id", "special_combo_iv")), HSImageView.class, "com.byted.broadcast.lite"), PropertyValuesHolder.ofFloat("scaleX", 0.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f));
            l.b(ofFloat2, "animator1");
            ofFloat2.setDuration(300L);
            if (Build.VERSION.SDK_INT >= 21) {
                ofFloat2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            }
            AnimatorSet animatorSet4 = this.e;
            if (animatorSet4 != null) {
                animatorSet4.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofPropertyValuesHolder2, Animator.class, "com.byted.broadcast.lite"));
            }
        }
        AnimatorSet animatorSet5 = this.e;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
        this.f = false;
    }

    private final void j() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.c;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.c;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.c = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
    }

    private final void k() {
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.d;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.d;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.d = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
    }

    private final void l() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.e;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.e;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        this.e = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
    }
}
