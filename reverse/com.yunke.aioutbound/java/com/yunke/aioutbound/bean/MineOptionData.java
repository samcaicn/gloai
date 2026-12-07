package com.yunke.aioutbound.bean;
public final class MineOptionData {
    private final int resId;
    private final String title;

    public MineOptionData(String p1, int p2)
    {
        p1.getClass();
        this.title = p1;
        this.resId = p2;
        return;
    }

    public final int getResId()
    {
        return this.resId;
    }

    public final String getTitle()
    {
        return this.title;
    }
}
