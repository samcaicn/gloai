package com.yunke.versioncontrol.model;
public class EnterpriseLoginInfoMode {
    public String company;
    public String token;
    public String userId;

    public EnterpriseLoginInfoMode()
    {
        return;
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("EnterpriseLoginInfoMode{userId=\'");
        v0_2.append(this.userId);
        v0_2.append("\', token=\'");
        v0_2.append(this.token);
        v0_2.append("\', company=\'");
        return org.bouncycastle.asn1.cmc.a.e(this.company, "\'}", v0_2);
    }
}
