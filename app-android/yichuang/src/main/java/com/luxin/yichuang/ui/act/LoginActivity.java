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
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnCheckedChanged;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyActivity;
import com.luxin.yichuang.bean.RegisterCodeInfoBean;
import com.luxin.yichuang.net.requestBean.SYLoginRequest;
import com.luxin.yichuang.pop.LoginAgreementPop;
import com.luxin.yichuang.view.MyTabView;
import com.six.common.app.CommonApp;
import com.six.common.bean.UserBean;
import com.six.common.pop.AgreementPop;
import glide.r_.a.d.b1;
import glide.r_.a.d.d0;
import glide.r_.a.p.l;
import glide.w_.a.m.i;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LoginActivity extends MyActivity {

    @BindView(R.id.chb_privacy1)
    public CheckBox chbPrivacy1;

    @BindView(R.id.et_code)
    public EditText etCode;

    @BindView(R.id.et_code_mm)
    public EditText etCodeMm;

    @BindView(R.id.et_invite_code)
    public EditText etInviteCode;

    @BindView(R.id.et_phone)
    public EditText etPhone;

    @BindView(R.id.et_phone_mm)
    public EditText etPhoneMm;
    public int i;

    @BindView(2131362404)
    public ImageView ivClose;
    public boolean j;
    public boolean k = false;
    public boolean l;

    @BindView(R.id.ll_invitation)
    public LinearLayout llInvitation;

    @BindView(R.id.ll_mm_login)
    public LinearLayout llMmLogin;

    @BindView(R.id.ll_quick_login)
    public LinearLayout llQuickLogin;

    @BindView(R.id.ll_yzm_login)
    public LinearLayout llYzmLogin;
    public boolean m;

    @BindView(R.id.rl_go_set_mm)
    public RelativeLayout rlGoSetMm;

    @BindView(R.id.tab_mm_login)
    public MyTabView tabMmLogin;

    @BindView(R.id.tab_yzm_login)
    public MyTabView tabYzmLogin;

    @BindView(R.id.tv_default_agree1)
    public TextView tvDefaultAgree1;

    @BindView(R.id.tv_login_type)
    public TextView tvLoginType;

    @BindView(R.id.tv_login_type_tip)
    public TextView tvLoginTypeTip;

    @BindView(R.id.tv_phone_login)
    public TextView tvPhoneLogin;

    @BindView(R.id.tv_send_phone)
    public TextView tvSendPhone;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements glide.w_.a.i.b.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ int b;

        public a(Context context, int i) {
            this.a = context;
            this.b = i;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            Intent intent = new Intent(this.a, (Class<?>) LoginActivity.class);
            intent.putExtra("type", this.b);
            this.a.startActivity(intent);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginActivity.this.g0();
            if (LoginActivity.this.llInvitation.getVisibility() == 0 && editable.length() != 11) {
                LoginActivity.this.llInvitation.setVisibility(8);
                LoginActivity.this.etInviteCode.setText("");
                LoginActivity.this.j = false;
            } else if (LoginActivity.this.llInvitation.getVisibility() == 8 && editable.length() == 11) {
                SYLoginRequest sYLoginRequest = new SYLoginRequest();
                sYLoginRequest.setPhone(editable.toString());
                sYLoginRequest.setType(1);
                LoginActivity.this.H(sYLoginRequest);
            }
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
            LoginActivity.this.g0();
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
            LoginActivity.this.g0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements TextWatcher {
        public e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LoginActivity.this.g0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.w_.a.i.b.a {
        public final /* synthetic */ SYLoginRequest a;

        public f(SYLoginRequest sYLoginRequest) {
            this.a = sYLoginRequest;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LoginActivity loginActivity = LoginActivity.this;
            loginActivity.k = true;
            loginActivity.chbPrivacy1.setChecked(true);
            LoginActivity.this.S(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.w_.a.i.b.a {
        public final /* synthetic */ SYLoginRequest a;

        public g(SYLoginRequest sYLoginRequest) {
            this.a = sYLoginRequest;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            LoginActivity loginActivity = LoginActivity.this;
            loginActivity.k = true;
            loginActivity.chbPrivacy1.setChecked(true);
            LoginActivity.this.S(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void i0(Context context, int i) {
        if (glide.w_.a.b.b.l()) {
            Intent intent = new Intent(context, (Class<?>) LoginActivity.class);
            intent.putExtra("type", i);
            context.startActivity(intent);
        } else {
            AgreementPop agreementPop = new AgreementPop(context);
            agreementPop.j0(false);
            agreementPop.a0();
            agreementPop.i0(new a(context, i));
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity
    public void I(RegisterCodeInfoBean registerCodeInfoBean) {
        super.I(registerCodeInfoBean);
        if (registerCodeInfoBean.getIsRegister() == 1) {
            this.llInvitation.setVisibility(0);
            this.j = true;
        }
    }

    @Override // com.luxin.yichuang.app.MyActivity
    public void T(UserBean userBean) {
        super.T(userBean);
        f0(userBean);
    }

    @Override // com.luxin.yichuang.app.MyActivity
    public void V() {
        this.tabYzmLogin.performClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity
    public void Z(UserBean userBean) {
        super.Z(userBean);
        glide.w_.a.m.a.c("wechatLoginSuccess");
        glide.w_.a.b.b.N(userBean);
        glide.w_.a.m.b.f("登录成功");
        l();
        MainActivity.C1(this);
        q.a.a.c.c().l(new glide.w_.a.d.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void f0(UserBean userBean) {
        if (!this.m) {
            this.m = true;
            glide.w_.a.b.b.N(userBean);
            if (i.a("is_show_set_mm") || !TextUtils.isEmpty(userBean.getPwd())) {
                glide.w_.a.m.b.f("登录成功");
                if (!glide.w_.a.b.c.i().b(ShareZtDaoRuActivity.class)) {
                    l();
                    MainActivity.C1(this);
                }
                q.a.a.c.c().l(new glide.w_.a.d.e(2));
            } else {
                l();
                LoginSetMmActivity.I(this);
            }
            finish();
        }
    }

    public final void g0() {
        String obj = this.etPhone.getText().toString();
        String obj2 = this.etCode.getText().toString();
        String obj3 = this.etPhoneMm.getText().toString();
        String obj4 = this.etCodeMm.getText().toString();
        if (this.l) {
            if (TextUtils.isEmpty(obj3) || TextUtils.isEmpty(obj4)) {
                this.tvPhoneLogin.setBackgroundResource(R.drawable.sel_login_btn_un);
                return;
            } else {
                this.tvPhoneLogin.setBackgroundResource(2131232580);
                return;
            }
        }
        if (TextUtils.isEmpty(obj) || TextUtils.isEmpty(obj2)) {
            this.tvPhoneLogin.setBackgroundResource(R.drawable.sel_login_btn_un);
        } else {
            this.tvPhoneLogin.setBackgroundResource(2131232580);
        }
    }

    public void h0(int i) {
        this.i = i;
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(0);
        this.llQuickLogin.setVisibility(i != 0 ? 8 : 0);
    }

    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_login;
    }

    @OnCheckedChanged({R.id.chb_privacy1})
    public void onChecked(CompoundButton compoundButton, boolean z) {
        this.k = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tab_yzm_login, R.id.tab_mm_login, R.id.tv_send_phone, R.id.tv_change_mm, R.id.rl_go_set_mm, R.id.tv_phone_login, 2131362404})
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131362404:
                finish();
                return;
            case R.id.rl_go_set_mm /* 2131363866 */:
                l();
                LoginChangeMmActivity.f0(this, 1);
                return;
            case R.id.tab_mm_login /* 2131364217 */:
                this.l = true;
                this.tvLoginType.setText("密码登录");
                this.tvLoginTypeTip.setText("请使用密码登录");
                this.tabYzmLogin.setSel2(false);
                this.tabMmLogin.setSel2(true);
                this.tvPhoneLogin.setText("用密码登录");
                this.rlGoSetMm.setVisibility(0);
                if (!TextUtils.isEmpty(this.etPhone.getText().toString())) {
                    this.etPhoneMm.setText(this.etPhone.getText().toString());
                }
                this.llYzmLogin.setVisibility(8);
                this.llMmLogin.setVisibility(0);
                return;
            case R.id.tab_yzm_login /* 2131364238 */:
                this.l = false;
                this.tvLoginType.setText("验证码登录");
                this.tvLoginTypeTip.setText("请使用短信验证码登录");
                this.tabYzmLogin.setSel2(true);
                this.tabMmLogin.setSel2(false);
                this.tvPhoneLogin.setText("用验证码登录");
                this.rlGoSetMm.setVisibility(8);
                this.llYzmLogin.setVisibility(0);
                this.llMmLogin.setVisibility(8);
                if (TextUtils.isEmpty(this.etPhoneMm.getText().toString())) {
                    return;
                }
                this.etPhone.setText(this.etPhoneMm.getText().toString());
                return;
            case R.id.tv_change_mm /* 2131364593 */:
                l();
                LoginChangeMmActivity.f0(this, 0);
                return;
            case R.id.tv_phone_login /* 2131365174 */:
                if (this.l) {
                    if (l.d(this.etPhoneMm) && glide.w_.a.m.c.H(this.etCodeMm.getText().toString())) {
                        SYLoginRequest sYLoginRequest = new SYLoginRequest();
                        sYLoginRequest.setPhone(this.etPhoneMm.getText().toString());
                        sYLoginRequest.setPwd(this.etCodeMm.getText().toString());
                        if (this.k) {
                            S(sYLoginRequest);
                            return;
                        }
                        l();
                        LoginAgreementPop loginAgreementPop = new LoginAgreementPop(this);
                        loginAgreementPop.f0(new f(sYLoginRequest));
                        loginAgreementPop.a0();
                        return;
                    }
                    return;
                }
                if (l.d(this.etPhone) && l.a(this.etCode) && l.c(this.etInviteCode, this.j)) {
                    SYLoginRequest sYLoginRequest2 = new SYLoginRequest();
                    sYLoginRequest2.setPhone(this.etPhone.getText().toString());
                    sYLoginRequest2.setCode(this.etCode.getText().toString());
                    if (this.j) {
                        sYLoginRequest2.setDiscountCode(this.etInviteCode.getText().toString().toLowerCase());
                    }
                    if (this.k) {
                        S(sYLoginRequest2);
                        return;
                    }
                    l();
                    LoginAgreementPop loginAgreementPop2 = new LoginAgreementPop(this);
                    loginAgreementPop2.f0(new g(sYLoginRequest2));
                    loginAgreementPop2.a0();
                    return;
                }
                return;
            case R.id.tv_send_phone /* 2131365337 */:
                if (l.d(this.etPhone) && this.g) {
                    U(this.etPhone.getText().toString(), this.tvSendPhone);
                    return;
                }
                return;
            default:
                return;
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

    @q.a.a.l(threadMode = ThreadMode.MAIN)
    public void phoneLoginEvent(d0 d0Var) {
        f0(d0Var.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luxin.yichuang.app.MyActivity, com.six.common.base.BaseActivity
    public void q() {
        this.l = false;
        this.tvLoginType.setText("验证码登录");
        this.tvLoginTypeTip.setText("请使用短信验证码登录");
        this.tabYzmLogin.setSel2(true);
        this.tabMmLogin.setSel2(false);
        this.tvPhoneLogin.setText("用验证码登录");
        this.rlGoSetMm.setVisibility(8);
        this.llYzmLogin.setVisibility(0);
        this.llMmLogin.setVisibility(8);
        if (!TextUtils.isEmpty(this.etPhone.getText().toString())) {
            this.etPhoneMm.setText(this.etPhone.getText().toString());
        }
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
        if (this.i == 3) {
            h0(0);
        } else {
            this.ivClose.setVisibility(0);
        }
        this.llQuickLogin.setVisibility(this.i != 0 ? 8 : 0);
        this.etPhone.addTextChangedListener(new b());
        this.etCode.addTextChangedListener(new c());
        this.etPhoneMm.addTextChangedListener(new d());
        this.etCodeMm.addTextChangedListener(new e());
    }

    @Override // com.six.common.base.BaseActivity
    public boolean r() {
        return true;
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = intent.getIntExtra("type", 0);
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
