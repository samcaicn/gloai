package com.yunke.taskmanager;
public class TMExecutor implements java.util.concurrent.Executor {

    public TMExecutor()
    {
        return;
    }

    public void execute(Runnable p1)
    {
        com.yunke.taskmanager.TM.postAsync(p1);
        return;
    }
}
