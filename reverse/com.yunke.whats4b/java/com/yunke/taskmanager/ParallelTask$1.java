package com.yunke.taskmanager;
 class ParallelTask$1 extends com.yunke.taskmanager.Task$TaskResultCallback {
    final synthetic com.yunke.taskmanager.ParallelTask this$0;

    ParallelTask$1(com.yunke.taskmanager.ParallelTask p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onResultCallback(com.yunke.taskmanager.Task p3, Object p4)
    {
        com.yunke.taskmanager.ParallelTask.access$100(this.this$0).onResult(p3, p4, com.yunke.taskmanager.ParallelTask.access$000(this.this$0, p3));
        return;
    }
}
