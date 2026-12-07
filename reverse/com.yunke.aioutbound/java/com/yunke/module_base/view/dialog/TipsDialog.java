package com.yunke.module_base.view.dialog;
public final class TipsDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    private com.yunke.module_base.view.dialog.TipsDialog$OnClickListener mListener;

    public TipsDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static synthetic void c(com.yunke.module_base.view.dialog.TipsDialog p0, android.view.View p1)
    {
        com.yunke.module_base.view.dialog.TipsDialog.setListener$lambda$0(p0, p1);
        return;
    }

    private final void setListener()
    {
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogTipsBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new t01(this, 29));
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.module_base.view.dialog.TipsDialog p0, android.view.View p1)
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

    public void initData()
    {
        this.setListener();
        return;
    }

    public final com.yunke.module_base.view.dialog.TipsDialog onShow()
    {
        this.setWindow();
        return this;
    }

    public final com.yunke.module_base.view.dialog.TipsDialog setConfirm(String p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogTipsBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.TipsDialog setContent(String p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogTipsBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvContent;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.TipsDialog setOnClickListener(com.yunke.module_base.view.dialog.TipsDialog$OnClickListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        return this;
    }

    public final com.yunke.module_base.view.dialog.TipsDialog setTitle(String p2)
    {
        p2.getClass();
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogTipsBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTitle;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }
}
