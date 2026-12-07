package com.yunke.enterprisep.service;
public abstract class IEnterpriseService$Stub extends android.os.Binder implements com.yunke.enterprisep.service.IEnterpriseService {
    static final int TRANSACTION_backAppExternalDataVivo = 7;
    static final int TRANSACTION_backupAppFilesVivo = 8;
    static final int TRANSACTION_backupData = 3;
    static final int TRANSACTION_backupDataVivo = 6;
    static final int TRANSACTION_enableAccessibilityService = 10;
    static final int TRANSACTION_getBackupAppFileAttrVivo = 9;
    static final int TRANSACTION_getIMEI = 1;
    static final int TRANSACTION_getMEID = 2;
    static final int TRANSACTION_getMachineTime = 11;
    static final int TRANSACTION_killProcess = 15;
    static final int TRANSACTION_registerBackupCallback = 4;
    static final int TRANSACTION_removeDeviceAdmin = 16;
    static final int TRANSACTION_removeDeviceOwner = 14;
    static final int TRANSACTION_setDeviceOwner = 13;
    static final int TRANSACTION_setFullScreenGesturesRestriction = 12;
    static final int TRANSACTION_unregisterBackupCallback = 5;

    public IEnterpriseService$Stub()
    {
        this.attachInterface(this, "com.yunke.enterprisep.service.IEnterpriseService");
        return;
    }

    public static com.yunke.enterprisep.service.IEnterpriseService asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.enterprisep.service.IEnterpriseService v0_2 = p2.queryLocalInterface("com.yunke.enterprisep.service.IEnterpriseService");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.enterprisep.service.IEnterpriseService))) {
                return new com.yunke.enterprisep.service.IEnterpriseService$Stub$Proxy(p2);
            } else {
                return ((com.yunke.enterprisep.service.IEnterpriseService) v0_2);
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
            p5.enforceInterface("com.yunke.enterprisep.service.IEnterpriseService");
        }
        if (p4 == 1598968902) {
            p6.writeString("com.yunke.enterprisep.service.IEnterpriseService");
            return 1;
        } else {
            switch (p4) {
                case 1:
                    int v4_8 = this.getIMEI(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_8);
                case 2:
                    int v4_6 = this.getMEID(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_6);
                    break;
                case 3:
                    this.backupData(p5.readString(), p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 4:
                    this.registerBackupCallback(com.yunke.enterprisep.service.IBackupCallback$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                    break;
                case 5:
                    this.unregisterBackupCallback(com.yunke.enterprisep.service.IBackupCallback$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                    break;
                case 6:
                    this.backupDataVivo(p5.createStringArray(), p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 7:
                    this.backAppExternalDataVivo(p5.createStringArray(), p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    break;
                case 8:
                    int v4_29 = this.backupAppFilesVivo(p5.readString(), p5.readString(), p5.readString(), p5.readInt());
                    p6.writeNoException();
                    p6.writeInt(v4_29);
                    break;
                case 9:
                    int v4_27 = this.getBackupAppFileAttrVivo(p5.readString(), p5.readString());
                    p6.writeNoException();
                    p6.writeLong(v4_27);
                    break;
                case 10:
                    this.enableAccessibilityService(((android.content.ComponentName) com.yunke.enterprisep.service.IEnterpriseService$_Parcel.access$000(p5, android.content.ComponentName.CREATOR)));
                    p6.writeNoException();
                    break;
                case 11:
                    int v4_22 = this.getMachineTime();
                    p6.writeNoException();
                    p6.writeLong(v4_22);
                    break;
                case 12:
                    int v4_21;
                    if (p5.readInt() == 0) {
                        v4_21 = 0;
                    } else {
                        v4_21 = 1;
                    }
                    this.setFullScreenGesturesRestriction(v4_21);
                    p6.writeNoException();
                    break;
                case 13:
                    int v4_19 = this.setDeviceOwner(((android.content.ComponentName) com.yunke.enterprisep.service.IEnterpriseService$_Parcel.access$000(p5, android.content.ComponentName.CREATOR)), p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_19);
                    break;
                case 14:
                    int v4_15 = this.removeDeviceOwner(p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_15);
                    break;
                case 15:
                    this.killProcess(p5.readString());
                    p6.writeNoException();
                    break;
                case 16:
                    int v4_12 = this.removeDeviceAdmin(((android.content.ComponentName) com.yunke.enterprisep.service.IEnterpriseService$_Parcel.access$000(p5, android.content.ComponentName.CREATOR)));
                    p6.writeNoException();
                    p6.writeInt(v4_12);
                    break;
                default:
                    return super.onTransact(p4, p5, p6, p7);
            }
            return 1;
        }
    }
}
