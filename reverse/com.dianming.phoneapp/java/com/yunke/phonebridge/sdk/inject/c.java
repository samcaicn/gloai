package com.yunke.phonebridge.sdk.inject;
public class c {
    private final int a;
    private final boolean b;
    private final String c;
    private final String d;

    public c(int p2, boolean p3, String p4)
    {
        this(p2, p3, p4, "");
        return;
    }

    public c(int p1, boolean p2, String p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public int a()
    {
        return this.a;
    }

    public String b()
    {
        return this.c;
    }

    public String c()
    {
        return this.d;
    }

    public boolean d()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("InjectResult{actionType=");
        v0_1.append(this.a);
        v0_1.append(", success=");
        v0_1.append(this.b);
        v0_1.append(", message=\'");
        v0_1.append(this.c);
        v0_1.append(39);
        v0_1.append(", packageName=\'");
        v0_1.append(this.d);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
