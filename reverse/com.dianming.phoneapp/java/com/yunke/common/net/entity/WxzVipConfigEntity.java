package com.yunke.common.net.entity;
public class WxzVipConfigEntity implements x2.b {
    private String config;
    private String field_name;

    public WxzVipConfigEntity()
    {
        return;
    }

    public String getConfig()
    {
        if (!android.text.TextUtils.isEmpty(this.config)) {
            String v0_2 = ((com.yunke.common.net.entity.WxzTypeEntity) new com.google.gson.Gson().fromJson(this.config, com.yunke.common.net.entity.WxzTypeEntity));
            if (v0_2 == null) {
                return "";
            } else {
                return v0_2.getWxzType();
            }
        } else {
            return "";
        }
    }

    public String getField_name()
    {
        return this.field_name;
    }

    public void setConfig(String p1)
    {
        this.config = p1;
        return;
    }

    public void setField_name(String p1)
    {
        this.field_name = p1;
        return;
    }
}
