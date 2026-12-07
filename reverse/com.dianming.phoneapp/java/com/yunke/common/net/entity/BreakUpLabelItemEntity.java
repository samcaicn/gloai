package com.yunke.common.net.entity;
public class BreakUpLabelItemEntity {
    private String endText;
    private boolean isEnd;
    private boolean isMax;
    private String labelName;
    private String startText;

    public BreakUpLabelItemEntity()
    {
        return;
    }

    public String getEndText()
    {
        return this.endText;
    }

    public String getLabelName()
    {
        return this.labelName;
    }

    public String getStartText()
    {
        return this.startText;
    }

    public boolean isEnd()
    {
        return this.isEnd;
    }

    public boolean isMax()
    {
        return this.isMax;
    }

    public void setEnd(boolean p1)
    {
        this.isEnd = p1;
        return;
    }

    public void setEndText(String p1)
    {
        this.endText = p1;
        return;
    }

    public void setLabelName(String p1)
    {
        this.labelName = p1;
        return;
    }

    public void setMax(boolean p1)
    {
        this.isMax = p1;
        return;
    }

    public void setStartText(String p1)
    {
        this.startText = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("BreakUpLabelItemEntity{startText=\'");
        v0_1.append(this.startText);
        v0_1.append(39);
        v0_1.append(", endText=\'");
        v0_1.append(this.endText);
        v0_1.append(39);
        v0_1.append(", isEnd=");
        v0_1.append(this.isEnd);
        v0_1.append(", isMax=");
        v0_1.append(this.isMax);
        v0_1.append(", labelName=\'");
        v0_1.append(this.labelName);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
