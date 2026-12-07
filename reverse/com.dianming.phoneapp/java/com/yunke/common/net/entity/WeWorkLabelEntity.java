package com.yunke.common.net.entity;
public class WeWorkLabelEntity implements x2.b {
    private String one;
    private String two;

    public WeWorkLabelEntity()
    {
        return;
    }

    public String getOne()
    {
        return this.one;
    }

    public String getTwo()
    {
        return this.two;
    }

    public void setOne(String p1)
    {
        this.one = p1;
        return;
    }

    public void setTwo(String p1)
    {
        this.two = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WeWorkLabelEntity{one=\'");
        v0_1.append(this.one);
        v0_1.append(39);
        v0_1.append(", two=\'");
        v0_1.append(this.two);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
