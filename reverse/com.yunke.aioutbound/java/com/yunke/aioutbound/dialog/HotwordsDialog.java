package com.yunke.aioutbound.dialog;
public final class HotwordsDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int d;
    public final java.util.ArrayList a;
    public kotlin.jvm.functions.Function1 b;
    public final com.yunke.aioutbound.dialog.HotwordsDialog$HotwordTagAdapter c;

    public HotwordsDialog(android.content.Context p3)
    {
        p3.getClass();
        super(p3);
        super.a = new java.util.ArrayList();
        super.c = new com.yunke.aioutbound.dialog.HotwordsDialog$HotwordTagAdapter(new bv0(super, 9));
        return;
    }

    public final void c()
    {
        int v0_0 = this.a;
        this.c.setList(kotlin.collections.CollectionsKt.toList(v0_0));
        int v0_2 = v0_0.isEmpty();
        android.widget.TextView v1_3 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v1_3 != null) {
            android.widget.TextView v1_0 = v1_3.tvEmpty;
            if (v1_0 != null) {
                int v0_1;
                if (v0_2 == 0) {
                    v0_1 = 8;
                } else {
                    v0_1 = 0;
                }
                v1_0.setVisibility(v0_1);
            }
        }
        androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v3_2 != null) {
            androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.rvHotwords;
            if (v3_3 != null) {
                v3_3.setVisibility(0);
            }
        }
        return;
    }

    public final void d()
    {
        android.widget.EditText v0_2;
        android.widget.EditText v0_5 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v0_5 == null) {
            v0_2 = 0;
        } else {
            android.widget.EditText v0_6 = v0_5.etHotword;
            if (v0_6 == null) {
            } else {
                android.widget.EditText v0_8 = v0_6.getText();
                if (v0_8 == null) {
                } else {
                    v0_2 = v0_8.toString();
                }
            }
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        android.widget.EditText v0_4 = kotlin.text.StringsKt.trim(v0_2).toString();
        if (v0_4.length() != 0) {
            java.util.ArrayList v2_1 = this.a;
            if ((v2_1 == null) || (!v2_1.isEmpty())) {
                android.content.Context v3_2 = v2_1.size();
                int v4_1 = 0;
                while (v4_1 < v3_2) {
                    com.yunke.lib_common.util.ToastUtils v5_1 = v2_1.get(v4_1);
                    v4_1++;
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v5_1), v0_4)) {
                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getContext().getString(com.yunke.lib_common.R$string.tantan_asr_hotwords_duplicate), 0, 4, 0);
                        return;
                    }
                }
            }
            if (v2_1.size() < 50) {
                android.content.Context v3_6 = kotlin.text.StringsKt.trim(v0_4).toString().length();
                if ((2 > v3_6) || (v3_6 >= 7)) {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getContext().getString(com.yunke.lib_common.R$string.tantan_asr_hotwords_length_tip), 0, 4, 0);
                }
                v2_1.add(v0_4);
                android.widget.EditText v0_10 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
                if (v0_10 != null) {
                    android.widget.EditText v0_11 = v0_10.etHotword;
                    if (v0_11 != null) {
                        v0_11.setText("");
                    }
                }
                this.c();
                return;
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getContext().getString(com.yunke.lib_common.R$string.tantan_asr_hotwords_limit), 0, 4, 0);
                return;
            }
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getContext().getString(com.yunke.lib_common.R$string.tantan_asr_hotwords_empty_input), 0, 4, 0);
            return;
        }
    }

    public final void dismiss()
    {
        int v0_2;
        int v0_1 = this.getContext().getSystemService("input_method");
        android.os.IBinder v2 = 0;
        if (!(v0_1 instanceof android.view.inputmethod.InputMethodManager)) {
            v0_2 = 0;
        } else {
            v0_2 = ((android.view.inputmethod.InputMethodManager) v0_1);
        }
        if (v0_2 != 0) {
            int v1_1 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
            if (v1_1 != 0) {
                int v1_2 = v1_1.etHotword;
                if (v1_2 != 0) {
                    v2 = v1_2.getWindowToken();
                }
            }
            v0_2.hideSoftInputFromWindow(v2, 0);
        }
        super.dismiss();
        return;
    }

    public final void initData()
    {
        android.widget.TextView v0_7 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
        uq1 v1_14 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v1_14 != null) {
            uq1 v1_15 = v1_14.rvHotwords;
            if (v1_15 != null) {
                v1_15.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
            }
        }
        uq1 v1_1 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v1_1 != null) {
            uq1 v1_2 = v1_1.rvHotwords;
            if (v1_2 != null) {
                ee.x(v0_7, 0, v0_7, v0_7, v1_2);
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.rvHotwords;
            if (v0_3 != null) {
                v0_3.setAdapter(this.c);
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.tvAdd;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new uq1(this, 0));
            }
        }
        android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.etHotword;
            if (v0_10 != null) {
                v0_10.setOnEditorActionListener(new vq1(this));
            }
        }
        android.widget.TextView v0_12 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.TextView v0_13 = v0_12.tvCancel;
            if (v0_13 != null) {
                v0_13.setOnClickListener(new uq1(this, 1));
            }
        }
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.DialogTantanHotwordsBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_16 = v0_15.tvConfirm;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new uq1(this, 2));
            }
        }
        this.c();
        return;
    }
}
