package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.view.NiceImageView;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpUpSelEquityPop extends BasePopupWindow {

    @BindView(R.id.iv_equity_sel1)
    public ImageView ivEquitySel1;

    @BindView(R.id.iv_equity_sel2)
    public ImageView ivEquitySel2;

    @BindView(R.id.iv_equity_sel3)
    public ImageView ivEquitySel3;

    @BindView(R.id.iv_equity_sel_pt)
    public ImageView ivEquitySelPt;

    @BindView(R.id.iv_img1)
    public NiceImageView ivImg1;

    @BindView(R.id.iv_img2)
    public NiceImageView ivImg2;

    @BindView(R.id.iv_img3)
    public NiceImageView ivImg3;

    @BindView(R.id.iv_img4)
    public NiceImageView ivImg4;
    public int k;
    public int l;

    @BindView(R.id.ll_set_equity)
    public LinearLayout llSetEquity;
    public b m;

    @BindView(R.id.switch_open_protect)
    public Switch switchOpenProtect;

    @BindView(R.id.tv_bg_counts_desc)
    public TextView tvBgCountsDesc;

    @BindView(R.id.tv_size)
    public TextView tvSize;

    @BindView(R.id.tv_theme_name)
    public TextView tvThemeName;

    @BindView(2131365529)
    public TextView tvTipTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(YpUpSelEquityPop ypUpSelEquityPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(int i, boolean z);
    }

    public YpUpSelEquityPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        this.switchOpenProtect.setChecked(true);
    }

    public View b() {
        View e = e(R.layout.pop_yp_up_equity);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0() {
        this.llSetEquity.setVisibility(8);
        this.tvTipTitle.setText("将此场景组上传至后台");
    }

    public void f0() {
        this.switchOpenProtect.setChecked(false);
    }

    public void g0(int i) {
        this.l = i;
        if (i == 1) {
            this.ivEquitySel1.setBackgroundResource(2131231241);
            this.ivEquitySel2.setBackgroundResource(2131231241);
            this.ivEquitySel3.setBackgroundResource(2131231239);
            this.ivEquitySelPt.setBackgroundResource(2131231241);
            this.k = 1;
            return;
        }
        if (i == 3) {
            this.ivEquitySel1.setBackgroundResource(2131231241);
            this.ivEquitySel2.setBackgroundResource(2131231239);
            this.ivEquitySel3.setBackgroundResource(2131231241);
            this.ivEquitySelPt.setBackgroundResource(2131231241);
            this.k = 3;
            return;
        }
        if (i == 5) {
            this.ivEquitySel1.setBackgroundResource(2131231239);
            this.ivEquitySel2.setBackgroundResource(2131231241);
            this.ivEquitySel3.setBackgroundResource(2131231241);
            this.ivEquitySelPt.setBackgroundResource(2131231241);
            this.k = 5;
            return;
        }
        if (i == 2) {
            this.ivEquitySel1.setBackgroundResource(2131231241);
            this.ivEquitySel2.setBackgroundResource(2131231241);
            this.ivEquitySel3.setBackgroundResource(2131231241);
            this.ivEquitySelPt.setBackgroundResource(2131231239);
            this.k = 2;
        }
    }

    public void h0(b bVar) {
        this.m = bVar;
    }

    public void i0(long j) {
        this.tvSize.setText(e.a(j));
    }

    public void j0(TemplateEntity templateEntity) {
        BaseActivity baseActivity = (BaseActivity) i();
        this.tvThemeName.setText(templateEntity.getTemplateName());
        List list = (List) glide.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        this.tvBgCountsDesc.setText("共 " + list.size() + " 个场景");
        for (int i = 0; i < list.size(); i++) {
            if (i == 0) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg1);
            }
            if (i == 1) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg2);
            }
            if (i == 2) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg3);
            }
            if (i == 3) {
                glide.g_.a.b.w(baseActivity).t(((BgBean) list.get(i)).getBgPath()).A0(this.ivImg4);
            }
        }
    }

    @OnClick({R.id.fl_equity1, R.id.fl_equity2, R.id.fl_equity_pt, R.id.fl_equity3, 2131364299, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364299) {
            if (this.llSetEquity.getVisibility() == 0 && this.k == 0) {
                glide.w_.a.m.b.f("请先设置此场景组的下载权限");
                return;
            }
            b bVar = this.m;
            if (bVar != null) {
                bVar.a(this.k, this.switchOpenProtect.isChecked());
            }
            f();
            return;
        }
        if (id == 2131364579) {
            f();
            return;
        }
        switch (id) {
            case R.id.fl_equity1 /* 2131362180 */:
                this.ivEquitySel1.setBackgroundResource(2131231239);
                this.ivEquitySel2.setBackgroundResource(2131231241);
                this.ivEquitySelPt.setBackgroundResource(2131231241);
                this.ivEquitySel3.setBackgroundResource(2131231241);
                this.k = 5;
                return;
            case R.id.fl_equity2 /* 2131362181 */:
                this.ivEquitySel1.setBackgroundResource(2131231241);
                this.ivEquitySel2.setBackgroundResource(2131231239);
                this.ivEquitySelPt.setBackgroundResource(2131231241);
                this.ivEquitySel3.setBackgroundResource(2131231241);
                this.k = 3;
                return;
            case R.id.fl_equity3 /* 2131362182 */:
                if (this.l == 1) {
                    this.ivEquitySel1.setBackgroundResource(2131231241);
                    this.ivEquitySel2.setBackgroundResource(2131231241);
                    this.ivEquitySelPt.setBackgroundResource(2131231241);
                    this.ivEquitySel3.setBackgroundResource(2131231239);
                    this.k = 1;
                    return;
                }
                this.ivEquitySel1.setBackgroundResource(2131231241);
                this.ivEquitySel2.setBackgroundResource(2131231241);
                this.ivEquitySelPt.setBackgroundResource(2131231241);
                this.ivEquitySel3.setBackgroundResource(2131231239);
                this.k = 1;
                return;
            case R.id.fl_equity_pt /* 2131362183 */:
                this.ivEquitySel1.setBackgroundResource(2131231241);
                this.ivEquitySel2.setBackgroundResource(2131231241);
                this.ivEquitySelPt.setBackgroundResource(2131231239);
                this.ivEquitySel3.setBackgroundResource(2131231241);
                this.k = 2;
                return;
            default:
                return;
        }
    }
}
