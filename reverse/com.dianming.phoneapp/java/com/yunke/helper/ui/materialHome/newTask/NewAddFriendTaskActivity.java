package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddFriendTaskActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding a;
    private java.util.ArrayList b;
    private String c;

    static NewAddFriendTaskActivity()
    {
        return;
    }

    public NewAddFriendTaskActivity()
    {
        this.c = com.yunke.login.l0.C().userType;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity p0, android.widget.TextView p1, java.util.Date p2, android.view.View p3)
    {
        com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity.T(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding K(com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.ArrayList L(com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void M(com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity p0, java.util.ArrayList p1)
    {
        p0.b = p1;
        return;
    }

    private final String O(java.util.Date p3)
    {
        String v3_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(date)");
        return v3_1;
    }

    private final String R(java.util.Date p3)
    {
        String v3_1 = new java.text.SimpleDateFormat("HH:mm:ss").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(date)");
        return v3_1;
    }

    private final void S(android.widget.TextView p5, boolean p6)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.set(2030, 0, 1);
        java.util.Calendar v1_1 = java.util.Calendar.getInstance();
        if (p6 != null) {
            v1_1.add(5, 3);
        }
        boolean[] v6_2 = new boolean[6];
        v6_2 = {1, 1, 1, 1, 1, 0};
        new m.b(this, new com.yunke.helper.ui.materialHome.newTask.c(this, p5)).G("请选择时间").E(-16777216).x(this.getResources().getColor(2131099999)).h(this.getResources().getColor(2131100620)).H(v6_2).k(v1_1).v(v1_1, v0).b().x();
        return;
    }

    private static final void T(com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity p1, android.widget.TextView p2, java.util.Date p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "date");
        String v1_1 = p1.O(p3);
        String v4_1 = new StringBuilder();
        v4_1.append("_---time---");
        v4_1.append(v1_1);
        com.yunke.util.LogUtils.a.c(v4_1.toString());
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            p2.setText(v1_1);
        }
        return;
    }

    public final void N()
    {
        retrofit2.Call v0_0 = this.a;
        com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$addTask$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_0.editPhone.getText())) {
            retrofit2.Call v0_2 = this.P();
            if ((kotlin.jvm.internal.Intrinsics.areEqual(this.c, "0")) || (!v0_2.isEmpty())) {
                com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding v3_8 = this.a;
                if (v3_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_8 = 0;
                }
                if (!android.text.TextUtils.isEmpty(v3_8.tvStart.getText().toString())) {
                    com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding v3_13 = this.a;
                    if (v3_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_13 = 0;
                    }
                    if (!android.text.TextUtils.isEmpty(v3_13.tvEnd.getText().toString())) {
                        com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding v3_19 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
                        com.yunke.common.net.request.TaskAddSnsNewsBody v5_1 = new com.yunke.common.net.request.TaskAddSnsNewsBody();
                        v5_1.setTaskType(3);
                        com.yunke.common.net.request.AddFriendTaskInfoBody v6_2 = new StringBuilder();
                        v6_2.append("任务");
                        v6_2.append(v3_19);
                        v5_1.setTaskName(v6_2.toString());
                        com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding v3_21 = this.a;
                        if (v3_21 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_21 = 0;
                        }
                        v5_1.setStartTime(v3_21.tvStart.getText().toString());
                        com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding v3_25 = this.a;
                        if (v3_25 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_25 = 0;
                        }
                        v5_1.setEndTime(v3_25.tvEnd.getText().toString());
                        v5_1.setAddType(1);
                        com.yunke.common.net.request.AddFriendTaskInfoBody v6_4 = new com.yunke.common.net.request.AddFriendTaskInfoBody();
                        v6_4.setFriendKey(this.Q());
                        String v7_6 = this.a;
                        if (v7_6 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v7_6 = 0;
                        }
                        v6_4.setMessage(v7_6.editMessage.getText().toString());
                        String v7_0 = this.a;
                        if (v7_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v7_0 = 0;
                        }
                        v6_4.setRemark(kotlin.text.StringsKt.replace$default(v7_0.editRemark.getText().toString(), "，", ",", 0, 4, 0));
                        v5_1.setTask(v6_4);
                        v5_1.setCompulsory("0");
                        v5_1.setWhoExecute("0");
                        v5_1.setTaskTypeQ("1");
                        v5_1.setIsCondition("1");
                        v5_1.setSearchType(1);
                        v5_1.setAddScene("APP");
                        com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding v3_1 = this.a;
                        if (v3_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_1 = 0;
                        }
                        v5_1.setCoverPhone(v3_1.coverRadio.isChecked());
                        com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding v3_4 = this.a;
                        if (v3_4 != null) {
                            v1_0 = v3_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v5_1.setCondition(v1_0.editLabel.getText().toString());
                        if (v0_2.size() > 0) {
                            v5_1.setDoMansElement(v0_2);
                        }
                        com.yunke.common.net.d.D().d(v5_1).enqueue(new com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$addTask$1(this));
                        return;
                    } else {
                        com.yunke.helper.util.f.a("请设置任务截止时间");
                        return;
                    }
                } else {
                    com.yunke.helper.util.f.a("请设置任务通知时间");
                    return;
                }
            } else {
                com.yunke.helper.util.f.a("执行人员不能为空");
                return;
            }
        } else {
            com.yunke.helper.util.f.a("请输入手机号!");
            return;
        }
    }

    public final java.util.ArrayList P()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_0 = this.b;
        if (v1_0 != null) {
            java.util.Iterator v1_1 = v1_0.iterator();
            while (v1_1.hasNext()) {
                boolean v2_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v1_1.next());
                com.yunke.common.net.request.DoMansElementBody v3_1 = new com.yunke.common.net.request.DoMansElementBody();
                v3_1.setId(v2_1.getId());
                v3_1.setPid(v2_1.getPid());
                v3_1.setName(v2_1.getName());
                v3_1.setDept(v2_1.isDept());
                v0_1.add(v3_1);
            }
        }
        return v0_1;
    }

    public final String Q()
    {
        String v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(v0_0.editPhone.getText().toString(), ",", "\n", 0, 4, 0), "，", "\n", 0, 4, 0);
    }

    protected void initView()
    {
        this.b = new java.util.ArrayList();
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.a;
        int v1_0 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.radio.setChecked(1);
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.clCover.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clNotCover.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clStart.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.clEnd.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.clPersonnel.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvBtn.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$initView$1(this));
        boolean v4_1 = kotlin.jvm.internal.Intrinsics.areEqual(this.c, "0");
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("---userType--");
        v6_1.append(com.yunke.login.l0.C().userType);
        v6_1.append("-----");
        v6_1.append(v4_1);
        com.yunke.util.LogUtils.a.c(v6_1.toString());
        androidx.constraintlayout.widget.ConstraintLayout v0_18 = this.a;
        if (v0_18 != null) {
            v1_0 = v0_18;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_3;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, "0")) {
            v1_3 = 0;
        } else {
            v1_3 = 8;
        }
        v1_0.clPersonnel.setVisibility(v1_3);
        return;
    }

    public void onClick(android.view.View p7)
    {
        int v7_7;
        String v0_0 = 0;
        if (p7 == 0) {
            v7_7 = 0;
        } else {
            v7_7 = Integer.valueOf(p7.getId());
        }
        com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_8 = v1_1.clCover.getId();
        if ((v7_7 == 0) || (v7_7.intValue() != v1_8)) {
            com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_15 = this.a;
            if (v1_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_15 = 0;
            }
            com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_17 = v1_15.clNotCover.getId();
            if ((v7_7 == 0) || (v7_7.intValue() != v1_17)) {
                com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_19 = this.a;
                if (v1_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_19 = 0;
                }
                com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_21 = v1_19.clStart.getId();
                if ((v7_7 == 0) || (v7_7.intValue() != v1_21)) {
                    com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_0 = this.a;
                    if (v1_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_0 = 0;
                    }
                    com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_3 = v1_0.clEnd.getId();
                    if ((v7_7 == 0) || (v7_7.intValue() != v1_3)) {
                        com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_5 = this.a;
                        if (v1_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_5 = 0;
                        }
                        com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_7 = v1_5.clPersonnel.getId();
                        if ((v7_7 == 0) || (v7_7.intValue() != v1_7)) {
                            com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 v1_13 = this.a;
                            if (v1_13 != null) {
                                v0_0 = v1_13;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            String v0_11 = v0_0.tvBtn.getId();
                            if ((v7_7 != 0) && (v7_7.intValue() == v0_11)) {
                                this.N();
                            }
                        } else {
                            int v7_5 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
                            v7_5.putExtra("showUser", 1);
                            String v0_5 = this.b;
                            if ((v0_5 != null) && (!v0_5.isEmpty())) {
                                v7_5.putExtra("data", com.yunke.util.GsonUtils.a.d(this.b));
                            }
                            String v0_9 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                            if (v0_9 != null) {
                                v0_9.c(v7_5, 0, new com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1(this));
                                return;
                            }
                        }
                        return;
                    } else {
                        int v7_2 = this.a;
                        if (v7_2 != 0) {
                            v0_0 = v7_2;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        int v7_3 = v0_0.tvEnd;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "binding.tvEnd");
                        this.S(v7_3, 1);
                        return;
                    }
                } else {
                    int v7_27 = this.a;
                    if (v7_27 != 0) {
                        v0_0 = v7_27;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    int v7_1 = v0_0.tvStart;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "binding.tvStart");
                    this.S(v7_1, 0);
                    return;
                }
            } else {
                com.yunke.util.LogUtils.a.c("-------binding.clNotCover.id");
                int v7_19 = this.a;
                if (v7_19 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_19 = 0;
                }
                v7_19.radio.setChecked(1);
                int v7_21 = this.a;
                if (v7_21 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_21 = 0;
                }
                v7_21.tvCover.setSelected(0);
                int v7_23 = this.a;
                if (v7_23 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_23 = 0;
                }
                v7_23.tvNotCover.setSelected(1);
                int v7_25 = this.a;
                if (v7_25 != 0) {
                    v0_0 = v7_25;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.coverRadio.setChecked(0);
                return;
            }
        } else {
            com.yunke.util.LogUtils.a.c("-------binding.clCover.id");
            int v7_9 = this.a;
            if (v7_9 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_9 = 0;
            }
            v7_9.coverRadio.setChecked(1);
            int v7_11 = this.a;
            if (v7_11 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_11 = 0;
            }
            v7_11.radio.setChecked(0);
            int v7_13 = this.a;
            if (v7_13 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_13 = 0;
            }
            v7_13.tvCover.setSelected(1);
            int v7_16 = this.a;
            if (v7_16 != 0) {
                v0_0 = v7_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.tvNotCover.setSelected(0);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityNewAddFriendTaskBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ewAddFriendTaskActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
