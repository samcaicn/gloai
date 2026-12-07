package com.yunke.taskmanager;
public abstract class ContextTask extends com.yunke.taskmanager.Task {
    protected final android.content.Context mContext;

    public ContextTask(android.content.Context p1)
    {
        this.mContext = p1;
        return;
    }

    public ContextTask(android.content.Context p1, String p2)
    {
        super(p2);
        super.mContext = p1;
        return;
    }

    public ContextTask(android.content.Context p1, String p2, int p3)
    {
        super(p2, p3);
        super.mContext = p1;
        return;
    }

    public android.content.Context getContext()
    {
        return this.mContext;
    }
}
