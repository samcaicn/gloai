package com.yunke.helper.event;
public class WindowMenuEvent {
    private int type;

    public WindowMenuEvent()
    {
        return;
    }

    public int getType()
    {
        return this.type;
    }

    public com.yunke.helper.event.WindowMenuEvent setType(int p1)
    {
        this.type = p1;
        return this;
    }
}
