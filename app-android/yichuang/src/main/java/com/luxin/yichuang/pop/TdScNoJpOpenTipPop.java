package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.bean.UserBean;
import glide.w_.a.b.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScNoJpOpenTipPop extends BasePopupWindow {
    public a k;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(R.id.tv_success_text)
    public TextView tvSuccessText;

    @BindView(R.id.tv_success_tip)
    public TextView tvSuccessTip;

    @BindView(2131365528)
    public TextView tvTipContent;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();
    }

    public TdScNoJpOpenTipPop(Context context) {
        super(context);
        String str;
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
        UserBean j = b.j();
        if (j.getVipStatus() != 1) {
            str = j.getVipType2() == 6 ? "普通VIP" : j.getVipType2() == 5 ? "特供会员" : j.getVipType2() == 3 ? "特邀会员" : j.getVipType2() == 1 ? "特惠会员" : "非会员";
        } else if (j.getVipType2() == 4) {
            str = "金牌会员";
        } else if (j.getVipId() == 138 || j.getVipId() == 141) {
            str = "SVIP终身会员";
        } else if (j.getVipId() == 139 || j.getVipId() == 142) {
            str = "SVIP年卡会员";
        } else {
            str = TextUtils.isEmpty(j.getVipTimeout()) ? "非会员" : "SVIP月卡会员";
        }
        this.tvTipContent.setText("当前手机号\n" + b.f() + "（" + str + ")");
    }

    public View b() {
        View e = e(R.layout.pop_td_sc_no_jp_open_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364299, 2131362658})
    public void onClick(View view) {
        a aVar;
        int id = view.getId();
        if (id == 2131362658) {
            f();
        } else if (id == 2131364299 && (aVar = this.k) != null) {
            aVar.a();
        }
    }
}
