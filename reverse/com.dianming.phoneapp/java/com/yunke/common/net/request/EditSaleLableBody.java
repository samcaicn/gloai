package com.yunke.common.net.request;
public class EditSaleLableBody implements com.yunke.common.net.request.Body {
    private int actionType;
    private String customerId;
    private String lastAction;

    public EditSaleLableBody()
    {
        return;
    }

    public com.yunke.common.net.request.EditSaleLableBody actionType(int p1)
    {
        this.actionType = p1;
        return this;
    }

    public com.yunke.common.net.request.EditSaleLableBody customerId(String p1)
    {
        this.customerId = p1;
        return this;
    }

    public com.yunke.common.net.request.EditSaleLableBody lastAction(String p1)
    {
        this.lastAction = p1;
        return this;
    }
}
