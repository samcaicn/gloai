package com.yunke.helper.ui.materialHome.newTask;
public final class TaskVisibilityActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityTaskVisibilityBinding a;
    private String b;
    private java.util.ArrayList c;

    static TaskVisibilityActivity()
    {
        return;
    }

    public TaskVisibilityActivity()
    {
        this.b = "";
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTaskVisibilityBinding J(com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity p0, java.util.ArrayList p1)
    {
        p0.c = p1;
        return;
    }

    protected void initView()
    {
        this.c = new java.util.ArrayList();
        this.b = com.yunke.login.l0.C().type;
        com.hjq.bar.TitleBar v0_2 = this.a;
        com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$initView$1 v1_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.clAll.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clLabel.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clPeople.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.cbAll.setChecked(1);
        com.hjq.bar.TitleBar v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.cbLabel.setChecked(0);
        com.hjq.bar.TitleBar v0_13 = this.a;
        if (v0_13 != null) {
            v1_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$initView$1(this));
        return;
    }

    public void onClick(android.view.View p7)
    {
        android.content.Intent v7_1;
        com.demon.core.DeMonActivityResult v0_0 = 0;
        if (p7 == null) {
            v7_1 = 0;
        } else {
            v7_1 = Integer.valueOf(p7.getId());
        }
        com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2 v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2 v1_3 = v1_1.clAll.getId();
        if ((v7_1 == null) || (v7_1.intValue() != v1_3)) {
            com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2 v1_5 = this.a;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2 v1_7 = v1_5.clLabel.getId();
            if ((v7_1 == null) || (v7_1.intValue() != v1_7)) {
                com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2 v1_10 = this.a;
                if (v1_10 != null) {
                    v0_0 = v1_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.demon.core.DeMonActivityResult v0_4 = v0_0.clPeople.getId();
                if ((v7_1 != null) && (v7_1.intValue() == v0_4)) {
                    android.content.Intent v7_17 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeActivity);
                    v7_17.putExtra("showUser", 1);
                    v7_17.putExtra("data", com.yunke.util.GsonUtils.a.d(this.c));
                    com.demon.core.DeMonActivityResult v0_9 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                    if (v0_9 != null) {
                        v0_9.c(v7_17, 0, new com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2(this));
                    }
                }
            } else {
                android.content.Intent v7_9 = this.a;
                if (v7_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_9 = 0;
                }
                v7_9.cbAll.setChecked(0);
                android.content.Intent v7_11 = this.a;
                if (v7_11 != null) {
                    v0_0 = v7_11;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.cbLabel.setChecked(1);
                android.content.Intent v7_14 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
                com.demon.core.DeMonActivityResult v0_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                if (v0_2 != null) {
                    v0_2.c(v7_14, 0, new com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$1());
                    return;
                }
            }
            return;
        } else {
            android.content.Intent v7_2 = this.a;
            if (v7_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_2 = 0;
            }
            v7_2.slLabel.setVisibility(8);
            android.content.Intent v7_4 = this.a;
            if (v7_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_4 = 0;
            }
            v7_4.cbAll.setChecked(1);
            android.content.Intent v7_6 = this.a;
            if (v7_6 != null) {
                v0_0 = v7_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.cbLabel.setChecked(0);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTaskVisibilityBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…@TaskVisibilityActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
