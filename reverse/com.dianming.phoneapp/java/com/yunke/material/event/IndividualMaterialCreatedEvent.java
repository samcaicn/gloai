package com.yunke.material.event;
public class IndividualMaterialCreatedEvent implements s2.a {
    private int type;

    public IndividualMaterialCreatedEvent(int p1)
    {
        this.type = p1;
        return;
    }

    public int getType()
    {
        return this.type;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
