package com.yunke.helper.ui;
 class WindowNewTaskNotify$2$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WindowNewTaskNotify$2 a;

    WindowNewTaskNotify$2$1(com.yunke.helper.ui.WindowNewTaskNotify$2 p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.ui.WindowNewTaskNotify.f(this.a.a);
        com.yunke.helper.util.f.a("任务异常！");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        super.onFailure(p1, p2);
        com.yunke.helper.ui.WindowNewTaskNotify.f(this.a.a);
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        com.yunke.helper.ui.WindowNewTaskNotify.f(this.a.a);
        if ((p3 == null) || (p3.getData() == null)) {
            com.yunke.helper.ui.task.TaskDataUtils v0_12 = new StringBuilder();
            v0_12.append("---任务详情异常啊---");
            v0_12.append(com.yunke.util.GsonUtils.a.d(p3));
            com.yunke.util.j.d(v0_12.toString());
            com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
            com.yunke.helper.util.f.a("任务异常！");
            return;
        } else {
            com.yunke.helper.OperationInfoService.a(this.a.a.getContext(), "200");
            if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
                com.yunke.helper.task.TaskId.get().mTaskWaiting = 1;
            }
            com.yunke.helper.ui.task.TaskDataUtils.a.a0(((com.yunke.common.net.entity.TaskEntity) p3.getData()), 1);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
