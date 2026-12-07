package com.yunke.aioutbound.view.main.script;
public final class ScriptEditDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int c;
    public zz3 a;
    public int b;

    public ScriptEditDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static void c(com.yunke.aioutbound.view.main.script.ScriptEditDialog p2)
    {
        zz3 v0 = p2.a;
        if (v0 != null) {
            String v1_0;
            String v1_3 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) p2.getMViewBinding());
            if (v1_3 == null) {
                v1_0 = 0;
            } else {
                String v1_4 = v1_3.etContent;
                if (v1_4 == null) {
                } else {
                    v1_0 = v1_4.getText();
                }
            }
            v0.onConfirm(String.valueOf(v1_0));
        }
        super.dismiss();
        return;
    }

    public static void d(com.yunke.aioutbound.view.main.script.ScriptEditDialog p0)
    {
        super.dismiss();
        return;
    }

    public final void e(String p1)
    {
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.etContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void f()
    {
        if (this.b > 0) {
            int v0_1;
            int v0_5 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
            if (v0_5 == 0) {
                v0_1 = 0;
            } else {
                int v0_6 = v0_5.etContent;
                if (v0_6 == 0) {
                } else {
                    int v0_7 = v0_6.getText();
                    if (v0_7 == 0) {
                    } else {
                        v0_1 = v0_7.length();
                    }
                }
            }
            int v2_2;
            int v2_1 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
            if (v2_1 == 0) {
                v2_2 = 0;
            } else {
                v2_2 = v2_1.tvCount;
            }
            String v3_0 = this.b;
            String v4_1 = new StringBuilder();
            v4_1.append(v0_1);
            v4_1.append("/");
            v4_1.append(v3_0);
            com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v2_2, v4_1.toString(), String.valueOf(v0_1), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        } else {
            return;
        }
    }

    public final void g(int p3)
    {
        this.b = p3;
        android.text.InputFilter[] v3_2 = new android.text.InputFilter[1];
        v3_2[0] = new android.text.InputFilter$LengthFilter(p3);
        android.widget.EditText v0_4 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.EditText v0_1 = v0_4.etContent;
            if (v0_1 != null) {
                v0_1.setFilters(v3_2);
            }
        }
        this.f();
        return;
    }

    public final void h(String p1)
    {
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.etContent;
            if (v0_3 != null) {
                v0_3.setHint(p1);
            }
        }
        return;
    }

    public final void i(String p1)
    {
        p1.getClass();
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvTitle;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return;
    }

    public final void initData()
    {
        android.widget.EditText v0_4 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.EditText v0_8 = v0_4.tvConfirm;
            if (v0_8 != null) {
                v0_8.setOnClickListener(new yz3(this, 0));
            }
        }
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new yz3(this, 1));
            }
        }
        android.widget.EditText v0_6 = ((com.yunke.aioutbound.databinding.DialogScriptEditBinding) this.getMViewBinding());
        if (v0_6 != null) {
            android.widget.EditText v0_7 = v0_6.etContent;
            if (v0_7 != null) {
                v0_7.addTextChangedListener(new a9(this, 16));
            }
        }
        return;
    }
}
