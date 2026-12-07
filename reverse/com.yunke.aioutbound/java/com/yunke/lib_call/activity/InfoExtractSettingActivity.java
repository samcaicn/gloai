package com.yunke.lib_call.activity;
public final class InfoExtractSettingActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    public static final synthetic int d;
    public final java.util.ArrayList a;
    public yt1 b;
    public boolean c;

    public InfoExtractSettingActivity()
    {
        this.a = new java.util.ArrayList();
        return;
    }

    public final void h()
    {
        this.c = 1;
        android.widget.LinearLayout v0_4 = this.a;
        v0_4.clear();
        v0_4.addAll(((java.util.Collection) g75.z()));
        int v1_3 = this.b;
        if (v1_3 != 0) {
            v1_3.notifyDataSetChanged();
        }
        this.c = 0;
        if (!v0_4.isEmpty()) {
            android.widget.LinearLayout v0_3 = ((com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding) this.viewBinding());
            if (v0_3 != null) {
                android.widget.LinearLayout v0_5 = v0_3.emptyLayout;
                if (v0_5 != null) {
                    v0_5.setVisibility(8);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding) this.viewBinding());
            if (v3_2 != null) {
                androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.recyclerView;
                if (v3_3 != null) {
                    v3_3.setVisibility(0);
                }
            }
        } else {
            android.widget.LinearLayout v0_7 = ((com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding) this.viewBinding());
            if (v0_7 != null) {
                android.widget.LinearLayout v0_8 = v0_7.emptyLayout;
                if (v0_8 != null) {
                    v0_8.setVisibility(0);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_5 = ((com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding) this.viewBinding());
            if (v3_5 != null) {
                androidx.recyclerview.widget.RecyclerView v3_6 = v3_5.recyclerView;
                if (v3_6 != null) {
                    v3_6.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    public final void i(st1 p15)
    {
        int v6;
        if (p15 == null) {
            v6 = 0;
        } else {
            v6 = 1;
        }
        String v13_0;
        oa v8 = new na(this.getContext()).create();
        android.view.WindowManager$LayoutParams v9 = 0;
        android.view.View v10 = android.view.LayoutInflater.from(this.getContext()).inflate(com.yunke.module_call.R$layout.dialog_edit_extract_field, 0);
        android.widget.EditText v3_3 = ((android.widget.EditText) v10.findViewById(com.yunke.module_call.R$id.etLabel));
        android.widget.EditText v4_2 = ((android.widget.EditText) v10.findViewById(com.yunke.module_call.R$id.etPrompt));
        com.yunke.lib_call.activity.InfoExtractSettingActivity v5_2 = ((android.widget.TextView) v10.findViewById(com.yunke.module_call.R$id.tvLabelCount));
        st1 v7_2 = ((android.widget.TextView) v10.findViewById(com.yunke.module_call.R$id.tvPromptCount));
        android.widget.TextView v11_2 = ((android.widget.TextView) v10.findViewById(com.yunke.module_call.R$id.tvCancel));
        android.widget.TextView v12_2 = ((android.widget.TextView) v10.findViewById(com.yunke.module_call.R$id.tvConfirm));
        if (v6 == 0) {
            v13_0 = com.yunke.lib_common.R$string.info_extract_add_field_title;
        } else {
            v13_0 = com.yunke.lib_common.R$string.info_extract_edit_field;
        }
        ((android.widget.TextView) v10.findViewById(com.yunke.module_call.R$id.tvTitle)).setText(this.getString(v13_0));
        if (v6 != 0) {
            int v2_6;
            if (p15 == null) {
                v2_6 = 0;
            } else {
                v2_6 = p15.b();
            }
            int v2_7;
            v3_3.setText(v2_6);
            if (p15 == null) {
                v2_7 = 0;
            } else {
                v2_7 = p15.c();
            }
            v4_2.setText(v2_7);
        }
        int v2_9 = new vt1(v5_2, v3_3, 0);
        int v0_6 = new vt1(v7_2, v4_2, 1);
        v2_9.invoke();
        v0_6.invoke();
        v3_3.addTextChangedListener(new a9(v2_9, 11));
        v4_2.addTextChangedListener(new a9(v0_6, 12));
        v11_2.setOnClickListener(new t01(v8, 8));
        v12_2.setOnClickListener(new wt1(v3_3, v4_2, this, v6, p15, v8));
        v8.setView(v10);
        v8.show();
        android.view.Window v14_1 = v8.getWindow();
        if (v14_1 != null) {
            v14_1.setBackgroundDrawableResource(17170445);
        }
        android.view.Window v14_2 = v8.getWindow();
        if (v14_2 != null) {
            android.view.WindowManager$LayoutParams v15_3 = v8.getWindow();
            if (v15_3 != null) {
                android.view.WindowManager$LayoutParams v15_1 = v15_3.getAttributes();
                if (v15_1 != null) {
                    v15_1.width = ((com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext()) * 300) / 375);
                    v9 = v15_1;
                }
            }
            v14_2.setAttributes(v9);
        }
        return;
    }

    public final void initData()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            yt1 v1_7 = this.getString(com.yunke.lib_common.R$string.info_extract_title);
            v1_7.getClass();
            v0_0.setTitleText(v1_7);
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = this.getToolBarView();
        if (v0_9 != null) {
            v0_9.setMenuLayoutVisibility(8);
        }
        this.b = new yt1(this.a, new qh(this, 15), new tt1(this, 0), new tt1(this, 1));
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.recyclerView;
            if (v0_5 != null) {
                v0_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = ((com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.recyclerView;
            if (v0_8 != null) {
                v0_8.setAdapter(this.b);
            }
        }
        this.h();
        return;
    }

    public final boolean isDefaultTitle()
    {
        return 1;
    }

    public final void setListener()
    {
        int v1_2;
        int v1_1 = ((com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvAdd;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_2, new f(this, 28));
        return;
    }
}
