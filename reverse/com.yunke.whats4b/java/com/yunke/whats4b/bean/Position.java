package com.yunke.whats4b.bean;
public class Position {
    public int _id;
    public double latitude;
    public double longitude;
    public String mAddr;
    public int mCooridnateType;
    public String mLocationDescribe;
    public String mPoi;
    public String timestr;

    public Position()
    {
        this.mCooridnateType = 1;
        return;
    }

    public Position(double p2, double p4, String p6, String p7, String p8, String p9, int p10)
    {
        boolean v2_1;
        this.mCooridnateType = 1;
        this.latitude = p2;
        this.longitude = p4;
        this.timestr = p6;
        if (!android.text.TextUtils.isEmpty(p7)) {
            v2_1 = p7;
        } else {
            v2_1 = "no value";
        }
        this.mAddr = v2_1;
        if (android.text.TextUtils.isEmpty(p7)) {
            p8 = "no value";
        }
        this.mLocationDescribe = p8;
        if (android.text.TextUtils.isEmpty(p7)) {
            p9 = "no value";
        }
        this.mPoi = p9;
        this.mCooridnateType = p10;
        return;
    }

    public String toString()
    {
        return new StringBuilder().append("latitude: ").append(this.latitude).append(" longitude=").append(this.longitude).append(" time=").append(this.timestr).append(" addr=").append(this.mAddr).append(" locationDescribe=").append(this.mLocationDescribe).append(" poi=").append(this.mPoi).append(" coordinate_type=").append(this.mCooridnateType).toString();
    }
}
