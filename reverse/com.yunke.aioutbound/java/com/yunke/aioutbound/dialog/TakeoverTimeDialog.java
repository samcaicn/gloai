package com.yunke.aioutbound.dialog;
public final class TakeoverTimeDialog extends com.yunke.module_base.view.dialog.BaseDialog implements com.yunke.lib_common.listener.OnItemClickListener {
    public static final synthetic int i;
    public final kotlin.jvm.functions.Function0 a;
    public com.yunke.aioutbound.dialog.TakeoverTimeAdapter b;
    public final java.util.ArrayList c;
    public final String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    public TakeoverTimeDialog(android.content.Context p2, kotlin.jvm.functions.Function0 p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2, com.yunke.module_base.R$style.FullScreenDialogTheme);
        super.a = p3;
        super.c = new java.util.ArrayList();
        super.d = "HH:mm";
        return;
    }

    public final void c(boolean p6)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_5 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_13 = v0_5.mSwitch;
            if (v0_13 != null) {
                v0_13.setClickable((p6 ^ 1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_1 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_1.mSwitch;
            if (v0_2 != null) {
                v0_2.setEnabled((p6 ^ 1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_6 = v0_4.mSwitch;
            if (v0_6 != null) {
                v0_6.setFocusable((p6 ^ 1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_8 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_9 = v0_8.addTime;
            if (v0_9 != null) {
                v0_9.setFocusable((p6 ^ 1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_11 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_11 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_12 = v0_11.addTime;
            if (v0_12 != null) {
                v0_12.setClickable((p6 ^ 1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_15 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_15 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_16 = v0_15.addTime;
            if (v0_16 != null) {
                v0_16.setEnabled((p6 ^ 1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_18 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_18 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_19 = v0_18.rvLayout;
            if (v0_19 != null) {
                int v1_0 = 0;
                if (p6 != 0) {
                    int v6_16 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v6_16 != 0) {
                        int v6_17 = v6_16.mSwitch;
                        if (v6_17 != 0) {
                            v6_17.setAlpha(1056964608);
                        }
                    }
                    int v6_19 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v6_19 != 0) {
                        int v6_20 = v6_19.addTime;
                        if (v6_20 != 0) {
                            v6_20.setBackground(this.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_bt_stork_n));
                        }
                    }
                    int v6_22 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v6_22 != 0) {
                        int v6_23 = v6_22.addTime;
                        if (v6_23 != 0) {
                            v6_23.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_text_sub_color));
                        }
                    }
                    int v6_24 = this.b;
                    if (v6_24 != 0) {
                        int v6_25 = v6_24.getList();
                        if (v6_25 != 0) {
                            v6_25.removeIf(new oh4(new m63(14)));
                        }
                    }
                    int v6_26 = this.b;
                    if (v6_26 != 0) {
                        v6_26.notifyDataSetChanged();
                    }
                    android.widget.LinearLayout v5_2 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v5_2 != null) {
                        android.widget.LinearLayout v5_3 = v5_2.nullLayout;
                        if (v5_3 != null) {
                            v5_3.setVisibility(0);
                        }
                    }
                    v1_0 = 4;
                } else {
                    int v6_2 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v6_2 != 0) {
                        int v6_3 = v6_2.addTime;
                        if (v6_3 != 0) {
                            v6_3.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                        }
                    }
                    int v6_5 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v6_5 != 0) {
                        int v6_6 = v6_5.addTime;
                        if (v6_6 != 0) {
                            v6_6.setBackground(this.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_bt_stork));
                        }
                    }
                    int v6_7 = this.b;
                    if (v6_7 != 0) {
                        int v6_8 = v6_7.getList();
                        if ((v6_8 != 0) && (v6_8.isEmpty() == 1)) {
                            int v6_10 = this.b;
                            if (v6_10 != 0) {
                                v6_10.addData(new com.yunke.module_api.bean.TakeoverPeriodBean(new java.util.ArrayList(), "", ""));
                            }
                        }
                    }
                    int v6_12 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v6_12 != 0) {
                        int v6_13 = v6_12.mSwitch;
                        if (v6_13 != 0) {
                            v6_13.setAlpha(1065353216);
                        }
                    }
                    android.widget.LinearLayout v5_5 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
                    if (v5_5 != null) {
                        android.widget.LinearLayout v5_6 = v5_5.nullLayout;
                        if (v5_6 != null) {
                            v5_6.setVisibility(8);
                        }
                    }
                }
                v0_19.setVisibility(v1_0);
            }
        }
        return;
    }

    public final boolean d()
    {
        CharSequence v0_3;
        CharSequence v0_1 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_1 == null) {
            v0_3 = 0;
        } else {
            CharSequence v0_2 = v0_1.tvTitle;
            if (v0_2 == null) {
            } else {
                v0_3 = v0_2.getText();
            }
        }
        return kotlin.jvm.internal.Intrinsics.areEqual(v0_3, this.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_out_time));
    }

    public final void e()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new ph4(this));
        return;
    }

    public final void f(String p4, com.yunke.module_api.bean.TakeoverPeriodBean p5, int p6)
    {
        qh4 v1_2 = this.getContext();
        v1_2.getClass();
        com.yunke.aioutbound.dialog.TimePeriodWheelDialog v0_1 = new com.yunke.aioutbound.dialog.TimePeriodWheelDialog(v1_2);
        v0_1.c();
        v0_1.e(p4);
        qh4 v1_3 = this.c;
        v0_1.d(v1_3, (v1_3.size() / 3));
        v0_1.b = new qh4(p4, this, p5, p6);
        return;
    }

    public final void g(String p4)
    {
        p4.getClass();
        java.util.ArrayList v0_8 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_8 != null) {
            java.util.ArrayList v0_12 = v0_8.tvTitle;
            if (v0_12 != null) {
                v0_12.setText(p4);
            }
        }
        java.util.ArrayList v4_15 = com.yunke.module_api.bean.CallTypeEnum.CALL_IN;
        this.h = tm2.n(v4_15.getType()).getTakeoverEnabled();
        java.util.ArrayList v0_6 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
        this.g = tm2.n(v0_6.getType()).getTakeoverEnabled();
        this.e = tm2.n(v0_6.getType()).getHolidayFilter();
        this.f = tm2.n(v4_15.getType()).getHolidayFilter();
        int v2 = 1;
        if (!this.d()) {
            java.util.ArrayList v0_10 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
            if (v0_10 != null) {
                java.util.ArrayList v0_11 = v0_10.mSwitch;
                if (v0_11 != null) {
                    v0_11.setChecked(this.f);
                }
            }
            java.util.ArrayList v0_14 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
            if (v0_14 != null) {
                java.util.ArrayList v0_15 = v0_14.mOverSwitch;
                if (v0_15 != null) {
                    v0_15.setChecked(this.h);
                }
            }
            java.util.ArrayList v0_18 = tm2.n(v4_15.getType()).getTakeoverPeriod();
            if ((v0_18 != null) && ((v0_18.isEmpty() ^ v2) == v2)) {
                java.util.ArrayList v0_21 = this.b;
                if (v0_21 != null) {
                    java.util.ArrayList v4_10 = tm2.n(v4_15.getType()).getTakeoverPeriod();
                    v4_10.getClass();
                    v0_21.setList(v4_10);
                }
            }
            this.c(this.h);
            return;
        } else {
            java.util.ArrayList v4_13 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
            if (v4_13 != null) {
                java.util.ArrayList v4_14 = v4_13.mSwitch;
                if (v4_14 != null) {
                    v4_14.setChecked(this.e);
                }
            }
            java.util.ArrayList v4_17 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
            if (v4_17 != null) {
                java.util.ArrayList v4_18 = v4_17.mOverSwitch;
                if (v4_18 != null) {
                    v4_18.setChecked(this.g);
                }
            }
            java.util.ArrayList v4_3 = tm2.n(v0_6.getType()).getTakeoverPeriod();
            if ((v4_3 != null) && ((v4_3.isEmpty() ^ v2) == 1)) {
                java.util.ArrayList v4_6 = this.b;
                if (v4_6 != null) {
                    java.util.ArrayList v0_3 = tm2.n(v0_6.getType()).getTakeoverPeriod();
                    v0_3.getClass();
                    v4_6.setList(v0_3);
                }
            }
            this.c(this.g);
            return;
        }
    }

    public final void initData()
    {
        mh4 v2_0;
        android.widget.Switch v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        nh4 v1_5 = this.getContext();
        v1_5.getClass();
        mh4 v2_6 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v2_6 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_6.contentLayout;
        }
        v0_1.startAnimation(v1_5, v2_0, com.yunke.module_base.R$anim.view_in_from_down, 0);
        android.widget.Switch v0_7 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_7 != null) {
            android.widget.Switch v0_8 = v0_7.contentLayout;
            if (v0_8 != null) {
                v0_8.setOnClickListener(new u2(28));
            }
        }
        android.widget.Switch v0_10 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_10 != null) {
            android.widget.Switch v0_11 = v0_10.getRoot();
            if (v0_11 != null) {
                v0_11.setOnClickListener(new mh4(this, 0));
            }
        }
        android.widget.Switch v0_13 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_13 != null) {
            android.widget.Switch v0_14 = v0_13.addTime;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new mh4(this, 1));
            }
        }
        android.widget.Switch v0_16 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_16 != null) {
            android.widget.Switch v0_17 = v0_16.tvConfirm;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new mh4(this, 2));
            }
        }
        android.widget.Switch v0_19 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_19 != null) {
            android.widget.Switch v0_20 = v0_19.tvHolidays;
            if (v0_20 != null) {
                v0_20.setOnClickListener(new mh4(this, 3));
            }
        }
        this.b = new com.yunke.aioutbound.dialog.TakeoverTimeAdapter(this);
        android.widget.Switch v0_24 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        nh4 v3_11 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v3_11 != null) {
            nh4 v3_12 = v3_11.recyclerView;
            if (v3_12 != null) {
                ee.x(v0_24, 0, v0_24, 0, v3_12);
            }
        }
        android.widget.Switch v0_26 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_26 != null) {
            android.widget.Switch v0_27 = v0_26.recyclerView;
            if (v0_27 != null) {
                v0_27.setAdapter(this.b);
            }
        }
        android.widget.Switch v0_5 = "00:00";
        nh4 v3_2 = 0;
        while(true) {
            String v5_1 = this.c;
            if (v3_2 >= 96) {
                break;
            }
            v5_1.add(v0_5);
            v0_5 = com.yunke.lib_common.util.DateUtil.INSTANCE.getNextTimeInterval(this.d, v0_5, 15);
            v3_2++;
        }
        v5_1.add("23:59");
        android.widget.Switch v0_30 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_30 != null) {
            android.widget.Switch v0_31 = v0_30.mSwitch;
            if (v0_31 != null) {
                v0_31.setOnCheckedChangeListener(new nh4(this, 0));
            }
        }
        android.widget.Switch v0_3 = ((com.yunke.aioutbound.databinding.DialogTakeoverTimeBinding) this.getMViewBinding());
        if (v0_3 != null) {
            android.widget.Switch v0_4 = v0_3.mOverSwitch;
            if (v0_4 != null) {
                v0_4.setOnCheckedChangeListener(new nh4(this, 1));
            }
        }
        return;
    }

    public final void onItemClick(android.view.View p8, int p9, Object p10)
    {
        p8.getClass();
        ((com.yunke.module_api.bean.TakeoverPeriodBean) p10).getClass();
        com.yunke.aioutbound.dialog.DateWeekDialog v8_3 = p8.getId();
        if (v8_3 != jo3.tvStartTime) {
            if (v8_3 != jo3.tvEndTime) {
                if (v8_3 != jo3.tvWeek) {
                    if (v8_3 == jo3.ibClose) {
                        com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v7_1 = this.b;
                        if (v7_1 != null) {
                            v7_1.removeData(((com.yunke.module_api.bean.TakeoverPeriodBean) p10));
                        }
                    }
                } else {
                    java.util.ArrayList v0_0 = this.getContext();
                    v0_0.getClass();
                    com.yunke.aioutbound.dialog.DateWeekDialog v8_2 = new com.yunke.aioutbound.dialog.DateWeekDialog(v0_0, new yq0(p9, 7, ((com.yunke.module_api.bean.TakeoverPeriodBean) p10), this));
                    v8_2.show();
                    com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v7_3 = com.yunke.lib_common.util.DateUtil.INSTANCE.getMWeekList();
                    int v9_2 = ((com.yunke.module_api.bean.TakeoverPeriodBean) p10).getWeekdays();
                    v7_3.getClass();
                    v9_2.getClass();
                    java.util.ArrayList v10_2 = v7_3.size();
                    java.util.ArrayList v0_2 = new StringBuilder("setList=");
                    v0_2.append(v10_2);
                    com.yunke.lib_common.util.LogUtil.i("setListTEst", v0_2.toString());
                    java.util.ArrayList v10_5 = new java.util.ArrayList();
                    java.util.ArrayList v0_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v7_3));
                    int v1_4 = v7_3.size();
                    int v2_1 = 0;
                    int v3 = 0;
                    while (v3 < v1_4) {
                        String v4_0 = v7_3.get(v3);
                        v3++;
                        int v5 = (v2_1 + 1);
                        if (v2_1 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        v0_5.add(Boolean.valueOf(v10_5.add(new com.yunke.aioutbound.bean.TagFilterBean(((String) v4_0), v9_2.contains(Integer.valueOf(v2_1))))));
                        v2_1 = v5;
                    }
                    com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v7_4 = v8_2.b;
                    if (v7_4 != null) {
                        v7_4.setList(v10_5);
                        return;
                    }
                }
                return;
            } else {
                com.yunke.aioutbound.dialog.DateWeekDialog v8_5 = this.getContext().getString(com.yunke.lib_common.R$string.end_time);
                v8_5.getClass();
                this.f(v8_5, ((com.yunke.module_api.bean.TakeoverPeriodBean) p10), p9);
                return;
            }
        } else {
            com.yunke.aioutbound.dialog.DateWeekDialog v8_7 = this.getContext().getString(com.yunke.lib_common.R$string.start_time);
            v8_7.getClass();
            this.f(v8_7, ((com.yunke.module_api.bean.TakeoverPeriodBean) p10), p9);
            return;
        }
    }
}
