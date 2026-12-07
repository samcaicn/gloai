package com.yunke.aioutbound.dialog;
public final class AiStartDelayDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final java.util.List f;
    public int a;
    public int b;
    public kotlin.jvm.functions.Function1 c;
    public boolean d;
    public final java.util.LinkedHashMap e;

    static AiStartDelayDialog()
    {
        Integer v1 = Integer.valueOf(0);
        Integer.valueOf(3);
        Integer.valueOf(5);
        Integer.valueOf(8);
        Integer.valueOf(10);
        com.yunke.aioutbound.dialog.AiStartDelayDialog.f = kotlin.collections.CollectionsKt.listOf(new Integer[] {v1, Integer.valueOf(15)}));
        return;
    }

    public AiStartDelayDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        super.e = new java.util.LinkedHashMap();
        return;
    }

    public final void c(int p3)
    {
        if (!com.yunke.aioutbound.dialog.AiStartDelayDialog.f.contains(Integer.valueOf(p3))) {
            this.a = -1;
            this.d();
            this.d = 1;
            android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
            if (v0_2 != null) {
                android.widget.EditText v0_3 = v0_2.etCustomSec;
                if (v0_3 != null) {
                    v0_3.setText(String.valueOf(p3));
                }
            }
            android.widget.EditText v0_5 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
            if (v0_5 != null) {
                android.widget.EditText v0_6 = v0_5.etCustomSec;
                if (v0_6 != null) {
                    v0_6.setSelection(String.valueOf(p3).length());
                }
            }
            this.d = 0;
            return;
        } else {
            this.e(p3);
            return;
        }
    }

    public final void d()
    {
        java.util.Iterator v0_2 = this.e.entrySet().iterator();
        while (v0_2.hasNext()) {
            int v2_3;
            android.widget.ImageView v1_1 = ((java.util.Map$Entry) v0_2.next());
            int v2_2 = ((Number) v1_1.getKey()).intValue();
            android.widget.ImageView v1_2 = v1_1.getValue();
            if (this.a != v2_2) {
                v2_3 = 8;
            } else {
                v2_3 = 0;
            }
            ((android.widget.ImageView) v1_2).setVisibility(v2_3);
        }
        return;
    }

    public final void e(int p4)
    {
        android.widget.EditText v4_1;
        this.a = p4;
        android.widget.EditText v4_10 = this.getContext().getSystemService("input_method");
        String v1_0 = 0;
        if (!(v4_10 instanceof android.view.inputmethod.InputMethodManager)) {
            v4_1 = 0;
        } else {
            v4_1 = ((android.view.inputmethod.InputMethodManager) v4_10);
        }
        if (v4_1 != null) {
            android.widget.EditText v2_1 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
            if (v2_1 != null) {
                android.widget.EditText v2_2 = v2_1.etCustomSec;
                if (v2_2 != null) {
                    v1_0 = v2_2.getWindowToken();
                }
            }
            v4_1.hideSoftInputFromWindow(v1_0, 0);
        }
        android.widget.EditText v4_4 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v4_4 != null) {
            android.widget.EditText v4_5 = v4_4.etCustomSec;
            if (v4_5 != null) {
                v4_5.clearFocus();
            }
        }
        this.d = 1;
        android.widget.EditText v4_8 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v4_8 != null) {
            android.widget.EditText v4_9 = v4_8.etCustomSec;
            if (v4_9 != null) {
                v4_9.setText("");
            }
        }
        this.d = 0;
        this.d();
        return;
    }

    public final void f(int p2)
    {
        this.b = kotlin.ranges.RangesKt.coerceAtLeast(p2, 0);
        if (this.getMViewBinding() != null) {
            this.c(this.b);
        }
        return;
    }

    public final void initData()
    {
        int v0_5 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v0_5 != 0) {
            int v0_6 = v0_5.presetList;
            if (v0_6 != 0) {
                v0_6.removeAllViews();
                ca v3_4 = this.e;
                v3_4.clear();
                android.view.LayoutInflater v4_1 = android.view.LayoutInflater.from(this.getContext());
                java.util.Iterator v5_2 = ((Iterable) com.yunke.aioutbound.dialog.AiStartDelayDialog.f).iterator();
                while (v5_2.hasNext()) {
                    int v6_3 = ((Number) v5_2.next()).intValue();
                    android.view.View v7_1 = v4_1.inflate(ap3.item_ai_start_delay_option, v0_6, 0);
                    w9 v8_2 = ((android.widget.TextView) v7_1.findViewById(jo3.tvTitle));
                    android.widget.TextView v9_2 = ((android.widget.TextView) v7_1.findViewById(jo3.tvDesc));
                    android.widget.ImageView v10_2 = ((android.widget.ImageView) v7_1.findViewById(jo3.ivCheck));
                    if (v6_3 != 0) {
                        v8_2.setText(this.getContext().getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(v6_3)})));
                        v9_2.setVisibility(8);
                    } else {
                        v8_2.setText(com.yunke.lib_common.R$string.ai_start_immediately);
                        v9_2.setVisibility(0);
                        v9_2.setText(com.yunke.lib_common.R$string.ai_start_delay_immediate_desc);
                    }
                    v3_4.put(Integer.valueOf(v6_3), v10_2);
                    v7_1.setOnClickListener(new w9(this, v6_3, 1));
                    v0_6.addView(v7_1);
                }
            }
        }
        int v0_8 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v0_8 != 0) {
            int v0_9 = v0_8.customInputLayout;
            if (v0_9 != 0) {
                v0_9.setOnClickListener(new ba(this, 0));
            }
        }
        int v0_11 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v0_11 != 0) {
            int v0_12 = v0_11.etCustomSec;
            if (v0_12 != 0) {
                v0_12.setOnFocusChangeListener(new ca(this, 0));
            }
        }
        int v0_14 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v0_14 != 0) {
            int v0_15 = v0_14.etCustomSec;
            if (v0_15 != 0) {
                v0_15.addTextChangedListener(new a9(this, 1));
            }
        }
        int v0_17 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v0_17 != 0) {
            int v0_18 = v0_17.tvCancel;
            if (v0_18 != 0) {
                v0_18.setOnClickListener(new ba(this, 1));
            }
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.DialogAiStartDelayBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.tvConfirm;
            if (v0_3 != 0) {
                v0_3.setOnClickListener(new ba(this, 2));
            }
        }
        this.c(this.b);
        return;
    }
}
