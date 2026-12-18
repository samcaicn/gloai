package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnCheckedChanged;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.net.requestBean.SYLoginRequest;
import com.luxin.yichuang.pop.LoginAgreementPop;
import com.six.common.app.CommonApp;
import com.six.common.bean.UserInfoBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginChangeMmActivity extends MyActivity {

    @BindView(R.id.chb_privacy1)
    public CheckBox chbPrivacy1;

    @BindView(R.id.et_code)
    public EditText etCode;

    @BindView(R.id.et_confirm_new_mm)
    public EditText etConfirmNewMm;

    @BindView(R.id.et_new_mm)
    public EditText etNewMm;

    @BindView(R.id.et_phone)
    public EditText etPhone;
    public int i;

    @BindView(2131362404)
    public ImageView ivClose;
    public boolean j;
    public String k;
    public String l;

    @BindView(R.id.ll_privacy)
    public LinearLayout llPrivacy;
    public boolean m = false;

    @BindView(R.id.tv_change_type)
    public TextView tvChangeType;

    @BindView(R.id.tv_default_agree1)
    public TextView tvDefaultAgree1;

    @BindView(R.id.tv_mm_no_yz)
    public TextView tvMmNoYz;

    @BindView(R.id.tv_send_phone)
    public TextView tvSendPhone;

    @BindView(R.id.tv_use_mm)
    public TextView tvUseMm;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginChangeMmActivity.this.e0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginChangeMmActivity.this.e0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginChangeMmActivity.this.e0();
            LoginChangeMmActivity.this.tvMmNoYz.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements TextWatcher {
        public d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginChangeMmActivity.this.e0();
            LoginChangeMmActivity.this.tvMmNoYz.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.w_.a.i.b.a {
        public e() {
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LoginChangeMmActivity loginChangeMmActivity = LoginChangeMmActivity.this;
            loginChangeMmActivity.m = true;
            loginChangeMmActivity.chbPrivacy1.setChecked(true);
            LoginChangeMmActivity.this.d0();
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<UserInfoBean>> {
        public f() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c("onError:" + str);
            glide.w_.a.m.b.f(str);
        }

        /* JADX WARN: Type inference failed for: r1v8, types: [com.luxin.yichuang.ui.act.LoginChangeMmActivity, android.content.Context, com.six.common.base.BaseActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserInfoBean> baseObjectResponse) {
            UserInfoBean data = baseObjectResponse.getData();
            if (data != null && data.getUserInfo() != null) {
                glide.w_.a.b.b.O(data.getUser_token());
                glide.w_.a.b.b.L(data.getUseCdk());
                glide.w_.a.b.b.M(data.getUserInfo().getId());
                glide.w_.a.b.b.N(data.getUserInfo());
                if (LoginChangeMmActivity.this.j) {
                    glide.w_.a.m.b.f("密码修改成功");
                } else {
                    glide.w_.a.m.b.f("登录成功");
                }
                var r1 = LoginChangeMmActivity.this;
                r1.l();
                LoginSetMmOkActivity.F(r1);
                LoginChangeMmActivity.this.finish();
                return;
            }
            glide.w_.a.m.b.f("登录失败,请重试！");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void f0(Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) LoginChangeMmActivity.class);
        intent.putExtra("type", i);
        context.startActivity(intent);
    }

    public final void d0() {
        SYLoginRequest sYLoginRequest = new SYLoginRequest();
        sYLoginRequest.setPhone(this.etPhone.getText().toString());
        sYLoginRequest.setCode(this.etCode.getText().toString());
        sYLoginRequest.setPwd(this.l);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).j0(sYLoginRequest), new f());
    }

    public final void e0() {
        String obj = this.etPhone.getText().toString();
        String obj2 = this.etCode.getText().toString();
        this.k = this.etNewMm.getText().toString();
        this.l = this.etConfirmNewMm.getText().toString();
        if (!TextUtils.isEmpty(obj) && !TextUtils.isEmpty(obj2) && !TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.l)) {
            this.tvUseMm.setBackgroundResource(2131232580);
        } else {
            this.tvUseMm.setBackgroundResource(R.drawable.sel_login_btn_un);
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_login_change_mm;
    }

    @OnCheckedChanged({R.id.chb_privacy1})
    public void onChecked(CompoundButton compoundButton, boolean z) {
        this.m = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_send_phone, R.id.tv_use_mm, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            finish();
            return;
        }
        if (id != 2131365337) {
            if (id == 2131365577 && l.d(this.etPhone) && l.a(this.etCode) && glide.w_.a.m.c.H(this.k)) {
                if (!TextUtils.equals(this.k, this.l)) {
                    this.tvMmNoYz.setVisibility(0);
                    glide.w_.a.m.b.f("两次密码输入不一致");
                    return;
                } else {
                    if (this.j) {
                        d0();
                        return;
                    }
                    if (!this.m) {
                        l();
                        LoginAgreementPop loginAgreementPop = new LoginAgreementPop(this);
                        loginAgreementPop.f0(new e());
                        loginAgreementPop.a0();
                        return;
                    }
                    d0();
                    return;
                }
            }
            return;
        }
        if (l.d(this.etPhone) && this.g) {
            U(this.etPhone.getText().toString(), this.tvSendPhone);
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        glide.w_.a.m.a.c("onDestroy");
        CountDownTimer countDownTimer = this.h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        this.tvMmNoYz.setVisibility(8);
        if (this.i == 0) {
            this.tvChangeType.setText("修改密码");
        } else {
            this.tvChangeType.setText("设置密码");
        }
        this.tvUseMm.setBackgroundResource(R.drawable.sel_login_btn_un);
        if (glide.w_.a.b.c.i().b(SettingActivity.class)) {
            this.j = true;
            this.llPrivacy.setVisibility(8);
            ((LinearLayout.LayoutParams) this.tvUseMm.getLayoutParams()).bottomMargin = glide.w_.a.m.c.i(65.0f);
            this.etPhone.setText(glide.w_.a.b.b.g());
            this.etPhone.setFocusable(false);
            this.etPhone.setFocusableInTouchMode(false);
        } else {
            this.j = false;
            String str = glide.w_.a.f.g_.a.a;
            String str2 = glide.w_.a.f.g_.a.b;
            SpannableString spannableString = new SpannableString("已阅读并同意《用户协议》和《隐私政策》");
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(glide.w_.a.m.c.p(2131099838));
            spannableString.setSpan(foregroundColorSpan, 6, 12, 17);
            spannableString.setSpan(foregroundColorSpan2, 13, 19, 17);
            l();
            spannableString.setSpan(new glide.w_.a.k.a(this, "用户协议", str), 6, 12, 17);
            l();
            spannableString.setSpan(new glide.w_.a.k.a(this, "隐私政策", str2), 13, 19, 17);
            this.tvDefaultAgree1.setHighlightColor(CommonApp.e().getResources().getColor(2131099961));
            this.tvDefaultAgree1.setMovementMethod(LinkMovementMethod.getInstance());
            this.tvDefaultAgree1.setText(spannableString);
        }
        this.etPhone.addTextChangedListener(new a());
        this.etCode.addTextChangedListener(new b());
        this.etNewMm.addTextChangedListener(new c());
        this.etConfirmNewMm.addTextChangedListener(new d());
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = intent.getIntExtra("type", 0);
    }
}
