package com.yunke.enterprisep.miui;
public abstract class IEnterpriseService$Stub extends android.os.Binder implements com.yunke.enterprisep.miui.IEnterpriseService {
    private static final String DESCRIPTOR = "com.yunke.enterprisep.miui.IEnterpriseService";
    static final int TRANSACTION_activeSim = 30;
    static final int TRANSACTION_backupData = 18;
    static final int TRANSACTION_bugReport = 56;
    static final int TRANSACTION_clearApplicationUserData = 19;
    static final int TRANSACTION_controlCellular = 68;
    static final int TRANSACTION_deletePackage = 16;
    static final int TRANSACTION_deletePackage1 = 62;
    static final int TRANSACTION_deviceReboot = 53;
    static final int TRANSACTION_deviceShutDown = 52;
    static final int TRANSACTION_disableCallLog = 37;
    static final int TRANSACTION_disablePhoneNumberHide = 33;
    static final int TRANSACTION_enableAccessibilityService = 17;
    static final int TRANSACTION_enableManageExternalStorage = 70;
    static final int TRANSACTION_enableNotifications = 20;
    static final int TRANSACTION_endCall = 44;
    static final int TRANSACTION_getAPIVersion = 50;
    static final int TRANSACTION_getApplicationBlackList = 11;
    static final int TRANSACTION_getApplicationRestriction = 8;
    static final int TRANSACTION_getApplicationSettings = 6;
    static final int TRANSACTION_getApplicationWhiteList = 12;
    static final int TRANSACTION_getAreaCode = 31;
    static final int TRANSACTION_getCallBlackList = 40;
    static final int TRANSACTION_getCallContactRestriction = 65;
    static final int TRANSACTION_getCallWhiteList = 42;
    static final int TRANSACTION_getCellularStatus = 67;
    static final int TRANSACTION_getControlStatus = 64;
    static final int TRANSACTION_getDecodeNumber = 1;
    static final int TRANSACTION_getDisallowedRunningAppList = 14;
    static final int TRANSACTION_getIMEI = 3;
    static final int TRANSACTION_getMEID = 4;
    static final int TRANSACTION_getOrigineNumber = 2;
    static final int TRANSACTION_getPhoneNumber = 29;
    static final int TRANSACTION_getSMSBlackList = 46;
    static final int TRANSACTION_getSMSContactRestriction = 66;
    static final int TRANSACTION_getSMSWhiteList = 48;
    static final int TRANSACTION_getXSpaceBlack = 23;
    static final int TRANSACTION_grantRuntimePermission = 27;
    static final int TRANSACTION_initVOIP = 61;
    static final int TRANSACTION_installPackage = 15;
    static final int TRANSACTION_installPackage1 = 63;
    static final int TRANSACTION_isAppInXSpace = 24;
    static final int TRANSACTION_isAutoRecordPhoneCall = 35;
    static final int TRANSACTION_isDeviceRoot = 51;
    static final int TRANSACTION_isPackageAlive = 28;
    static final int TRANSACTION_killProcess = 26;
    static final int TRANSACTION_recoveryFactory = 54;
    static final int TRANSACTION_registerAudioRecorderListener = 59;
    static final int TRANSACTION_registerAudioTrackListener = 60;
    static final int TRANSACTION_setApplicationBlackList = 9;
    static final int TRANSACTION_setApplicationEnabled = 25;
    static final int TRANSACTION_setApplicationRestriction = 7;
    static final int TRANSACTION_setApplicationSettings = 5;
    static final int TRANSACTION_setApplicationWhiteList = 10;
    static final int TRANSACTION_setBlackXSpace = 22;
    static final int TRANSACTION_setBootAnimation = 55;
    static final int TRANSACTION_setCallBlackList = 39;
    static final int TRANSACTION_setCallContactRestriction = 43;
    static final int TRANSACTION_setCallWhiteList = 41;
    static final int TRANSACTION_setControlStatus = 58;
    static final int TRANSACTION_setDefaultSMS = 38;
    static final int TRANSACTION_setDisallowedRunningAppList = 13;
    static final int TRANSACTION_setNotificaitonFilter = 21;
    static final int TRANSACTION_setNotificationBlackList = 69;
    static final int TRANSACTION_setPhoneCallAutoRecord = 34;
    static final int TRANSACTION_setPhoneCallAutoRecordDir = 36;
    static final int TRANSACTION_setPhoneNumberHide = 32;
    static final int TRANSACTION_setRestriction = 57;
    static final int TRANSACTION_setSMSBlackList = 45;
    static final int TRANSACTION_setSMSContactRestriction = 49;
    static final int TRANSACTION_setSMSWhiteList = 47;
    static final int TRANSACTION_startApp = 71;

