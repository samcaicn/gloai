package com.yunke.module_base.view.dialog;
public final class EditDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    private int editCount;
    private com.yunke.module_base.view.dialog.EditDialog$OnClickListener mListener;

    public EditDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static final synthetic com.yunke.module_base.view.dialog.EditDialog access$setCountText(com.yunke.module_base.view.dialog.EditDialog p0)
    {
        return p0.setCountText();
    }

    public static synthetic void c(com.yunke.module_base.view.dialog.EditDialog p0, android.view.View p1)
    {
        com.yunke.module_base.view.dialog.EditDialog.initData$lambda$1(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.module_base.view.dialog.EditDialog p0, android.view.View p1)
    {
        com.yunke.module_base.view.dialog.EditDialog.initData$lambda$0(p0, p1);
        return;
    }

    private static final void initData$lambda$0(com.yunke.module_base.view.dialog.EditDialog p1, android.view.View p2)
    {
        p2 = p1.mListener;
        if (p2 != null) {
            String v0_0;
            String v0_3 = ((com.yunke.module_base.databinding.DialogEditBinding) p1.getMViewBinding());
            if (v0_3 == null) {
                v0_0 = 0;
            } else {
                String v0_4 = v0_3.etContent;
                if (v0_4 == null) {
                } else {
                    v0_0 = v0_4.getText();
                }
            }
            p2.onConfirm(String.valueOf(v0_0));
        }
        p1.dismiss();
        return;
    }

    private static final void initData$lambda$1(com.yunke.module_base.view.dialog.EditDialog p0, android.view.View p1)
    {
        p1 = p0.mListener;
        if (p1 != null) {
            p1.onCancel();
        }
        p0.dismiss();
        return;
    }

    private final com.yunke.module_base.view.dialog.EditDialog setCountText()
    {
        if (this.editCount > 0) {
            android.content.Context v0_1;
            android.content.Context v0_5 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
            if (v0_5 == null) {
                v0_1 = 0;
            } else {
                android.content.Context v0_6 = v0_5.etContent;
                if (v0_6 == null) {
                } else {
                    android.content.Context v0_7 = v0_6.getText();
                    if (v0_7 == null) {
                    } else {
                        v0_1 = v0_7.length();
                    }
                }
            }
            int v2_2;
            int v2_1 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
            if (v2_1 == 0) {
                v2_2 = 0;
            } else {
                v2_2 = v2_1.tvCount;
            }
            String v3_0 = this.editCount;
            String v4_1 = new StringBuilder();
            v4_1.append(v0_1);
            v4_1.append("/");
            v4_1.append(v3_0);
            com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v2_2, v4_1.toString(), String.valueOf(v0_1), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return this;
        } else {
            return this;
        }
    }

    public void dismiss()
    {
        super.dismiss();
        return;
    }

    public void initData()
    {
        android.widget.EditText v0_4 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.EditText v0_8 = v0_4.tvConfirm;
            if (v0_8 != null) {
                v0_8.setOnClickListener(new ke1(this, 0));
            }
        }
        android.widget.EditText v0_2 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new ke1(this, 1));
            }
        }
        android.widget.EditText v0_6 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.EditText v0_7 = v0_6.etContent;
            if (v0_7 != null) {
                v0_7.addTextChangedListener(new com.yunke.module_base.view.dialog.EditDialog$initData$$inlined$addTextChangedListener$default$1(this));
            }
        }
        return;
    }

    public final com.yunke.module_base.view.dialog.EditDialog onShow()
    {
        this.setWindow();
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setCancel(String p4)
    {
        if (p4 == null) {
            sk0 v4_7 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
            if (v4_7 != null) {
                sk0 v4_8 = v4_7.tvCancel;
                if (v4_8 != null) {
                    v4_8.setVisibility(8);
                }
            }
            sk0 v4_4;
            sk0 v4_2 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
            if (v4_2 == null) {
                v4_4 = 0;
            } else {
                sk0 v4_3 = v4_2.tvConfirm;
                if (v4_3 == null) {
                } else {
                    v4_4 = v4_3.getLayoutParams();
                }
            }
            v4_4.getClass();
            sk0 v4_5 = ((sk0) v4_4);
            v4_5.setMargins(com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1101004800), com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 0), com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1101004800), com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1101004800));
            android.widget.TextView v0_3 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
            if (v0_3 != null) {
                android.widget.TextView v0_4 = v0_3.tvConfirm;
                if (v0_4 != null) {
                    v0_4.setLayoutParams(v4_5);
                }
            }
        } else {
            android.widget.TextView v0_6 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
            if (v0_6 != null) {
                android.widget.TextView v0_7 = v0_6.tvCancel;
                if (v0_7 != null) {
                    v0_7.setVisibility(0);
                }
            }
            android.widget.TextView v0_9 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
            if (v0_9 != null) {
                android.widget.TextView v0_10 = v0_9.tvCancel;
                if (v0_10 != null) {
                    v0_10.setText(p4);
                    return this;
                }
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setConfirm(String p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setContent(String p2)
    {
        android.widget.EditText v0_1 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.etContent;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setCountText(String p2)
    {
        p2.getClass();
        android.widget.EditText v0_1 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.etContent;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setEditCount(int p3)
    {
        this.editCount = p3;
        android.widget.EditText v0_5 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.widget.EditText v0_6 = v0_5.etContent;
            if (v0_6 != null) {
                v0_6.setMaxLines(1);
            }
        }
        android.text.InputFilter[] v3_1 = new android.text.InputFilter[1];
        v3_1[0] = new android.text.InputFilter$LengthFilter(p3);
        android.widget.EditText v0_2 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.etContent;
            if (v0_3 != null) {
                v0_3.setFilters(v3_1);
            }
        }
        this.setCountText();
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setHide(String p2)
    {
        android.widget.EditText v0_1 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.etContent;
            if (v0_2 != null) {
                v0_2.setHint(p2);
            }
        }
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setOnClickListener(com.yunke.module_base.view.dialog.EditDialog$OnClickListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        return this;
    }

    public final com.yunke.module_base.view.dialog.EditDialog setTitle(String p2)
    {
        p2.getClass();
        android.widget.TextView v0_1 = ((com.yunke.module_base.databinding.DialogEditBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTitle;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        return this;
    }
}
