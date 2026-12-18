package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.VipActivity;
import glide.w_.a.b.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoVipTextTipPop extends BasePopupWindow {

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_user_phone)
    public TextView tvUserPhone;

    @BindView(R.id.tv_user_type)
    public TextView tvUserType;

    public NoVipTextTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        String str = "特供会员";
        String str2 = "超级会员";
        if (b.s()) {
            this.tvUserType.setText("超级会员");
        } else {
            str2 = "特惠会员";
            if (b.p()) {
                this.tvUserType.setText("特惠会员");
            } else {
                str2 = "普通用户";
            }
            if (b.r()) {
                this.tvUserType.setText("特邀会员");
                str2 = "特邀会员";
            }
            if (b.q()) {
                this.tvUserType.setText("特供会员");
                this.tvUserType.setText(b.f() + "(" + str + ")");
            }
        }
        str = str2;
        this.tvUserType.setText(b.f() + "(" + str + ")");
    }

    public View b() {
        View e = e(R.layout.pop_no_vip_text_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(String str) {
        this.tvTipContent.setText(str);
    }

    public void f0(String str) {
        this.tvTipTitle.setText(str);
    }

    @OnClick({R.id.tv_skip_vip, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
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
