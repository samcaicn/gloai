package com.yunke.taskmanager;
public final class SerialTasks extends com.yunke.taskmanager.Task {
    java.util.LinkedList tasks;

    public SerialTasks()
    {
        this.tasks = new java.util.LinkedList();
        return;
    }

    public com.yunke.taskmanager.SerialTasks addSubTask(com.yunke.taskmanager.Task p2)
    {
        this.tasks.add(p2);
        return this;
    }

    public com.yunke.taskmanager.SerialTasks addSubTasks(java.util.LinkedList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            this.tasks.addAll(p2);
        }
        return this;
    }

    public com.yunke.taskmanager.SerialTasks addSubTasks(com.yunke.taskmanager.Task[] p5)
    {
        if (p5 != null) {
            int v0 = p5.length;
            int v1 = 0;
            while (v1 < v0) {
                this.tasks.add(p5[v1]);
                v1++;
            }
        }
        return this;
    }

    public void doTask()
    {
        if (!this.tasks.isEmpty()) {
            java.util.Iterator v0_3 = this.tasks.iterator();
            while (v0_3.hasNext()) {
                ((com.yunke.taskmanager.Task) v0_3.next()).executeSyncCurrentThread();
            }
        }
        return;
    }
}
