package com.yunke.helper.action;
 class ActionClickCollectPop$1 implements java.lang.Runnable {
    final synthetic com.yunke.helper.action.ActionClickCollectPop a;

    ActionClickCollectPop$1(com.yunke.helper.action.ActionClickCollectPop p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        if (!"0".equals(com.yunke.helper.task.data.h0.w())) {
            com.yunke.helper.task.m4.U4(0, 60);
            return;
        } else {
            com.yunke.helper.task.m4.T4(0, 60);
            return;
        }
    }
}
