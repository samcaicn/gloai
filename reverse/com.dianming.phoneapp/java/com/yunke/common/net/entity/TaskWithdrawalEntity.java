package com.yunke.common.net.entity;
public class TaskWithdrawalEntity implements x2.b {
    private String err_code;
    private String err_code_des;
    private String result_code;
    private String returnCode;

    public TaskWithdrawalEntity()
    {
        return;
    }

    public String getErr_code()
    {
        return this.err_code;
    }

    public String getErr_code_des()
    {
        return this.err_code_des;
    }

    public String getResult_code()
    {
        return this.result_code;
    }

    public String getReturnCode()
    {
        return this.returnCode;
    }

    public void setErr_code(String p1)
    {
        this.err_code = p1;
        return;
    }

    public void setErr_code_des(String p1)
    {
        this.err_code_des = p1;
        return;
    }

    public void setResult_code(String p1)
    {
        this.result_code = p1;
        return;
    }

    public void setReturnCode(String p1)
    {
        this.returnCode = p1;
        return;
    }
}
