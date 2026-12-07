package com.yunke.common.net.request;
public class SaveOperationBody implements com.yunke.common.net.request.Body {
    private String operationType;

    public SaveOperationBody()
    {
        return;
    }

    public com.yunke.common.net.request.SaveOperationBody setOperationType(String p1)
    {
        this.operationType = p1;
        return this;
    }
}
