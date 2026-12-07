package com.yunke.lib_call.window;
public final class AITaskWindow extends com.yunke.lib_call.window.BaseWindow {
    private boolean isAnimatingOut;
    private com.yunke.lib_call.window.AITaskAdapter mAdapter;
    private java.util.ArrayList mList;
    private kotlin.jvm.functions.Function0 onDismissToFloating;
    private kotlin.jvm.functions.Function0 onOpenAiCall;
    private kotlin.jvm.functions.Function0 onOpenCalling;
    private com.yunke.module_api.bean.TaskBean taskBean;

    public AITaskWindow(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public static final synthetic void access$jumpFilterTaskList(com.yunke.lib_call.window.AITaskWindow p0, String p1, java.util.ArrayList p2)
    {
        p0.jumpFilterTaskList(p1, p2);
        return;
    }

    public static final synthetic void access$setAnimatingOut$p(com.yunke.lib_call.window.AITaskWindow p0, boolean p1)
    {
        p0.isAnimatingOut = p1;
        return;
    }

    public static synthetic kotlin.Unit c(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit d(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$5(p0);
    }

    private final void dismissToFloating()
    {
        this.dismissWithAnimation(new t2(this, 2));
        return;
    }

    private static final kotlin.Unit dismissToFloating$lambda$0(com.yunke.lib_call.window.AITaskWindow p0)
    {
        kotlin.Unit v0_1 = p0.onDismissToFloating;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void dismissWithAnimation(kotlin.jvm.functions.Function0 p6)
    {
        if (!this.isAnimatingOut) {
            if (this.isShowing()) {
                int v2_2;
                this.isAnimatingOut = 1;
                com.yunke.lib_common.animation.AnimationUtil v0_4 = new com.yunke.lib_common.animation.AnimationUtil();
                android.content.Context v1 = this.getContext();
                v1.getClass();
                int v2_1 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
                if (v2_1 == 0) {
                    v2_2 = 0;
                } else {
                    v2_2 = v2_1.contentLayout;
                }
                v0_4.startAnimation(v1, v2_2, com.yunke.module_base.R$anim.view_out_from_down, new com.yunke.lib_call.window.AITaskWindow$dismissWithAnimation$1(this, p6));
                return;
            } else {
                p6.invoke();
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit e(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$5$0(p0);
    }

    public static synthetic kotlin.Unit f(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$8(p0);
    }

    public static synthetic kotlin.Unit g(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$2$0(p0);
    }

    public static synthetic kotlin.Unit h(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$7(p0);
    }

    private final void hideWindowVisual()
    {
        int v0_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.contentLayout;
            if (v0_3 != 0) {
                v0_3.clearAnimation();
                v0_3.setVisibility(4);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v2_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v2_3 = v2_2.rootView;
            if (v2_3 != null) {
                v2_3.setBackgroundColor(0);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit i(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$4$0(p0);
    }

    public static synthetic kotlin.Unit j(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$4(p0);
    }

    private final void jumpFilterTaskList(String p5, java.util.ArrayList p6)
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        com.alibaba.android.arouter.facade.Postcard v1_2 = com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/IntentionActivity");
        android.os.Bundle v2_2 = new android.os.Bundle();
        v2_2.putString("title", p5);
        v2_2.putIntegerArrayList("callStatusList", p6);
        v2_2.putString("callDateStart", v0_2);
        v2_2.putString("callDateEnd", v0_2);
        v1_2.with(v2_2).withFlags(805306368).navigation(this.getContext());
        return;
    }

    public static synthetic void jumpFilterTaskList$default(com.yunke.lib_call.window.AITaskWindow p0, String p1, java.util.ArrayList p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.jumpFilterTaskList(p1, p2);
        return;
    }

    public static synthetic kotlin.Unit k(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$6$0(p0);
    }

    public static synthetic kotlin.Unit l(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$6(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.setListener$lambda$3(p0);
    }

    public static synthetic void o(android.view.View p0)
    {
        com.yunke.lib_call.window.AITaskWindow.setListener$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.lib_call.window.AITaskWindow p0)
    {
        return com.yunke.lib_call.window.AITaskWindow.dismissToFloating$lambda$0(p0);
    }

    private final void restoreWindowVisual()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_5 = v0_4.contentLayout;
            if (v0_5 != null) {
                v0_5.clearAnimation();
                v0_5.setVisibility(0);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v0_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.rootView;
            if (v0_3 != null) {
                v0_3.setBackgroundColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_dialog));
            }
        }
        return;
    }

    private static final void setListener$lambda$0(android.view.View p0)
    {
        return;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.lib_call.window.AITaskWindow p0)
    {
        p0.dismissToFloating();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.lib_call.window.AITaskWindow p2)
    {
        p2.dismissWithAnimation(new t2(p2, 4));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2$0(com.yunke.lib_call.window.AITaskWindow p0)
    {
        kotlin.Unit v0_1 = p0.onOpenAiCall;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.lib_call.window.AITaskWindow p0)
    {
        p0.dismissToFloating();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.lib_call.window.AITaskWindow p2)
    {
        p2.dismissWithAnimation(new t2(p2, 1));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4$0(com.yunke.lib_call.window.AITaskWindow p0)
    {
        kotlin.Unit v0_1 = p0.onOpenCalling;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.lib_call.window.AITaskWindow p2)
    {
        p2.dismissWithAnimation(new t2(p2, 0));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$5$0(com.yunke.lib_call.window.AITaskWindow p0)
    {
        kotlin.Unit v0_1 = p0.onOpenCalling;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$6(com.yunke.lib_call.window.AITaskWindow p2)
    {
        p2.dismissWithAnimation(new t2(p2, 3));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$6$0(com.yunke.lib_call.window.AITaskWindow p0)
    {
        kotlin.Unit v0_1 = p0.onOpenCalling;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$7(com.yunke.lib_call.window.AITaskWindow p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CreateTaskActivity").withFlags(805306368).navigation(p2.getContext());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$8(com.yunke.lib_call.window.AITaskWindow p4)
    {
        String v2_0;
        com.alibaba.android.arouter.facade.Postcard v0_3 = com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/AITaskDetailActivity");
        int v1_3 = new android.os.Bundle();
        String v2_3 = p4.taskBean;
        if (v2_3 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_3.getId();
        }
        String v2_2;
        v1_3.putString("taskId", v2_0);
        String v2_1 = p4.taskBean;
        if (v2_1 == null) {
            v2_2 = "";
        } else {
            v2_2 = v2_1.getTaskName();
            if (v2_2 == null) {
            }
        }
        v1_3.putString("title", v2_2);
        v0_3.with(v1_3).withFlags(805306368).navigation(p4.getContext());
        return kotlin.Unit.INSTANCE;
    }

    private final void setTaskView(boolean p3)
    {
        if (p3 == null) {
            String v3_13 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v3_13 != null) {
                String v3_14 = v3_13.taskView;
                if (v3_14 != null) {
                    v3_14.setVisibility(0);
                }
            }
            String v3_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v3_2 != null) {
                String v3_3 = v3_2.taskNullView;
                if (v3_3 != null) {
                    v3_3.setVisibility(8);
                }
            }
            android.widget.TextView v2_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v2_2 != null) {
                android.widget.TextView v2_3 = v2_2.tvScriptName;
                if (v2_3 != null) {
                    String v3_7;
                    String v3_6 = tm2.t(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType());
                    if (v3_6 == null) {
                        v3_7 = 0;
                    } else {
                        v3_7 = v3_6.getWorkScriptName();
                    }
                    v2_3.setText(String.valueOf(v3_7));
                }
            }
        } else {
            String v3_10 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v3_10 != null) {
                String v3_12 = v3_10.taskView;
                if (v3_12 != null) {
                    v3_12.setVisibility(8);
                }
            }
            android.widget.TextView v2_5 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v2_5 != null) {
                android.widget.TextView v2_6 = v2_5.taskNullView;
                if (v2_6 != null) {
                    v2_6.setVisibility(0);
                    return;
                }
            }
        }
        return;
    }

    public final kotlin.jvm.functions.Function0 getOnDismissToFloating()
    {
        return this.onDismissToFloating;
    }

    public final kotlin.jvm.functions.Function0 getOnOpenAiCall()
    {
        return this.onOpenAiCall;
    }

    public final kotlin.jvm.functions.Function0 getOnOpenCalling()
    {
        return this.onOpenCalling;
    }

    public void initData()
    {
        this.setWindow(com.yunke.lib_call.window.WindowManage.INSTANCE.translucent());
        com.yunke.lib_common.util.AiScriptUiHelper v0_9 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v0_9 != null) {
            com.yunke.lib_common.util.AiScriptUiHelper v0_10 = v0_9.recyclerView;
            if (v0_10 != null) {
                v0_10.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3));
            }
        }
        this.mAdapter = new com.yunke.lib_call.window.AITaskAdapter();
        com.yunke.lib_common.util.AiScriptUiHelper v0_5 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v0_5 != null) {
            com.yunke.lib_common.util.AiScriptUiHelper v0_6 = v0_5.recyclerView;
            if (v0_6 != null) {
                v0_6.setAdapter(this.mAdapter);
            }
        }
        int v1_5;
        com.yunke.lib_common.util.AiScriptUiHelper v0_7 = com.yunke.lib_common.util.AiScriptUiHelper.INSTANCE;
        int v1_4 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        android.widget.TextView v2_1 = 0;
        if (v1_4 == 0) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.tvTaskNew;
        }
        String v3_2 = this.getContext().getString(com.yunke.lib_common.R$string.window_new_ai_task);
        v3_2.getClass();
        v0_7.applyGradientTitle(v1_5, v3_2);
        int v1_7 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_7 != 0) {
            v2_1 = v1_7.tvTaskDetail;
        }
        String v5_2 = this.getContext().getString(com.yunke.lib_common.R$string.detail);
        v5_2.getClass();
        v0_7.applyGradientTitle(v2_1, v5_2);
        return;
    }

    public void onDismiss()
    {
        this.isAnimatingOut = 0;
        this.hideWindowVisual();
        return;
    }

    public void onShow()
    {
        int v4_3;
        this.isAnimatingOut = 0;
        this.restoreWindowVisual();
        this.mList = new java.util.ArrayList();
        com.yunke.lib_common.animation.AnimationUtil v0_4 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v4_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v4_2 == 0) {
            v4_3 = 0;
        } else {
            v4_3 = v4_2.contentLayout;
        }
        v0_4.startAnimation(v1, v4_3, com.yunke.module_base.R$anim.view_in_from_down, 0);
        return;
    }

    public final void setCallingInfo(String p5)
    {
        if ((p5 != 0) && (p5.length() != 0)) {
            android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v0_2 != null) {
                android.widget.TextView v0_3 = v0_2.tvCalling;
                if (v0_3 != null) {
                    v0_3.setText(this.getContext().getString(com.yunke.lib_common.R$string.ai_task_calling_s, new Object[] {tm2.L(p5)})));
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v4_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v4_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v4_3 = v4_2.callingLayout;
                if (v4_3 != null) {
                    v4_3.setVisibility(0);
                    return;
                }
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v4_5 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v4_5 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v4_6 = v4_5.callingLayout;
                if (v4_6 != null) {
                    v4_6.setVisibility(8);
                }
            }
        }
        return;
    }

