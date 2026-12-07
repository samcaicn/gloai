package com.yunke.taskmanager;
 class TaskRecorder$1 implements java.util.Comparator {

    TaskRecorder$1()
    {
        return;
    }

    private int getPriority(com.yunke.taskmanager.Job p1)
    {
        if (p1 == 0) {
            return 0;
        } else {
            return p1.getTaskPriority();
        }
    }

    public int compare(com.yunke.taskmanager.Job p1, com.yunke.taskmanager.Job p2)
    {
        return (this.getPriority(p2) - this.getPriority(p1));
    }

    public bridge synthetic int compare(Object p1, Object p2)
    {
        return this.compare(((com.yunke.taskmanager.Job) p1), ((com.yunke.taskmanager.Job) p2));
    }
}
