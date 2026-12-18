package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import glide.w_.a.b.b;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MeInfoActivity extends BaseActivity {
    public boolean g;

    @BindView(R.id.tv_bind_wx)
    public TextView tvBindWx;

    @BindView(R.id.tv_phone)
    public TextView tvPhone;

    @BindView(R.id.tv_skip_bind)
    public TextView tvSkipBind;

    public static void F(Context context) {
        context.startActivity(new Intent(context, (Class<?>) MeInfoActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_me_info;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_skip_bind})
    public void onClick(View view) {
        if (c.F().booleanValue() || view.getId() != 2131365385 || this.g) {
            return;
        }
        l();
        BindWxValidateActivity.b0(this);
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        UserBean j = b.j();
        this.g = false;
        if (!TextUtils.isEmpty(j.getOpenid()) && !TextUtils.isEmpty(j.getWechatNike())) {
            this.tvBindWx.setText("已绑定微信");
            this.tvSkipBind.setText(j.getWechatNike());
            this.g = true;
        } else {
            this.tvBindWx.setText("未绑定微信");
            this.tvSkipBind.setText("点击绑定微信");
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        this.tvPhone.setText(b.j().getPhone());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("个人信息收集清单");
    }
}
