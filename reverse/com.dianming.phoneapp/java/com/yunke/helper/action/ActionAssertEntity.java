package com.yunke.helper.action;
public class ActionAssertEntity {
    private int a;
    private String b;
    private String[] c;
    private com.yunke.helper.action.Action d;

    public ActionAssertEntity()
    {
        return;
    }

    public com.yunke.helper.action.ActionAssertEntity a(com.yunke.helper.action.Action p1)
    {
        this.d = p1;
        return this;
    }

    public com.yunke.helper.action.ActionAssertEntity b(String p1)
    {
        this.b = p1;
        return this;
    }

    public com.yunke.helper.action.ActionAssertEntity c(String[] p1)
    {
        this.c = p1;
        return this;
    }

    public com.yunke.helper.action.ActionAssertEntity d(int p1)
    {
        this.a = p1;
        return this;
    }

    public com.yunke.helper.action.Action e()
    {
        return this.d;
    }

    public String f()
    {
        return this.b;
    }

    public String[] g()
    {
        return this.c;
    }

    public int h()
    {
        return this.a;
    }
}
