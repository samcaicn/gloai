package com.yunke.enterprisep.miui;
public abstract class IEnterpriseService$Stub extends android.os.Binder implements com.yunke.enterprisep.miui.IEnterpriseService {
    static final int TRANSACTION_activeSim = 30;
    static final int TRANSACTION_backupData = 18;
    static final int TRANSACTION_bugReport = 56;
    static final int TRANSACTION_clearApplicationUserData = 19;
    static final int TRANSACTION_controlCellular = 65;
    static final int TRANSACTION_deletePackage = 16;
    static final int TRANSACTION_deletePackage1 = 59;
    static final int TRANSACTION_deviceReboot = 53;
    static final int TRANSACTION_deviceShutDown = 52;
    static final int TRANSACTION_disableCallLog = 37;
    static final int TRANSACTION_disablePhoneNumberHide = 33;
    static final int TRANSACTION_enableAccessibilityService = 17;
    static final int TRANSACTION_enableManageExternalStorage = 67;
    static final int TRANSACTION_enableNotifications = 20;
    static final int TRANSACTION_endCall = 44;
    static final int TRANSACTION_getAPIVersion = 50;
    static final int TRANSACTION_getApplicationBlackList = 11;
    static final int TRANSACTION_getApplicationRestriction = 8;
    static final int TRANSACTION_getApplicationSettings = 6;
    static final int TRANSACTION_getApplicationWhiteList = 12;
    static final int TRANSACTION_getAreaCode = 31;
    static final int TRANSACTION_getCallBlackList = 40;
    static final int TRANSACTION_getCallContactRestriction = 62;
    static final int TRANSACTION_getCallWhiteList = 42;
    static final int TRANSACTION_getCellularStatus = 64;
    static final int TRANSACTION_getControlStatus = 61;
    static final int TRANSACTION_getDecodeNumber = 1;
    static final int TRANSACTION_getDisallowedRunningAppList = 14;
    static final int TRANSACTION_getIMEI = 3;
    static final int TRANSACTION_getMEID = 4;
    static final int TRANSACTION_getOrigineNumber = 2;
    static final int TRANSACTION_getPhoneNumber = 29;
    static final int TRANSACTION_getSMSBlackList = 46;
    static final int TRANSACTION_getSMSContactRestriction = 63;
    static final int TRANSACTION_getSMSWhiteList = 48;
    static final int TRANSACTION_getXSpaceBlack = 23;
    static final int TRANSACTION_grantRuntimePermission = 27;
    static final int TRANSACTION_installPackage = 15;
    static final int TRANSACTION_installPackage1 = 60;
    static final int TRANSACTION_isAppInXSpace = 24;
    static final int TRANSACTION_isAutoRecordPhoneCall = 35;
    static final int TRANSACTION_isDeviceRoot = 51;
    static final int TRANSACTION_isPackageAlive = 28;
    static final int TRANSACTION_killProcess = 26;
    static final int TRANSACTION_recoveryFactory = 54;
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
    static final int TRANSACTION_setNotificationBlackList = 66;
    static final int TRANSACTION_setPhoneCallAutoRecord = 34;
    static final int TRANSACTION_setPhoneCallAutoRecordDir = 36;
    static final int TRANSACTION_setPhoneNumberHide = 32;
    static final int TRANSACTION_setRestriction = 57;
    static final int TRANSACTION_setSMSBlackList = 45;
    static final int TRANSACTION_setSMSContactRestriction = 49;
    static final int TRANSACTION_setSMSWhiteList = 47;
    static final int TRANSACTION_startApp = 68;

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

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p4, android.os.Parcel p5, android.os.Parcel p6, int p7)
    {
        if ((p4 >= 1) && (p4 <= 16777215)) {
            p5.enforceInterface("com.yunke.enterprisep.miui.IEnterpriseService");
        }
        if (p4 == 1598968902) {
            p6.writeString("com.yunke.enterprisep.miui.IEnterpriseService");
            return 1;
        } else {
            int v0_1 = 0;
            switch (p4) {
                case 1:
                    String v4_70 = this.getDecodeNumber(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_70);
                case 2:
                    String v4_68 = this.getOrigineNumber(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_68);
                    break;
                case 3:
                    String v4_66 = this.getIMEI(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_66);
                    break;
                case 4:
                    String v4_63 = this.getMEID(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_63);
                    break;
                case 5:
                    this.setApplicationSettings(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 6:
                    String v4_60 = this.getApplicationSettings(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    p6.writeInt(v4_60);
                    break;
                case 7:
                    this.setApplicationRestriction(p5.readInt());
                    p6.writeNoException();
                    break;
                case 8:
                    String v4_57 = this.getApplicationRestriction();
                    p6.writeNoException();
                    p6.writeInt(v4_57);
                    break;
                case 9:
                    this.setApplicationBlackList(p5.createStringArrayList(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 10:
                    this.setApplicationWhiteList(p5.createStringArrayList(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 11:
                    String v4_53 = this.getApplicationBlackList(p5.readInt());
                    p6.writeNoException();
                    p6.writeStringList(v4_53);
                    break;
                case 12:
                    String v4_51 = this.getApplicationWhiteList(p5.readInt());
                    p6.writeNoException();
                    p6.writeStringList(v4_51);
                    break;
                case 13:
                    this.setDisallowedRunningAppList(p5.createStringArrayList(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 14:
                    String v4_48 = this.getDisallowedRunningAppList(p5.readInt());
                    p6.writeNoException();
                    p6.writeStringList(v4_48);
                    break;
                case 15:
                    this.installPackage(p5.readString(), p5.readInt(), android.content.pm.IPackageInstallObserver2$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                    break;
                case 16:
                    this.deletePackage(p5.readString(), p5.readInt(), android.content.pm.IPackageDeleteObserver$Stub.asInterface(p5.readStrongBinder()), p5.readInt());
                    p6.writeNoException();
                    break;
                case 17:
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.enableAccessibilityService(((android.content.ComponentName) com.yunke.enterprisep.miui.IEnterpriseService$_Parcel.access$000(p5, android.content.ComponentName.CREATOR)), v0_1);
                    p6.writeNoException();
                    break;
                case 18:
                    this.backupData(p5.readString(), p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 19:
                    this.clearApplicationUserData(p5.readString());
                    p6.writeNoException();
                    break;
                case 20:
                    String v4_38 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.enableNotifications(v4_38, v0_1);
                    p6.writeNoException();
                    break;
                case 21:
                    String v4_36 = p5.readString();
                    int v7_2 = p5.readString();
                    String v2_0 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setNotificaitonFilter(v4_36, v7_2, v2_0, v0_1);
                    p6.writeNoException();
                    break;
                case 22:
                    this.setBlackXSpace(p5.createStringArrayList());
                    p6.writeNoException();
                    break;
                case 23:
                    String v4_34 = this.getXSpaceBlack();
                    p6.writeNoException();
                    p6.writeStringList(v4_34);
                    break;
                case 24:
                    String v4_33 = this.isAppInXSpace(p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_33);
                    break;
                case 25:
                    String v4_31 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setApplicationEnabled(v4_31, v0_1);
                    p6.writeNoException();
                    break;
                case 26:
                    this.killProcess(p5.readString());
                    p6.writeNoException();
                    break;
                case 27:
                    this.grantRuntimePermission(p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 28:
                    String v4_28 = this.isPackageAlive(p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_28);
                    break;
                case 29:
                    String v4_26 = this.getPhoneNumber(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_26);
                    break;
                case 30:
                    this.activeSim(p5.readInt());
                    p6.writeNoException();
                    break;
                case 31:
                    String v4_23 = this.getAreaCode(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_23);
                    break;
                case 32:
                    this.setPhoneNumberHide(p5.readHashMap(this.getClass().getClassLoader()), p5.readString());
                    p6.writeNoException();
                    break;
                case 33:
                    this.disablePhoneNumberHide();
                    p6.writeNoException();
                    break;
                case 34:
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setPhoneCallAutoRecord(v0_1);
                    p6.writeNoException();
                    break;
                case 35:
                    String v4_16 = this.isAutoRecordPhoneCall();
                    p6.writeNoException();
                    p6.writeInt(v4_16);
                    break;
                case 36:
                    this.setPhoneCallAutoRecordDir(p5.readString());
                    p6.writeNoException();
                    break;
                case 37:
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.disableCallLog(v0_1);
                    p6.writeNoException();
                    break;
                case 38:
                    this.setDefaultSMS(p5.readString());
                    p6.writeNoException();
                    break;
                case 39:
                    this.setCallBlackList(p5.createStringArrayList());
                    p6.writeNoException();
                    break;
                case 40:
                    String v4_11 = this.getCallBlackList();
                    p6.writeNoException();
                    p6.writeStringList(v4_11);
                    break;
                case 41:
                    this.setCallWhiteList(p5.createStringArrayList());
                    p6.writeNoException();
                    break;
                case 42:
                    String v4_9 = this.getCallWhiteList();
                    p6.writeNoException();
                    p6.writeStringList(v4_9);
                    break;
                case 43:
                    this.setCallContactRestriction(p5.readInt());
                    p6.writeNoException();
                    break;
                case 44:
                    this.endCall();
                    p6.writeNoException();
                    break;
                case 45:
                    this.setSMSBlackList(p5.createStringArrayList());
                    p6.writeNoException();
                    break;
                case 46:
                    String v4_5 = this.getSMSBlackList();
                    p6.writeNoException();
                    p6.writeStringList(v4_5);
                    break;
                case 47:
                    this.setSMSWhiteList(p5.createStringArrayList());
                    p6.writeNoException();
                    break;
                case 48:
                    String v4_3 = this.getSMSWhiteList();
                    p6.writeNoException();
                    p6.writeStringList(v4_3);
                    break;
                case 49:
                    this.setSMSContactRestriction(p5.readInt());
                    p6.writeNoException();
                    break;
                case 50:
                    String v4_1 = this.getAPIVersion();
                    p6.writeNoException();
                    p6.writeString(v4_1);
                    break;
                case 51:
                    String v4_81 = this.isDeviceRoot();
                    p6.writeNoException();
                    p6.writeInt(v4_81);
                    break;
                case 52:
                    this.deviceShutDown();
                    p6.writeNoException();
                    break;
                case 53:
                    this.deviceReboot();
                    p6.writeNoException();
                    break;
                case 54:
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.recoveryFactory(v0_1);
                    p6.writeNoException();
                    break;
                case 55:
                    this.setBootAnimation(p5.readString());
                    p6.writeNoException();
                    break;
                case 56:
                    this.bugReport();
                    p6.writeNoException();
                    break;
                case 57:
                    String v4_78 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.setRestriction(v4_78, v0_1);
                    p6.writeNoException();
                    break;
                case 58:
                    this.setControlStatus(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 59:
                    this.deletePackage1(p5.readString(), p5.readInt(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 60:
                    this.installPackage1(p5.readString(), p5.readInt(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 61:
                    String v4_74 = this.getControlStatus(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    p6.writeInt(v4_74);
                    break;
                case 62:
                    String v4_72 = this.getCallContactRestriction();
                    p6.writeNoException();
                    p6.writeInt(v4_72);
                    break;
                case 63:
                    String v4_64 = this.getSMSContactRestriction();
                    p6.writeNoException();
                    p6.writeInt(v4_64);
                    break;
                case 64:
                    String v4_54 = this.getCellularStatus();
                    p6.writeNoException();
                    p6.writeInt(v4_54);
                    break;
                case 65:
                    this.controlCellular(p5.readInt());
                    p6.writeNoException();
                    break;
                case 66:
                    this.setNotificationBlackList(p5.createStringArrayList());
                    p6.writeNoException();
                    break;
                case 67:
                    String v4_18 = p5.readString();
                    if (p5.readInt() != 0) {
                        v0_1 = 1;
                    }
                    this.enableManageExternalStorage(v4_18, v0_1);
                    p6.writeNoException();
                    break;
                case 68:
                    this.startApp(p5.readString());
                    p6.writeNoException();
                    break;
                default:
                    return super.onTransact(p4, p5, p6, p7);
            }
            return 1;
        }
    }
}