    public IEnterpriseService$Stub()
    {
        this.attachInterface(this, "com.yunke.enterprisep.miui.IEnterpriseService");
        return;
    }

    public static com.yunke.enterprisep.miui.IEnterpriseService asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.enterprisep.miui.IEnterpriseService v0_2 = p2.queryLocalInterface("com.yunke.enterprisep.miui.IEnterpriseService");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.enterprisep.miui.IEnterpriseService))) {
                return new com.yunke.enterprisep.miui.IEnterpriseService$Stub$Proxy(p2);
            } else {
                return ((com.yunke.enterprisep.miui.IEnterpriseService) v0_2);
            }
        } else {
            return 0;
        }
    }

    public static com.yunke.enterprisep.miui.IEnterpriseService getDefaultImpl()
    {
        return com.yunke.enterprisep.miui.IEnterpriseService$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(com.yunke.enterprisep.miui.IEnterpriseService p1)
    {
        if (com.yunke.enterprisep.miui.IEnterpriseService$Stub$Proxy.sDefaultImpl != null) {
            throw new IllegalStateException("setDefaultImpl() called twice");
        } else {
            if (p1 == 0) {
                return 0;
            } else {
                com.yunke.enterprisep.miui.IEnterpriseService$Stub$Proxy.sDefaultImpl = p1;
                return 1;
            }
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p4, android.os.Parcel p5, android.os.Parcel p6, int p7)
    {
        if (p4 == 1598968902) {
            p6.writeString("com.yunke.enterprisep.miui.IEnterpriseService");
            return 1;
        } else {
            int v0_1 = 0;
            switch (p4) {
                case 1:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_78 = this.getDecodeNumber(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_78);
                    return 1;
                case 2:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_76 = this.getOrigineNumber(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_76);
                    return 1;
                case 3:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_74 = this.getIMEI(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_74);
                    return 1;
                case 4:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_72 = this.getMEID(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_72);
                    return 1;
                case 5:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setApplicationSettings(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 6:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_69 = this.getApplicationSettings(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    p6.writeInt(v4_69);
                    return 1;
                case 7:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setApplicationRestriction(p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 8:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_65 = this.getApplicationRestriction();
                    p6.writeNoException();
                    p6.writeInt(v4_65);
                    return 1;
                case 9:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setApplicationBlackList(p5.createStringArrayList(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 10:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setApplicationWhiteList(p5.createStringArrayList(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 11:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_62 = this.getApplicationBlackList(p5.readInt());
                    p6.writeNoException();
                    p6.writeStringList(v4_62);
                    return 1;
                case 12:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_60 = this.getApplicationWhiteList(p5.readInt());
                    p6.writeNoException();
                    p6.writeStringList(v4_60);
                    return 1;
                case 13:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setDisallowedRunningAppList(p5.createStringArrayList(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 14:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_56 = this.getDisallowedRunningAppList(p5.readInt());
                    p6.writeNoException();
                    p6.writeStringList(v4_56);
                    return 1;
                case 15:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.installPackage(p5.readString(), p5.readInt(), android.content.pm.IPackageInstallObserver2$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                    return 1;
                case 16:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.deletePackage(p5.readString(), p5.readInt(), android.content.pm.IPackageDeleteObserver$Stub.asInterface(p5.readStrongBinder()), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 17:
                    int v4_50;
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    if (p5.readInt() == 0) {
                        v4_50 = 0;
                    } else {
                        v4_50 = ((android.content.ComponentName) android.content.ComponentName.CREATOR.createFromParcel(p5));
                    }
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.enableAccessibilityService(v4_50, v0_1);
                    p6.writeNoException();
                    return 1;
                case 18:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.backupData(p5.readString(), p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 19:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.clearApplicationUserData(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 20:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_45 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.enableNotifications(v4_45, v0_1);
                    p6.writeNoException();
                    return 1;
                case 21:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_44 = p5.readString();
                    int v7_2 = p5.readString();
                    String v2_1 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setNotificaitonFilter(v4_44, v7_2, v2_1, v0_1);
                    p6.writeNoException();
                    return 1;
                case 22:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setBlackXSpace(p5.createStringArrayList());
                    p6.writeNoException();
                    return 1;
                case 23:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_42 = this.getXSpaceBlack();
                    p6.writeNoException();
                    p6.writeStringList(v4_42);
                    return 1;
                case 24:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_41 = this.isAppInXSpace(p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_41);
                    return 1;
                case 25:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_39 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setApplicationEnabled(v4_39, v0_1);
                    p6.writeNoException();
                    return 1;
                case 26:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.killProcess(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 27:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.grantRuntimePermission(p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 28:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_35 = this.isPackageAlive(p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_35);
                    return 1;
                case 29:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_33 = this.getPhoneNumber(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_33);
                    return 1;
                case 30:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.activeSim(p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 31:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_30 = this.getAreaCode(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_30);
                    return 1;
                case 32:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setPhoneNumberHide(p5.readHashMap(this.getClass().getClassLoader()), p5.readString());
                    p6.writeNoException();
                    return 1;
                case 33:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.disablePhoneNumberHide();
                    p6.writeNoException();
                    return 1;
                case 34:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setPhoneCallAutoRecord(v0_1);
                    p6.writeNoException();
                    return 1;
                case 35:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_23 = this.isAutoRecordPhoneCall();
                    p6.writeNoException();
                    p6.writeInt(v4_23);
                    return 1;
                case 36:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setPhoneCallAutoRecordDir(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 37:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.disableCallLog(v0_1);
                    p6.writeNoException();
                    return 1;
                case 38:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setDefaultSMS(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 39:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setCallBlackList(p5.createStringArrayList());
                    p6.writeNoException();
                    return 1;
                case 40:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_18 = this.getCallBlackList();
                    p6.writeNoException();
                    p6.writeStringList(v4_18);
                    return 1;
                case 41:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setCallWhiteList(p5.createStringArrayList());
                    p6.writeNoException();
                    return 1;
                case 42:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_16 = this.getCallWhiteList();
                    p6.writeNoException();
                    p6.writeStringList(v4_16);
                    return 1;
                case 43:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setCallContactRestriction(p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 44:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.endCall();
                    p6.writeNoException();
                    return 1;
                case 45:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setSMSBlackList(p5.createStringArrayList());
                    p6.writeNoException();
                    return 1;
                case 46:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_13 = this.getSMSBlackList();
                    p6.writeNoException();
                    p6.writeStringList(v4_13);
                    return 1;
                case 47:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setSMSWhiteList(p5.createStringArrayList());
                    p6.writeNoException();
                    return 1;
                case 48:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_11 = this.getSMSWhiteList();
                    p6.writeNoException();
                    p6.writeStringList(v4_11);
                    return 1;
                case 49:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setSMSContactRestriction(p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 50:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_8 = this.getAPIVersion();
                    p6.writeNoException();
                    p6.writeString(v4_8);
                    return 1;
                case 51:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_7 = this.isDeviceRoot();
                    p6.writeNoException();
                    p6.writeInt(v4_7);
                    return 1;
                case 52:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.deviceShutDown();
                    p6.writeNoException();
                    return 1;
                case 53:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.deviceReboot();
                    p6.writeNoException();
                    return 1;
                case 54:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.recoveryFactory(v0_1);
                    p6.writeNoException();
                    return 1;
                case 55:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setBootAnimation(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 56:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.bugReport();
                    p6.writeNoException();
                    return 1;
                case 57:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_4 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setRestriction(v4_4, v0_1);
                    p6.writeNoException();
                    return 1;
                case 58:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setControlStatus(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 59:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.registerAudioRecorderListener(com.yunke.enterprisep.miui.IVOIPRecorderCallback$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                    return 1;
                case 60:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.registerAudioTrackListener(com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                    return 1;
                case 61:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.initVOIP();
                    p6.writeNoException();
                    return 1;
                case 62:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.deletePackage1(p5.readString(), p5.readInt(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 63:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.installPackage1(p5.readString(), p5.readInt(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 64:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_81 = this.getControlStatus(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    p6.writeInt(v4_81);
                    return 1;
                case 65:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_68 = this.getCallContactRestriction();
                    p6.writeNoException();
                    p6.writeInt(v4_68);
                    return 1;
                case 66:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_57 = this.getSMSContactRestriction();
                    p6.writeNoException();
                    p6.writeInt(v4_57);
                    return 1;
                case 67:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_47 = this.getCellularStatus();
                    p6.writeNoException();
                    p6.writeInt(v4_47);
                    return 1;
                case 68:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.controlCellular(p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 69:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.setNotificationBlackList(p5.createStringArrayList());
                    p6.writeNoException();
                    return 1;
                case 70:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    int v4_9 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.enableManageExternalStorage(v4_9, v0_1);
                    p6.writeNoException();
                    return 1;
                case 71:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
                    this.startApp(p5.readString());
                    p6.writeNoException();
                    return 1;
                default:
                    return super.onTransact(p4, p5, p6, p7);
            }
        }
    }
}
