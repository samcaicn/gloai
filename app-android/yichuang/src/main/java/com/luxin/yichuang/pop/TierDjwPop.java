package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.r_.a.d.u0;
import glide.r_.a.n.g.s;
import glide.r_.a.p.d0;
import glide.w_.a.m.f;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierDjwPop extends BasePopupWindow {

    @BindView(R.id.iv_hide_show_tire)
    public ImageView ivHideShowTire;
    public boolean k;
    public int l;

    @BindView(R.id.ll_djw_cur_cj_set)
    public LinearLayout llDjwCurCjSet;

    @BindView(R.id.ll_hide_show_tire)
    public LinearLayout llHideShowTire;

    @BindView(R.id.ll_no_link_djw)
    public LinearLayout llNoLinkDjw;

    @BindView(R.id.ll_no_set)
    public LinearLayout llNoSet;
    public BgBean m;
    public String n;
    public int o;
    public c p;

    @BindView(R.id.rb_kh_cur_cj)
    public RadioButton rbKhCurCj;

    @BindView(R.id.rb_kl_cur_cj)
    public RadioButton rbKlCurCj;

    @BindView(R.id.rb_klan_cur_cj)
    public RadioButton rbKlanCurCj;

    @BindView(R.id.rb_kt_off_cur_cj)
    public RadioButton rbKtOffCurCj;

    @BindView(R.id.rg_kt_sel_cur_cj)
    public RadioGroup rgKtSelCurCj;

    @BindView(R.id.switch_djw_cut_cur_cj)
    public Switch switchDjwCutCurCj;

    @BindView(R.id.tv_del_cut)
    public TextView tvDelCut;

    @BindView(R.id.tv_djw_cut_set_cur_cj)
    public TextView tvDjwCutSetCurCj;

    @BindView(R.id.tv_hide_show_tire)
    public TextView tvHideShowTire;

    @BindView(R.id.tv_no_sel_cut)
    public TextView tvNoSelCut;

    @BindView(R.id.tv_sel_kt_type)
    public TextView tvSelKtType;

    @BindView(R.id.tv_tier_name)
    public TextView tvTierName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements RadioGroup.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            RadioButton radioButton = (RadioButton) radioGroup.findViewById(i);
            if (radioButton != null && radioButton.isPressed()) {
                TierDjwPop.this.o = i;
                if (radioButton.isChecked()) {
                    int i2 = 0;
                    switch (i) {
                        case R.id.rb_kh_cur_cj /* 2131363731 */:
                            i2 = 2;
                            break;
                        case R.id.rb_klan_cur_cj /* 2131363735 */:
                            i2 = 1;
                            break;
                        case R.id.rb_kt_off_cur_cj /* 2131363744 */:
                            i2 = 3;
                            break;
                    }
                    TierDjwPop.this.m.setDjwKtMode(i2);
                    TierDjwPop.this.k0();
                    u0 u0Var = new u0();
                    u0Var.l(11);
                    u0Var.k(i2);
                    q.a.a.c.c().l(u0Var);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.isPressed()) {
                if (!TierDjwPop.this.k) {
                    glide.w_.a.m.b.f("请先连接多机位后设置");
                    return;
                }
                if (z) {
                    TierDjwPop.this.tvDelCut.setVisibility(0);
                    TierDjwPop.this.m.setDjwCut(2);
                    u0 u0Var = new u0();
                    u0Var.l(12);
                    q.a.a.c.c().l(u0Var);
                } else {
                    TierDjwPop.this.tvDelCut.setVisibility(8);
                    TierDjwPop.this.m.setDjwCut(1);
                    u0 u0Var2 = new u0();
                    u0Var2.l(13);
                    q.a.a.c.c().l(u0Var2);
                }
                TierDjwPop.this.k0();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(int i);
    }

    public TierDjwPop(Context context) {
        super(context);
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.rgKtSelCurCj.setOnCheckedChangeListener(new a());
        this.llDjwCurCjSet.setVisibility(8);
    }

    public void a0() {
        super.a0();
        this.tvTierName.setText(d0.a("D") + "-多机位投屏");
        p0(this.k);
    }

    public View b() {
        View e = e(R.layout.pop_tier_djw);
        ButterKnife.bind(this, e);
        this.switchDjwCutCurCj.setOnCheckedChangeListener(new b());
        return e;
    }

    public void f() {
        super.f();
    }

    public final void h0() {
        this.m.setDjwKtMode(4);
        this.m.setDjwCut(0);
        this.m.setDjwCutFrameInfo("");
        this.m.setDjwSaveWidth(0.0f);
        this.m.setDjwSaveCenterX(-5000.0f);
        this.m.setDjwSaveCenterY(-5000.0f);
        this.m.setDjwShowOrHide(0);
    }

    public final boolean i0() {
        StringBuilder sb = new StringBuilder();
        sb.append("bgBean == null：");
        sb.append(this.m == null);
        glide.w_.a.m.a.b("aaxx", sb.toString());
        BgBean bgBean = this.m;
        if (bgBean == null) {
            return true;
        }
        return (bgBean.getDjwKtMode() == 4) && (this.m.getDjwCut() == 0) && TextUtils.isEmpty(this.m.getDjwCutFrameInfo()) && ((this.m.getDjwSaveWidth() > 0.0f ? 1 : (this.m.getDjwSaveWidth() == 0.0f ? 0 : -1)) == 0) && ((this.m.getDjwSaveCenterX() > (-5000.0f) ? 1 : (this.m.getDjwSaveCenterX() == (-5000.0f) ? 0 : -1)) == 0 || (this.m.getDjwSaveCenterY() > (-5000.0f) ? 1 : (this.m.getDjwSaveCenterY() == (-5000.0f) ? 0 : -1)) == 0) && (this.m.getDjwShowOrHide() == 0);
    }

    public void j0() {
        if (TextUtils.isEmpty(this.m.getDjwCutFrameInfo())) {
            this.m.setDjwCut(0);
            k0();
            this.tvDjwCutSetCurCj.setText("裁剪设置");
            this.tvNoSelCut.setVisibility(0);
            this.switchDjwCutCurCj.setVisibility(8);
        } else {
            this.tvDjwCutSetCurCj.setText("重新裁剪");
            this.tvNoSelCut.setVisibility(8);
            this.switchDjwCutCurCj.setVisibility(0);
        }
        this.switchDjwCutCurCj.setChecked(this.m.getDjwCut() == 2);
        if (this.switchDjwCutCurCj.isChecked()) {
            this.tvDelCut.setVisibility(0);
        } else {
            this.tvDelCut.setVisibility(8);
        }
    }

    public void k0() {
        BgBean bgBean;
        glide.w_.a.m.a.b("aaat", "saveBg:");
        if (TextUtils.isEmpty(this.n) || (bgBean = this.m) == null || TextUtils.equals(this.n, glide.a(bgBean))) {
            return;
        }
        s.i().F(this.m);
        glide.w_.a.m.a.b("aaat", "saveBg_ok:");
        this.n = glide.a(this.m);
        u0 u0Var = new u0();
        u0Var.l(19);
        q.a.a.c.c().l(u0Var);
    }

    public void l0(float f2, float f3, float f4) {
        this.m.setDjwSaveWidth(f2);
        this.m.setDjwSaveCenterX(f3);
        this.m.setDjwSaveCenterY(f4);
        k0();
        p0(this.k);
    }

    public final void m0() {
        u0 u0Var = new u0();
        u0Var.l(11);
        u0Var.k(4);
        q.a.a.c.c().l(u0Var);
    }

    public void n0(BgBean bgBean) {
        this.m = bgBean;
    }

    public void o0(int i) {
        glide.w_.a.m.a.b("aaax", "ktMode:" + i);
        this.m.setDjwKtMode(i);
        k0();
        if (i == 0) {
            this.rgKtSelCurCj.check(R.id.rb_kl_cur_cj);
            this.tvSelKtType.setText("绿幕");
            return;
        }
        if (i == 1) {
            this.rgKtSelCurCj.check(R.id.rb_klan_cur_cj);
            this.tvSelKtType.setText("蓝幕");
            return;
        }
        if (i == 2) {
            this.rgKtSelCurCj.check(R.id.rb_kh_cur_cj);
            this.tvSelKtType.setText("红幕");
        } else if (i == 3) {
            this.rgKtSelCurCj.check(R.id.rb_kt_off_cur_cj);
            this.tvSelKtType.setText("实景");
        } else {
            if (i != 4) {
                return;
            }
            this.rgKtSelCurCj.check(0);
            this.tvSelKtType.setText("未设置");
        }
    }

    @OnClick({R.id.tv_fold, R.id.tv_skip_link_djw, R.id.tv_set_djw, R.id.tv_djw_cut_set_cur_cj, R.id.tv_save_djw_set, R.id.tv_clean_djw_set, R.id.ll_hide_show_tire, R.id.rb_kt_off_cur_cj, R.id.rb_kl_cur_cj, R.id.rb_klan_cur_cj, R.id.rb_kh_cur_cj, R.id.tv_del_cut})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.rb_kh_cur_cj /* 2131363731 */:
            case R.id.rb_kl_cur_cj /* 2131363733 */:
            case R.id.rb_klan_cur_cj /* 2131363735 */:
            case R.id.rb_kt_off_cur_cj /* 2131363744 */:
                if (this.o == view.getId()) {
                    this.o = 0;
                    return;
                }
                break;
        }
        switch (view.getId()) {
            case R.id.ll_hide_show_tire /* 2131363167 */:
                if (this.m.getDjwShowOrHide() == 1) {
                    r0(2, true);
                    return;
                } else {
                    r0(1, true);
                    return;
                }
            case R.id.rb_kh_cur_cj /* 2131363731 */:
                if (this.rbKhCurCj.isChecked()) {
                    this.m.setDjwKtMode(4);
                    o0(this.m.getDjwKtMode());
                    m0();
                    return;
                }
                return;
            case R.id.rb_kl_cur_cj /* 2131363733 */:
                if (this.rbKlCurCj.isChecked()) {
                    this.m.setDjwKtMode(4);
                    o0(this.m.getDjwKtMode());
                    m0();
                    return;
                }
                return;
            case R.id.rb_klan_cur_cj /* 2131363735 */:
                if (this.rbKlanCurCj.isChecked()) {
                    this.m.setDjwKtMode(4);
                    o0(this.m.getDjwKtMode());
                    m0();
                    return;
                }
                return;
            case R.id.rb_kt_off_cur_cj /* 2131363744 */:
                if (this.rbKtOffCurCj.isChecked()) {
                    this.m.setDjwKtMode(4);
                    o0(this.m.getDjwKtMode());
                    m0();
                    return;
                }
                return;
            case R.id.tv_clean_djw_set /* 2131364609 */:
                m0();
                u0 u0Var = new u0();
                u0Var.l(18);
                q.a.a.c.c().l(u0Var);
                h0();
                p0(this.k);
                k0();
                return;
            case R.id.tv_del_cut /* 2131364683 */:
                u0 u0Var2 = new u0();
                u0Var2.l(13);
                q.a.a.c.c().l(u0Var2);
                this.m.setDjwCut(0);
                this.m.setDjwCutFrameInfo("");
                k0();
                return;
            case R.id.tv_djw_cut_set_cur_cj /* 2131364704 */:
                u0 u0Var3 = new u0();
                u0Var3.l(14);
                q.a.a.c.c().l(u0Var3);
                return;
            case R.id.tv_fold /* 2131364787 */:
                t0((BgBean) glide.b(this.n, BgBean.class));
                f();
                return;
            case R.id.tv_save_djw_set /* 2131365282 */:
                u0 u0Var4 = new u0();
                u0Var4.l(15);
                q.a.a.c.c().l(u0Var4);
                return;
            case R.id.tv_set_djw /* 2131365343 */:
                this.llNoSet.setVisibility(8);
                this.llDjwCurCjSet.setVisibility(0);
                return;
            case R.id.tv_skip_link_djw /* 2131365392 */:
                u0 u0Var5 = new u0();
                u0Var5.l(10);
                q.a.a.c.c().l(u0Var5);
                return;
            default:
                return;
        }
    }

    public void p0(boolean z) {
        this.k = z;
        if (!z) {
            this.llNoLinkDjw.setVisibility(0);
            this.llNoSet.setVisibility(8);
            this.llDjwCurCjSet.setVisibility(8);
            return;
        }
        this.llNoLinkDjw.setVisibility(8);
        this.llNoSet.setVisibility(8);
        this.llDjwCurCjSet.setVisibility(8);
        if (i0()) {
            this.llNoSet.setVisibility(0);
        } else {
            this.llDjwCurCjSet.setVisibility(0);
        }
    }

    public void q0(String str) {
        this.m.setDjwCutFrameInfo(str);
        this.m.setDjwCut(2);
        this.switchDjwCutCurCj.setChecked(true);
        this.tvDelCut.setVisibility(0);
        k0();
    }

    public void r0(int i, boolean z) {
        c cVar;
        u0 u0Var = new u0();
        if (i == 1) {
            u0Var.l(17);
            glide.w_.a.m.b.f("多机位展示中");
        } else {
            u0Var.l(16);
            glide.w_.a.m.b.f("多机位已隐藏");
        }
        q.a.a.c.c().l(u0Var);
        this.m.setDjwShowOrHide(i);
        v0();
        k0();
        if (z && (cVar = this.p) != null) {
            cVar.a(i);
        }
        p0(this.k);
    }

    public void s0(int i) {
        this.l = i;
    }

    public void t0(BgBean bgBean) {
        this.n = glide.a(bgBean);
        n0(bgBean);
        if (TextUtils.isEmpty(this.m.getDjwCutFrameInfo())) {
            this.m.setDjwCut(0);
            this.tvDjwCutSetCurCj.setText("裁剪设置");
            this.tvNoSelCut.setVisibility(0);
            this.switchDjwCutCurCj.setVisibility(8);
        } else {
            this.tvDjwCutSetCurCj.setText("重新裁剪");
            this.tvNoSelCut.setVisibility(8);
            this.switchDjwCutCurCj.setVisibility(0);
        }
        v0();
        this.switchDjwCutCurCj.setChecked(bgBean.getDjwCut() == 2);
        if (this.switchDjwCutCurCj.isChecked()) {
            this.tvDelCut.setVisibility(0);
        } else {
            this.tvDelCut.setVisibility(8);
        }
        int djwKtMode = bgBean.getDjwKtMode();
        if (djwKtMode == 0) {
            this.rgKtSelCurCj.check(R.id.rb_kl_cur_cj);
            this.tvSelKtType.setText("绿幕");
            return;
        }
        if (djwKtMode == 1) {
            this.rgKtSelCurCj.check(R.id.rb_klan_cur_cj);
            this.tvSelKtType.setText("蓝幕");
            return;
        }
        if (djwKtMode == 2) {
            this.rgKtSelCurCj.check(R.id.rb_kh_cur_cj);
            this.tvSelKtType.setText("红幕");
        } else if (djwKtMode == 3) {
            this.rgKtSelCurCj.check(R.id.rb_kt_off_cur_cj);
            this.tvSelKtType.setText("实景");
        } else {
            if (djwKtMode != 4) {
                return;
            }
            this.rgKtSelCurCj.check(0);
            this.tvSelKtType.setText("未设置");
        }
    }

    public void u0(c cVar) {
        this.p = cVar;
    }

    public void v0() {
        if (this.k) {
            if (this.l == 1) {
                this.llHideShowTire.setBackgroundResource(R.drawable.shape_gs_sel_un);
                this.ivHideShowTire.setImageResource(R.drawable.icon_gj_pop_hide);
                this.tvHideShowTire.setText("隐藏中");
                return;
            } else {
                this.llHideShowTire.setBackgroundResource(R.drawable.shape_gs_sel);
                this.ivHideShowTire.setImageResource(R.drawable.icon_gj_pop_show);
                this.tvHideShowTire.setText("显示中");
                return;
            }
        }
        if (this.m.getDjwShowOrHide() == 1) {
            this.llHideShowTire.setBackgroundResource(R.drawable.shape_gs_sel);
            this.ivHideShowTire.setImageResource(R.drawable.icon_gj_pop_show);
            this.tvHideShowTire.setText("显示中");
        } else {
            this.llHideShowTire.setBackgroundResource(R.drawable.shape_gs_sel_un);
            this.ivHideShowTire.setImageResource(R.drawable.icon_gj_pop_hide);
            this.tvHideShowTire.setText("隐藏中");
        }
    }
}
