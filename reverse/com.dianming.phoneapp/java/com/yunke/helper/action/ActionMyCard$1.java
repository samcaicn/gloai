package com.yunke.helper.action;
 class ActionMyCard$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.action.ActionMyCard a;

    ActionMyCard$1(com.yunke.helper.action.ActionMyCard p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.helper.a0.n().p().f("获取名片完成");
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop();
            if (com.yunke.common.utils.a.d() != null) {
                ((android.app.ActivityManager) com.yunke.helper.a0.n().p().a().getSystemService("activity")).moveTaskToFront(com.yunke.common.utils.a.d().getTaskId(), 1);
            }
        }
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.UpLoadCardSuccessEvent());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
