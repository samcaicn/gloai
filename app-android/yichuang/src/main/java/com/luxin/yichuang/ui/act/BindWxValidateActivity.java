package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.net.requestBean.SYLoginRequest;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.d.a1;
import glide.r_.a.d.b1;
import glide.r_.a.p.l;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;
import glide.w_.a.m.b;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BindWxValidateActivity extends MyActivity {

    @BindView(R.id.et_code)
    public EditText etCode;
    public String i;

    @BindView(R.id.ll_validate_success)
    public LinearLayout llValidateSuccess;

    @BindView(R.id.tv_get_code)
    public TextView tvGetCode;

    @BindView(R.id.tv_phone)
    public TextView tvPhone;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<Object>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            BindWxValidateActivity.this.llValidateSuccess.setVisibility(0);
            BindWxValidateActivity.this.e.setTitle("验证结果");
        }
    }

    public static void b0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) BindWxValidateActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        super.E();
    }

    @Override // com.luxin.yichuang.app.MyActivity
    public void W() {
        super.W();
        glide.w_.a.m.a.c("wechatBindSuccess 微信绑定成功");
        finish();
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_bind_wx_validate;
    }

    @OnClick({R.id.tv_go_bind, R.id.tv_get_code, R.id.tv_validate})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364829) {
            if (TextUtils.isEmpty(this.i)) {
                b.f("未获得手机号码");
                return;
            } else {
                if (this.g) {
                    U(this.i, this.tvGetCode);
                    return;
                }
                return;
            }
        }
        if (id == 2131364846) {
            X();
            return;
        }
        if (id != 2131365595) {
            return;
        }
        if (TextUtils.isEmpty(this.i)) {
            b.f("未获得手机号码");
        } else if (l.a(this.etCode)) {
            SYLoginRequest sYLoginRequest = new SYLoginRequest();
            sYLoginRequest.setPhone(this.i);
            sYLoginRequest.setCode(this.etCode.getText().toString());
            glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).t1(sYLoginRequest), new a());
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.h = null;
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
        String g = glide.w_.a.b.b.g();
        this.i = g;
        if (!TextUtils.isEmpty(g) && this.i.length() >= 11) {
            g = this.i.substring(0, 3) + "  " + this.i.substring(3, 7) + "  " + this.i.substring(7, 11);
        }
        this.tvPhone.setText(g);
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("安全验证");
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void wxBindEvent(a1 a1Var) {
        glide.w_.a.m.a.c("wxBindEvent 微信绑定成功");
        finish();
    }

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void wxLogin(b1 b1Var) {
        if (TextUtils.equals("onCreate", b1Var.a())) {
            C("正在处理，请稍后...");
        } else {
            J(b1Var.a());
        }
    }
}
