package com.yunke.enterprisep.miui;
public interface IEnterpriseService implements android.os.IInterface {

    public abstract void activeSim(int p0);

    public abstract void backupData(String p0, String p1, String p2, int p3);

    public abstract void bugReport();

    public abstract void clearApplicationUserData(String p0);

    public abstract void controlCellular(int p0);

    public abstract void deletePackage(String p0, int p1, android.content.pm.IPackageDeleteObserver p2, int p3);

    public abstract void deletePackage1(String p0, int p1, int p2);

    public abstract void deviceReboot();

    public abstract void deviceShutDown();

    public abstract void disableCallLog(boolean p0);

    public abstract void disablePhoneNumberHide();

    public abstract void enableAccessibilityService(android.content.ComponentName p0, boolean p1);

    public abstract void enableManageExternalStorage(String p0, boolean p1);

    public abstract void enableNotifications(String p0, boolean p1);

    public abstract void endCall();

    public abstract String getAPIVersion();

    public abstract java.util.List getApplicationBlackList(int p0);

    public abstract int getApplicationRestriction();

    public abstract int getApplicationSettings(String p0, int p1);

    public abstract java.util.List getApplicationWhiteList(int p0);

    public abstract String getAreaCode(String p0);

    public abstract java.util.List getCallBlackList();

    public abstract int getCallContactRestriction();

    public abstract java.util.List getCallWhiteList();

    public abstract int getCellularStatus();

    public abstract int getControlStatus(String p0, int p1);

    public abstract String getDecodeNumber(String p0);

    public abstract java.util.List getDisallowedRunningAppList(int p0);

    public abstract String getIMEI(int p0);

    public abstract String getMEID(int p0);

    public abstract String getOrigineNumber(String p0);

    public abstract String getPhoneNumber(int p0);

    public abstract java.util.List getSMSBlackList();

    public abstract int getSMSContactRestriction();

    public abstract java.util.List getSMSWhiteList();

    public abstract java.util.List getXSpaceBlack();

    public abstract void grantRuntimePermission(String p0, String p1, int p2);

    public abstract void initVOIP();

    public abstract void installPackage(String p0, int p1, android.content.pm.IPackageInstallObserver2 p2);

    public abstract void installPackage1(String p0, int p1, int p2);

    public abstract boolean isAppInXSpace(String p0);

    public abstract boolean isAutoRecordPhoneCall();

    public abstract boolean isDeviceRoot();

    public abstract boolean isPackageAlive(String p0);

    public abstract void killProcess(String p0);

    public abstract void recoveryFactory(boolean p0);

    public abstract void registerAudioRecorderListener(com.yunke.enterprisep.miui.IVOIPRecorderCallback p0);

    public abstract void registerAudioTrackListener(com.yunke.enterprisep.miui.IVOIPTrackCallback p0);

    public abstract void setApplicationBlackList(java.util.List p0, int p1);

    public abstract void setApplicationEnabled(String p0, boolean p1);

    public abstract void setApplicationRestriction(int p0);

    public abstract void setApplicationSettings(String p0, int p1);

    public abstract void setApplicationWhiteList(java.util.List p0, int p1);

    public abstract void setBlackXSpace(java.util.List p0);

    public abstract void setBootAnimation(String p0);

    public abstract void setCallBlackList(java.util.List p0);

    public abstract void setCallContactRestriction(int p0);

    public abstract void setCallWhiteList(java.util.List p0);

    public abstract void setControlStatus(String p0, int p1);

    public abstract void setDefaultSMS(String p0);

    public abstract void setDisallowedRunningAppList(java.util.List p0, int p1);

    public abstract void setNotificaitonFilter(String p0, String p1, String p2, boolean p3);

    public abstract void setNotificationBlackList(java.util.List p0);

    public abstract void setPhoneCallAutoRecord(boolean p0);

    public abstract void setPhoneCallAutoRecordDir(String p0);

    public abstract void setPhoneNumberHide(java.util.Map p0, String p1);

    public abstract void setRestriction(String p0, boolean p1);

    public abstract void setSMSBlackList(java.util.List p0);

    public abstract void setSMSContactRestriction(int p0);

    public abstract void setSMSWhiteList(java.util.List p0);

    public abstract void startApp(String p0);
}
