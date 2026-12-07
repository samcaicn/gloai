package com.yunke.yunxiaozhi.ui;
public class LoginActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    private static final String TAG = "登录";
    private boolean agreed;
    private android.widget.TextView btnLogin;
    private android.widget.TextView btnSendCode;
    private int countdown;
    private java.util.Timer countdownTimer;
    private android.widget.EditText etPassword;
    private android.widget.EditText etPhone;
    private android.widget.EditText etSmsCode;
    private final androidx.activity.result.ActivityResultLauncher forgetLauncher;
    private android.widget.ImageView ivAgreementCheck;
    private android.widget.ImageView ivClearPassword;
    private android.widget.ImageView ivClearPhone;
    private android.widget.ImageView ivTogglePassword;
    private android.view.View layoutPhoneBox;
    private final java.util.concurrent.atomic.AtomicBoolean requesting;
    private android.view.View rowPassword;
    private android.view.View rowSms;
    private final java.util.concurrent.atomic.AtomicBoolean sendingCode;
    private boolean smsMode;
    private android.widget.TextView tvAgreement;
    private android.widget.TextView tvForgetPassword;
    private android.widget.TextView tvPhoneError;
    private android.widget.TextView tvSubtitle;
    private android.widget.TextView tvSwitchMode;

    public static synthetic void $r8$lambda$GdPpTxxu8ZKHQpZJ773-SK4fiVk(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        p0.doLogin();
        return;
    }

    public static synthetic void $r8$lambda$OVMQMUZ8yfWTpD5wMjqHylr4CRg(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        p0.sendCode();
        return;
    }

    public LoginActivity()
    {
        this.smsMode = 1;
        this.agreed = 0;
        this.requesting = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.sendingCode = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.forgetLauncher = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda6(this));
        return;
    }

    static synthetic void access$000(com.yunke.yunxiaozhi.ui.LoginActivity p0, boolean p1)
    {
        p0.updateAgreementState(p1);
        return;
    }

    static synthetic java.util.concurrent.atomic.AtomicBoolean access$100(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        return p0.sendingCode;
    }

    static synthetic void access$1000(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        p0.startCountdown();
        return;
    }

    static synthetic android.widget.TextView access$200(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        return p0.btnSendCode;
    }

    static synthetic void access$300(com.yunke.yunxiaozhi.ui.LoginActivity p0, String p1)
    {
        p0.sendCodeRequest(p1);
        return;
    }

    static synthetic int access$400(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        return p0.countdown;
    }

    static synthetic int access$410(com.yunke.yunxiaozhi.ui.LoginActivity p2)
    {
        int v0 = p2.countdown;
        p2.countdown = (v0 - 1);
        return v0;
    }

    static synthetic void access$500(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        p0.stopCountdown();
        return;
    }

    static synthetic void access$600(com.yunke.yunxiaozhi.ui.LoginActivity p0, boolean p1)
    {
        p0.setRequesting(p1);
        return;
    }

    static synthetic org.json.JSONArray access$700(com.yunke.yunxiaozhi.ui.LoginActivity p0, org.json.JSONArray p1)
    {
        return p0.filterLoginIdentities(p1);
    }

    static synthetic boolean access$800(com.yunke.yunxiaozhi.ui.LoginActivity p0)
    {
        return p0.smsMode;
    }

    static synthetic void access$900(com.yunke.yunxiaozhi.ui.LoginActivity p0, org.json.JSONArray p1, org.json.JSONArray p2, String p3, String p4, boolean p5)
    {
        p0.chooseIdentity(p1, p2, p3, p4, p5);
        return;
    }

    private void bindViews()
    {
        this.tvSubtitle = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_login_subtitle));
        this.layoutPhoneBox = this.findViewById(com.yunke.yunxiaozhi.R$id.layout_phone_box);
        this.etPhone = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_phone));
        this.ivClearPhone = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_clear_phone));
        this.tvPhoneError = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_phone_error));
        this.rowSms = this.findViewById(com.yunke.yunxiaozhi.R$id.row_sms);
        this.etSmsCode = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_sms_code));
        this.btnSendCode = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.btn_send_code));
        this.rowPassword = this.findViewById(com.yunke.yunxiaozhi.R$id.row_password);
        this.etPassword = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_password));
        this.ivClearPassword = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_clear_password));
        this.ivTogglePassword = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_toggle_password));
        this.ivAgreementCheck = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_agreement_check));
        this.tvAgreement = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_agreement));
        this.btnLogin = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.btn_login));
        this.tvSwitchMode = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_switch_mode));
        this.tvForgetPassword = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_forget_password));
        this.btnSendCode.setOnClickListener(this);
        this.btnLogin.setOnClickListener(this);
        this.tvSwitchMode.setOnClickListener(this);
        this.tvForgetPassword.setOnClickListener(this);
        this.ivAgreementCheck.setOnClickListener(this);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindClearButton(this.etPhone, this.ivClearPhone, new com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda0(this));
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindClearButton(this.etPassword, this.ivClearPassword, 0);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindPasswordToggle(this.etPassword, this.ivTogglePassword);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindAgreementLinks(this.tvAgreement, androidx.core.content.ContextCompat.getColor(this, com.yunke.yunxiaozhi.R$color.login_primary_blue), this.getString(com.yunke.yunxiaozhi.R$string.login_agreement_prefix), this.getString(com.yunke.yunxiaozhi.R$string.login_agreement_service), this.getString(com.yunke.yunxiaozhi.R$string.login_agreement_and), this.getString(com.yunke.yunxiaozhi.R$string.login_agreement_privacy), 0, new com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda1(this), new com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda2(this));
        return;
    }

    private boolean checkAccount(boolean p3)
    {
        int v0_7 = this.etPhone.getText().toString().trim();
        if (p3 == 0) {
            if (android.text.TextUtils.isEmpty(v0_7)) {
                this.layoutPhoneBox.setBackgroundResource(com.yunke.yunxiaozhi.R$drawable.bg_login_pill_input_error);
                this.tvPhoneError.setText(com.yunke.yunxiaozhi.R$string.login_account_empty);
                this.tvPhoneError.setVisibility(0);
                return 0;
            }
        } else {
            if ((android.text.TextUtils.isEmpty(v0_7)) || (!v0_7.matches("^1\\d{10}$"))) {
                this.layoutPhoneBox.setBackgroundResource(com.yunke.yunxiaozhi.R$drawable.bg_login_pill_input_error);
                this.tvPhoneError.setText(com.yunke.yunxiaozhi.R$string.login_phone_error);
                this.tvPhoneError.setVisibility(0);
                return 0;
            }
        }
        return 1;
    }

    private void chooseIdentity(org.json.JSONArray p11, org.json.JSONArray p12, String p13, String p14, boolean p15)
    {
        if (p11.length() != 1) {
            this.setRequesting(0);
            this.startActivity(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.newIntent(this, p11, p12, p13, p14, p15));
            return;
        } else {
            com.yunke.yunxiaozhi.ui.LoginSessionExecutor.execute(this, p11.optJSONObject(0), p13, p14, p15, p12, new com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda5(this));
            return;
        }
    }

    private void doLogin()
    {
        if (this.checkAccount(this.smsMode)) {
            if (!this.requesting.get()) {
                String v1_3;
                String v0_3 = this.etPhone.getText().toString().trim();
                if (!this.smsMode) {
                    v1_3 = this.etPassword.getText().toString();
                    if (android.text.TextUtils.isEmpty(v1_3)) {
                        com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_pwd_empty));
                        return;
                    }
                } else {
                    v1_3 = this.etSmsCode.getText().toString().trim();
                    if (!android.text.TextUtils.isEmpty(v1_3)) {
                        if (v1_3.length() < 6) {
                            com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_code_invalid));
                            return;
                        }
                    } else {
                        com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_code_empty));
                        return;
                    }
                }
                if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this)) {
                    this.setRequesting(1);
                    com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/newuc/login/checkAndGetUsers", com.yunke.yunxiaozhi.data.LoginRequestFactory.checkUsers(v0_3, v1_3, (1 ^ this.smsMode)), new com.yunke.yunxiaozhi.ui.LoginActivity$4(this, v0_3, v1_3));
                    return;
                } else {
                    com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private void ensureAgreedThen(Runnable p2)
    {
        if (!this.agreed) {
            this.showPrivacyDialog(p2);
            return;
        } else {
            p2.run();
            return;
        }
    }

    private org.json.JSONArray filterLoginIdentities(org.json.JSONArray p7)
    {
        int v0 = 0;
        org.json.JSONArray v1_0 = 0;
        while (v1_0 < p7.length()) {
            org.json.JSONObject v2_5 = p7.optJSONObject(v1_0);
            if ((v2_5 == null) || ("personal".equals(v2_5.optString("companyCode")))) {
                v1_0++;
            } else {
                org.json.JSONArray v1_1 = 1;
            }
            if (v1_1 != null) {
                org.json.JSONArray v1_3 = new org.json.JSONArray();
                while (v0 < p7.length()) {
                    org.json.JSONObject v2_3 = p7.optJSONObject(v0);
                    if ((v2_3 != null) && (!"personal".equals(v2_3.optString("companyCode")))) {
                        v1_3.put(v2_3);
                    }
                    v0++;
                }
                return v1_3;
            } else {
                return p7;
            }
        }
        v1_1 = 0;
    }

    private void sendCode()
    {
        if (this.checkAccount(1)) {
            if ((!this.sendingCode.get()) && (this.countdown <= 0)) {
                if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this)) {
                    this.sendingCode.set(1);
                    this.btnSendCode.setEnabled(0);
                    String v0_5 = this.etPhone.getText().toString().trim();
                    com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/login/checkPhone", com.yunke.yunxiaozhi.data.LoginRequestFactory.checkPhone(v0_5), new com.yunke.yunxiaozhi.ui.LoginActivity$2(this, v0_5));
                } else {
                    com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                    return;
                }
            }
            return;
        } else {
            return;
        }
    }

    private void sendCodeRequest(String p4)
    {
        String v0_2 = String.valueOf(System.currentTimeMillis());
        com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/ycode/appSend", com.yunke.yunxiaozhi.data.LoginRequestFactory.sendCode(p4, "Login", v0_2, com.yunke.yunxiaozhi.common.DesUtil.encryptCode(new StringBuilder().append(p4).append("&Login&").append(v0_2).toString())), new com.yunke.yunxiaozhi.ui.LoginActivity$5(this));
        return;
    }

    private void setRequesting(boolean p3)
    {
        int v1;
        this.requesting.set(p3);
        if (p3 == 0) {
            v1 = 1065353216;
        } else {
            v1 = 1061158912;
        }
        int v3_1;
        this.btnLogin.setAlpha(v1);
        if (p3 == 0) {
            v3_1 = com.yunke.yunxiaozhi.R$string.login_button;
        } else {
            v3_1 = com.yunke.yunxiaozhi.R$string.login_logging_in;
        }
        this.btnLogin.setText(v3_1);
        return;
    }

    private void showPrivacyDialog(Runnable p3)
    {
        if (!this.isFinishing()) {
            new com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog(this, new com.yunke.yunxiaozhi.ui.LoginActivity$1(this, p3)).show();
            return;
        } else {
            return;
        }
    }

    private void startCountdown()
    {
        this.stopCountdown();
        this.countdown = 60;
        this.btnSendCode.setEnabled(0);
        this.btnSendCode.setTextColor(androidx.core.content.ContextCompat.getColor(this, com.yunke.yunxiaozhi.R$color.login_input_hint));
        android.widget.TextView v0_1 = this.btnSendCode;
        com.yunke.yunxiaozhi.ui.LoginActivity$3 v3_1 = new Object[1];
        v3_1[0] = Integer.valueOf(this.countdown);
        v0_1.setText(this.getString(com.yunke.yunxiaozhi.R$string.login_resend_countdown, v3_1));
        java.util.Timer v2_2 = new java.util.Timer();
        this.countdownTimer = v2_2;
        v2_2.schedule(new com.yunke.yunxiaozhi.ui.LoginActivity$3(this), 1000, 1000);
        return;
    }

    private void stopCountdown()
    {
        android.widget.TextView v0_0 = this.countdownTimer;
        if (v0_0 != null) {
            v0_0.cancel();
            this.countdownTimer = 0;
        }
        this.btnSendCode.setEnabled(1);
        this.btnSendCode.setTextColor(androidx.core.content.ContextCompat.getColor(this, com.yunke.yunxiaozhi.R$color.login_link_blue));
        this.btnSendCode.setText(com.yunke.yunxiaozhi.R$string.login_send_code);
        return;
    }

    private void switchMode(boolean p6)
    {
        int v1_3;
        this.smsMode = p6;
        if (p6 == null) {
            v1_3 = com.yunke.yunxiaozhi.R$string.login_subtitle_password;
        } else {
            v1_3 = com.yunke.yunxiaozhi.R$string.login_subtitle_sms;
        }
        int v1_11;
        this.tvSubtitle.setText(v1_3);
        if (p6 == null) {
            v1_11 = com.yunke.yunxiaozhi.R$string.login_account_hint;
        } else {
            v1_11 = com.yunke.yunxiaozhi.R$string.login_phone_hint;
        }
        int v1_0;
        this.etPhone.setHint(v1_11);
        if (p6 == null) {
            v1_0 = 145;
        } else {
            v1_0 = 3;
        }
        int v4_0;
        this.etPhone.setInputType(v1_0);
        android.widget.RelativeLayout$LayoutParams v0_2 = this.etPhone;
        int v1_2 = new android.text.InputFilter[1];
        if (p6 == null) {
            v4_0 = 64;
        } else {
            v4_0 = 11;
        }
        v1_2[0] = new android.text.InputFilter$LengthFilter(v4_0);
        v0_2.setFilters(v1_2);
        if ((p6 != null) && (this.etPhone.length() > 11)) {
            android.widget.RelativeLayout$LayoutParams v0_5 = this.etPhone;
            v0_5.setText(v0_5.getText().toString().substring(0, 11));
        }
        int v2_2;
        android.widget.RelativeLayout$LayoutParams v0_6 = this.etPhone;
        v0_6.setSelection(v0_6.length());
        this.layoutPhoneBox.setBackgroundResource(com.yunke.yunxiaozhi.R$drawable.bg_login_pill_input);
        int v1_9 = 8;
        this.tvPhoneError.setVisibility(8);
        if (p6 == null) {
            v2_2 = 8;
        } else {
            v2_2 = 0;
        }
        int v2_3;
        this.rowSms.setVisibility(v2_2);
        if (p6 == null) {
            v2_3 = 0;
        } else {
            v2_3 = 8;
        }
        int v2_4;
        this.rowPassword.setVisibility(v2_3);
        if (p6 == null) {
            v2_4 = com.yunke.yunxiaozhi.R$string.login_switch_to_sms;
        } else {
            v2_4 = com.yunke.yunxiaozhi.R$string.login_switch_to_password;
        }
        this.tvSwitchMode.setText(v2_4);
        if (p6 == null) {
            v1_9 = 0;
        }
        this.tvForgetPassword.setVisibility(v1_9);
        android.widget.RelativeLayout$LayoutParams v0_16 = ((android.widget.RelativeLayout$LayoutParams) this.tvSwitchMode.getLayoutParams());
        if (p6 == null) {
            v0_16.addRule(13, 0);
            v0_16.addRule(20, -1);
        } else {
            v0_16.addRule(20, 0);
            v0_16.addRule(13, -1);
        }
        this.tvSwitchMode.setLayoutParams(v0_16);
        return;
    }

    private void updateAgreementState(boolean p2)
    {
        this.agreed = p2;
        this.ivAgreementCheck.setSelected(p2);
        return;
    }

    synthetic void lambda$bindViews$1$com-yunke-yunxiaozhi-ui-LoginActivity()
    {
        this.layoutPhoneBox.setBackgroundResource(com.yunke.yunxiaozhi.R$drawable.bg_login_pill_input);
        this.tvPhoneError.setVisibility(8);
        return;
    }

    synthetic void lambda$bindViews$2$com-yunke-yunxiaozhi-ui-LoginActivity()
    {
        com.yunke.yunxiaozhi.ui.AgreementActivity.open(this, "service");
        return;
    }

    synthetic void lambda$bindViews$3$com-yunke-yunxiaozhi-ui-LoginActivity()
    {
        com.yunke.yunxiaozhi.ui.AgreementActivity.open(this, "privacy");
        return;
    }

    synthetic void lambda$chooseIdentity$4$com-yunke-yunxiaozhi-ui-LoginActivity()
    {
        this.setRequesting(0);
        return;
    }

    synthetic void lambda$new$0$com-yunke-yunxiaozhi-ui-LoginActivity(androidx.activity.result.ActivityResult p3)
    {
        if ((p3.getResultCode() == -1) && (p3.getData() != null)) {
            android.widget.EditText v3_1 = p3.getData().getStringExtra("extra_phone");
            this.switchMode(0);
            if (!android.text.TextUtils.isEmpty(v3_1)) {
                this.etPhone.setText(v3_1);
                this.etPhone.setSelection(v3_1.length());
            }
            this.etPassword.setText("");
            this.etPassword.requestFocus();
        }
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda4 v3_1 = p3.getId();
        if (v3_1 != com.yunke.yunxiaozhi.R$id.tv_switch_mode) {
            if (v3_1 != com.yunke.yunxiaozhi.R$id.tv_forget_password) {
                if (v3_1 != com.yunke.yunxiaozhi.R$id.iv_agreement_check) {
                    if (v3_1 != com.yunke.yunxiaozhi.R$id.btn_send_code) {
                        if (v3_1 == com.yunke.yunxiaozhi.R$id.btn_login) {
                            this.ensureAgreedThen(new com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda4(this));
                        }
                    } else {
                        this.ensureAgreedThen(new com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda3(this));
                    }
                } else {
                    this.updateAgreementState((this.agreed ^ 1));
                    if (this.agreed) {
                        com.yunke.yunxiaozhi.data.AuthStore.setPrivacyAgreed(this, 1);
                    }
                }
            } else {
                com.yunke.yunxiaozhi.ui.LoginActivity$$ExternalSyntheticLambda4 v3_10 = new android.content.Intent(this, com.yunke.yunxiaozhi.ui.ForgetPasswordActivity);
                int v0_6 = this.etPhone.getText().toString().trim();
                if (v0_6.matches("^1\\d{10}$")) {
                    v3_10.putExtra("extra_phone", v0_6);
                }
                this.forgetLauncher.launch(v3_10);
            }
        } else {
            this.switchMode((this.smsMode ^ 1));
        }
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyLightStatusBar(this);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.activity_login);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyBottomSafeAreaInsets(this.findViewById(16908290), 1);
        this.bindViews();
        this.switchMode(1);
        int v2_1 = com.yunke.yunxiaozhi.data.AuthStore.isPrivacyAgreed(this);
        this.agreed = v2_1;
        this.updateAgreementState(v2_1);
        if (!this.agreed) {
            this.showPrivacyDialog(0);
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        int v0_0 = this.countdownTimer;
        if (v0_0 != 0) {
            v0_0.cancel();
            this.countdownTimer = 0;
        }
        return;
    }
}
