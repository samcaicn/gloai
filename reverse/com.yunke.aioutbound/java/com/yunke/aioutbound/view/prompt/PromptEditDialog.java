package com.yunke.aioutbound.view.prompt;
public final class PromptEditDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int b;
    public fs2 a;

    public PromptEditDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static void c(com.yunke.aioutbound.view.prompt.PromptEditDialog p15)
    {
        kotlinx.coroutines.CoroutineScope v0_0 = p15.a;
        if (v0_0 != null) {
            android.widget.EditText v1_0;
            android.widget.EditText v1_5 = ((com.yunke.aioutbound.databinding.DialogPromptEditBinding) p15.getMViewBinding());
            android.text.Editable v2 = 0;
            if (v1_5 == null) {
                v1_0 = 0;
            } else {
                android.widget.EditText v1_6 = v1_5.etContent;
                if (v1_6 == null) {
                } else {
                    v1_0 = v1_6.getText();
                }
            }
            String v6 = String.valueOf(v1_0);
            kotlinx.coroutines.CoroutineScope v0_2 = ((com.yunke.aioutbound.view.prompt.PromptWordActivity) v0_0.b);
            if (v6.length() > 0) {
                com.yunke.aioutbound.view.prompt.PromptWordViewModel v8 = com.yunke.aioutbound.view.prompt.PromptWordActivity.access$viewModel(v0_2);
                if (v8 != null) {
                    android.widget.EditText v1_2 = com.yunke.aioutbound.view.prompt.PromptWordActivity.access$viewBinding(v0_2);
                    if (v1_2 != null) {
                        android.widget.EditText v1_3 = v1_2.etContent;
                        if (v1_3 != null) {
                            v2 = v1_3.getText();
                        }
                    }
                    String v7 = String.valueOf(v2);
                    String v5 = com.yunke.aioutbound.view.prompt.PromptWordActivity.access$getClosingRemarks(v0_2);
                    v5.getClass();
                    android.content.Context v4 = v8.getContext();
                    if (v4 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8), kotlinx.coroutines.Dispatchers.getIO(), 0, new vg3(v4, v5, v6, v7, v8, 0), 2, 0);
                    }
                }
            }
        }
        super.dismiss();
        return;
    }

    public static void d(com.yunke.aioutbound.view.prompt.PromptEditDialog p0)
    {
        super.dismiss();
        return;
    }

    public final void initData()
    {
        ag3 v0_4 = ((com.yunke.aioutbound.databinding.DialogPromptEditBinding) this.getMViewBinding());
        if (v0_4 != null) {
            ag3 v0_7 = v0_4.tvConfirm;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new zf3(this, 0));
            }
        }
        ag3 v0_2 = ((com.yunke.aioutbound.databinding.DialogPromptEditBinding) this.getMViewBinding());
        if (v0_2 != null) {
            ag3 v0_3 = v0_2.tvCancel;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new zf3(this, 1));
            }
        }
        android.widget.EditText v3_2 = ((com.yunke.aioutbound.databinding.DialogPromptEditBinding) this.getMViewBinding());
        if (v3_2 != null) {
            android.widget.EditText v3_3 = v3_2.etContent;
            if (v3_3 != null) {
                v3_3.addTextChangedListener(new ag3());
            }
        }
        return;
    }
}
