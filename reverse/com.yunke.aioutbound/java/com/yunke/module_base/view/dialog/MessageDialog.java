package com.yunke.module_base.view.dialog;
public final class MessageDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    private com.yunke.module_base.view.dialog.MessageDialog$OnClickListener mListener;

    public MessageDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static synthetic void c(com.yunke.module_base.view.dialog.MessageDialog p0, android.view.View p1)
    {
        com.yunke.module_base.view.dialog.MessageDialog.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.module_base.view.dialog.MessageDialog p0, android.view.View p1)
    {
        com.yunke.module_base.view.dialog.MessageDialog.setListener$lambda$0(p0, p1);
        return;
    }

    private final void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.tvConfirm;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new uk2(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new uk2(this, 1));
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.module_base.view.dialog.MessageDialog p0, android.view.View p1)
    {
        p1 = p0.mListener;
        if (p1 != null) {
            p1.onConfirm();
        }
        p0.dismiss();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.module_base.view.dialog.MessageDialog p0, android.view.View p1)
    {
        p1 = p0.mListener;
        if (p1 != null) {
            p1.onCancel();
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

    public final com.yunke.module_base.view.dialog.MessageDialog onShow()
    {
        this.setWindow();
        return this;
    }

    public final com.yunke.module_base.view.dialog.MessageDialog setCancel(String p4)
    {
        if (p4 == null) {
            android.widget.TextView v4_9 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
            if (v4_9 != null) {
                android.widget.TextView v4_11 = v4_9.tvCancel;
                if (v4_11 != null) {
                    v4_11.setVisibility(8);
                }
            }
            android.widget.TextView v4_4;
            android.widget.TextView v4_2 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
            if (v4_2 == null) {
                v4_4 = 0;
            } else {
                android.widget.TextView v4_3 = v4_2.tvConfirm;
                if (v4_3 == null) {
                } else {
                    v4_4 = v4_3.getLayoutParams();
                }
            }
            v4_4.getClass();
            android.widget.TextView v4_5 = ((sk0) v4_4);
            v4_5.setMargins(this.getContext().getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_60), 0, this.getContext().getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_60), 0);
            android.graphics.drawable.Drawable v0_2 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
            if (v0_2 != null) {
                android.graphics.drawable.Drawable v0_3 = v0_2.tvConfirm;
                if (v0_3 != null) {
                    v0_3.setLayoutParams(v4_5);
                }
            }
            android.widget.TextView v4_8 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
            if (v4_8 != null) {
                android.widget.TextView v4_10 = v4_8.tvConfirm;
                if (v4_10 != null) {
                    v4_10.setBackground(this.getContext().getDrawable(com.yunke.module_base.R$drawable.shape_dialog_bt_confirm_bg));
                }
            }
        } else {
            int v1_5 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
            if (v1_5 != 0) {
                int v1_6 = v1_5.tvCancel;
                if (v1_6 != 0) {
                    v1_6.setVisibility(0);
                }
            }
            android.graphics.drawable.Drawable v0_7 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
            if (v0_7 != null) {
                android.graphics.drawable.Drawable v0_8 = v0_7.tvCancel;
                if (v0_8 != null) {
                    v0_8.setText(p4);
                    return this;
                }
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.MessageDialog setConfirm(String p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.MessageDialog setContent(String p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvContent;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.MessageDialog setOnClickListener(com.yunke.module_base.view.dialog.MessageDialog$OnClickListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        return this;
    }

    public final com.yunke.module_base.view.dialog.MessageDialog setTitle(String p2)
    {
        p2.getClass();
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogMessageBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTitle;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }
}
