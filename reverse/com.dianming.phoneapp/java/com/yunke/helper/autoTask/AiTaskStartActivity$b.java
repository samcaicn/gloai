package com.yunke.helper.autoTask;
final class AiTaskStartActivity$b implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.autoTask.AiTaskStartActivity a;

    AiTaskStartActivity$b(com.yunke.helper.autoTask.AiTaskStartActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.common.net.entity.XhsSmartEntity p7)
    {
        com.yunke.helper.autoTask.AiTaskStartActivity v0_4 = com.yunke.helper.autoTask.AiTaskStartActivity.L(this.a);
        com.yunke.common.net.entity.TaskEntity v1_0 = 0;
        if (v0_4 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_4, 0, 1, 0);
        }
        if (p7 != null) {
            com.yunke.helper.autoTask.AiTaskStartActivity v0_2;
            if (android.text.TextUtils.isEmpty(p7.getTaskKey())) {
                v0_2 = 0;
            } else {
                v0_2 = p7;
            }
            if (v0_2 != null) {
                com.yunke.repository.db.table.AppInstanceModel v2_2;
                com.yunke.helper.autoTask.AiTaskStartActivity v0_3 = this.a;
                com.yunke.repository.db.table.AppInstanceModel v2_0 = v0_3.getIntent();
                if (v2_0 == null) {
                    v2_2 = 0;
                } else {
                    com.yunke.repository.db.table.AppInstanceModel v2_1 = v2_0.getStringExtra("model");
                    if (v2_1 == null) {
                    } else {
                        String v4_2 = new StringBuilder();
                        v4_2.append("----model---");
                        v4_2.append(v2_1);
                        com.yunke.util.j.c("AutoTaskQueueService", v4_2.toString());
                        v2_2 = ((com.yunke.repository.db.table.AppInstanceModel) com.yunke.util.GsonUtils.a.a(v2_1, com.yunke.repository.db.table.AppInstanceModel));
                    }
                }
                String v4_5 = v0_3.getIntent();
                if (v4_5 != null) {
                    String v4_6 = v4_5.getStringExtra("taskData");
                    if (v4_6 != null) {
                        com.yunke.common.net.entity.TaskEntity v1_2 = new StringBuilder();
                        v1_2.append("----taskData---");
                        v1_2.append(v4_6);
                        com.yunke.util.j.c("AutoTaskQueueService", v1_2.toString());
                        v1_0 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v4_6, com.yunke.common.net.entity.TaskEntity));
                    }
                }
                if (v1_0 != null) {
                    v1_0.setTui(p7);
                }
                v0_3.b0(v1_0, v2_2);
            }
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.common.net.entity.XhsSmartEntity) p1));
        return;
    }
}
