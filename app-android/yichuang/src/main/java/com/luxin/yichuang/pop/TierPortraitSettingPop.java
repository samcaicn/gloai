package com.luxin.yichuang.pop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.view.PendantView;
import com.luxin.yichuang.zb.ZbSettingConfig;
import glide.r_.a.d.h0;
import glide.r_.a.d.k;
import glide.r_.a.d.o;
import glide.r_.a.d.u0;
import glide.r_.a.d.y;
import glide.r_.a.g.e;
import glide.r_.a.n.d;
import glide.r_.a.p.e0;
import java.util.Timer;
import java.util.TimerTask;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierPortraitSettingPop extends BasePopupWindow implements View.OnTouchListener {

    @BindView(R.id.iv_bottom)
    public ImageView ivBottom;

    @BindView(R.id.iv_left)
    public ImageView ivLeft;

    @BindView(R.id.iv_right)
    public ImageView ivRight;

    @BindView(R.id.iv_rx_xs_yc)
    public ImageView ivRxXsYc;

    @BindView(R.id.iv_top)
    public ImageView ivTop;

    @BindView(R.id.iv_vip_mark_locus_anim)
    public ImageView ivVipMarkLocusAnim;
    public Timer k;
    public Timer l;

    @BindView(2131363080)
    public LinearLayout llContent;

    @BindView(R.id.ll_rx_wz)
    public LinearLayout llRxWz;

    @BindView(R.id.ll_rx_zk_sq)
    public LinearLayout llRxZkSq;
    public final GradientDrawable m;
    public final GradientDrawable n;
    public final GradientDrawable o;
    public final GradientDrawable p;
    public Context q;
    public BgBean r;

    @BindView(R.id.rg_kt_sel)
    public RadioGroup rgKtSel;
    public PendantView s;
    public TransitionsPortraitPop t;

    @BindView(R.id.tv_bottom_move)
    public TextView tvBottomMove;

    @BindView(R.id.tv_delete_location_1)
    public TextView tvDeleteLocation1;

    @BindView(R.id.tv_delete_location_2)
    public TextView tvDeleteLocation2;

    @BindView(R.id.tv_fold)
    public TextView tvFold;

    @BindView(R.id.tv_go_location_1)
    public TextView tvGoLocation1;

    @BindView(R.id.tv_go_location_2)
    public TextView tvGoLocation2;

    @BindView(R.id.tv_left_move)
    public TextView tvLeftMove;

    @BindView(R.id.tv_right_move)
    public TextView tvRightMove;

    @BindView(R.id.tv_rx_xs_yc)
    public TextView tvRxXsYc;

    @BindView(R.id.tv_save_location_1)
    public TextView tvSaveLocation1;

    @BindView(R.id.tv_save_location_2)
    public TextView tvSaveLocation2;

    @BindView(R.id.tv_top_move)
    public TextView tvTopMove;

    @BindView(R.id.tv_zoom_in)
    public TextView tvZoomIn;

    @BindView(R.id.tv_zoom_out)
    public TextView tvZoomOut;
    public ZbSettingConfig u;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements RadioGroup.OnCheckedChangeListener {
        public a(TierPortraitSettingPop tierPortraitSettingPop) {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            RadioButton radioButton = (RadioButton) radioGroup.findViewById(i);
            if (radioButton != null && radioButton.isPressed()) {
                int i2 = 0;
                if (radioButton.isChecked()) {
                    switch (i) {
                        case R.id.rb_close_kt /* 2131363699 */:
                            i2 = 1;
                            break;
                        case R.id.rb_intelligence_kt /* 2131363729 */:
                            i2 = 3;
                            break;
                        case R.id.rb_lanm_kt /* 2131363745 */:
                            i2 = 4;
                            break;
                        case R.id.rb_lm_kt /* 2131363746 */:
                            i2 = 2;
                            break;
                    }
                    u0 u0Var = new u0();
                    u0Var.l(23);
                    u0Var.m(i2);
                    q.a.a.c.c().l(u0Var);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BasePopupWindow.d {
        public b() {
        }

        public void onDismiss() {
            if (d.d) {
                q.a.a.c.c().l(new o(1));
                TierPortraitSettingPop.this.p0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public final /* synthetic */ View a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                c cVar = c.this;
                TierPortraitSettingPop.this.j0(cVar.a);
            }
        }

        public c(View view) {
            this.a = view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (TierPortraitSettingPop.this.k != null) {
                TierPortraitSettingPop.this.k.cancel();
                TierPortraitSettingPop.this.k = null;
            }
            TierPortraitSettingPop.this.k = new Timer();
            TierPortraitSettingPop.this.k.schedule(new a(), 0L, 50L);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public TierPortraitSettingPop(Context context) {
        super(context);
        this.q = context;
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.tvTopMove.setOnTouchListener(this);
        this.tvBottomMove.setOnTouchListener(this);
        this.tvLeftMove.setOnTouchListener(this);
        this.tvRightMove.setOnTouchListener(this);
        this.tvZoomIn.setOnTouchListener(this);
        this.tvZoomOut.setOnTouchListener(this);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.m = gradientDrawable;
        gradientDrawable.setCornerRadius(glide.w_.a.m.c.i(5.0f));
        gradientDrawable.setColor(Color.parseColor("#8C25F6"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.n = gradientDrawable2;
        gradientDrawable2.setCornerRadius(glide.w_.a.m.c.i(5.0f));
        gradientDrawable2.setColor(Color.parseColor("#A751FF"));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.o = gradientDrawable3;
        gradientDrawable3.setCornerRadius(glide.w_.a.m.c.i(5.0f));
        gradientDrawable3.setColor(Color.parseColor("#6033E2"));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        this.p = gradientDrawable4;
        gradientDrawable4.setCornerRadius(glide.w_.a.m.c.i(5.0f));
        gradientDrawable4.setColor(Color.parseColor("#786DFF"));
        this.tvZoomIn.setBackground(gradientDrawable2);
        this.tvZoomOut.setBackground(gradientDrawable4);
        this.rgKtSel.setOnCheckedChangeListener(new a(this));
    }

    public void a0() {
        super.a0();
        glide.w_.a.b.b.s();
    }

    public View b() {
        View e = e(R.layout.pop_tier_portrait_setting);
        ButterKnife.bind(this, e);
        return e;
    }

    public void f() {
        super.f();
        t0();
    }

    public final void h0() {
        Timer timer = this.k;
        if (timer != null) {
            timer.cancel();
            this.k = null;
        }
        Timer timer2 = this.l;
        if (timer2 != null) {
            timer2.cancel();
            this.l = null;
        }
    }

    public void i0() {
        TransitionsPortraitPop transitionsPortraitPop = this.t;
        if (transitionsPortraitPop != null) {
            transitionsPortraitPop.f();
        }
    }

    public final void j0(View view) {
        switch (view.getId()) {
            case R.id.tv_bottom_move /* 2131364397 */:
                q.a.a.c.c().l(new k(206));
                return;
            case R.id.tv_left_move /* 2131364971 */:
                q.a.a.c.c().l(new k(207));
                return;
            case R.id.tv_right_move /* 2131365262 */:
                q.a.a.c.c().l(new k(208));
                return;
            case R.id.tv_top_move /* 2131365538 */:
                q.a.a.c.c().l(new k(205));
                return;
            case R.id.tv_zoom_in /* 2131365716 */:
                q.a.a.c.c().l(new k(210));
                return;
            case R.id.tv_zoom_out /* 2131365717 */:
                q.a.a.c.c().l(new k(211));
                return;
            default:
                return;
        }
    }

    public void k0(BgBean bgBean) {
        this.tvGoLocation1.setVisibility(8);
        this.tvGoLocation2.setVisibility(8);
        this.tvDeleteLocation1.setVisibility(8);
        this.tvDeleteLocation2.setVisibility(8);
        if (bgBean.getLayerWidth() != 0.0f) {
            this.tvGoLocation1.setVisibility(0);
            this.tvDeleteLocation1.setVisibility(0);
        }
        if (bgBean.getLayerWidth2() != 0.0f) {
            this.tvGoLocation2.setVisibility(0);
            this.tvDeleteLocation2.setVisibility(0);
        }
        if (bgBean.getLayerWidth() == 0.0f) {
            this.tvSaveLocation1.setTextColor(Color.parseColor("#FFFFFF"));
            this.tvSaveLocation1.setText("点击保存 位置1");
        } else {
            this.tvSaveLocation1.setTextColor(Color.parseColor("#00C435"));
            this.tvSaveLocation1.setText("重新保存 位置1");
        }
        if (bgBean.getLayerWidth2() == 0.0f) {
            this.tvSaveLocation2.setTextColor(Color.parseColor("#FFFFFF"));
            this.tvSaveLocation2.setText("点击保存 位置2");
        } else {
            this.tvSaveLocation2.setTextColor(Color.parseColor("#00C435"));
            this.tvSaveLocation2.setText("重新保存 位置2");
        }
    }

    public void l0(PendantView pendantView) {
        this.s = pendantView;
    }

    public void m0(boolean z) {
        this.tvRxXsYc.setText(z ? "人像显示" : "人像隐藏");
        this.ivRxXsYc.setImageResource(z ? R.drawable.icon_rx_xs : R.drawable.icon_rx_yc);
    }

    public void n0(int i) {
        if (i == 1) {
            this.rgKtSel.check(R.id.rb_close_kt);
            return;
        }
        if (i == 2) {
            this.rgKtSel.check(R.id.rb_lm_kt);
        } else if (i == 3) {
            this.rgKtSel.check(R.id.rb_intelligence_kt);
        } else {
            if (i != 4) {
                return;
            }
            this.rgKtSel.check(R.id.rb_lanm_kt);
        }
    }

    public void o0(BgBean bgBean) {
        this.r = bgBean;
        TransitionsPortraitPop transitionsPortraitPop = this.t;
        if (transitionsPortraitPop != null) {
            transitionsPortraitPop.t0(bgBean, this.u);
        }
        p0();
    }

    @OnClick({R.id.tv_fold, R.id.tv_wz_jy, R.id.tv_back, R.id.ll_rx_xs_yc, R.id.tv_portrait_release, R.id.tv_portrait_release2, R.id.tv_transitions_setting, R.id.tv_go_location_1, R.id.tv_go_location_2, R.id.tv_delete_location_1, R.id.tv_delete_location_2, R.id.tv_last_bg, R.id.tv_next_bg, R.id.tv_locus, R.id.tv_save_location_1, R.id.tv_save_location_2})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_rx_xs_yc /* 2131363391 */:
                q.a.a.c.c().l(new k(260));
                return;
            case R.id.tv_back /* 2131364350 */:
                this.llContent.setVisibility(0);
                this.llRxWz.setVisibility(8);
                return;
            case R.id.tv_delete_location_1 /* 2131364694 */:
                q.a.a.c.c().l(new u0(false, 1));
                return;
            case R.id.tv_delete_location_2 /* 2131364695 */:
                q.a.a.c.c().l(new u0(false, 2));
                return;
            case R.id.tv_fold /* 2131364787 */:
                f();
                return;
            case R.id.tv_go_location_1 /* 2131364848 */:
                u0 u0Var = new u0();
                u0Var.l(5);
                q.a.a.c.c().l(u0Var);
                return;
            case R.id.tv_go_location_2 /* 2131364849 */:
                u0 u0Var2 = new u0();
                u0Var2.l(6);
                q.a.a.c.c().l(u0Var2);
                return;
            case R.id.tv_last_bg /* 2131364960 */:
                u0 u0Var3 = new u0();
                u0Var3.l(7);
                q.a.a.c.c().l(u0Var3);
                return;
            case R.id.tv_locus /* 2131364979 */:
                if (!glide.w_.a.b.b.s()) {
                    e.d(e.c0);
                    return;
                }
                y yVar = new y(8);
                yVar.h("P");
                q.a.a.c.c().l(yVar);
                f();
                return;
            case R.id.tv_next_bg /* 2131365062 */:
                u0 u0Var4 = new u0();
                u0Var4.l(8);
                q.a.a.c.c().l(u0Var4);
                return;
            case R.id.tv_portrait_release /* 2131365205 */:
            case R.id.tv_portrait_release2 /* 2131365206 */:
                e0.a(view.getContext(), 90);
                q.a.a.c.c().l(new k(209));
                q.a.a.c.c().l(new h0());
                return;
            case R.id.tv_save_location_1 /* 2131365286 */:
                q.a.a.c.c().l(new u0(true, 1));
                return;
            case R.id.tv_save_location_2 /* 2131365287 */:
                q.a.a.c.c().l(new u0(true, 2));
                return;
            case R.id.tv_transitions_setting /* 2131365547 */:
                if (this.t == null) {
                    this.t = new TransitionsPortraitPop(this.q, this.u);
                }
                this.t.t0(this.r, this.u);
                this.t.s0(this.s);
                this.t.S(new b());
                this.t.a0();
                q.a.a.c.c().l(new o(0));
                return;
            case R.id.tv_wz_jy /* 2131365652 */:
                this.llContent.setVisibility(8);
                this.llRxWz.setVisibility(0);
                return;
            default:
                return;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            e0.a(view.getContext(), 90);
            q0(view, true);
            h0();
            Timer timer = new Timer();
            this.l = timer;
            timer.schedule(new c(view), 200L);
            j0(view);
        } else if (action == 1 || action == 3) {
            q0(view, false);
            h0();
            q.a.a.c.c().l(new h0());
        }
        return true;
    }

    public void p0() {
        BgBean bgBean;
        String str;
        if (this.u == null || (bgBean = this.r) == null) {
            return;
        }
        if (bgBean.getrXtransitionsSel().equals("no_animation")) {
            str = this.u.getSelPortraitTransitions();
        } else {
            str = this.r.getrXtransitionsSel();
        }
        str.hashCode();
        if (this.r.getrXtransitionsSel().equals("no_animation")) {
            this.u.getSelPortraitTransitions().equals("no_animation");
        }
    }

    public final void q0(View view, boolean z) {
        switch (view.getId()) {
            case R.id.tv_bottom_move /* 2131364397 */:
                this.ivBottom.setBackgroundResource(z ? R.drawable.icon_pendant_location_bottom : R.drawable.icon_float_portrait_bottom_0);
                return;
            case R.id.tv_left_move /* 2131364971 */:
                this.ivLeft.setBackgroundResource(z ? R.drawable.icon_pendant_location_left : R.drawable.icon_float_portrait_left_0);
                return;
            case R.id.tv_right_move /* 2131365262 */:
                this.ivRight.setBackgroundResource(z ? R.drawable.icon_pendant_location_right : R.drawable.icon_float_portrait_right_0);
                return;
            case R.id.tv_top_move /* 2131365538 */:
                this.ivTop.setBackgroundResource(z ? R.drawable.icon_pendant_location_top : R.drawable.icon_float_portrait_top_0);
                return;
            case R.id.tv_zoom_in /* 2131365716 */:
                this.tvZoomIn.setBackground(z ? this.m : this.n);
                return;
            case R.id.tv_zoom_out /* 2131365717 */:
                this.tvZoomOut.setBackground(z ? this.o : this.p);
                return;
            default:
                return;
        }
    }

    public void r0(ZbSettingConfig zbSettingConfig) {
        this.u = zbSettingConfig;
    }

    public void s0(ZbSettingConfig zbSettingConfig) {
        this.u = zbSettingConfig;
    }

    public void t0() {
    }
}
