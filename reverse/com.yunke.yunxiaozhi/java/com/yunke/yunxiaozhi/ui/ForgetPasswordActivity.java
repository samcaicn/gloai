package com.yunke.yunxiaozhi.ui;
public class ForgetPasswordActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final String EXTRA_PHONE = "extra_phone";
    private static final int STEP_CODE = 2;
    private static final int STEP_PHONE = 1;
    private static final int STEP_RESET = 3;
    private static final String TYPE_FORGOT_PASSWORD = "ForgotPassword";
    private android.widget.TextView btnSend;
    private android.widget.TextView btnSubmitReset;
    private android.widget.TextView btnVerifyCode;
    private final android.widget.TextView[] codeBoxes;
    private int countdown;
    private java.util.Timer countdownTimer;
    private String currentPhone;
    private android.widget.EditText etConfirmPassword;
    private android.widget.EditText etHiddenCode;
    private android.widget.EditText etNewPassword;
    private android.widget.EditText etPhone;
    private android.view.View layoutStepCode;
    private android.view.View layoutStepPhone;
    private android.view.View layoutStepReset;
    private boolean requesting;
    private int step;
    private android.widget.TextView tvPhoneDisplay;
    private android.widget.TextView tvResend;
    private android.widget.TextView tvResetSubtitle;
    private String verifiedCode;

    public static synthetic void $r8$lambda$oJKHD3pWLrxsDEk1wdQ6UXjZSsE(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0)
    {
        p0.focusCodeInput();
        return;
    }

    public ForgetPasswordActivity()
    {
        int v0_1 = new android.widget.TextView[6];
        this.codeBoxes = v0_1;
        this.step = 1;
        this.currentPhone = "";
        this.verifiedCode = "";
        this.requesting = 0;
        this.countdown = 0;
        return;
    }

    static synthetic void access$000(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0, String p1)
    {
        p0.renderCodeBoxes(p1);
        return;
    }

    static synthetic boolean access$102(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0, boolean p1)
    {
        p0.requesting = p1;
        return p1;
    }

    static synthetic void access$200(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0, String p1, boolean p2)
    {
        p0.sendForgotCode(p1, p2);
        return;
    }

    static synthetic String access$300(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0)
    {
        return p0.currentPhone;
    }

    static synthetic String access$302(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0, String p1)
    {
        p0.currentPhone = p1;
        return p1;
    }

    static synthetic void access$400(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0)
    {
        p0.startCountdown();
        return;
    }

    static synthetic void access$500(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0, int p1)
    {
        p0.showStep(p1);
        return;
    }

    static synthetic String access$602(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0, String p1)
    {
        p0.verifiedCode = p1;
        return p1;
    }

    static synthetic void access$700(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0)
    {
        p0.stopCountdown();
        return;
    }

    static synthetic int access$800(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0)
    {
        return p0.countdown;
    }

    static synthetic int access$810(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p2)
    {
        int v0 = p2.countdown;
        p2.countdown = (v0 - 1);
        return v0;
    }

    static synthetic void access$900(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p0)
    {
        p0.updateResendText();
        return;
    }

    private void bindStepCode()
    {
        this.layoutStepCode = this.findViewById(com.yunke.yunxiaozhi.R$id.layout_step_code);
        this.tvPhoneDisplay = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_forget_phone_display));
        this.etHiddenCode = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_hidden_code));
        this.codeBoxes[0] = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_code_box_0));
        this.codeBoxes[1] = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_code_box_1));
        this.codeBoxes[2] = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_code_box_2));
        this.codeBoxes[3] = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_code_box_3));
        this.codeBoxes[4] = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_code_box_4));
        this.codeBoxes[5] = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_code_box_5));
        this.tvResend = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_forget_resend));
        this.btnVerifyCode = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.btn_forget_verify));
        this.findViewById(com.yunke.yunxiaozhi.R$id.layout_code_container).setOnClickListener(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda0(this));
        this.etHiddenCode.addTextChangedListener(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$1(this));
        this.tvResend.setOnClickListener(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda1(this));
        this.btnVerifyCode.setOnClickListener(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda2(this));
        return;
    }

    private void bindStepPhone()
    {
        this.layoutStepPhone = this.findViewById(com.yunke.yunxiaozhi.R$id.layout_step_phone);
        this.etPhone = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_forget_phone));
        android.widget.TextView v0_2 = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_clear_forget_phone));
        this.btnSend = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.btn_forget_send));
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindClearButton(this.etPhone, v0_2, new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda3(this));
        this.btnSend.setOnClickListener(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda4(this));
        return;
    }

    private void bindStepReset()
    {
        this.layoutStepReset = this.findViewById(com.yunke.yunxiaozhi.R$id.layout_step_reset);
        this.tvResetSubtitle = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_reset_subtitle));
        this.etNewPassword = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_new_password));
        this.etConfirmPassword = ((android.widget.EditText) this.findViewById(com.yunke.yunxiaozhi.R$id.et_confirm_password));
        this.btnSubmitReset = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.btn_forget_submit));
        android.widget.TextView v0_12 = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_clear_new_pwd));
        com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda6 v1_2 = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_toggle_new_pwd));
        android.widget.ImageView v2_2 = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_clear_confirm_pwd));
        android.widget.ImageView v3_2 = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_toggle_confirm_pwd));
        com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda5 v4_1 = new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda5(this);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindClearButton(this.etNewPassword, v0_12, v4_1);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindClearButton(this.etConfirmPassword, v2_2, v4_1);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindPasswordToggle(this.etNewPassword, v1_2);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.bindPasswordToggle(this.etConfirmPassword, v3_2);
        this.btnSubmitReset.setOnClickListener(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda6(this));
        return;
    }

    private void focusCodeInput()
    {
        this.etHiddenCode.requestFocus();
        android.view.inputmethod.InputMethodManager v0_1 = this.etHiddenCode;
        v0_1.setSelection(v0_1.length());
        android.view.inputmethod.InputMethodManager v0_4 = ((android.view.inputmethod.InputMethodManager) this.getSystemService("input_method"));
        if (v0_4 != null) {
            v0_4.showSoftInput(this.etHiddenCode, 1);
        }
        return;
    }

    private void handleBack()
    {
        if (this.step != 2) {
            this.finish();
        } else {
            this.stopCountdown();
            this.showStep(1);
        }
        return;
    }

    private void renderCodeBoxes(String p8)
    {
        int v0 = p8.length();
        int v1 = 0;
        int v2 = 0;
        while(true) {
            int v3_0 = 1;
            if (v2 >= 6) {
                break;
            }
            if (v2 >= v0) {
                this.codeBoxes[v2].setText("");
            } else {
                this.codeBoxes[v2].setText(String.valueOf(p8.charAt(v2)));
            }
            if ((v2 != v0) && ((v0 != 6) || (v2 != 5))) {
                v3_0 = 0;
            }
            int v3_1;
            if (v3_0 == 0) {
                v3_1 = com.yunke.yunxiaozhi.R$drawable.bg_code_box;
            } else {
                v3_1 = com.yunke.yunxiaozhi.R$drawable.bg_code_box_focused;
            }
            this.codeBoxes[v2].setBackgroundResource(v3_1);
            v2++;
        }
        if (v0 == 6) {
            v1 = 1;
        }
        this.btnVerifyCode.setEnabled(v1);
        return;
    }

    private void sendForgotCode(String p4, boolean p5)
    {
        this.requesting = 1;
        java.util.Map v0_3 = String.valueOf(System.currentTimeMillis());
        com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/ycode/appSend", com.yunke.yunxiaozhi.data.LoginRequestFactory.sendCode(p4, "ForgotPassword", v0_3, com.yunke.yunxiaozhi.common.DesUtil.encryptCode(new StringBuilder().append(p4).append("&ForgotPassword&").append(v0_3).toString())), new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$3(this, p4, p5));
        return;
    }

    private void showStep(int p7)
    {
        int v4_1;
        this.step = p7;
        Object[] v1_0 = 8;
        if (p7 != 1) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        int v5_0;
        this.layoutStepPhone.setVisibility(v4_1);
        if (p7 != 2) {
            v5_0 = 8;
        } else {
            v5_0 = 0;
        }
        this.layoutStepCode.setVisibility(v5_0);
        if (p7 == 3) {
            v1_0 = 0;
        }
        this.layoutStepReset.setVisibility(v1_0);
        if (p7 != 2) {
            if (p7 == 3) {
                android.widget.EditText v7_1 = this.tvResetSubtitle;
                Object[] v1_1 = new Object[1];
                v1_1[0] = com.yunke.yunxiaozhi.ui.LoginUiHelper.formatPhoneSpaced(this.currentPhone);
                v7_1.setText(this.getString(com.yunke.yunxiaozhi.R$string.forget_subtitle_reset, v1_1));
                this.etNewPassword.post(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda8(this));
            }
        } else {
            this.tvPhoneDisplay.setText(com.yunke.yunxiaozhi.ui.LoginUiHelper.formatPhoneSpaced(this.currentPhone));
            this.etHiddenCode.setText("");
            this.renderCodeBoxes("");
            this.etHiddenCode.post(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda7(this));
        }
        return;
    }

    private void startCountdown()
    {
        this.stopCountdown();
        this.countdown = 60;
        this.updateResendText();
        java.util.Timer v1_1 = new java.util.Timer();
        this.countdownTimer = v1_1;
        v1_1.schedule(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$6(this), 1000, 1000);
        return;
    }

    private void stopCountdown()
    {
        int v0_0 = this.countdownTimer;
        if (v0_0 != 0) {
            v0_0.cancel();
            this.countdownTimer = 0;
        }
        this.countdown = 0;
        this.updateResendText();
        return;
    }

    private void submitNewPassword()
    {
        if (!this.requesting) {
            java.util.Map v0_10 = this.etNewPassword.getText().toString();
            String vtmp4 = this.etConfirmPassword.getText().toString();
            if (com.yunke.yunxiaozhi.ui.LoginUiHelper.isValidResetPassword(v0_10)) {
                if (v0_10.equals(vtmp4)) {
                    if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this)) {
                        this.requesting = 1;
                        com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/login/passwordForgot", com.yunke.yunxiaozhi.data.LoginRequestFactory.passwordForgot(this.currentPhone, this.verifiedCode, v0_10), new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$5(this));
                        return;
                    } else {
                        com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                        return;
                    }
                } else {
                    com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.forget_pwd_mismatch));
                    return;
                }
            } else {
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.forget_pwd_format_error));
                return;
            }
        } else {
            return;
        }
    }

    private void submitPhone()
    {
        String v0_6 = this.etPhone.getText().toString().trim();
        if ((v0_6.matches("^1\\d{10}$")) && (!this.requesting)) {
            if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this)) {
                this.requesting = 1;
                com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/login/checkPhone", com.yunke.yunxiaozhi.data.LoginRequestFactory.checkPhone(v0_6), new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$2(this, v0_6));
            } else {
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                return;
            }
        }
        return;
    }

    private void updateResendText()
    {
        if (this.countdown <= 0) {
            this.tvResend.setText(com.yunke.yunxiaozhi.R$string.forget_resend);
            this.tvResend.setTextColor(androidx.core.content.ContextCompat.getColor(this, com.yunke.yunxiaozhi.R$color.login_link_blue));
        } else {
            android.widget.TextView v0_1 = this.tvResend;
            Object[] v2_1 = new Object[1];
            v2_1[0] = Integer.valueOf(this.countdown);
            v0_1.setText(this.getString(com.yunke.yunxiaozhi.R$string.forget_resend_countdown, v2_1));
            this.tvResend.setTextColor(androidx.core.content.ContextCompat.getColor(this, com.yunke.yunxiaozhi.R$color.login_input_hint));
        }
        return;
    }

    private void verifyForgotCode()
    {
        String v0_6 = this.etHiddenCode.getText().toString().trim();
        if ((v0_6.length() == 6) && (!this.requesting)) {
            if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this)) {
                this.requesting = 1;
                java.util.Map v1_4 = String.valueOf(System.currentTimeMillis());
                com.yunke.yunxiaozhi.data.ApiClient.post(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this), "/usercenter/ycode/checkCode", com.yunke.yunxiaozhi.data.LoginRequestFactory.checkCode(this.currentPhone, "ForgotPassword", v1_4, com.yunke.yunxiaozhi.common.DesUtil.encryptCode(new StringBuilder().append(this.currentPhone).append("&ForgotPassword&").append(v1_4).toString()), v0_6), new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$4(this, v0_6));
            } else {
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
                return;
            }
        }
        return;
    }

    synthetic void lambda$bindStepCode$3$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity(android.view.View p1)
    {
        this.focusCodeInput();
        return;
    }

    synthetic void lambda$bindStepCode$4$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity(android.view.View p2)
    {
        if ((this.countdown <= 0) && (!this.requesting)) {
            this.sendForgotCode(this.currentPhone, 0);
        }
        return;
    }

    synthetic void lambda$bindStepCode$5$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity(android.view.View p1)
    {
        this.verifyForgotCode();
        return;
    }

    synthetic void lambda$bindStepPhone$1$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity()
    {
        this.btnSend.setEnabled(this.etPhone.getText().toString().trim().matches("^1\\d{10}$"));
        return;
    }

    synthetic void lambda$bindStepPhone$2$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity(android.view.View p1)
    {
        this.submitPhone();
        return;
    }

    synthetic void lambda$bindStepReset$6$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity()
    {
        if ((this.etNewPassword.length() <= 0) || (this.etConfirmPassword.length() <= 0)) {
            int v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        this.btnSubmitReset.setEnabled(v0_4);
        return;
    }

    synthetic void lambda$bindStepReset$7$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity(android.view.View p1)
    {
        this.submitNewPassword();
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity(android.view.View p1)
    {
        this.handleBack();
        return;
    }

    synthetic void lambda$showStep$8$com-yunke-yunxiaozhi-ui-ForgetPasswordActivity()
    {
        this.etNewPassword.requestFocus();
        return;
    }

    public void onBackPressed()
    {
        this.handleBack();
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        int v3_5;
        super.onCreate(p3);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyLightStatusBar(this);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.activity_forget_password);
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyBottomSafeAreaInsets(this.findViewById(16908290), 1);
        int v3_2 = ((android.widget.ImageView) this.findViewById(com.yunke.yunxiaozhi.R$id.iv_back));
        com.yunke.yunxiaozhi.ui.LoginUiHelper.applyStatusBarTopMargin(v3_2, 4);
        v3_2.setOnClickListener(new com.yunke.yunxiaozhi.ui.ForgetPasswordActivity$$ExternalSyntheticLambda9(this));
        this.bindStepPhone();
        this.bindStepCode();
        this.bindStepReset();
        if (this.getIntent() == null) {
            v3_5 = 0;
        } else {
            v3_5 = this.getIntent().getStringExtra("extra_phone");
        }
        if (!android.text.TextUtils.isEmpty(v3_5)) {
            this.etPhone.setText(v3_5);
            this.etPhone.setSelection(v3_5.length());
        }
        this.showStep(1);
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
