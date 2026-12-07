package com.yunke.whats4b.bean;
public class Bean {
    private boolean isChecked;
    private String msg;

    public Bean()
    {
        this.msg = "这是一条测试数据";
        return;
    }

    public Bean(boolean p2)
    {
        this.msg = "这是一条测试数据";
        this.isChecked = p2;
        return;
    }

    public String getMsg()
    {
        return this.msg;
    }

    public boolean isChecked()
    {
        return this.isChecked;
    }

    public void setChecked(boolean p1)
    {
        this.isChecked = p1;
        return;
    }

    public void setMsg(String p1)
    {
        this.msg = p1;
        return;
    }
}
