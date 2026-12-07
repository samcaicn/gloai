package com.yunke.helper.event;
public class UpdateLableEvent implements s2.a {
    private String labelName;

    public UpdateLableEvent()
    {
        return;
    }

    public String getLabelName()
    {
        return this.labelName;
    }

    public com.yunke.helper.event.UpdateLableEvent setLabelName(String p1)
    {
        this.labelName = p1;
        return this;
    }
}
