package com.yunke.taskmanager;
 class EventTask$CallBackTask extends com.yunke.taskmanager.Task {
    final synthetic com.yunke.taskmanager.EventTask this$0;
    int tid;

    public EventTask$CallBackTask(com.yunke.taskmanager.EventTask p1, int p2)
    {
        this.this$0 = p1;
        this.tid = p2;
        return;
    }

    public void doTask()
    {
        com.yunke.taskmanager.EventTask.access$000(this.this$0, this.tid);
        return;
    }
}
