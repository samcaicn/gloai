package com.yunke.lib_call.window;
public final class AITaskWindow$setListener$10 implements com.yunke.lib_common.listener.OnItemClickListener {
    final synthetic com.yunke.lib_call.window.AITaskWindow this$0;

    public AITaskWindow$setListener$10(com.yunke.lib_call.window.AITaskWindow p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onItemClick(android.view.View p3, int p4, com.yunke.module_api.bean.StatisticsDataBean p5)
    {
        p3.getClass();
        p5.getClass();
        String v3_2 = p5.getTitle();
        int v0_0 = this.this$0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2, this.this$0.getContext().getString(com.yunke.lib_common.R$string.task_stat_intention_customer_count))) {
            int v0_2 = this.this$0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2, v0_0.getContext().getString(com.yunke.lib_common.R$string.task_stat_outbound_call))) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_2, v0_2.getContext().getString(com.yunke.lib_common.R$string.task_stat_connected_call))) {
                    com.yunke.lib_call.window.AITaskWindow.access$jumpFilterTaskList(this.this$0, p5.getTitle(), kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus())})));
                }
                return;
            } else {
                com.yunke.lib_call.window.AITaskWindow.access$jumpFilterTaskList(v0_2, p5.getTitle(), kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus()), Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus()), Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_SUBMITTED.getStatus()), Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.SUBMITTED.getStatus())})));
                return;
            }
        } else {
            com.yunke.lib_call.window.AITaskWindow.jumpFilterTaskList$default(v0_0, p5.getTitle(), 0, 2, 0);
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.StatisticsDataBean) p3));
        return;
    }
}
