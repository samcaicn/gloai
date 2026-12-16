package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TyTimeSetActivity_ViewBinding implements Unbinder {
    public TyTimeSetActivity a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TyTimeSetActivity a;

        public a(TyTimeSetActivity_ViewBinding tyTimeSetActivity_ViewBinding, TyTimeSetActivity tyTimeSetActivity) {
            this.a = tyTimeSetActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TyTimeSetActivity a;

        public b(TyTimeSetActivity_ViewBinding tyTimeSetActivity_ViewBinding, TyTimeSetActivity tyTimeSetActivity) {
            this.a = tyTimeSetActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TyTimeSetActivity_ViewBinding(TyTimeSetActivity tyTimeSetActivity, View view) {
        this.a = tyTimeSetActivity;
        tyTimeSetActivity.tvDaoRuTyVipTyDay = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_dao_ru_ty_vip_ty_day, "field 'tvDaoRuTyVipTyDay'", TextView.class);
        tyTimeSetActivity.rgDaoRuTyVip1 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_dao_ru_ty_vip1, "field 'rgDaoRuTyVip1'", RadioGroup.class);
        tyTimeSetActivity.rbDaoRuTyVip3 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_ty_vip3, "field 'rbDaoRuTyVip3'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuTyVip5 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_ty_vip5, "field 'rbDaoRuTyVip5'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuTyVip7 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_ty_vip7, "field 'rbDaoRuTyVip7'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuTyVip15 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_ty_vip15, "field 'rbDaoRuTyVip15'", RadioButton.class);
        tyTimeSetActivity.rgDaoRuTyVip2 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_dao_ru_ty_vip2, "field 'rgDaoRuTyVip2'", RadioGroup.class);
        tyTimeSetActivity.rbDaoRuTyVip30 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_ty_vip30, "field 'rbDaoRuTyVip30'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuTyVipBx = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_ty_vip_bx, "field 'rbDaoRuTyVipBx'", RadioButton.class);
        tyTimeSetActivity.tvDaoRuPtVipTyDay = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_dao_ru_pt_vip_ty_day, "field 'tvDaoRuPtVipTyDay'", TextView.class);
        tyTimeSetActivity.rgDaoRuPtVip1 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_dao_ru_pt_vip1, "field 'rgDaoRuPtVip1'", RadioGroup.class);
        tyTimeSetActivity.rbDaoRuPtVip3 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_pt_vip3, "field 'rbDaoRuPtVip3'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuPtVip5 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_pt_vip5, "field 'rbDaoRuPtVip5'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuPtVip7 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_pt_vip7, "field 'rbDaoRuPtVip7'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuPtVip15 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_pt_vip15, "field 'rbDaoRuPtVip15'", RadioButton.class);
        tyTimeSetActivity.rgDaoRuPtVip2 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_dao_ru_pt_vip2, "field 'rgDaoRuPtVip2'", RadioGroup.class);
        tyTimeSetActivity.rbDaoRuPtVip30 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_pt_vip30, "field 'rbDaoRuPtVip30'", RadioButton.class);
        tyTimeSetActivity.rbDaoRuPtVipBx = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_dao_ru_pt_vip_bx, "field 'rbDaoRuPtVipBx'", RadioButton.class);
        tyTimeSetActivity.tvScPtVipTyDay = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sc_pt_vip_ty_day, "field 'tvScPtVipTyDay'", TextView.class);
        tyTimeSetActivity.rgScPtVip1 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_sc_pt_vip1, "field 'rgScPtVip1'", RadioGroup.class);
        tyTimeSetActivity.rbScPtVip3 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_pt_vip3, "field 'rbScPtVip3'", RadioButton.class);
        tyTimeSetActivity.rbScPtVip5 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_pt_vip5, "field 'rbScPtVip5'", RadioButton.class);
        tyTimeSetActivity.rbScPtVip7 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_pt_vip7, "field 'rbScPtVip7'", RadioButton.class);
        tyTimeSetActivity.rbScPtVip15 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_pt_vip15, "field 'rbScPtVip15'", RadioButton.class);
        tyTimeSetActivity.rgScPtVip2 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_sc_pt_vip2, "field 'rgScPtVip2'", RadioGroup.class);
        tyTimeSetActivity.rbScPtVip30 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_pt_vip30, "field 'rbScPtVip30'", RadioButton.class);
        tyTimeSetActivity.rbScPtVipBx = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_pt_vip_bx, "field 'rbScPtVipBx'", RadioButton.class);
        tyTimeSetActivity.tvScTyVipTyDay = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_sc_ty_vip_ty_day, "field 'tvScTyVipTyDay'", TextView.class);
        tyTimeSetActivity.rgScTyVip1 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_sc_ty_vip1, "field 'rgScTyVip1'", RadioGroup.class);
        tyTimeSetActivity.rbScTyVip3 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_ty_vip3, "field 'rbScTyVip3'", RadioButton.class);
        tyTimeSetActivity.rbScTyVip5 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_ty_vip5, "field 'rbScTyVip5'", RadioButton.class);
        tyTimeSetActivity.rbScTyVip7 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_ty_vip7, "field 'rbScTyVip7'", RadioButton.class);
        tyTimeSetActivity.rbScTyVip15 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_ty_vip15, "field 'rbScTyVip15'", RadioButton.class);
        tyTimeSetActivity.rgScTyVip2 = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_sc_ty_vip2, "field 'rgScTyVip2'", RadioGroup.class);
        tyTimeSetActivity.rbScTyVip30 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_ty_vip30, "field 'rbScTyVip30'", RadioButton.class);
        tyTimeSetActivity.rbScTyVipBx = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sc_ty_vip_bx, "field 'rbScTyVipBx'", RadioButton.class);
        tyTimeSetActivity.tvGnPtVipTyDay = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gn_pt_vip_ty_day, "field 'tvGnPtVipTyDay'", TextView.class);
        tyTimeSetActivity.rgGnPtVip = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_gn_pt_vip, "field 'rgGnPtVip'", RadioGroup.class);
        tyTimeSetActivity.rbGnPtVip3 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_pt_vip3, "field 'rbGnPtVip3'", RadioButton.class);
        tyTimeSetActivity.rbGnPtVip5 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_pt_vip5, "field 'rbGnPtVip5'", RadioButton.class);
        tyTimeSetActivity.rbGnPtVip7 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_pt_vip7, "field 'rbGnPtVip7'", RadioButton.class);
        tyTimeSetActivity.rbGnPtVip15 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_pt_vip15, "field 'rbGnPtVip15'", RadioButton.class);
        tyTimeSetActivity.tvGnTyVipTyDay = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gn_ty_vip_ty_day, "field 'tvGnTyVipTyDay'", TextView.class);
        tyTimeSetActivity.rgGnTyVip = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_gn_ty_vip, "field 'rgGnTyVip'", RadioGroup.class);
        tyTimeSetActivity.rbGnTyVip3 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_ty_vip3, "field 'rbGnTyVip3'", RadioButton.class);
        tyTimeSetActivity.rbGnTyVip5 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_ty_vip5, "field 'rbGnTyVip5'", RadioButton.class);
        tyTimeSetActivity.rbGnTyVip7 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_ty_vip7, "field 'rbGnTyVip7'", RadioButton.class);
        tyTimeSetActivity.rbGnTyVip15 = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_gn_ty_vip15, "field 'rbGnTyVip15'", RadioButton.class);
        tyTimeSetActivity.rgSq = (RadioGroup) Utils.findRequiredViewAsType(view, R.id.rg_sq, "field 'rgSq'", RadioGroup.class);
        tyTimeSetActivity.rbAutoSq = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_auto_sq, "field 'rbAutoSq'", RadioButton.class);
        tyTimeSetActivity.rbSdSq = (RadioButton) Utils.findRequiredViewAsType(view, R.id.rb_sd_sq, "field 'rbSdSq'", RadioButton.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_ck_vip_qx, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tyTimeSetActivity));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tyTimeSetActivity));
    }

    @CallSuper
    public void unbind() {
        TyTimeSetActivity tyTimeSetActivity = this.a;
        if (tyTimeSetActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tyTimeSetActivity.tvDaoRuTyVipTyDay = null;
        tyTimeSetActivity.rgDaoRuTyVip1 = null;
        tyTimeSetActivity.rbDaoRuTyVip3 = null;
        tyTimeSetActivity.rbDaoRuTyVip5 = null;
        tyTimeSetActivity.rbDaoRuTyVip7 = null;
        tyTimeSetActivity.rbDaoRuTyVip15 = null;
        tyTimeSetActivity.rgDaoRuTyVip2 = null;
        tyTimeSetActivity.rbDaoRuTyVip30 = null;
        tyTimeSetActivity.rbDaoRuTyVipBx = null;
        tyTimeSetActivity.tvDaoRuPtVipTyDay = null;
        tyTimeSetActivity.rgDaoRuPtVip1 = null;
        tyTimeSetActivity.rbDaoRuPtVip3 = null;
        tyTimeSetActivity.rbDaoRuPtVip5 = null;
        tyTimeSetActivity.rbDaoRuPtVip7 = null;
        tyTimeSetActivity.rbDaoRuPtVip15 = null;
        tyTimeSetActivity.rgDaoRuPtVip2 = null;
        tyTimeSetActivity.rbDaoRuPtVip30 = null;
        tyTimeSetActivity.rbDaoRuPtVipBx = null;
        tyTimeSetActivity.tvScPtVipTyDay = null;
        tyTimeSetActivity.rgScPtVip1 = null;
        tyTimeSetActivity.rbScPtVip3 = null;
        tyTimeSetActivity.rbScPtVip5 = null;
        tyTimeSetActivity.rbScPtVip7 = null;
        tyTimeSetActivity.rbScPtVip15 = null;
        tyTimeSetActivity.rgScPtVip2 = null;
        tyTimeSetActivity.rbScPtVip30 = null;
        tyTimeSetActivity.rbScPtVipBx = null;
        tyTimeSetActivity.tvScTyVipTyDay = null;
        tyTimeSetActivity.rgScTyVip1 = null;
        tyTimeSetActivity.rbScTyVip3 = null;
        tyTimeSetActivity.rbScTyVip5 = null;
        tyTimeSetActivity.rbScTyVip7 = null;
        tyTimeSetActivity.rbScTyVip15 = null;
        tyTimeSetActivity.rgScTyVip2 = null;
        tyTimeSetActivity.rbScTyVip30 = null;
        tyTimeSetActivity.rbScTyVipBx = null;
        tyTimeSetActivity.tvGnPtVipTyDay = null;
        tyTimeSetActivity.rgGnPtVip = null;
        tyTimeSetActivity.rbGnPtVip3 = null;
        tyTimeSetActivity.rbGnPtVip5 = null;
        tyTimeSetActivity.rbGnPtVip7 = null;
        tyTimeSetActivity.rbGnPtVip15 = null;
        tyTimeSetActivity.tvGnTyVipTyDay = null;
        tyTimeSetActivity.rgGnTyVip = null;
        tyTimeSetActivity.rbGnTyVip3 = null;
        tyTimeSetActivity.rbGnTyVip5 = null;
        tyTimeSetActivity.rbGnTyVip7 = null;
        tyTimeSetActivity.rbGnTyVip15 = null;
        tyTimeSetActivity.rgSq = null;
        tyTimeSetActivity.rbAutoSq = null;
        tyTimeSetActivity.rbSdSq = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
