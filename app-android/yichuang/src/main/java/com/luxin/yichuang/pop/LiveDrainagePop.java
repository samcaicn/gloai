package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveDrainageBean;
import com.luxin.yichuang.ui.act.VipActivity;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveDrainagePop extends BasePopupWindow {
    public LiveDrainageBean k;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(2131364579)
    public TextView tvCancel;

    @BindView(R.id.tv_first_content)
    public TextView tvFirstContent;

    @BindView(R.id.tv_ok)
    public TextView tvOk;

    @BindView(R.id.tv_three_content)
    public TextView tvThreeContent;

    @BindView(R.id.tv_two_content)
    public TextView tvTwoContent;

    public LiveDrainagePop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
    }

    public void I() {
        String str;
        String str2;
        String str3;
        super.I();
        String str4 = this.k.getSumNumber() + "";
        if (this.k.getChargeNumber() == 0) {
            str = "500";
        } else {
            str = this.k.getChargeNumber() + "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.k.getChargeNumber() > 0 ? "真棒！" : "");
        sb.append("目前有");
        sb.append(str4);
        sb.append("个小伙伴通过您的推荐成为您的一级合伙人");
        String sb2 = sb.toString();
        if (this.k.getChargeNumber() == 0) {
            str2 = "快去开通会员赚取分成，最高一单可 赚取500元。";
        } else {
            str2 = "其中有" + str + "人开通了超级会员";
        }
        if (this.k.getVipStatus() == 0) {
            str3 = "由于您不是会员，已错失赚取近" + this.k.getAmount() + "元的机会，马上去开通会员赚取吧";
        } else {
            str3 = "再接再厉，您可以赚取更多分成！";
        }
        int indexOf = sb2.indexOf(str4);
        int length = str4.length() + indexOf;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), indexOf, length, 33);
        this.tvFirstContent.setText(spannableStringBuilder);
        int indexOf2 = str2.indexOf(str);
        int length2 = str.length() + indexOf2;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str2);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(-65536), indexOf2, length2, 33);
        this.tvTwoContent.setText(spannableStringBuilder2);
        if (this.k.getChargeNumber() > 0 || this.k.getVipStatus() == 1) {
            this.tvThreeContent.setText(str3);
            this.tvThreeContent.setVisibility(0);
        } else {
            this.tvThreeContent.setVisibility(8);
        }
        if (this.k.getVipStatus() == 1) {
            if (this.k.getChargeNumber() == 0) {
                this.tvTwoContent.setVisibility(8);
            }
            this.tvCancel.setVisibility(8);
            this.tvAffirm.setVisibility(8);
            this.tvOk.setVisibility(0);
        }
    }

    public View b() {
        View e = e(R.layout.pop_live_drainage);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(LiveDrainageBean liveDrainageBean) {
        this.k = liveDrainageBean;
    }

    @OnClick({2131364299, 2131364579, R.id.tv_ok})
    public void onViewClicked(View view) {
        if (view.getId() == 2131364299) {
            VipActivity.W0(i());
        }
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
