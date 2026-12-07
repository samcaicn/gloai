package com.yunke.taskmanager.other;
 class IdleScheduler$3 extends com.yunke.taskmanager.Task {
    final synthetic com.yunke.taskmanager.other.IdleScheduler this$0;
    final synthetic com.yunke.taskmanager.other.IdleScheduler$IdleHandler val$handle;

    IdleScheduler$3(com.yunke.taskmanager.other.IdleScheduler p1, com.yunke.taskmanager.other.IdleScheduler$IdleHandler p2)
    {
        this.this$0 = p1;
        this.val$handle = p2;
        return;
    }

    public void doTask()
    {
        android.os.Looper.myQueue().removeIdleHandler(this.val$handle);
        return;
    }
}
