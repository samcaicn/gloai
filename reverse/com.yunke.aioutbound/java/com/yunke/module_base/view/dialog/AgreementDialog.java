package com.yunke.module_base.view.dialog;
public final class AgreementDialog extends oa {
    private com.yunke.module_base.view.dialog.AgreementDialog$OnClickListener mListener;
    private android.widget.TextView mTvConfirm;
    private android.widget.TextView mTvContent;
    private android.widget.TextView mTvTitle;

    public AgreementDialog(android.content.Context p2)
    {
        p2.getClass();
        super(p2, 0);
        return;
    }

    public static synthetic void c(com.yunke.module_base.view.dialog.AgreementDialog p0, android.view.View p1)
    {
        com.yunke.module_base.view.dialog.AgreementDialog.init$lambda$0(p0, p1);
        return;
    }

    private final void init()
    {
        this.mTvTitle = ((android.widget.TextView) this.findViewById(com.yunke.module_base.R$id.message_tv_title));
        this.mTvContent = ((android.widget.TextView) this.findViewById(com.yunke.module_base.R$id.message_tv_content));
        android.widget.TextView v0_3 = ((android.widget.TextView) this.findViewById(com.yunke.module_base.R$id.dialog_tv_confirm));
        this.mTvConfirm = v0_3;
        if (v0_3 != null) {
            v0_3.setOnClickListener(new i(this, 2));
        }
        return;
    }

    private static final void init$lambda$0(com.yunke.module_base.view.dialog.AgreementDialog p0, android.view.View p1)
    {
        p1 = p0.mListener;
        if (p1 != null) {
            p1.onConfirm();
        }
        p0.dismiss();
        return;
    }

    public void dismiss()
    {
        super.dismiss();
        return;
    }

    public void onBackPressed()
    {
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        int v2_3 = this.getWindow();
        if (v2_3 != 0) {
            v2_3.setBackgroundDrawableResource(17170445);
        }
        int v2_4 = this.getWindow();
        if (v2_4 != 0) {
            v2_4.clearFlags(131072);
        }
        this.setCanceledOnTouchOutside(0);
        this.setContentView(com.yunke.module_base.R$layout.dialog_agreement);
        this.init();
        return;
    }

    public final com.yunke.module_base.view.dialog.AgreementDialog onShow()
    {
        int v0_1;
        this.show();
        int v0_0 = this.getWindow();
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getAttributes();
        }
        if (v0_1 != 0) {
            v0_1.width = (com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1092616192) + ((com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext()) * 4) / 5));
        }
        if (v0_1 != 0) {
            v0_1.height = ((com.yunke.lib_common.util.DisplayUtil.getHeight(this.getContext()) * 2) / 3);
        }
        android.view.Window v1_7 = this.getWindow();
        if (v1_7 != null) {
            v1_7.setAttributes(v0_1);
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.AgreementDialog setConfirm(String p2)
    {
        android.widget.TextView v0 = this.mTvConfirm;
        if (v0 != null) {
            v0.setText(p2);
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.AgreementDialog setContent(String p2)
    {
        if ((p2 != null) && (p2.length() > 0)) {
            android.widget.TextView v0_1 = this.mTvContent;
            if (v0_1 != null) {
                v0_1.setText(android.text.Html.fromHtml(p2));
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.AgreementDialog setOnClickListener(com.yunke.module_base.view.dialog.AgreementDialog$OnClickListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        return this;
    }

    public final com.yunke.module_base.view.dialog.AgreementDialog setTitle(String p2)
    {
        p2.getClass();
        android.widget.TextView v0 = this.mTvTitle;
        if (v0 != null) {
            v0.setText(p2);
        }
        return this;
    }
}
