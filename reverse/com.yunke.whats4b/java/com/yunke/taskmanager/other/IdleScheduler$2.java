package com.yunke.taskmanager.other;
 class IdleScheduler$2 extends com.yunke.taskmanager.Task {
    final synthetic com.yunke.taskmanager.other.IdleScheduler this$0;
    final synthetic com.yunke.taskmanager.other.IdleScheduler$IdleHandler val$handle;

    IdleScheduler$2(com.yunke.taskmanager.other.IdleScheduler p1, com.yunke.taskmanager.other.IdleScheduler$IdleHandler p2)
    {
        this.this$0 = p1;
        this.val$handle = p2;
        return;
    }

    public void doTask()
    {
        if (this.val$handle.started) {
            android.os.Looper.myQueue().addIdleHandler(this.val$handle);
        }
        return;
    }
}
