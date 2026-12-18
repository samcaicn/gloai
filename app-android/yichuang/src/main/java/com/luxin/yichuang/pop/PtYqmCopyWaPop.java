package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PtYqmCopyWaPop extends BasePopupWindow {
    public PtYqmCopyWaPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
    }

    public View b() {
        View e = e(R.layout.pop_pt_yqm_copy_wa);
        ButterKnife.bind(this, e);
        return e;
    }

    @OnClick({R.id.ll_copy_wa1, R.id.ll_copy_wa2, 2131362404})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
                f();
                return;
            case R.id.ll_copy_wa1 /* 2131363083 */:
                c.b("这是你的普通VIP会员激活码。激活方法：手机号登陆后-》右下角 【我的】-》激活会员。");
                f();
                return;
            case R.id.ll_copy_wa2 /* 2131363084 */:
                c.b("老师已帮你激活普通VIP会员，用手机号登陆后-》右下角 【我的】查看会员状态。");
                f();
                return;
            default:
                return;
        }
    }
}
