package vendor.oplus.hardware.stability.oplus_project;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusProject extends IInterface {
    public static final String DESCRIPTOR = "vendor$oplus$hardware$stability$oplus_project$IOplusProject".replace('$', '.');
    public static final String HASH = "40201a4cf51e3af6cc8f3f7337b6d601cb22a7d3";
    public static final int VERSION = 2;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    String get_dram_freq() throws RemoteException;

    int get_eng_version() throws RemoteException;

    String get_force_reboot() throws RemoteException;

    int get_ftmmode() throws RemoteException;

    String get_hungtask() throws RemoteException;

    String get_mt_gpio() throws RemoteException;

    String get_ocp() throws RemoteException;

    String get_opboot() throws RemoteException;

    int get_operator_name() throws RemoteException;

    String get_oplusocp_status(int i) throws RemoteException;

    String get_opluspoff_reason(int i) throws RemoteException;

    String get_opluspon_reason(int i) throws RemoteException;

    int get_pcb_version() throws RemoteException;

    String get_phoenix() throws RemoteException;

    String get_pmic_info() throws RemoteException;

    String get_poff_reason() throws RemoteException;

    String get_pon_reason() throws RemoteException;

    int get_project() throws RemoteException;

    int get_rf_type() throws RemoteException;

    int get_sau() throws RemoteException;

    String get_serial_ID() throws RemoteException;

    String get_shutdown_detect() throws RemoteException;

    boolean is_ufs_devices() throws RemoteException;

    String miscModule2Load() throws RemoteException;

    String miscModuleBlocklist() throws RemoteException;

    String miscReadLinkedModules() throws RemoteException;

    int[] readAgingData(int i) throws RemoteException;

    String read_theia_node(int i) throws RemoteException;

    boolean saveAgingData(int i, int[] iArr, int i2) throws RemoteException;

    boolean set_opboot(String str) throws RemoteException;

    boolean set_phoenix(String str) throws RemoteException;

    boolean set_shutdown_detect(String str) throws RemoteException;

    boolean write_theia_node(int i, String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IOplusProject {
        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int get_eng_version() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_force_reboot() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int get_ftmmode() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_hungtask() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_mt_gpio() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_ocp() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_opboot() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int get_operator_name() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_oplusocp_status(int pmic_id) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_opluspoff_reason(int pmic_id) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_opluspon_reason(int pmic_id) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int get_pcb_version() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_phoenix() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_pmic_info() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_poff_reason() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_pon_reason() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int get_project() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int get_rf_type() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int get_sau() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_serial_ID() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_shutdown_detect() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public boolean is_ufs_devices() throws RemoteException {
            return false;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String miscModule2Load() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String miscModuleBlocklist() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String miscReadLinkedModules() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int[] readAgingData(int type) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String read_theia_node(int theia_node_id) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public boolean saveAgingData(int type, int[] saveAgingData, int length) throws RemoteException {
            return false;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public boolean set_opboot(String opboot) throws RemoteException {
            return false;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public boolean set_phoenix(String monitoting_command) throws RemoteException {
            return false;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public boolean set_shutdown_detect(String shutdown_detect_vaule) throws RemoteException {
            return false;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public boolean write_theia_node(int theia_node_id, String theia_data) throws RemoteException {
            return false;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String get_dram_freq() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IOplusProject {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_get_dram_freq = 33;
        static final int TRANSACTION_get_eng_version = 1;
        static final int TRANSACTION_get_force_reboot = 2;
        static final int TRANSACTION_get_ftmmode = 3;
        static final int TRANSACTION_get_hungtask = 4;
        static final int TRANSACTION_get_mt_gpio = 5;
        static final int TRANSACTION_get_ocp = 6;
        static final int TRANSACTION_get_opboot = 7;
        static final int TRANSACTION_get_operator_name = 8;
        static final int TRANSACTION_get_oplusocp_status = 9;
        static final int TRANSACTION_get_opluspoff_reason = 10;
        static final int TRANSACTION_get_opluspon_reason = 11;
        static final int TRANSACTION_get_pcb_version = 12;
        static final int TRANSACTION_get_phoenix = 13;
        static final int TRANSACTION_get_pmic_info = 14;
        static final int TRANSACTION_get_poff_reason = 15;
        static final int TRANSACTION_get_pon_reason = 16;
        static final int TRANSACTION_get_project = 17;
        static final int TRANSACTION_get_rf_type = 18;
        static final int TRANSACTION_get_sau = 19;
        static final int TRANSACTION_get_serial_ID = 20;
        static final int TRANSACTION_get_shutdown_detect = 21;
        static final int TRANSACTION_is_ufs_devices = 22;
        static final int TRANSACTION_miscModule2Load = 23;
        static final int TRANSACTION_miscModuleBlocklist = 24;
        static final int TRANSACTION_miscReadLinkedModules = 25;
        static final int TRANSACTION_readAgingData = 26;
        static final int TRANSACTION_read_theia_node = 27;
        static final int TRANSACTION_saveAgingData = 28;
        static final int TRANSACTION_set_opboot = 29;
        static final int TRANSACTION_set_phoenix = 30;
        static final int TRANSACTION_set_shutdown_detect = 31;
        static final int TRANSACTION_write_theia_node = 32;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static IOplusProject asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusProject)) {
                return (IOplusProject) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String descriptor = DESCRIPTOR;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(descriptor);
            }
            if (code == 1598968902) {
                reply.writeString(descriptor);
                return true;
            }
            if (code == 16777215) {
                reply.writeNoException();
                reply.writeInt(getInterfaceVersion());
                return true;
            }
            if (code == TRANSACTION_getInterfaceHash) {
                reply.writeNoException();
                reply.writeString(getInterfaceHash());
                return true;
            }
            switch (code) {
                case 1:
                    int _result = get_eng_version();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _result2 = get_force_reboot();
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 3:
                    int _result3 = get_ftmmode();
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    String _result4 = get_hungtask();
                    reply.writeNoException();
                    reply.writeString(_result4);
                    return true;
                case 5:
                    String _result5 = get_mt_gpio();
                    reply.writeNoException();
                    reply.writeString(_result5);
                    return true;
                case 6:
                    String _result6 = get_ocp();
                    reply.writeNoException();
                    reply.writeString(_result6);
                    return true;
                case 7:
                    String _result7 = get_opboot();
                    reply.writeNoException();
                    reply.writeString(_result7);
                    return true;
                case 8:
                    int _result8 = get_operator_name();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 9:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result9 = get_oplusocp_status(_arg0);
                    reply.writeNoException();
                    reply.writeString(_result9);
                    return true;
                case 10:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result10 = get_opluspoff_reason(_arg02);
                    reply.writeNoException();
                    reply.writeString(_result10);
                    return true;
                case 11:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result11 = get_opluspon_reason(_arg03);
                    reply.writeNoException();
                    reply.writeString(_result11);
                    return true;
                case 12:
                    int _result12 = get_pcb_version();
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 13:
                    String _result13 = get_phoenix();
                    reply.writeNoException();
                    reply.writeString(_result13);
                    return true;
                case 14:
                    String _result14 = get_pmic_info();
                    reply.writeNoException();
                    reply.writeString(_result14);
                    return true;
                case 15:
                    String _result15 = get_poff_reason();
                    reply.writeNoException();
                    reply.writeString(_result15);
                    return true;
                case 16:
                    String _result16 = get_pon_reason();
                    reply.writeNoException();
                    reply.writeString(_result16);
                    return true;
                case 17:
                    int _result17 = get_project();
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 18:
                    int _result18 = get_rf_type();
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 19:
                    int _result19 = get_sau();
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 20:
                    String _result20 = get_serial_ID();
                    reply.writeNoException();
                    reply.writeString(_result20);
                    return true;
                case 21:
                    String _result21 = get_shutdown_detect();
                    reply.writeNoException();
                    reply.writeString(_result21);
                    return true;
                case 22:
                    boolean _result22 = is_ufs_devices();
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 23:
                    String _result23 = miscModule2Load();
                    reply.writeNoException();
                    reply.writeString(_result23);
                    return true;
                case 24:
                    String _result24 = miscModuleBlocklist();
                    reply.writeNoException();
                    reply.writeString(_result24);
                    return true;
                case 25:
                    String _result25 = miscReadLinkedModules();
                    reply.writeNoException();
                    reply.writeString(_result25);
                    return true;
                case 26:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    int[] _result26 = readAgingData(_arg04);
                    reply.writeNoException();
                    reply.writeIntArray(_result26);
                    return true;
                case 27:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result27 = read_theia_node(_arg05);
                    reply.writeNoException();
                    reply.writeString(_result27);
                    return true;
                case 28:
                    int _arg06 = data.readInt();
                    int[] _arg1 = data.createIntArray();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result28 = saveAgingData(_arg06, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 29:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result29 = set_opboot(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result29);
                    return true;
                case 30:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result30 = set_phoenix(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 31:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result31 = set_shutdown_detect(_arg09);
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 32:
                    int _arg010 = data.readInt();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result32 = write_theia_node(_arg010, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result32);
                    return true;
                case 33:
                    String _result33 = get_dram_freq();
                    reply.writeNoException();
                    reply.writeString(_result33);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IOplusProject {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = "-1";

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int get_eng_version() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_eng_version is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_force_reboot() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_force_reboot is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int get_ftmmode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_ftmmode is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_hungtask() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_hungtask is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_mt_gpio() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_mt_gpio is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_ocp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_ocp is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_opboot() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_opboot is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int get_operator_name() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_operator_name is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_oplusocp_status(int pmic_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(pmic_id);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_oplusocp_status is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_opluspoff_reason(int pmic_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(pmic_id);
                    boolean _status = this.mRemote.transact(10, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_opluspoff_reason is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_opluspon_reason(int pmic_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(pmic_id);
                    boolean _status = this.mRemote.transact(11, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_opluspon_reason is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int get_pcb_version() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(12, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_pcb_version is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_phoenix() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(13, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_phoenix is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_pmic_info() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(14, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_pmic_info is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_poff_reason() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(15, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_poff_reason is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_pon_reason() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(16, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_pon_reason is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int get_project() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(17, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_project is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int get_rf_type() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(18, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_rf_type is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int get_sau() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(19, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_sau is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_serial_ID() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(20, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_serial_ID is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_shutdown_detect() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(21, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_shutdown_detect is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public boolean is_ufs_devices() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(22, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method is_ufs_devices is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String miscModule2Load() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(23, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method miscModule2Load is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String miscModuleBlocklist() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(24, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method miscModuleBlocklist is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String miscReadLinkedModules() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(25, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method miscReadLinkedModules is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int[] readAgingData(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(type);
                    boolean _status = this.mRemote.transact(26, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readAgingData is unimplemented.");
                    }
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String read_theia_node(int theia_node_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(theia_node_id);
                    boolean _status = this.mRemote.transact(27, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method read_theia_node is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public boolean saveAgingData(int type, int[] saveAgingData, int length) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeIntArray(saveAgingData);
                    _data.writeInt(length);
                    boolean _status = this.mRemote.transact(28, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method saveAgingData is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public boolean set_opboot(String opboot) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(opboot);
                    boolean _status = this.mRemote.transact(29, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method set_opboot is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public boolean set_phoenix(String monitoting_command) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(monitoting_command);
                    boolean _status = this.mRemote.transact(30, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method set_phoenix is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public boolean set_shutdown_detect(String shutdown_detect_vaule) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(shutdown_detect_vaule);
                    boolean _status = this.mRemote.transact(31, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method set_shutdown_detect is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public boolean write_theia_node(int theia_node_id, String theia_data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(theia_node_id);
                    _data.writeString(theia_data);
                    boolean _status = this.mRemote.transact(32, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method write_theia_node is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public String get_dram_freq() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(33, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method get_dram_freq is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public int getInterfaceVersion() throws RemoteException {
                if (this.mCachedVersion == -1) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(16777215, data, reply, 0);
                        reply.readException();
                        this.mCachedVersion = reply.readInt();
                    } finally {
                        reply.recycle();
                        data.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // vendor.oplus.hardware.stability.oplus_project.IOplusProject
            public synchronized String getInterfaceHash() throws RemoteException {
                if ("-1".equals(this.mCachedHash)) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(Stub.TRANSACTION_getInterfaceHash, data, reply, 0);
                        reply.readException();
                        this.mCachedHash = reply.readString();
                        reply.recycle();
                        data.recycle();
                    } catch (Throwable th) {
                        reply.recycle();
                        data.recycle();
                        throw th;
                    }
                }
                return this.mCachedHash;
            }
        }
    }
}