    public void setListener()
    {
        com.yunke.lib_call.window.AITaskAdapter v0_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v0_2 != null) {
            com.yunke.lib_call.window.AITaskAdapter v0_3 = v0_2.contentLayout;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new u2(0));
            }
        }
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_2;
        com.yunke.lib_call.window.AITaskAdapter v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_1 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        android.widget.TextView v2_0 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.rootView;
        }
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_5;
        v0_1.setOnClickListener(v1_2, new t2(this, 5));
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_4 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_4 == null) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.tvOpen;
        }
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_8;
        v0_1.setOnClickListener(v1_5, new t2(this, 6));
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_7 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.ibClose;
        }
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_11;
        v0_1.setOnClickListener(v1_8, new t2(this, 7));
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_10 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_10 == null) {
            v1_11 = 0;
        } else {
            v1_11 = v1_10.callingLayout;
        }
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_14;
        v0_1.setOnClickListener(v1_11, new t2(this, 8));
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_13 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_13 == null) {
            v1_14 = 0;
        } else {
            v1_14 = v1_13.tvCalling;
        }
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_18;
        v0_1.setOnClickListener(v1_14, new t2(this, 9));
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_17 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_17 == null) {
            v1_18 = 0;
        } else {
            v1_18 = v1_17.tvCallingDetail;
        }
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_21;
        v0_1.setOnClickListener(v1_18, new t2(this, 10));
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_20 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_20 == null) {
            v1_21 = 0;
        } else {
            v1_21 = v1_20.tvTaskNew;
        }
        v0_1.setOnClickListener(v1_21, new t2(this, 11));
        com.yunke.lib_call.window.AITaskWindow$setListener$10 v1_24 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v1_24 != null) {
            v2_0 = v1_24.tvTaskDetail;
        }
        v0_1.setOnClickListener(v2_0, new t2(this, 12));
        com.yunke.lib_call.window.AITaskAdapter v0_4 = this.mAdapter;
        if (v0_4 != null) {
            v0_4.setOnItemClickListener(new com.yunke.lib_call.window.AITaskWindow$setListener$10(this));
        }
        return;
    }

    public final void setOnDismissToFloating(kotlin.jvm.functions.Function0 p1)
    {
        this.onDismissToFloating = p1;
        return;
    }

    public final void setOnOpenAiCall(kotlin.jvm.functions.Function0 p1)
    {
        this.onOpenAiCall = p1;
        return;
    }

    public final void setOnOpenCalling(kotlin.jvm.functions.Function0 p1)
    {
        this.onOpenCalling = p1;
        return;
    }

    public final void setStatisticsData(java.util.List p3, long p4)
    {
        if ((p3 != null) && ((((java.util.Collection) p3).isEmpty() ^ 1) == 1)) {
            java.util.ArrayList v0_7 = this.mList;
            if (v0_7 != null) {
                v0_7.clear();
            }
            java.util.ArrayList v0_1 = this.mList;
            if (v0_1 != null) {
                v0_1.addAll(((java.util.Collection) p3));
            }
            com.yunke.lib_call.window.AITaskAdapter v3_2 = this.mAdapter;
            if (v3_2 != null) {
                java.util.ArrayList v0_2 = this.mList;
                v0_2.getClass();
                v3_2.setList(v0_2);
            }
        }
        com.yunke.lib_call.window.AITaskAdapter v3_4 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
        if (v3_4 != null) {
            com.yunke.lib_call.window.AITaskAdapter v3_5 = v3_4.tvRemark;
            if (v3_5 != null) {
                v3_5.setText(this.getContext().getString(com.yunke.lib_common.R$string.task_statistics_notfi_time_s, new Object[] {com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(p4), new String[] {"HH:mm:ss"}))})));
            }
        }
        return;
    }

    public final void setTaskData(com.yunke.module_api.bean.TaskBean p5)
    {
        this.taskBean = p5;
        if (p5 == null) {
            this.setTaskView(1);
            return;
        } else {
            int v1_12 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v1_12 != 0) {
                int v1_0 = v1_12.tvCallNum;
                if (v1_0 != 0) {
                    int v3_1;
                    int v3_0 = p5.getCalledNum();
                    if (v3_0 == 0) {
                        v3_1 = 0;
                    } else {
                        v3_1 = v3_0.intValue();
                    }
                    v1_0.setText(String.valueOf(v3_1));
                }
            }
            int v1_2 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v1_2 != 0) {
                int v1_3 = v1_2.tvTaskNum;
                if (v1_3 != 0) {
                    int v3_4;
                    int v3_3 = p5.getPhoneCount();
                    if (v3_3 == 0) {
                        v3_4 = 0;
                    } else {
                        v3_4 = v3_3.intValue();
                    }
                    v1_3.setText(String.valueOf(v3_4));
                }
            }
            int v1_5 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v1_5 != 0) {
                int v1_6 = v1_5.tvTaskName;
                if (v1_6 != 0) {
                    v1_6.setText(String.valueOf(p5.getTaskName()));
                }
            }
            int v1_8 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
            if (v1_8 != 0) {
                int v1_9 = v1_8.ivTaskStatus;
                if (v1_9 != 0) {
                    v1_9.setVisibility(8);
                }
            }
            int v1_10 = p5.getTaskStatus();
            if (v1_10 != com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey()) {
                if (v1_10 != com.yunke.module_api.bean.TaskEnum.COMPLETE.getKey()) {
                    this.setTaskView(1);
                    return;
                } else {
                    android.widget.ImageView v5_8 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
                    if (v5_8 != null) {
                        android.widget.ImageView v5_9 = v5_8.ivTaskStatus;
                        if (v5_9 != null) {
                            v5_9.setVisibility(0);
                        }
                    }
                    android.widget.ImageView v5_11 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
                    if (v5_11 != null) {
                        android.widget.ImageView v5_12 = v5_11.ivTaskStatus;
                        if (v5_12 != null) {
                            v5_12.setImageResource(com.yunke.module_call.R$mipmap.ic_ai_task_completed);
                        }
                    }
                    this.setTaskView(0);
                    return;
                }
            } else {
                int v0_5 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
                if (v0_5 != 0) {
                    int v0_6 = v0_5.ivTaskStatus;
                    if (v0_6 != 0) {
                        v0_6.setVisibility(0);
                    }
                }
                if (p5.isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType()) {
                    android.widget.ImageView v5_15 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
                    if (v5_15 != null) {
                        android.widget.ImageView v5_1 = v5_15.ivTaskStatus;
                        if (v5_1 != null) {
                            v5_1.setImageResource(com.yunke.module_call.R$mipmap.ic_ai_task_in_progress);
                        }
                    }
                } else {
                    android.widget.ImageView v5_3 = ((com.yunke.module_call.databinding.WindowAiTaskBinding) this.getMViewBinding());
                    if (v5_3 != null) {
                        android.widget.ImageView v5_4 = v5_3.ivTaskStatus;
                        if (v5_4 != null) {
                            v5_4.setImageResource(com.yunke.module_call.R$mipmap.ic_ai_task_pause);
                        }
                    }
                }
                this.setTaskView(0);
                return;
            }
        }
    }
}
