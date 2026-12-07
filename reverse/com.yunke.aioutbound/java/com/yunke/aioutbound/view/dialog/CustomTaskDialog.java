package com.yunke.aioutbound.view.dialog;
public final class CustomTaskDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int d;
    public fs0 a;
    public String b;
    public j41 c;

    public CustomTaskDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        super.a = fs0.a;
        super.b = "";
        return;
    }

    public final void c()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.layoutLoading;
            if (v0_3 != 0) {
                v0_3.setVisibility(8);
            }
        }
        android.widget.LinearLayout v2_1 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v2_1 != null) {
            android.widget.LinearLayout v2_2 = v2_1.layoutButtons;
            if (v2_2 != null) {
                v2_2.setVisibility(0);
            }
        }
        return;
    }

    public final void d()
    {
        com.yunke.lib_common.util.LogUtil.i("CustomTaskManager", "开始新的自定义任务");
        js0.b.setValue(ks0.b);
        js0.d.setValue(new cs0());
        js0.f.setValue(0);
        this.setWindow();
        return;
    }

    public final void e(fs0 p5)
    {
        this.a = p5;
        int v0_30 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_30 != 0) {
            int v0_40 = v0_30.layoutTaskInput;
            if (v0_40 != 0) {
                v0_40.setVisibility(8);
            }
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_6 = v0_2.layoutPromptPreview;
            if (v0_6 != 0) {
                v0_6.setVisibility(8);
            }
        }
        int v0_14 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_14 != 0) {
            int v0_20 = v0_14.layoutPhoneInput;
            if (v0_20 != 0) {
                v0_20.setVisibility(8);
            }
        }
        int v0_26 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_26 != 0) {
            int v0_29 = v0_26.layoutResult;
            if (v0_29 != 0) {
                v0_29.setVisibility(8);
            }
        }
        int v0_32 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_32 != 0) {
            int v0_33 = v0_32.layoutLoading;
            if (v0_33 != 0) {
                v0_33.setVisibility(8);
            }
        }
        int v0_35 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_35 != 0) {
            int v0_36 = v0_35.layoutButtons;
            if (v0_36 != 0) {
                v0_36.setVisibility(0);
            }
        }
        android.widget.TextView v5_44 = gs0.$EnumSwitchMapping$0[p5.ordinal()];
        if (v5_44 == 1) {
            android.widget.TextView v5_46 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
            if (v5_46 != null) {
                android.widget.TextView v5_47 = v5_46.tvTitle;
                if (v5_47 != null) {
                    v5_47.setText(this.getContext().getString(com.yunke.lib_common.R$string.custom_task_title));
                }
            }
            android.widget.TextView v5_49 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
            if (v5_49 != null) {
                android.widget.TextView v5_50 = v5_49.layoutTaskInput;
                if (v5_50 != null) {
                    v5_50.setVisibility(0);
                }
            }
            android.widget.TextView v5_52 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
            if (v5_52 != null) {
                android.widget.TextView v5_53 = v5_52.tvCancel;
                if (v5_53 != null) {
                    v5_53.setText(this.getContext().getString(com.yunke.lib_common.R$string.cancel));
                }
            }
            android.widget.TextView v5_55 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
            if (v5_55 != null) {
                android.widget.TextView v5_56 = v5_55.tvConfirm;
                if (v5_56 != null) {
                    v5_56.setText(this.getContext().getString(com.yunke.lib_common.R$string.confirm));
                }
            }
            String v4_10 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
            if (v4_10 != null) {
                String v4_11 = v4_10.tvAdvanced;
                if (v4_11 != null) {
                    v4_11.setVisibility(8);
                }
            }
        } else {
            if (v5_44 == 2) {
                android.widget.TextView v5_2 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                if (v5_2 != null) {
                    android.widget.TextView v5_3 = v5_2.tvTitle;
                    if (v5_3 != null) {
                        v5_3.setText(this.getContext().getString(com.yunke.lib_common.R$string.custom_task_edit_prompt));
                    }
                }
                android.widget.TextView v5_5 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                if (v5_5 != null) {
                    android.widget.TextView v5_6 = v5_5.layoutPromptPreview;
                    if (v5_6 != null) {
                        v5_6.setVisibility(0);
                    }
                }
                android.widget.TextView v5_8 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                if (v5_8 != null) {
                    android.widget.TextView v5_9 = v5_8.tvCancel;
                    if (v5_9 != null) {
                        v5_9.setText(this.getContext().getString(com.yunke.lib_common.R$string.cancel));
                    }
                }
                android.widget.TextView v5_11 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                if (v5_11 != null) {
                    android.widget.TextView v5_12 = v5_11.tvConfirm;
                    if (v5_12 != null) {
                        v5_12.setText(this.getContext().getString(com.yunke.lib_common.R$string.confirm));
                    }
                }
                String v4_2 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                if (v4_2 != null) {
                    String v4_3 = v4_2.tvAdvanced;
                    if (v4_3 != null) {
                        v4_3.setVisibility(8);
                        return;
                    }
                }
            } else {
                if (v5_44 == 3) {
                    android.widget.TextView v5_14 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                    if (v5_14 != null) {
                        android.widget.TextView v5_15 = v5_14.tvTitle;
                        if (v5_15 != null) {
                            v5_15.setText(this.getContext().getString(com.yunke.lib_common.R$string.custom_task_title));
                        }
                    }
                    android.widget.TextView v5_17 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                    if (v5_17 != null) {
                        android.widget.TextView v5_18 = v5_17.layoutPhoneInput;
                        if (v5_18 != null) {
                            v5_18.setVisibility(0);
                        }
                    }
                    android.widget.TextView v5_20 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                    if (v5_20 != null) {
                        android.widget.TextView v5_21 = v5_20.tvCancel;
                        if (v5_21 != null) {
                            v5_21.setText(this.getContext().getString(com.yunke.lib_common.R$string.cancel));
                        }
                    }
                    android.widget.TextView v5_23 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                    if (v5_23 != null) {
                        android.widget.TextView v5_24 = v5_23.tvConfirm;
                        if (v5_24 != null) {
                            v5_24.setText(this.getContext().getString(com.yunke.lib_common.R$string.custom_task_start_call));
                        }
                    }
                    android.widget.TextView v5_26 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                    if (v5_26 != null) {
                        android.widget.TextView v5_27 = v5_26.tvAdvanced;
                        if (v5_27 != null) {
                            v5_27.setVisibility(0);
                        }
                    }
                    android.widget.TextView v5_29 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                    if (v5_29 != null) {
                        android.widget.TextView v5_30 = v5_29.tvAdvanced;
                        if (v5_30 != null) {
                            v5_30.setText(this.getContext().getString(com.yunke.lib_common.R$string.custom_task_advanced));
                            return;
                        }
                    }
                } else {
                    if (v5_44 != 4) {
                        wq1.q();
                        return;
                    } else {
                        android.widget.TextView v5_32 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                        if (v5_32 != null) {
                            android.widget.TextView v5_33 = v5_32.tvTitle;
                            if (v5_33 != null) {
                                v5_33.setText(this.getContext().getString(com.yunke.lib_common.R$string.custom_task_result_title));
                            }
                        }
                        android.widget.TextView v5_35 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                        if (v5_35 != null) {
                            android.widget.TextView v5_36 = v5_35.layoutResult;
                            if (v5_36 != null) {
                                v5_36.setVisibility(0);
                            }
                        }
                        android.widget.TextView v5_38 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                        if (v5_38 != null) {
                            android.widget.TextView v5_39 = v5_38.tvCancel;
                            if (v5_39 != null) {
                                v5_39.setVisibility(8);
                            }
                        }
                        android.widget.TextView v5_41 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                        if (v5_41 != null) {
                            android.widget.TextView v5_42 = v5_41.tvConfirm;
                            if (v5_42 != null) {
                                v5_42.setText(this.getContext().getString(com.yunke.lib_common.R$string.confirm));
                            }
                        }
                        String v4_7 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
                        if (v4_7 != null) {
                            String v4_8 = v4_7.tvAdvanced;
                            if (v4_8 != null) {
                                v4_8.setVisibility(8);
                                return;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final void initData()
    {
        fs0 v0_4 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_4 != null) {
            fs0 v0_9 = v0_4.tvCancel;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new ds0(this, 0));
            }
        }
        fs0 v0_2 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_2 != null) {
            fs0 v0_3 = v0_2.tvAdvanced;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new ds0(this, 1));
            }
        }
        fs0 v0_6 = ((com.yunke.aioutbound.databinding.DialogCustomTaskBinding) this.getMViewBinding());
        if (v0_6 != null) {
            fs0 v0_7 = v0_6.tvConfirm;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new ds0(this, 2));
            }
        }
        this.e(fs0.a);
        return;
    }
}
