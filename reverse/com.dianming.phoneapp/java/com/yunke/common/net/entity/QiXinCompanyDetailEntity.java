package com.yunke.common.net.entity;
public class QiXinCompanyDetailEntity implements x2.b {
    private String address;
    private String econ_kind;
    private String name;
    private String oper_name;
    private String regist_capi;
    private String scope;

    public QiXinCompanyDetailEntity()
    {
        return;
    }

    public String getAddress()
    {
        return this.address;
    }

    public String getEcon_kind()
    {
        return this.econ_kind;
    }

    public String getName()
    {
        return this.name;
    }

    public String getOper_name()
    {
        return this.oper_name;
    }

    public String getRegist_capi()
    {
        return this.regist_capi;
    }

    public String getScope()
    {
        return this.scope;
    }

    public void setAddress(String p1)
    {
        this.address = p1;
        return;
    }

    public void setEcon_kind(String p1)
    {
        this.econ_kind = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setOper_name(String p1)
    {
        this.oper_name = p1;
        return;
    }

    public void setRegist_capi(String p1)
    {
        this.regist_capi = p1;
        return;
    }

    public void setScope(String p1)
    {
        this.scope = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("QiXinCompanyDetailEntity{name=\'");
        v0_1.append(this.name);
        v0_1.append(39);
        v0_1.append(", econ_kind=\'");
        v0_1.append(this.econ_kind);
        v0_1.append(39);
        v0_1.append(", regist_capi=\'");
        v0_1.append(this.regist_capi);
        v0_1.append(39);
        v0_1.append(", scope=\'");
        v0_1.append(this.scope);
        v0_1.append(39);
        v0_1.append(", oper_name=\'");
        v0_1.append(this.oper_name);
        v0_1.append(39);
        v0_1.append(", address=\'");
        v0_1.append(this.address);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
