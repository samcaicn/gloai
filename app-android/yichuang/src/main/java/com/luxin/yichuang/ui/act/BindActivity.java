package com.luxin.yichuang.ui.act;

import android.content.Intent;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import glide.r_.a.d.a1;
import glide.r_.a.d.b1;
import glide.w_.a.m.a;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BindActivity extends MyActivity {
    public int i;
    public int j;
    public boolean k;

    @BindView(R.id.ll_bind_wx)
    public LinearLayout llBindWx;

    @Override // com.six.common.base.BaseActivity
    public void E() {
        super.E();
    }

    @Override // com.luxin.yichuang.app.MyActivity
    public void W() {
        super.W();
        a.c("wechatBindSuccess 微信绑定成功" + this.k);
        if (this.j == 2) {
            finish();
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_bind;
    }

    @OnClick({2131362404, R.id.tv_bind_wx})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            E();
        } else {
            if (id != 2131364395) {
                return;
            }
            X();
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        this.llBindWx.setVisibility(this.i == 0 ? 0 : 8);
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = intent.getIntExtra("type", 0);
        this.j = intent.getIntExtra("withdrawalType", 0);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void wxBindEvent(a1 a1Var) {
        a.c("wxBindEvent 微信绑定成功" + this.k);
        if (this.j == 2) {
            finish();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void wxLogin(b1 b1Var) {
        if (TextUtils.equals("onCreate", b1Var.a())) {
            C("正在处理，请稍后...");
        } else {
            J(b1Var.a());
        }
    }
}
