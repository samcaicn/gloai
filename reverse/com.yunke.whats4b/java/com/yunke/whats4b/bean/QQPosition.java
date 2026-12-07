package com.yunke.whats4b.bean;
public class QQPosition {
    private String address;
    private String lat;
    private String lng;

    public QQPosition()
    {
        return;
    }

    public QQPosition(String p1, String p2, String p3)
    {
        this.address = p1;
        this.lat = p2;
        this.lng = p3;
        return;
    }

    public String getAddress()
    {
        return this.address;
    }

    public String getLat()
    {
        return this.lat;
    }

    public String getLng()
    {
        return this.lng;
    }

    public void setAddress(String p1)
    {
        this.address = p1;
        return;
    }

    public void setLat(String p1)
    {
        this.lat = p1;
        return;
    }

    public void setLng(String p1)
    {
        this.lng = p1;
        return;
    }
}
