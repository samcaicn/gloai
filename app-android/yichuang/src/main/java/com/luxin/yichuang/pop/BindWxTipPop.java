package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.BindWxValidateActivity;
import com.six.common.bean.UserBean;
import glide.w_.a.b.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BindWxTipPop extends BasePopupWindow {

    @BindView(2131364299)
    public TextView tvAffirm;

    public BindWxTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_bind_wx_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({2131364299, 2131362658})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362658) {
            f();
            return;
        }
        if (id != 2131364299) {
            return;
        }
        UserBean j = b.j();
        if (!TextUtils.isEmpty(j.getOpenid()) && !TextUtils.isEmpty(j.getWechatNike())) {
            glide.w_.a.m.b.f("已绑定微信");
        } else {
            BindWxValidateActivity.b0(i());
            f();
        }
    }
}
