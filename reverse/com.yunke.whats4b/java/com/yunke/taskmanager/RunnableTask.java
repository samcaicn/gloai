package com.yunke.taskmanager;
public class RunnableTask extends com.yunke.taskmanager.Task {
    Runnable mRunnable;

    public RunnableTask(Runnable p1)
    {
        this.mRunnable = p1;
        return;
    }

    public RunnableTask(Runnable p1, String p2)
    {
        super(p2);
        super.mRunnable = p1;
        return;
    }

    public RunnableTask(Runnable p1, String p2, int p3)
    {
        super(p2, p3);
        super.mRunnable = p1;
        return;
    }

    public void doTask()
    {
        this.mRunnable.run();
        return;
    }
}
