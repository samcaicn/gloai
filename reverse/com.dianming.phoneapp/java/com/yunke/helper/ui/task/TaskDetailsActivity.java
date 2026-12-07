package com.yunke.helper.ui.task;
public final class TaskDetailsActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int j = 8;
    private com.yunke.common.net.entity.TaskEntity a;
    private String b;
    private com.yunke.helper.ui.task.adapter.TaskDetailsAdapter c;
    private com.yunke.helper.ui.task.view.TaskDetailsHeaderView d;
    private int e;
    private final int f;
    private com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding g;
    private com.chad.library.adapter.base.listener.OnLoadMoreListener h;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener i;

    static TaskDetailsActivity()
    {
        return;
    }

    public TaskDetailsActivity()
    {
        this.e = 1;
        this.f = 10;
        this.h = new com.yunke.helper.ui.task.h(this);
        this.i = new com.yunke.helper.ui.task.i(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        com.yunke.helper.ui.task.TaskDetailsActivity.f0(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.task.TaskDetailsActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.task.TaskDetailsActivity.h0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.task.TaskDetailsActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.task.TaskDetailsActivity.e0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void M()
    {
        com.yunke.helper.ui.task.TaskDetailsActivity.i0();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding N(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.common.net.entity.TaskEntity O(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.task.view.TaskDetailsHeaderView P(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.task.adapter.TaskDetailsAdapter Q(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        return p0.c;
    }

    public static final synthetic int R(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        return p0.e;
    }

    public static final synthetic int S(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        return p0.f;
    }

    public static final synthetic void T(com.yunke.helper.ui.task.TaskDetailsActivity p0, String p1)
    {
        p0.b0(p1);
        return;
    }

    public static final synthetic String U(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void V(com.yunke.helper.ui.task.TaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.a = p1;
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.task.TaskDetailsActivity p0)
    {
        p0.j0();
        return;
    }

    private final byte[] X(android.graphics.Bitmap p5)
    {
        java.io.ByteArrayOutputStream v0_0 = 0;
        int v1 = 100;
        while (v1 > 10) {
            v0_0 = new java.io.ByteArrayOutputStream();
            p5.compress(android.graphics.Bitmap$CompressFormat.JPEG, v1, v0_0);
            v1 -= 10;
            if (v0_0.size() < 32768) {
                break;
            }
        }
        p5.recycle();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        return v0_0.toByteArray();
    }

    private final String Y(String p4)
    {
        long v0 = System.currentTimeMillis();
        if (p4 != null) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(p4);
            v2_1.append(v0);
            return v2_1.toString();
        } else {
            return String.valueOf(v0);
        }
    }

    private final void b0(String p3)
    {
        com.yunke.common.net.d.witchNewWxz().D2(new com.yunke.common.net.request.probe.ReadInfoBody().setActicleId(p3).setPageNum(this.e).setPageSize(this.f)).enqueue(new com.yunke.helper.ui.task.TaskDetailsActivity$getReadInfo$1(this));
        return;
    }

    private final void c0()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.task.adapter.TaskDetailsAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.c;
        com.yunke.helper.ui.task.adapter.TaskDetailsAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.getLoadMoreModule().setAutoLoadMore(1);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.c;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.setOnItemChildClickListener(this.i);
        androidx.recyclerview.widget.RecyclerView v0_6 = this.c;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
        androidx.recyclerview.widget.RecyclerView v0_8 = this.c;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.addChildClickViewIds(new int[] {2131365176}));
        androidx.recyclerview.widget.RecyclerView v0_9 = this.g;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.rvTaskDetails.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_11 = this.g;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_12 = v0_11.rvTaskDetails;
        com.yunke.helper.ui.task.adapter.TaskDetailsAdapter v1_4 = this.c;
        if (v1_4 != null) {
            v3 = v1_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_12.setAdapter(v3);
        return;
    }

    private final void d0()
    {
        android.view.Window v0_0 = this.g;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131099745));
        android.view.Window v0_1 = this.g;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.setLeftIvResId(2131231967);
        android.view.Window v0_3 = this.g;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.a(this, "任务详情");
        android.view.Window v0_5 = this.g;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131099745));
        return;
    }

    private static final void e0(com.yunke.helper.ui.task.TaskDetailsActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (p3.getId() == 2131365176) {
            String v2_1 = p1.c;
            com.yunke.helper.ui.task.adapter.TaskDetailsAdapter v3_1 = 0;
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_1 = 0;
            }
            if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.TaskReadInfoEntity) v2_1.getData().get(p4)).getName())) {
                String v2_7 = p1.c;
                if (v2_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_7 = 0;
                }
                ((com.yunke.common.net.entity.TaskReadInfoEntity) v2_7.getData().get(p4)).getName();
                String v2_11 = p1.c;
                if (v2_11 != null) {
                    v3_1 = v2_11;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                com.yunke.helper.task.m4.p4(p1, ((com.yunke.common.net.entity.TaskReadInfoEntity) v3_1.getData().get(p4)).getName());
            }
        }
        return;
    }

    private static final void f0(com.yunke.helper.ui.task.TaskDetailsActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.e = (p2.e + 1);
        String v0_3 = p2.a;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        String v0_4 = v0_3.getExpandItem2();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "entity!!.getExpandItem2()");
        p2.b0(v0_4);
        return;
    }

    private final void g0()
    {
        com.yunke.view.TitlebarUI v0_0 = this.g;
        com.yunke.helper.ui.task.TaskDetailsActivity$setListener$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTaskStart.setOnClickListener(new com.yunke.helper.ui.task.g(this));
        com.yunke.view.TitlebarUI v0_1 = this.g;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.task.TaskDetailsActivity$setListener$2(this));
        return;
    }

    private static final void h0(com.yunke.helper.ui.task.TaskDetailsActivity p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.common.net.entity.TaskEntity v2_1 = p6.a;
            if (v2_1 != null) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getTaskType(), "11")) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getTaskType(), "3")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getTaskTypeQ(), "1")) || (!com.yunke.common.utils.b0.b("key_task_add_friend_interval_setting", 1)))) {
                        com.hjq.permissions.g0.a0(p6).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.task.TaskDetailsActivity$setListener$1$2$3(p6, v2_1));
                    } else {
                        com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog v7_12 = Boolean.FALSE;
                        new com.lxj.xpopup.XPopup$Builder(p6).M(v7_12).N(v7_12).H(0).r(new com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog(p6).a0(new com.yunke.helper.ui.task.TaskDetailsActivity$setListener$1$2$2(p6, v2_1))).P();
                        return;
                    }
                } else {
                    com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog v7_18 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_18);
                    if (v7_18.j()) {
                        com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, p6, v2_1, 0, 4, 0);
                        p6.finish();
                        return;
                    } else {
                        com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog v7_21 = new android.content.Intent(p6, com.yunke.rpa.capture.ScreenCaptureRequestActivity);
                        boolean v1_4 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p6);
                        if (v1_4) {
                            v1_4.c(v7_21, 0, new com.yunke.helper.ui.task.TaskDetailsActivity$setListener$lambda$3$lambda$2$$inlined$forActivityResult$default$1(p6, v2_1));
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            com.yunke.helper.ui.task.TaskDetailsActivity$setListener$1$2$2 v0_8 = com.blankj.utilcode.util.h.l();
            boolean v1_6 = new StringBuilder();
            v1_6.append("\n     到【设置>辅助功能>无障碍>");
            v1_6.append(v0_8);
            v1_6.append("辅助服务】去开启辅助功能服务。\n     如果已开启，请重启手机重试。\n     ");
            new com.yunke.view.dialog.SelectOpenServiceDialog(p6, "开启辅助服务", kotlin.text.StringsKt.trimIndent(v1_6.toString()), "去开启").e(new com.yunke.helper.ui.task.f()).show();
            return;
        }
    }

    private static final void i0()
    {
        com.yunke.helper.accessibility.n.I0(com.yunke.common.utils.a.d());
        return;
    }

    private final void j0()
    {
        android.widget.TextView v0_47;
        android.widget.TextView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            v0_47 = 0;
        } else {
            v0_47 = v0_0.getTaskStatus();
        }
        if (!android.text.TextUtils.isEmpty(v0_47)) {
            android.widget.TextView v0_66 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_66);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_66.getTaskStatus(), "6")) {
                android.widget.TextView v0_42 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_42);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_42.getTaskStatus(), "3")) {
                    android.widget.TextView v0_46 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_46);
                    if (android.text.TextUtils.isEmpty(v0_46.getDoStatus())) {
                        android.widget.TextView v0_50 = this.g;
                        if (v0_50 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_50 = 0;
                        }
                        v0_50.ivTaskStatus.setImageResource(2131231995);
                        android.widget.TextView v0_52 = this.g;
                        if (v0_52 != null) {
                            v1_0 = v0_52;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1_0.tvTaskStatus.setText("未执行");
                    } else {
                        android.widget.TextView v0_54 = this.a;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_54);
                        android.widget.TextView v0_55 = v0_54.getDoStatus();
                        if (v0_55 != null) {
                            int v8 = v0_55.hashCode();
                            if (v8 == 49) {
                                if (v0_55.equals("1")) {
                                    android.widget.TextView v0_57 = this.g;
                                    if (v0_57 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_57 = 0;
                                    }
                                    v0_57.ivTaskStatus.setImageResource(2131231995);
                                    android.widget.TextView v0_60 = this.g;
                                    if (v0_60 != null) {
                                        v1_0 = v0_60;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v1_0.tvTaskStatus.setText("未执行");
                                    return;
                                }
                            } else {
                                if (v8 == 51) {
                                    if (v0_55.equals("3")) {
                                        android.widget.TextView v0_63 = this.g;
                                        if (v0_63 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v0_63 = 0;
                                        }
                                        v0_63.ivTaskStatus.setImageResource(2131231961);
                                        android.widget.TextView v0_65 = this.g;
                                        if (v0_65 != null) {
                                            v1_0 = v0_65;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v1_0.tvTaskStatus.setText("已完成");
                                        return;
                                    }
                                } else {
                                    if ((v8 == 1444) && (v0_55.equals("-1"))) {
                                        android.widget.TextView v0_1 = this.g;
                                        if (v0_1 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v0_1 = 0;
                                        }
                                        v0_1.ivTaskStatus.setImageResource(2131232024);
                                        android.widget.TextView v0_3 = this.g;
                                        if (v0_3 != null) {
                                            v1_0 = v0_3;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v1_0.tvTaskStatus.setText("任务中断");
                                        return;
                                    }
                                }
                            }
                        }
                        android.widget.TextView v0_5 = this.g;
                        if (v0_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_5 = 0;
                        }
                        v0_5.ivTaskStatus.setImageResource(2131231995);
                        android.widget.TextView v0_8 = this.g;
                        if (v0_8 != null) {
                            v1_0 = v0_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1_0.tvTaskStatus.setText("未执行");
                        return;
                    }
                } else {
                    android.widget.TextView v0_10 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
                    if (android.text.TextUtils.isEmpty(v0_10.getDoStatus())) {
                        android.widget.TextView v0_13 = this.g;
                        if (v0_13 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_13 = 0;
                        }
                        v0_13.ivTaskStatus.setImageResource(2131231805);
                        android.widget.TextView v0_15 = this.g;
                        if (v0_15 != null) {
                            v1_0 = v0_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1_0.tvTaskStatus.setText("已失效");
                        return;
                    } else {
                        android.widget.TextView v0_18 = this.a;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_18);
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_18.getDoStatus(), "3")) {
                            android.widget.TextView v0_21 = this.g;
                            if (v0_21 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_21 = 0;
                            }
                            v0_21.ivTaskStatus.setImageResource(2131231805);
                            android.widget.TextView v0_23 = this.g;
                            if (v0_23 != null) {
                                v1_0 = v0_23;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1_0.tvTaskStatus.setText("已失效");
                            return;
                        } else {
                            android.widget.TextView v0_25 = this.g;
                            if (v0_25 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_25 = 0;
                            }
                            v0_25.tvTaskStatus.setText("已完成");
                            android.widget.TextView v0_27 = this.g;
                            if (v0_27 != null) {
                                v1_0 = v0_27;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1_0.ivTaskStatus.setImageResource(2131231961);
                            return;
                        }
                    }
                }
            } else {
                android.widget.TextView v0_29 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_29);
                if (!android.text.TextUtils.isEmpty(v0_29.getDoStatus())) {
                    android.widget.TextView v0_32 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_32);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_32.getDoStatus(), "3")) {
                        android.widget.TextView v0_39 = this.g;
                        if (v0_39 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_39 = 0;
                        }
                        v0_39.tvTaskStatus.setText("已完成");
                        android.widget.TextView v0_41 = this.g;
                        if (v0_41 != null) {
                            v1_0 = v0_41;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1_0.ivTaskStatus.setImageResource(2131231961);
                        return;
                    }
                }
                android.widget.TextView v0_35 = this.g;
                if (v0_35 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_35 = 0;
                }
                v0_35.ivTaskStatus.setImageResource(2131231805);
                android.widget.TextView v0_37 = this.g;
                if (v0_37 != null) {
                    v1_0 = v0_37;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_0.tvTaskStatus.setText("已停止");
                return;
            }
        }
        return;
    }

    private final void l0(android.content.Context p4, String p5)
    {
        com.tencent.mm.opensdk.openapi.IWXAPI v0_1 = new com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject();
        v0_1.miniprogramType = 2;
        v0_1.userName = "gh_2678a3e42754";
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("pages/task/index?taskKey=");
        v1_3.append(p5);
        v0_1.path = v1_3.toString();
        String v5_3 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_1);
        v5_3.title = "小程序消息Title";
        v5_3.description = "小程序消息Desc";
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v4_2 = android.graphics.BitmapFactory.decodeResource(p4.getResources(), 2131232352);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "thumb");
        v5_3.thumbData = this.X(v4_2);
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v4_5 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v4_5.transaction = this.Y("miniProgram");
        v4_5.message = v5_3;
        v4_5.scene = 0;
        String v5_7 = com.yunke.helper.a0.n().p().s0(1);
        com.tencent.mm.opensdk.openapi.IWXAPI v0_9 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, v5_7, 1);
        v0_9.registerApp(v5_7);
        v0_9.sendReq(v4_5);
        return;
    }

    private final void m0()
    {
        retrofit2.Call v0_0 = com.yunke.common.net.d.with();
        com.yunke.helper.ui.task.TaskDetailsActivity$taskDetails$1 v1_4 = new com.yunke.common.net.request.TaskKeyBody();
        int v2_0 = this.b;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
            v2_0 = 0;
        }
        v0_0.X0(v1_4.taskKey(v2_0)).enqueue(new com.yunke.helper.ui.task.TaskDetailsActivity$taskDetails$1(this));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener Z()
    {
        return this.i;
    }

    public final com.chad.library.adapter.base.listener.OnLoadMoreListener a0()
    {
        return this.h;
    }

    protected void initView()
    {
        String v0_6 = this.getIntent().getStringExtra("task_key");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            this.b = String.valueOf(v0_6);
        }
        String v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
            v0_1 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            this.d0();
            this.c0();
            this.d = new com.yunke.helper.ui.task.view.TaskDetailsHeaderView(this);
            this.m0();
            this.g0();
            com.yunke.helper.OperationInfoService.a(this, "202");
            return;
        } else {
            this.finish();
            return;
        }
    }

    public final void k0(String p3, String p4, String p5, int p6)
    {
        int v0_1 = new com.tencent.mm.opensdk.modelmsg.WXWebpageObject();
        v0_1.webpageUrl = p3;
        String v3_2 = new com.tencent.mm.opensdk.modelmsg.WXMediaMessage(v0_1);
        if (android.text.TextUtils.isEmpty(p4)) {
            p4 = " ";
        }
        v3_2.title = p4;
        if (android.text.TextUtils.isEmpty(p5)) {
            p5 = " ";
        }
        v3_2.description = p5;
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v4_3 = android.graphics.BitmapFactory.decodeResource(this.getResources(), 2131232459);
        com.tencent.mm.opensdk.openapi.IWXAPI v5_3 = android.graphics.Bitmap.createScaledBitmap(v4_3, 120, 120, 1);
        v4_3.recycle();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "thumbBmp");
        v3_2.thumbData = this.X(v5_3);
        com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req v4_7 = new com.tencent.mm.opensdk.modelmsg.SendMessageToWX$Req();
        v4_7.transaction = this.Y("webpage");
        v4_7.message = v3_2;
        v4_7.scene = p6;
        String v3_5 = com.yunke.helper.a0.n().p().s0(1);
        com.tencent.mm.opensdk.openapi.IWXAPI v5_6 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, v3_5, 1);
        v5_6.registerApp(v3_5);
        v5_6.sendReq(v4_7);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…his@TaskDetailsActivity))");
        this.g = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }

    public final void setOnLoadMoreListener(com.chad.library.adapter.base.listener.OnLoadMoreListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }
}
