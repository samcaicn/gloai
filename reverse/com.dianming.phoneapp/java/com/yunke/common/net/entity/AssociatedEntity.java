package com.yunke.common.net.entity;
public class AssociatedEntity implements x2.b {
    private String id;
    private String phone;

    public AssociatedEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AssociatedEntity{id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", phone=\'");
        v0_1.append(this.phone);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
