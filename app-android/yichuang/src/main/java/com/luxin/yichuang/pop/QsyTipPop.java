package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.VipActivity;
import com.six.common.bean.UserBean;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import glide.w_.a.m.i;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class QsyTipPop extends BasePopupWindow {

    @BindView(R.id.fl_tg)
    public FrameLayout flTg;

    @BindView(2131364579)
    public TextView tvCancel;

    @BindView(R.id.tv_vip_info)
    public TextView tvVipInfo;

    @BindView(R.id.tv_vip_jp)
    public TextView tvVipJp;

    @BindView(R.id.tv_vip_jp_cunt)
    public TextView tvVipJpCunt;

    @BindView(R.id.tv_vip_nk)
    public TextView tvVipNk;

    @BindView(R.id.tv_vip_nk_cunt)
    public TextView tvVipNkCunt;

    @BindView(R.id.tv_vip_no)
    public TextView tvVipNo;

    @BindView(R.id.tv_vip_no_cunt)
    public TextView tvVipNoCunt;

    @BindView(R.id.tv_vip_pt)
    public TextView tvVipPt;

    @BindView(R.id.tv_vip_pt_cunt)
    public TextView tvVipPtCunt;

    @BindView(R.id.tv_vip_tg)
    public TextView tvVipTg;

    @BindView(R.id.tv_vip_tg_cunt)
    public TextView tvVipTgCunt;

    @BindView(R.id.tv_vip_ty)
    public TextView tvVipTy;

    @BindView(R.id.tv_vip_ty_cunt)
    public TextView tvVipTyCunt;

    @BindView(R.id.tv_vip_yj)
    public TextView tvVipYj;

    @BindView(R.id.tv_vip_yj_cunt)
    public TextView tvVipYjCunt;

    @BindView(R.id.tv_vip_yk)
    public TextView tvVipYk;

    @BindView(R.id.tv_vip_yk_cunt)
    public TextView tvVipYkCunt;

    public QsyTipPop(Context context) {
        super(context);
        String str;
        int i;
        String str2;
        W(17);
        int i2 = 1;
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        this.flTg.setVisibility(8);
        this.tvVipNo.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipNoCunt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipTy.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipTyCunt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipTg.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipTgCunt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipYk.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipYkCunt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipNk.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipNkCunt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipYj.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipYjCunt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipJp.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipJpCunt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipPt.setTextColor(c.p(R.color.color_9096AE));
        this.tvVipPtCunt.setTextColor(c.p(R.color.color_9096AE));
        UserBean j = b.j();
        String str3 = "非会员";
        if (j.getVipStatus() != 1) {
            int i3 = 2;
            if (j.getVipType2() == 1) {
                str = "特惠会员";
                i = 2;
            } else {
                str = "非会员";
                i = 1;
            }
            if (j.getVipType2() == 3) {
                this.tvVipTy.setTextColor(c.p(R.color.color_349EFD));
                this.tvVipTyCunt.setTextColor(c.p(R.color.color_349EFD));
                str = "特邀会员";
            } else {
                i3 = i;
            }
            if (j.getVipType2() == 5) {
                this.flTg.setVisibility(0);
                this.tvVipTg.setTextColor(c.p(R.color.color_349EFD));
                this.tvVipTgCunt.setTextColor(c.p(R.color.color_349EFD));
                str = "特供会员";
                i3 = 3;
            }
            if (j.getVipType2() == 6) {
                this.tvVipPt.setTextColor(c.p(R.color.color_349EFD));
                this.tvVipPtCunt.setTextColor(c.p(R.color.color_349EFD));
                str2 = "普通VIP";
                i2 = 3;
            } else {
                str2 = str;
                i2 = i3;
            }
            if (TextUtils.equals(str2, "非会员")) {
                this.tvVipNo.setTextColor(c.p(R.color.color_349EFD));
                this.tvVipNoCunt.setTextColor(c.p(R.color.color_349EFD));
            }
        } else if (j.getVipType2() == 4) {
            str2 = "金牌会员";
        } else if (j.getVipId() == 138 || j.getVipId() == 141) {
            this.tvVipYj.setTextColor(c.p(R.color.color_349EFD));
            this.tvVipYjCunt.setTextColor(c.p(R.color.color_349EFD));
            str2 = "SVIP终身会员";
            i2 = 5;
        } else if (j.getVipId() == 139 || j.getVipId() == 142) {
            this.tvVipNk.setTextColor(c.p(R.color.color_349EFD));
            this.tvVipNkCunt.setTextColor(c.p(R.color.color_349EFD));
            str2 = "SVIP年卡会员";
            i2 = 4;
        } else {
            if (!TextUtils.isEmpty(j.getVipTimeout())) {
                this.tvVipYk.setTextColor(c.p(R.color.color_349EFD));
                this.tvVipYkCunt.setTextColor(c.p(R.color.color_349EFD));
                str3 = "SVIP月卡会员";
                i2 = 3;
            }
            str2 = str3;
        }
        int d = i2 - i.d("cur_qsy_cunt", 0);
        this.tvVipInfo.setText("您当前是" + str2 + "，每日可免费去水印" + i2 + "次，今日剩余" + (d >= 0 ? d : 0) + "次，升级会员解锁更多功能");
    }

    public View b() {
        View e = e(R.layout.pop_qsy_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(String str) {
        this.tvCancel.setText(str);
    }

    @OnClick({R.id.tv_skip_vip, 2131364579})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364579) {
            f();
        } else {
            if (id != 2131365399) {
                return;
            }
            VipActivity.W0(i());
            f();
        }
    }
}
