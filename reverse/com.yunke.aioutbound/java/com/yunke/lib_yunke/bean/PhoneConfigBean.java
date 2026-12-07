package com.yunke.lib_yunke.bean;
public class PhoneConfigBean implements java.io.Serializable {
    private com.yunke.lib_yunke.bean.PhoneConfig data;

    public PhoneConfigBean()
    {
        return;
    }

    public com.yunke.lib_yunke.bean.PhoneConfig getData()
    {
        return this.data;
    }

    public void setData(com.yunke.lib_yunke.bean.PhoneConfig p1)
    {
        this.data = p1;
        return;
    }

    public String toString()
    {
        StringBuilder v0_1 = new StringBuilder("PhoneConfigBean{data=");
        v0_1.append(this.data);
        v0_1.append(125);
        return v0_1.toString();
    }
}
