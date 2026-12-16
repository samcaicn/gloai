package com.bytedance.android.live.uikit.toast;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CustomToast.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private Context a;
    private ViewGroup b;
    private int c;
    private int[] d;
    private View e;
    private TextView f;
    private AnimatorSet g;
    private AnimatorSet h;
    private long i;
    private boolean j;
    private boolean k;
    private String l;
    private boolean m;
    private WindowManager n;
    private WindowManager.LayoutParams o;
    private int p;

    public AnimatorSet a() {
        if (this.g == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.g = animatorSet;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.b, "translationY", -this.p, 0.0f), ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f));
            this.g.setInterpolator(new AccelerateDecelerateInterpolator());
            this.g.setDuration(320L);
        }
        return this.g;
    }

    public AnimatorSet b() {
        if (this.h == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.h = animatorSet;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.b, "translationY", 0.0f, -this.p), ObjectAnimator.ofFloat(this.b, "alpha", 1.0f, 0.0f));
            this.h.setInterpolator(new AccelerateDecelerateInterpolator());
            this.h.setDuration(320L);
        }
        return this.h;
    }

    public Context getContext() {
        return this.a;
    }

    public long c() {
        return this.i;
    }

    public boolean d() {
        View view = this.e;
        return view != null && view.isShown();
    }

    public void a(boolean z) {
        this.m = z;
    }

    public void e() {
        if (this.k) {
            ViewGroup viewGroup = this.b;
            if (viewGroup != null && viewGroup.getParent() != null) {
                this.n.removeView(this.b);
                this.b.removeView(this.e);
            }
            this.k = false;
        }
    }

    public void f() {
        g();
    }

    public void g() {
        e();
        this.e.clearAnimation();
        this.a = ZeusTransformUtils.wrapperContext((Object) null, "com.byted.broadcast.lite");
        b.a().a(this);
    }

    public void h() {
        this.j = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        if (j()) {
            return;
        }
        if (this.f != null && !StringUtils.isEmpty(this.l)) {
            this.f.setText(this.l);
        }
        this.k = true;
        this.b.removeAllViews();
        if (this.e.getParent() == null) {
            this.b.addView(this.e);
        } else {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.e.getParent(), ViewGroup.class, "com.byted.broadcast.lite")).removeView(this.e);
            this.b.addView(this.e);
        }
        if (this.o == null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 262280, -2);
            layoutParams.flags = 262280;
            layoutParams.gravity = this.c;
            if (layoutParams.gravity == 48) {
                layoutParams.y = this.d[0];
            }
            this.o = layoutParams;
        }
        this.n = (WindowManager) ZeusTransformUtils.preCheckCast(this.a.getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
        if (this.b.getParent() != null) {
            this.n.removeView(this.b);
        }
        try {
            this.n.addView(this.b, this.o);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return this.a == null || this.j;
    }
}
