package com.yunke.helper.entity;
public class FloatMenuEntity {
    private int icon;
    private String tag;
    private String windowName;

    public FloatMenuEntity()
    {
        return;
    }

    public int getIcon()
    {
        return this.icon;
    }

    public String getTag()
    {
        return this.tag;
    }

    public String getWindowName()
    {
        return this.windowName;
    }

    public void setIcon(int p1)
    {
        this.icon = p1;
        return;
    }

    public void setTag(String p1)
    {
        this.tag = p1;
        return;
    }

    public void setWindowName(String p1)
    {
        this.windowName = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("FloatMenuEntity{windowName=\'");
        v0_1.append(this.windowName);
        v0_1.append(39);
        v0_1.append(", icon=");
        v0_1.append(this.icon);
        v0_1.append(", tag=\'");
        v0_1.append(this.tag);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
