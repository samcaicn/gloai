package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$8(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskIdModel p5)
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.N(this.a).setId(p5.getExecuteId());
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.N(this.a).setTodayFollowMax((p5.getMaxNum() - p5.getTodayNum()));
        String v1_6 = p5.getMaxNum();
        com.yunke.helper.script.Script v5_3 = p5.getTodayNum();
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("--viewModel===");
        v2_2.append(v1_6);
        v2_2.append("---");
        v2_2.append(v5_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if (com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.N(this.a).getTodayFollowMax() > 0) {
            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.N(this.a).setSource(2);
            com.yunke.helper.script.Script v5_11 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.N(this.a);
            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$8$1 v0_8 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.P(this.a);
            String v1_9 = 0;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                v0_8 = 0;
            }
            v5_11.setTaskId(v0_8);
            com.yunke.helper.script.Script v5_16 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(this.a).o().getValue());
            if (v5_16 != null) {
                v1_9 = v5_16.getTaskTypeQ();
            }
            if ((v1_9 == null) || ((v1_9.length() == 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_9, "5")))) {
                if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
                    com.yunke.helper.script.Script.a.B(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$8$2(this.a), "抖音运营");
                    return;
                } else {
                    com.yunke.helper.utils.AiDialogUtil.a.a(this.a, "未安装抖音");
                    return;
                }
            } else {
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.N(this.a).setType("4");
                if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
                    com.yunke.helper.script.Script.a.B(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$8$1(this.a), "小红书运营");
                    return;
                } else {
                    com.yunke.helper.utils.AiDialogUtil.a.a(this.a, "未安装小红书");
                    return;
                }
            }
        } else {
            com.yunke.helper.utils.AiDialogUtil.a.a(this.a, "今日关注已达上限");
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokTaskIdModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
