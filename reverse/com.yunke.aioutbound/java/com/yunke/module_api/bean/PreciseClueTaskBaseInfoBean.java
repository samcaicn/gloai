package com.yunke.module_api.bean;
public final class PreciseClueTaskBaseInfoBean {
    private final java.util.List age;
    private final String city;
    private final String district;
    private final String gender;
    private final String province;

    public PreciseClueTaskBaseInfoBean(String p1, String p2, String p3, String p4, java.util.List p5)
    {
        p1.getClass();
        p2.getClass();
        this.province = p1;
        this.city = p2;
        this.district = p3;
        this.gender = p4;
        this.age = p5;
        return;
    }

    public final java.util.List getAge()
    {
        return this.age;
    }

    public final String getCity()
    {
        return this.city;
    }

    public final String getDistrict()
    {
        return this.district;
    }

    public final String getGender()
    {
        return this.gender;
    }

    public final String getProvince()
    {
        return this.province;
    }
}
