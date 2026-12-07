package com.yunke.whats4b.net.entity;
public class AuthorityEntity implements com.yunke.entity.YunkeEntity {
    private int enableCount;
    private String testEndDate;

    public AuthorityEntity()
    {
        return;
    }

    public int getEnableCount()
    {
        return this.enableCount;
    }

    public String getTestEndDate()
    {
        return this.testEndDate;
    }
}
