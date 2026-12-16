package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.model.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftComboViewNew extends FrameLayout {
    private Context a;
    private View b;
    private TextView c;
    private View d;
    private AnimatorSet e;
    private int f;
    private long g;
    private long h;
    private int i;
    private b j;
    private int k;
    private RoundWaveAnimationView l;
    private ComboEffectAnimationView m;
    private ComboProgressAnimationView n;
    private ComboIconAnimationView o;
    private Disposable p;
    private Disposable q;
    private long r;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i() throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j() throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k() throws Exception {
    }

    static /* synthetic */ void a(LiveGiftComboViewNew liveGiftComboViewNew, Runnable runnable) {
        liveGiftComboViewNew.e((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public LiveGiftComboViewNew(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public LiveGiftComboViewNew(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveGiftComboViewNew(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            r4.<init>(r5, r6, r7)
            r6 = 0
            r4.f = r6
            r2 = 0
            r4.g = r2
            r4.h = r2
            r4.i = r6
            r4.k = r6
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            r4.a = r5
            r4.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void e() {
        ZeusTransformUtils.inflate(this.a, ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_combo_view_new, "layout", "ttlive_base_gift_combo_view_new"), this, "com.byted.broadcast.lite");
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.combo_bg, "id", "combo_bg"));
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_title_1, "id", "combo_title_1")), TextView.class, "com.byted.broadcast.lite");
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.combo_title_2, "id", "combo_title_2"));
        this.l = (RoundWaveAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_round_wave, "id", "combo_round_wave")), RoundWaveAnimationView.class, "com.byted.broadcast.lite");
        this.m = (ComboEffectAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_effect, "id", "combo_effect")), ComboEffectAnimationView.class, "com.byted.broadcast.lite");
        this.n = (ComboProgressAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_progress, "id", "combo_progress")), ComboProgressAnimationView.class, "com.byted.broadcast.lite");
        this.o = (ComboIconAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_icon_animation, "id", "combo_icon_animation")), ComboIconAnimationView.class, "com.byted.broadcast.lite");
    }

    public void setGiftId(long j) {
        this.g = j;
        ComboIconAnimationView comboIconAnimationView = this.o;
        if (comboIconAnimationView != null) {
            comboIconAnimationView.setGiftId(j);
        }
    }

    public void setPropId(long j) {
        this.h = j;
    }

    public void setPanel(b bVar) {
        this.j = bVar;
        if (bVar == null || !ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            return;
        }
        this.k = ((Prop) ZeusTransformUtils.preCheckCast(this.j.y(), Prop.class, "com.byted.broadcast.lite")).count;
    }

    public void a() {
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.d;
        if (view == null || !ZeusTransformUtils.instanceOf(view.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.d.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        ((ConstraintLayout.LayoutParams) layoutParams).topToTop = 0;
        ((ConstraintLayout.LayoutParams) layoutParams).topToBottom = -1;
        ((ConstraintLayout.LayoutParams) layoutParams).bottomToBottom = 0;
        ((ConstraintLayout.LayoutParams) layoutParams).bottomToTop = -1;
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = 0;
        ((ConstraintLayout.LayoutParams) layoutParams).bottomMargin = 0;
        this.d.setLayoutParams(layoutParams);
    }

    public void a(Runnable runnable) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!c()) {
            h();
            return;
        }
        this.i++;
        if (this.f == 0) {
            d(runnable2);
        } else {
            this.f = 1;
            f(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$NmmQdqwI-1ZB16px4QK536fykOo
                @Override // java.lang.Runnable
                public final void run() {
                    LiveGiftComboViewNew.this.h(runnable2);
                }
            });
        }
        RoundWaveAnimationView roundWaveAnimationView = this.l;
        if (roundWaveAnimationView != null) {
            roundWaveAnimationView.a();
        }
        ComboIconAnimationView comboIconAnimationView = this.o;
        if (comboIconAnimationView != null) {
            comboIconAnimationView.a(this.i);
        }
        ComboEffectAnimationView comboEffectAnimationView = this.m;
        if (comboEffectAnimationView != null) {
            comboEffectAnimationView.a(this.i);
        }
        ComboProgressAnimationView comboProgressAnimationView = this.n;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.a(this.i);
            if (this.i > 1) {
                this.n.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        this.f = 2;
        e(runnable2);
    }

    public void a(Runnable runnable, boolean z) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.f == 0) {
            return;
        }
        if (!c()) {
            runnable2.run();
            h();
            return;
        }
        this.f = 1;
        f(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$IVPmKuR-KV4dq68U2QLaFtXaKRI
            @Override // java.lang.Runnable
            public final void run() {
                LiveGiftComboViewNew.this.g(runnable2);
            }
        });
        if (z) {
            b(runnable2, false);
            c(runnable2);
            RoundWaveAnimationView roundWaveAnimationView = this.l;
            if (roundWaveAnimationView != null) {
                roundWaveAnimationView.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Runnable runnable) {
        a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), false);
    }

    private void b(Runnable runnable, boolean z) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!z) {
            this.r = 0L;
        }
        Disposable disposable = this.q;
        if (disposable != null && !disposable.isDisposed()) {
            this.q.dispose();
        }
        this.q = com.bytedance.android.livesdk.utils.c.b.a(0L, 1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$Wj6kMJ60cVH5iGTNykbaxG8VphM
            public final void accept(Object obj) {
                LiveGiftComboViewNew.this.c(runnable2, (Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$4wRC9XVYiS5BbKFI8gJfZEtVGCc
            public final void accept(Object obj) {
                LiveGiftComboViewNew.c((Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$-jQ091Pmf-TQQ0tU1QhbUOWRl6I
            public final void run() {
                LiveGiftComboViewNew.k();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Runnable runnable, Long l) throws Exception {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        this.r += 1000;
        c(runnable2);
    }

    private void c(Runnable runnable) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        int i = (((int) (this.r / 1000)) * 3) + 5;
        if (i > 50) {
            Disposable disposable = this.q;
            if (disposable != null && !disposable.isDisposed()) {
                this.q.dispose();
            }
            i = 50;
        }
        int i2 = 1000 / i;
        Disposable disposable2 = this.p;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.p.dispose();
        }
        this.p = com.bytedance.android.livesdk.utils.c.b.a(0L, i2, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$o5wL37XWlgmfjyOXBdkmA2g0cuk
            public final void accept(Object obj) {
                LiveGiftComboViewNew.this.a(runnable2, (Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$G88Hi_PC_t_3t94WX0W5NqEirc8
            public final void accept(Object obj) {
                LiveGiftComboViewNew.a((Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$sUazTyaOBJtV3TsI2NMmrSPAwgk
            public final void run() {
                LiveGiftComboViewNew.i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable, Long l) throws Exception {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!c()) {
            h();
            Disposable disposable = this.p;
            if (disposable == null || disposable.isDisposed()) {
                return;
            }
            this.p.dispose();
            return;
        }
        int i = this.i + 1;
        this.i = i;
        ComboEffectAnimationView comboEffectAnimationView = this.m;
        if (comboEffectAnimationView != null) {
            comboEffectAnimationView.a(i);
        }
        ComboIconAnimationView comboIconAnimationView = this.o;
        if (comboIconAnimationView != null) {
            comboIconAnimationView.a(this.i);
        }
        ComboProgressAnimationView comboProgressAnimationView = this.n;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.a(this.i);
            if (f()) {
                Disposable disposable2 = this.p;
                if (disposable2 != null && !disposable2.isDisposed()) {
                    this.p.dispose();
                }
                Disposable disposable3 = this.q;
                if (disposable3 != null && !disposable3.isDisposed()) {
                    this.q.dispose();
                }
                this.p = Observable.timer(1400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$CYjX8nVnXIBkMHtnGf0pfG_1mFY
                    public final void accept(Object obj) {
                        LiveGiftComboViewNew.this.b(runnable2, (Long) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$SuA0Mxgpkx7ENOeUXyArTEK3IfY
                    public final void accept(Object obj) {
                        LiveGiftComboViewNew.b((Throwable) obj);
                    }
                }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.-$$Lambda$LiveGiftComboViewNew$ESY6lzWwjBDB-_hTQQQv7InhrVA
                    public final void run() {
                        LiveGiftComboViewNew.j();
                    }
                });
            }
            if (this.i > 1) {
                this.n.b();
            }
        }
        if (runnable2 != null) {
            Log.d("test_combo_count2", "update combo count");
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Runnable runnable, Long l) throws Exception {
        b((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), true);
    }

    private boolean f() {
        Iterator<a> it = GiftManager.inst().getGiftComboInfo().iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            if (aVar != null && this.i == aVar.a) {
                return true;
            }
        }
        return false;
    }

    public void b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.f == 0) {
            return;
        }
        this.f = 2;
        e(runnable2);
        RoundWaveAnimationView roundWaveAnimationView = this.l;
        if (roundWaveAnimationView != null) {
            roundWaveAnimationView.c();
        }
        ComboProgressAnimationView comboProgressAnimationView = this.n;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.c();
        }
        Disposable disposable = this.q;
        if (disposable != null && !disposable.isDisposed()) {
            this.q.dispose();
        }
        Disposable disposable2 = this.p;
        if (disposable2 == null || disposable2.isDisposed()) {
            return;
        }
        this.p.dispose();
    }

    public int getComboCount() {
        return this.i;
    }

    public void b() {
        this.i = 0;
        g();
        setScaleX(1.0f);
        setScaleY(1.0f);
        View view = this.b;
        if (view != null) {
            view.setRotation(0.0f);
        }
        this.r = 0L;
        this.f = 0;
        RoundWaveAnimationView roundWaveAnimationView = this.l;
        if (roundWaveAnimationView != null) {
            roundWaveAnimationView.d();
        }
        ComboIconAnimationView comboIconAnimationView = this.o;
        if (comboIconAnimationView != null) {
            comboIconAnimationView.a();
        }
        ComboEffectAnimationView comboEffectAnimationView = this.m;
        if (comboEffectAnimationView != null) {
            comboEffectAnimationView.a();
        }
        ComboProgressAnimationView comboProgressAnimationView = this.n;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.d();
        }
        Disposable disposable = this.q;
        if (disposable != null && !disposable.isDisposed()) {
            this.q.dispose();
        }
        Disposable disposable2 = this.p;
        if (disposable2 == null || disposable2.isDisposed()) {
            return;
        }
        this.p.dispose();
    }

    private void d(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        g();
        this.e = new AnimatorSet();
        this.e.playTogether(ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this.b, "scaleY", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this.c, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this.c, "scaleY", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this.d, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this.d, "scaleY", 1.0f, 1.1f, 1.0f));
        this.e.setDuration(300L);
        if (Build.VERSION.SDK_INT >= 21) {
            this.e.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        }
        this.e.addListener(new com.bytedance.android.livesdk.gift.platform.core.ui.a(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew.1
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftComboViewNew b;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.b.f = 2;
                LiveGiftComboViewNew.a(this.b, this.a);
            }
        });
        this.e.start();
    }

    private void e(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        g();
        this.e = new AnimatorSet();
        this.e.playTogether(ObjectAnimator.ofFloat(this.b, "rotation", 0.0f, 360.0f));
        this.e.setDuration(2000L);
        this.e.addListener(new com.bytedance.android.livesdk.gift.platform.core.ui.a(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew.2
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftComboViewNew b;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.b.f = 0;
                this.b.i = 0;
                if (this.b.m != null) {
                    this.b.m.a(this.b.i);
                }
                if (this.b.o != null) {
                    this.b.o.a(this.b.i);
                }
                if (this.b.n != null) {
                    this.b.n.a(this.b.i);
                }
                if (this.a != null) {
                    Log.d("test_combo_count2", "count down anim end");
                    this.a.run();
                }
            }
        });
        this.e.start();
    }

    private void f(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        g();
        this.e = new AnimatorSet();
        this.e.playTogether(ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.b, "scaleY", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.c, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.c, "scaleY", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.d, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this.d, "scaleY", 1.0f, 0.95f, 1.0f));
        this.e.setDuration(200L);
        this.e.addListener(new com.bytedance.android.livesdk.gift.platform.core.ui.a(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew.3
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftComboViewNew b;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (this.a != null) {
                    Log.d("test_combo_count2", "anim end");
                    this.a.run();
                }
            }
        });
        ViewPropertyAnimator duration = this.b.animate().rotation(0.0f).setDuration(150L);
        if (Build.VERSION.SDK_INT >= 21) {
            PathInterpolator pathInterpolator = new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
            duration.setInterpolator(pathInterpolator);
            this.e.setInterpolator(pathInterpolator);
        }
        duration.start();
        this.e.start();
    }

    private void g() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.e.removeAllListeners();
            this.e.cancel();
        }
        this.e = null;
        View view = this.b;
        if (view != null) {
            view.animate().cancel();
        }
    }

    public boolean c() {
        if (!ZeusTransformUtils.instanceOf(this.j, g.class)) {
            return true;
        }
        int i = this.k;
        return i > 0 && i > this.i;
    }

    private void h() {
        this.k = 0;
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_count_error_title, "string", "ttlive_live_prop_count_error_title"));
    }

    public boolean d() {
        int i = this.f;
        return i == 1 || i == 2;
    }
}
