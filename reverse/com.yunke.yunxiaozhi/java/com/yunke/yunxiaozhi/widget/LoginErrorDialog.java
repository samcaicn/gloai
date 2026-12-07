package com.yunke.yunxiaozhi.widget;
public class LoginErrorDialog extends android.app.Dialog {
    public static final int TYPE_PWD_ERROR = 1;
    public static final int TYPE_UNREGISTERED = 2;
    private final String confirmText;
    private final com.yunke.yunxiaozhi.widget.LoginErrorDialog$OnConfirmListener listener;
    private final String message;
    private final int type;

    public LoginErrorDialog(android.content.Context p2, int p3, String p4, String p5, com.yunke.yunxiaozhi.widget.LoginErrorDialog$OnConfirmListener p6)
    {
        super(p2, com.yunke.yunxiaozhi.R$style.CenterDialog);
        super.type = p3;
        super.message = p4;
        super.confirmText = p5;
        super.listener = p6;
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-widget-LoginErrorDialog(android.view.View p1)
    {
        p1 = this.listener;
        if (p1 != null) {
            p1.onConfirm(this);
        }
        this.dismiss();
        return;
    }

    synthetic void lambda$onCreate$1$com-yunke-yunxiaozhi-widget-LoginErrorDialog(android.view.View p1)
    {
        this.dismiss();
        return;
    }

    protected void onCreate(android.os.Bundle p8)
    {
        super.onCreate(p8);
        this.setContentView(com.yunke.yunxiaozhi.R$layout.dialog_login_error);
        com.yunke.yunxiaozhi.widget.LoginErrorDialog$$ExternalSyntheticLambda1 v8_12 = this.getWindow();
        if (v8_12 != null) {
            v8_12.setGravity(17);
            int v2_0 = v8_12.getAttributes();
            v2_0.width = ((int) (((double) this.getContext().getResources().getDisplayMetrics().widthPixels) * 4605200834963974390));
            v8_12.setAttributes(v2_0);
        }
        int v2_1 = 0;
        int v3_7 = 1;
        if (this.type == 1) {
            v3_7 = 0;
        }
        this.setCanceledOnTouchOutside(v3_7);
        com.yunke.yunxiaozhi.widget.LoginErrorDialog$$ExternalSyntheticLambda1 v8_5 = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_message));
        int v3_10 = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_confirm));
        android.widget.TextView v4_2 = ((android.widget.TextView) this.findViewById(com.yunke.yunxiaozhi.R$id.tv_cancel));
        if (v8_5 != null) {
            v8_5.setText(this.message);
        }
        if (v3_10 != 0) {
            v3_10.setText(this.confirmText);
            v3_10.setOnClickListener(new com.yunke.yunxiaozhi.widget.LoginErrorDialog$$ExternalSyntheticLambda0(this));
        }
        if (v4_2 != null) {
            if (this.type != 2) {
                v2_1 = 8;
            }
            v4_2.setVisibility(v2_1);
            v4_2.setOnClickListener(new com.yunke.yunxiaozhi.widget.LoginErrorDialog$$ExternalSyntheticLambda1(this));
        }
        try {
            com.yunke.yunxiaozhi.common.XzLog.i("登录", new StringBuilder("错误弹窗 type=").append(this.type).toString());
        } catch (com.yunke.yunxiaozhi.widget.LoginErrorDialog$$ExternalSyntheticLambda1 v8_17) {
            com.yunke.yunxiaozhi.common.XzLog.e("登录", "弹窗初始化异常", v8_17);
        }
        return;
    }
}
