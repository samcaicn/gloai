package com.yunke.enterprisep.service;
public interface IEnterpriseService implements android.os.IInterface {
    public static final String DESCRIPTOR = "com.yunke.enterprisep.service.IEnterpriseService";

    public abstract void backAppExternalDataVivo(String[] p0, String p1, String p2, int p3);

    public abstract boolean backupAppFilesVivo(String p0, String p1, String p2, int p3);

    public abstract void backupData(String p0, String p1, String p2, int p3);

    public abstract void backupDataVivo(String[] p0, String p1, String p2, int p3);

    public abstract void enableAccessibilityService(android.content.ComponentName p0);

    public abstract long getBackupAppFileAttrVivo(String p0, String p1);

    public abstract String getIMEI(int p0);

    public abstract String getMEID(int p0);

    public abstract long getMachineTime();

    public abstract void killProcess(String p0);

    public abstract void registerBackupCallback(com.yunke.enterprisep.service.IBackupCallback p0);

    public abstract boolean removeDeviceAdmin(android.content.ComponentName p0);

    public abstract boolean removeDeviceOwner(String p0);

    public abstract boolean setDeviceOwner(android.content.ComponentName p0, String p1);

    public abstract void setFullScreenGesturesRestriction(boolean p0);

    public abstract void unregisterBackupCallback(com.yunke.enterprisep.service.IBackupCallback p0);
}
