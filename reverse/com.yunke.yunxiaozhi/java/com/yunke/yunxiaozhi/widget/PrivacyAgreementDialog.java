package com.yunke.yunxiaozhi.widget;
public class PrivacyAgreementDialog extends android.app.Dialog {
    private final com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$OnDecisionListener listener;

    public PrivacyAgreementDialog(android.content.Context p2, com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$OnDecisionListener p3)
    {
        super(p2, com.yunke.yunxiaozhi.R$style.BottomDialog);
        super.listener = p3;
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-widget-PrivacyAgreementDialog()
    {
        com.yunke.yunxiaozhi.ui.AgreementActivity.open(this.getContext(), "service");
        return;
    }

    synthetic void lambda$onCreate$1$com-yunke-yunxiaozhi-widget-PrivacyAgreementDialog()
    {
        com.yunke.yunxiaozhi.ui.AgreementActivity.open(this.getContext(), "privacy");
        return;
    }

    synthetic void lambda$onCreate$2$com-yunke-yunxiaozhi-widget-PrivacyAgreementDialog(android.view.View p1)
    {
        p1 = this.listener;
        if (p1 != null) {
            p1.onAgree();
        }
        this.dismiss();
        return;
    }

    synthetic void lambda$onCreate$3$com-yunke-yunxiaozhi-widget-PrivacyAgreementDialog(android.view.View p1)
    {
        p1 = this.listener;
        if (p1 != null) {
            p1.onDisagree();
        }
        this.dismiss();
        return;
    }

    protected void onCreate(android.os.Bundle p10)
    {
        super.onCreate(p10);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.dialog_privacy_agreement);
        this.setCanceledOnTouchOutside(0);
        android.view.View v10_11 = this.getWindow();
        if (v10_11 != null) {
            v10_11.setGravity(80);
            v10_11.setWindowAnimations(com.yunke.yunxiaozhi.R$style.BottomDialogAnim);
            com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$$ExternalSyntheticLambda3 v0_1 = v10_11.getAttributes();
            v0_1.width = -1;
            v0_1.height = -2;
            v10_11.setAttributes(v0_1);
        }
        com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$$ExternalSyntheticLambda3 v0_3 = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_privacy_body));
        if (v0_3 != null) {
            com.yunke.yunxiaozhi.ui.LoginUiHelper.bindAgreementLinks(v0_3, androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.yunxiaozhi.R$color.login_primary_blue), this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_privacy_dialog_prefix), this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_privacy_dialog_user_agreement), this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_privacy_dialog_dunhao), this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_privacy_dialog_policy), this.getContext().getString(com.yunke.yunxiaozhi.R$string.login_privacy_dialog_suffix), new com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$$ExternalSyntheticLambda0(this), new com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$$ExternalSyntheticLambda1(this));
        }
        this.findViewById(com.yunke.yunxiaozhi.R$id.btn_privacy_agree).setOnClickListener(new com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$$ExternalSyntheticLambda2(this));
        this.findViewById(com.yunke.yunxiaozhi.R$id.btn_privacy_disagree).setOnClickListener(new com.yunke.yunxiaozhi.widget.PrivacyAgreementDialog$$ExternalSyntheticLambda3(this));
        return;
    }
}
