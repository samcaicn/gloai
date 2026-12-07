package com.yunke.helper.event;
public class SelectGroupConfirmEvent {
    java.util.Set mLAbles;

    public SelectGroupConfirmEvent()
    {
        return;
    }

    public SelectGroupConfirmEvent(java.util.Set p2)
    {
        java.util.HashSet v0_1 = new java.util.HashSet();
        this.mLAbles = v0_1;
        v0_1.addAll(p2);
        return;
    }

    public java.util.Set getmLAbles()
    {
        return this.mLAbles;
    }

    public void setmLAbles(java.util.Set p1)
    {
        this.mLAbles = p1;
        return;
    }
}
