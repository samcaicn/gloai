package com.yunke.common.net.entity;
public class WwCustomerTagEntity implements x2.b {
    private boolean checked;
    private Long id;
    private String tag;

    public WwCustomerTagEntity()
    {
        return;
    }

    public String getId()
    {
        return String.valueOf(this.id);
    }

    public String getTag()
    {
        return this.tag;
    }

    public boolean isChecked()
    {
        return this.checked;
    }

    public void setChecked(boolean p1)
    {
        this.checked = p1;
        return;
    }

    public void setId(Long p1)
    {
        this.id = p1;
        return;
    }

    public void setTag(String p1)
    {
        this.tag = p1;
        return;
    }
}
