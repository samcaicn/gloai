package com.yunke.enterprisep.miui;
public interface IPhoneNumber implements android.os.IInterface {

    public abstract java.util.Map getCallLog(java.util.Map p0);

    public abstract String getDecodeNumber(String p0);

    public abstract String getIMEI(int p0);

    public abstract String getMEID(int p0);

    public abstract String getOrigineNumber(String p0);

    public abstract boolean isBipCrm();

    public abstract boolean isPhoneServiceAlive();

    public abstract void killProcess(String p0);

    public abstract boolean removeDeviceOwner(String p0);

    public abstract boolean setDeviceOwner(android.content.ComponentName p0, String p1);
}
