package android.bluetooth;

import android.annotation.SystemApi;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothQualityReport implements Parcelable {

    @SystemApi
    public static final Parcelable.Creator<BluetoothQualityReport> CREATOR = new Parcelable.Creator<BluetoothQualityReport>() { // from class: android.bluetooth.BluetoothQualityReport.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothQualityReport createFromParcel(Parcel in) {
            return new BluetoothQualityReport(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothQualityReport[] newArray(int size) {
            return new BluetoothQualityReport[size];
        }
    };

    @SystemApi
    public static final int QUALITY_REPORT_ID_A2DP_CHOPPY = 3;

    @SystemApi
    public static final int QUALITY_REPORT_ID_APPROACH_LSTO = 2;

    @SystemApi
    public static final int QUALITY_REPORT_ID_CONN_FAIL = 8;

    @SystemApi
    public static final int QUALITY_REPORT_ID_MONITOR = 1;

    @SystemApi
    public static final int QUALITY_REPORT_ID_SCO_CHOPPY = 4;
    private static final String TAG = "BluetoothQualityReport";
    private String mAddr;
    private BluetoothClass mBluetoothClass;
    private BqrCommon mBqrCommon;
    private BqrConnectFail mBqrConnectFail;
    private BqrVsA2dpChoppy mBqrVsA2dpChoppy;
    private BqrVsLsto mBqrVsLsto;
    private BqrVsScoChoppy mBqrVsScoChoppy;
    private int mLmpSubVer;
    private int mLmpVer;
    private int mManufacturerId;
    private String mName;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface QualityReportId {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public enum PacketType {
        INVALID,
        TYPE_ID,
        TYPE_NULL,
        TYPE_POLL,
        TYPE_FHS,
        TYPE_HV1,
        TYPE_HV2,
        TYPE_HV3,
        TYPE_DV,
        TYPE_EV3,
        TYPE_EV4,
        TYPE_EV5,
        TYPE_2EV3,
        TYPE_2EV5,
        TYPE_3EV3,
        TYPE_3EV5,
        TYPE_DM1,
        TYPE_DH1,
        TYPE_DM3,
        TYPE_DH3,
        TYPE_DM5,
        TYPE_DH5,
        TYPE_AUX1,
        TYPE_2DH1,
        TYPE_2DH3,
        TYPE_2DH5,
        TYPE_3DH1,
        TYPE_3DH3,
        TYPE_3DH5;

        private static PacketType[] sAllValues = values();

        static PacketType fromOrdinal(int n) {
            if (n < sAllValues.length) {
                return sAllValues[n];
            }
            return INVALID;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public enum ConnState {
        CONN_IDLE(0),
        CONN_ACTIVE(129),
        CONN_HOLD(2),
        CONN_SNIFF_IDLE(3),
        CONN_SNIFF_ACTIVE(132),
        CONN_SNIFF_MASTER_TRANSITION(133),
        CONN_PARK(6),
        CONN_PARK_PEND(71),
        CONN_UNPARK_PEND(8),
        CONN_UNPARK_ACTIVE(137),
        CONN_DISCONNECT_PENDING(74),
        CONN_PAGING(11),
        CONN_PAGE_SCAN(12),
        CONN_LOCAL_LOOPBACK(13),
        CONN_LE_ACTIVE(14),
        CONN_ANT_ACTIVE(15),
        CONN_TRIGGER_SCAN(16),
        CONN_RECONNECTING(17),
        CONN_SEMI_CONN(18);

        private static ConnState[] sAllStates = values();
        private final int mValue;

        ConnState(int val) {
            this.mValue = val;
        }

        public static String toString(int val) {
            for (ConnState state : sAllStates) {
                if (state.mValue == val) {
                    return state.toString();
                }
            }
            return "INVALID";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public enum LinkQuality {
        ULTRA_HIGH,
        HIGH,
        STANDARD,
        MEDIUM,
        LOW,
        INVALID;

        private static LinkQuality[] sAllValues = values();

        static LinkQuality fromOrdinal(int n) {
            if (n < sAllValues.length - 1) {
                return sAllValues[n];
            }
            return INVALID;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public enum AirMode {
        uLaw,
        aLaw,
        CVSD,
        transparent_msbc,
        INVALID;

        private static AirMode[] sAllValues = values();

        static AirMode fromOrdinal(int n) {
            if (n < sAllValues.length - 1) {
                return sAllValues[n];
            }
            return INVALID;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BluetoothQualityReport(String str, int i, int i2, int i3, String str2, BluetoothClass bluetoothClass, byte[] bArr) {
        this.mAddr = str;
        this.mLmpVer = i;
        this.mLmpSubVer = i2;
        this.mManufacturerId = i3;
        this.mName = str2;
        this.mBluetoothClass = bluetoothClass;
        Log.d(TAG, "raw length = " + bArr.length);
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        this.mBqrCommon = new BqrCommon(bArr, 0);
        int qualityReportId = this.mBqrCommon.getQualityReportId();
        if (qualityReportId == 1) {
            return;
        }
        int i4 = 55;
        if (qualityReportId == 2) {
            this.mBqrVsLsto = new BqrVsLsto(bArr, i4);
            return;
        }
        if (qualityReportId == 3) {
            this.mBqrVsA2dpChoppy = new BqrVsA2dpChoppy(bArr, i4);
        } else if (qualityReportId == 4) {
            this.mBqrVsScoChoppy = new BqrVsScoChoppy(bArr, i4);
        } else {
            if (qualityReportId == 8) {
                this.mBqrConnectFail = new BqrConnectFail(bArr, i4);
                return;
            }
            throw new IllegalArgumentException("BluetoothQualityReport: unknown quality report id:" + qualityReportId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BluetoothQualityReport(Parcel parcel) {
        this.mAddr = parcel.readString();
        this.mLmpVer = parcel.readInt();
        this.mLmpSubVer = parcel.readInt();
        this.mManufacturerId = parcel.readInt();
        this.mName = parcel.readString();
        this.mBluetoothClass = new BluetoothClass(parcel.readInt());
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        this.mBqrCommon = new BqrCommon(parcel);
        int qualityReportId = this.mBqrCommon.getQualityReportId();
        if (qualityReportId == 2) {
            this.mBqrVsLsto = new BqrVsLsto(parcel);
            return;
        }
        if (qualityReportId == 3) {
            this.mBqrVsA2dpChoppy = new BqrVsA2dpChoppy(parcel);
        } else if (qualityReportId == 4) {
            this.mBqrVsScoChoppy = new BqrVsScoChoppy(parcel);
        } else if (qualityReportId == 8) {
            this.mBqrConnectFail = new BqrConnectFail(parcel);
        }
    }

    @SystemApi
    public int getQualityReportId() {
        return this.mBqrCommon.getQualityReportId();
    }

    @SystemApi
    public static String qualityReportIdToString(int id) {
        return BqrCommon.qualityReportIdToString(id);
    }

    @SystemApi
    public String getRemoteAddress() {
        return this.mAddr;
    }

    @SystemApi
    public int getLmpVersion() {
        return this.mLmpVer;
    }

    @SystemApi
    public int getLmpSubVersion() {
        return this.mLmpSubVer;
    }

    @SystemApi
    public int getManufacturerId() {
        return this.mManufacturerId;
    }

    @SystemApi
    public String getRemoteName() {
        return this.mName;
    }

    @SystemApi
    public BluetoothClass getBluetoothClass() {
        return this.mBluetoothClass;
    }

    @SystemApi
    public BqrCommon getBqrCommon() {
        return this.mBqrCommon;
    }

    @SystemApi
    public Parcelable getBqrEvent() {
        if (this.mBqrCommon == null) {
            return null;
        }
        switch (this.mBqrCommon.getQualityReportId()) {
            case 1:
                return this.mBqrCommon;
            case 2:
                return this.mBqrVsLsto;
            case 3:
                return this.mBqrVsA2dpChoppy;
            case 4:
                return this.mBqrVsScoChoppy;
            case 5:
            case 6:
            case 7:
            default:
                return null;
            case 8:
                return this.mBqrConnectFail;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getLoggableAddressFromString(String address) {
        if (address == null) {
            return "00:00:00:00:00:00";
        }
        if (BluetoothAdapter.checkBluetoothAddress(address)) {
            return "xx:xx:xx:xx:" + address.substring(12);
        }
        Log.e(TAG, address + " is not a valid Bluetooth address");
        return "00:00:00:00:00:00";
    }

    @Override // android.os.Parcelable
    @SystemApi
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.mAddr);
        out.writeInt(this.mLmpVer);
        out.writeInt(this.mLmpSubVer);
        out.writeInt(this.mManufacturerId);
        out.writeString(this.mName);
        out.writeInt(this.mBluetoothClass.getClassOfDevice());
        this.mBqrCommon.writeToParcel(out, flags);
        int id = this.mBqrCommon.getQualityReportId();
        if (id == 2) {
            this.mBqrVsLsto.writeToParcel(out, flags);
            return;
        }
        if (id == 3) {
            this.mBqrVsA2dpChoppy.writeToParcel(out, flags);
        } else if (id == 4) {
            this.mBqrVsScoChoppy.writeToParcel(out, flags);
        } else if (id == 8) {
            this.mBqrConnectFail.writeToParcel(out, flags);
        }
    }

    public String toString() {
        String str = "BQR: {\n  mAddr: " + getLoggableAddressFromString(this.mAddr) + ", mLmpVer: " + String.format("0x%02X", Integer.valueOf(this.mLmpVer)) + ", mLmpSubVer: " + String.format("0x%04X", Integer.valueOf(this.mLmpSubVer)) + ", mManufacturerId: " + String.format("0x%04X", Integer.valueOf(this.mManufacturerId)) + ", mName: " + this.mName + ", mBluetoothClass: " + this.mBluetoothClass.toString() + ",\n" + this.mBqrCommon + "\n";
        int id = this.mBqrCommon.getQualityReportId();
        if (id == 2) {
            return str + this.mBqrVsLsto + "\n}";
        }
        if (id == 3) {
            return str + this.mBqrVsA2dpChoppy + "\n}";
        }
        if (id == 4) {
            return str + this.mBqrVsScoChoppy + "\n}";
        }
        if (id == 8) {
            return str + this.mBqrConnectFail + "\n}";
        }
        if (id == 1) {
            return str + "}";
        }
        return str;
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private int lmpSubVer;
        private int lmpVer;
        private int manufacturerId;
        private byte[] rawData;
        private String remoteAddr = "00:00:00:00:00:00";
        private String remoteName = InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
        private BluetoothClass bluetoothClass = new BluetoothClass(0);

        @SystemApi
        public Builder(byte[] rawData) {
            this.rawData = (byte[]) Objects.requireNonNull(rawData);
        }

        @SystemApi
        public Builder setRemoteAddress(String remoteAddr) {
            if (!BluetoothAdapter.checkBluetoothAddress(remoteAddr)) {
                Log.d(BluetoothQualityReport.TAG, "remote address is not a valid bluetooth address: " + remoteAddr);
            } else {
                this.remoteAddr = remoteAddr;
            }
            return this;
        }

        @SystemApi
        public Builder setLmpVersion(int lmpVer) {
            this.lmpVer = lmpVer;
            return this;
        }

        @SystemApi
        public Builder setLmpSubVersion(int lmpSubVer) {
            this.lmpSubVer = lmpSubVer;
            return this;
        }

        @SystemApi
        public Builder setManufacturerId(int manufacturerId) {
            this.manufacturerId = manufacturerId;
            return this;
        }

        @SystemApi
        public Builder setRemoteName(String remoteName) {
            if (remoteName == null) {
                Log.d(BluetoothQualityReport.TAG, "remote name is null");
            } else {
                this.remoteName = remoteName;
            }
            return this;
        }

        @SystemApi
        public Builder setBluetoothClass(BluetoothClass bluetoothClass) {
            if (bluetoothClass == null) {
                Log.d(BluetoothQualityReport.TAG, "remote bluetooth class is null");
            } else {
                this.bluetoothClass = bluetoothClass;
            }
            return this;
        }

        @SystemApi
        public BluetoothQualityReport build() {
            validateBluetoothQualityReport();
            return new BluetoothQualityReport(this.remoteAddr, this.lmpVer, this.lmpSubVer, this.manufacturerId, this.remoteName, this.bluetoothClass, this.rawData);
        }

        private void validateBluetoothQualityReport() {
            if (!BluetoothAdapter.checkBluetoothAddress(this.remoteAddr)) {
                Log.d(BluetoothQualityReport.TAG, "remote addr is invalid");
                this.remoteAddr = "00:00:00:00:00:00";
            }
            if (this.remoteName == null) {
                Log.d(BluetoothQualityReport.TAG, "remote name is null");
                this.remoteName = InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
            }
        }
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class BqrCommon implements Parcelable {
        static final int BQR_COMMON_LEN = 55;

        @SystemApi
        public static final int CONNECTION_ROLE_CENTRAL = 0;

        @SystemApi
        public static final int CONNECTION_ROLE_PERIPHERAL = 1;

        @SystemApi
        public static final Parcelable.Creator<BqrCommon> CREATOR = new Parcelable.Creator<BqrCommon>() { // from class: android.bluetooth.BluetoothQualityReport.BqrCommon.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrCommon createFromParcel(Parcel in) {
                return new BqrCommon(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrCommon[] newArray(int size) {
                return new BqrCommon[size];
            }
        };
        private static final String TAG = "BluetoothQualityReport.BqrCommon";
        private String mAddr;
        private int mAfhSelectUnidealChannelCount;
        private int mCalFailedItemCount;
        private int mConnectionHandle;
        private int mConnectionRole;
        private long mFlowOffCount;
        private long mLastFlowOnTimestamp;
        private long mLastTxAckTimestamp;
        private int mLsto;
        private long mNakCount;
        private long mNoRxCount;
        private long mOverflowCount;
        private int mPacketType;
        private long mPiconetClock;
        private int mQualityReportId;
        private long mRetransmissionCount;
        private int mRssi;
        private int mSnr;
        private int mTxPowerLevel;
        private long mUnderflowCount;
        private int mUnusedAfhChannelCount;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface ConnectionRole {
        }

        private BqrCommon(byte[] rawData, int offset) {
            if (rawData == null || rawData.length < offset + 55) {
                throw new IllegalArgumentException("BluetoothQualityReport.BqrCommon: BQR raw data length is abnormal.");
            }
            ByteBuffer bqrBuf = ByteBuffer.wrap(rawData, offset, rawData.length - offset).asReadOnlyBuffer();
            bqrBuf.order(ByteOrder.LITTLE_ENDIAN);
            this.mQualityReportId = bqrBuf.get() & 255;
            this.mPacketType = bqrBuf.get() & 255;
            this.mConnectionHandle = bqrBuf.getShort() & 65535;
            this.mConnectionRole = bqrBuf.get() & 255;
            this.mTxPowerLevel = bqrBuf.get() & 255;
            this.mRssi = bqrBuf.get();
            this.mSnr = bqrBuf.get();
            this.mUnusedAfhChannelCount = bqrBuf.get() & 255;
            this.mAfhSelectUnidealChannelCount = bqrBuf.get() & 255;
            this.mLsto = bqrBuf.getShort() & 65535;
            this.mPiconetClock = bqrBuf.getInt() & 4294967295L;
            this.mRetransmissionCount = bqrBuf.getInt() & 4294967295L;
            this.mNoRxCount = bqrBuf.getInt() & 4294967295L;
            this.mNakCount = bqrBuf.getInt() & 4294967295L;
            this.mLastTxAckTimestamp = bqrBuf.getInt() & 4294967295L;
            this.mFlowOffCount = bqrBuf.getInt() & 4294967295L;
            this.mLastFlowOnTimestamp = bqrBuf.getInt() & 4294967295L;
            this.mOverflowCount = bqrBuf.getInt() & 4294967295L;
            this.mUnderflowCount = bqrBuf.getInt() & 4294967295L;
            int currentOffset = bqrBuf.position();
            this.mAddr = String.format("%02X:%02X:%02X:%02X:%02X:%02X", Byte.valueOf(bqrBuf.get(currentOffset + 5)), Byte.valueOf(bqrBuf.get(currentOffset + 4)), Byte.valueOf(bqrBuf.get(currentOffset + 3)), Byte.valueOf(bqrBuf.get(currentOffset + 2)), Byte.valueOf(bqrBuf.get(currentOffset + 1)), Byte.valueOf(bqrBuf.get(currentOffset + 0)));
            bqrBuf.position(currentOffset + 6);
            this.mCalFailedItemCount = bqrBuf.get() & 255;
        }

        private BqrCommon(Parcel in) {
            this.mQualityReportId = in.readInt();
            this.mPacketType = in.readInt();
            this.mConnectionHandle = in.readInt();
            this.mConnectionRole = in.readInt();
            this.mTxPowerLevel = in.readInt();
            this.mRssi = in.readInt();
            this.mSnr = in.readInt();
            this.mUnusedAfhChannelCount = in.readInt();
            this.mAfhSelectUnidealChannelCount = in.readInt();
            this.mLsto = in.readInt();
            this.mPiconetClock = in.readLong();
            this.mRetransmissionCount = in.readLong();
            this.mNoRxCount = in.readLong();
            this.mNakCount = in.readLong();
            this.mLastTxAckTimestamp = in.readLong();
            this.mFlowOffCount = in.readLong();
            this.mLastFlowOnTimestamp = in.readLong();
            this.mOverflowCount = in.readLong();
            this.mUnderflowCount = in.readLong();
            this.mAddr = in.readString();
            this.mCalFailedItemCount = in.readInt();
        }

        int getQualityReportId() {
            return this.mQualityReportId;
        }

        static String qualityReportIdToString(int id) {
            switch (id) {
                case 1:
                    return "Quality monitor";
                case 2:
                    return "Approaching LSTO";
                case 3:
                    return "A2DP choppy";
                case 4:
                    return "SCO choppy";
                case 5:
                case 6:
                case 7:
                default:
                    return "INVALID";
                case 8:
                    return "Connect fail";
            }
        }

        @SystemApi
        public int getPacketType() {
            return this.mPacketType;
        }

        @SystemApi
        public static String packetTypeToString(int packetType) {
            PacketType type = PacketType.fromOrdinal(packetType);
            return type.toString();
        }

        @SystemApi
        public int getConnectionHandle() {
            return this.mConnectionHandle;
        }

        @SystemApi
        public int getConnectionRole() {
            return this.mConnectionRole;
        }

        @SystemApi
        public static String connectionRoleToString(int connectionRole) {
            if (connectionRole == 0) {
                return "Central";
            }
            if (connectionRole == 1) {
                return "Peripheral";
            }
            return "INVALID:" + connectionRole;
        }

        @SystemApi
        public int getTxPowerLevel() {
            return this.mTxPowerLevel;
        }

        @SystemApi
        public int getRssi() {
            return this.mRssi;
        }

        @SystemApi
        public int getSnr() {
            return this.mSnr;
        }

        @SystemApi
        public int getUnusedAfhChannelCount() {
            return this.mUnusedAfhChannelCount;
        }

        @SystemApi
        public int getAfhSelectUnidealChannelCount() {
            return this.mAfhSelectUnidealChannelCount;
        }

        @SystemApi
        public int getLsto() {
            return this.mLsto;
        }

        @SystemApi
        public long getPiconetClock() {
            return this.mPiconetClock;
        }

        @SystemApi
        public long getRetransmissionCount() {
            return this.mRetransmissionCount;
        }

        @SystemApi
        public long getNoRxCount() {
            return this.mNoRxCount;
        }

        @SystemApi
        public long getNakCount() {
            return this.mNakCount;
        }

        @SystemApi
        public long getLastTxAckTimestamp() {
            return this.mLastTxAckTimestamp;
        }

        @SystemApi
        public long getFlowOffCount() {
            return this.mFlowOffCount;
        }

        @SystemApi
        public long getLastFlowOnTimestamp() {
            return this.mLastFlowOnTimestamp;
        }

        @SystemApi
        public long getOverflowCount() {
            return this.mOverflowCount;
        }

        @SystemApi
        public long getUnderflowCount() {
            return this.mUnderflowCount;
        }

        @SystemApi
        public int getCalFailedItemCount() {
            return this.mCalFailedItemCount;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        @SystemApi
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mQualityReportId);
            dest.writeInt(this.mPacketType);
            dest.writeInt(this.mConnectionHandle);
            dest.writeInt(this.mConnectionRole);
            dest.writeInt(this.mTxPowerLevel);
            dest.writeInt(this.mRssi);
            dest.writeInt(this.mSnr);
            dest.writeInt(this.mUnusedAfhChannelCount);
            dest.writeInt(this.mAfhSelectUnidealChannelCount);
            dest.writeInt(this.mLsto);
            dest.writeLong(this.mPiconetClock);
            dest.writeLong(this.mRetransmissionCount);
            dest.writeLong(this.mNoRxCount);
            dest.writeLong(this.mNakCount);
            dest.writeLong(this.mLastTxAckTimestamp);
            dest.writeLong(this.mFlowOffCount);
            dest.writeLong(this.mLastFlowOnTimestamp);
            dest.writeLong(this.mOverflowCount);
            dest.writeLong(this.mUnderflowCount);
            dest.writeString(this.mAddr);
            dest.writeInt(this.mCalFailedItemCount);
        }

        public String toString() {
            String str = "  BqrCommon: {\n    mQualityReportId: " + qualityReportIdToString(getQualityReportId()) + "(" + String.format("0x%02X", Integer.valueOf(this.mQualityReportId)) + "), mPacketType: " + packetTypeToString(this.mPacketType) + "(" + String.format("0x%02X", Integer.valueOf(this.mPacketType)) + "), mConnectionHandle: " + String.format("0x%04X", Integer.valueOf(this.mConnectionHandle)) + ", mConnectionRole: " + getConnectionRole() + "(" + this.mConnectionRole + "), mTxPowerLevel: " + this.mTxPowerLevel + ", mRssi: " + this.mRssi + ", mSnr: " + this.mSnr + ", mUnusedAfhChannelCount: " + this.mUnusedAfhChannelCount + ",\n    mAfhSelectUnidealChannelCount: " + this.mAfhSelectUnidealChannelCount + ", mLsto: " + this.mLsto + ", mPiconetClock: " + String.format("0x%08X", Long.valueOf(this.mPiconetClock)) + ", mRetransmissionCount: " + this.mRetransmissionCount + ", mNoRxCount: " + this.mNoRxCount + ", mNakCount: " + this.mNakCount + ", mLastTxAckTimestamp: " + String.format("0x%08X", Long.valueOf(this.mLastTxAckTimestamp)) + ", mFlowOffCount: " + this.mFlowOffCount + ",\n    mLastFlowOnTimestamp: " + String.format("0x%08X", Long.valueOf(this.mLastFlowOnTimestamp)) + ", mOverflowCount: " + this.mOverflowCount + ", mUnderflowCount: " + this.mUnderflowCount + ", mAddr: " + BluetoothQualityReport.getLoggableAddressFromString(this.mAddr) + ", mCalFailedItemCount: " + this.mCalFailedItemCount + "\n  }";
            return str;
        }
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class BqrVsLsto implements Parcelable {
        private static final int BQR_VS_LSTO_LEN_AOSP = 23;

        @SystemApi
        public static final Parcelable.Creator<BqrVsLsto> CREATOR = new Parcelable.Creator<BqrVsLsto>() { // from class: android.bluetooth.BluetoothQualityReport.BqrVsLsto.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrVsLsto createFromParcel(Parcel in) {
                return new BqrVsLsto(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrVsLsto[] newArray(int size) {
                return new BqrVsLsto[size];
            }
        };
        private static final String TAG = "BluetoothQualityReport.BqrVsLsto";
        private long mBasebandStats;
        private int mConnState;
        private int mCxmDenials;
        private long mLastTxAckTimestamp;
        private long mNativeClock;
        private int mRfLoss;
        private long mSlotsUsed;
        private int mTxSkipped;

        private BqrVsLsto(byte[] rawData, int offset) {
            if (rawData == null || rawData.length < offset) {
                throw new IllegalArgumentException("BluetoothQualityReport.BqrVsLsto: BQR raw data length is abnormal.");
            }
            ByteBuffer bqrBuf = ByteBuffer.wrap(rawData, offset, rawData.length - offset).asReadOnlyBuffer();
            bqrBuf.order(ByteOrder.LITTLE_ENDIAN);
            if (rawData.length >= offset + 23) {
                this.mConnState = bqrBuf.get() & 255;
                this.mBasebandStats = bqrBuf.getInt() & 4294967295L;
                this.mSlotsUsed = bqrBuf.getInt() & 4294967295L;
                this.mCxmDenials = bqrBuf.getShort() & 65535;
                this.mTxSkipped = bqrBuf.getShort() & 65535;
                this.mRfLoss = bqrBuf.getShort() & 65535;
                this.mNativeClock = bqrBuf.getInt() & 4294967295L;
                this.mLastTxAckTimestamp = bqrBuf.getInt() & 4294967295L;
            }
        }

        private BqrVsLsto(Parcel in) {
            this.mConnState = in.readInt();
            this.mBasebandStats = in.readLong();
            this.mSlotsUsed = in.readLong();
            this.mCxmDenials = in.readInt();
            this.mTxSkipped = in.readInt();
            this.mRfLoss = in.readInt();
            this.mNativeClock = in.readLong();
            this.mLastTxAckTimestamp = in.readLong();
        }

        @SystemApi
        public int getConnState() {
            return this.mConnState;
        }

        @SystemApi
        public static String connStateToString(int connectionState) {
            return ConnState.toString(connectionState);
        }

        @SystemApi
        public long getBasebandStats() {
            return this.mBasebandStats;
        }

        @SystemApi
        public long getSlotsUsed() {
            return this.mSlotsUsed;
        }

        @SystemApi
        public int getCxmDenials() {
            return this.mCxmDenials;
        }

        @SystemApi
        public int getTxSkipped() {
            return this.mTxSkipped;
        }

        @SystemApi
        public int getRfLoss() {
            return this.mRfLoss;
        }

        @SystemApi
        public long getNativeClock() {
            return this.mNativeClock;
        }

        @SystemApi
        public long getLastTxAckTimestamp() {
            return this.mLastTxAckTimestamp;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        @SystemApi
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mConnState);
            dest.writeLong(this.mBasebandStats);
            dest.writeLong(this.mSlotsUsed);
            dest.writeInt(this.mCxmDenials);
            dest.writeInt(this.mTxSkipped);
            dest.writeInt(this.mRfLoss);
            dest.writeLong(this.mNativeClock);
            dest.writeLong(this.mLastTxAckTimestamp);
        }

        public String toString() {
            String str = "  BqrVsLsto: {\n    mConnState: " + connStateToString(getConnState()) + "(" + String.format("0x%02X", Integer.valueOf(this.mConnState)) + "), mBasebandStats: " + String.format("0x%08X", Long.valueOf(this.mBasebandStats)) + ", mSlotsUsed: " + this.mSlotsUsed + ", mCxmDenials: " + this.mCxmDenials + ", mTxSkipped: " + this.mTxSkipped + ", mRfLoss: " + this.mRfLoss + ", mNativeClock: " + String.format("0x%08X", Long.valueOf(this.mNativeClock)) + ", mLastTxAckTimestamp: " + String.format("0x%08X", Long.valueOf(this.mLastTxAckTimestamp)) + "\n  }";
            return str;
        }
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class BqrVsA2dpChoppy implements Parcelable {
        private static final int BQR_VS_A2DP_LEN_V4 = 6;
        private static final int BQR_VS_A2DP_LEN_V4_2 = 8;
        private static final int BQR_VS_A2DP_LEN_V4_3 = 16;

        @SystemApi
        public static final Parcelable.Creator<BqrVsA2dpChoppy> CREATOR = new Parcelable.Creator<BqrVsA2dpChoppy>() { // from class: android.bluetooth.BluetoothQualityReport.BqrVsA2dpChoppy.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrVsA2dpChoppy createFromParcel(Parcel in) {
                return new BqrVsA2dpChoppy(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrVsA2dpChoppy[] newArray(int size) {
                return new BqrVsA2dpChoppy[size];
            }
        };
        private static final String TAG = "BluetoothQualityReport.BqrVsA2dpChoppy";
        private int mAclTxQueueLength;
        private long mArrivalTime;
        private int mCnt_lv0;
        private int mCnt_lv1;
        private int mCnt_lv2;
        private int mGlitchCount;
        private int mLinkQuality;
        private int mRxCxmDenials;
        private long mScheduleTime;
        private int mTxCxmDenials;

        private BqrVsA2dpChoppy(byte[] rawData, int offset) {
            if (rawData == null || rawData.length < offset + 6) {
                throw new IllegalArgumentException("BluetoothQualityReport.BqrVsA2dpChoppy: BQR raw data length is abnormal.");
            }
            ByteBuffer bqrBuf = ByteBuffer.wrap(rawData, offset, rawData.length - offset).asReadOnlyBuffer();
            bqrBuf.order(ByteOrder.LITTLE_ENDIAN);
            if (rawData.length == offset + 6) {
                this.mCnt_lv0 = bqrBuf.getShort() & 65535;
                this.mCnt_lv1 = bqrBuf.getShort() & 65535;
                this.mCnt_lv2 = bqrBuf.getShort() & 65535;
            } else if (rawData.length == offset + 8) {
                this.mCnt_lv0 = bqrBuf.getInt() & (-1);
                this.mCnt_lv1 = bqrBuf.getShort() & 65535;
                this.mCnt_lv2 = bqrBuf.getShort() & 65535;
            } else {
                if (rawData.length == offset + 16) {
                    this.mArrivalTime = bqrBuf.getInt() & 4294967295L;
                    this.mScheduleTime = bqrBuf.getInt() & 4294967295L;
                    this.mGlitchCount = bqrBuf.getShort() & 65535;
                    this.mTxCxmDenials = bqrBuf.getShort() & 65535;
                    this.mRxCxmDenials = bqrBuf.getShort() & 65535;
                    this.mAclTxQueueLength = bqrBuf.get() & 255;
                    this.mLinkQuality = bqrBuf.get() & 255;
                    return;
                }
                throw new IllegalArgumentException("BluetoothQualityReport.BqrVsA2dpChoppy: BQR raw data length is abnormal.");
            }
        }

        private BqrVsA2dpChoppy(Parcel in) {
            this.mCnt_lv0 = in.readInt();
            this.mCnt_lv1 = in.readInt();
            this.mCnt_lv2 = in.readInt();
            this.mArrivalTime = in.readLong();
            this.mScheduleTime = in.readLong();
            this.mGlitchCount = in.readInt();
            this.mTxCxmDenials = in.readInt();
            this.mRxCxmDenials = in.readInt();
            this.mAclTxQueueLength = in.readInt();
            this.mLinkQuality = in.readInt();
        }

        @SystemApi
        public long getArrivalTime() {
            return this.mArrivalTime;
        }

        @SystemApi
        public long getScheduleTime() {
            return this.mScheduleTime;
        }

        @SystemApi
        public int getGlitchCount() {
            return this.mGlitchCount + this.mCnt_lv0;
        }

        @SystemApi
        public int getTxCxmDenials() {
            return this.mTxCxmDenials;
        }

        @SystemApi
        public int getRxCxmDenials() {
            return this.mRxCxmDenials;
        }

        @SystemApi
        public int getAclTxQueueLength() {
            return this.mAclTxQueueLength;
        }

        @SystemApi
        public int getLinkQuality() {
            return this.mLinkQuality;
        }

        @SystemApi
        public static String linkQualityToString(int linkQuality) {
            LinkQuality q = LinkQuality.fromOrdinal(linkQuality);
            return q.toString();
        }

        public int getGlitchCount_lv1() {
            return this.mCnt_lv1;
        }

        public int getGlitchCount_lv2() {
            return this.mCnt_lv2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        @SystemApi
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mCnt_lv0);
            dest.writeInt(this.mCnt_lv1);
            dest.writeInt(this.mCnt_lv2);
            dest.writeLong(this.mArrivalTime);
            dest.writeLong(this.mScheduleTime);
            dest.writeInt(this.mGlitchCount);
            dest.writeInt(this.mTxCxmDenials);
            dest.writeInt(this.mRxCxmDenials);
            dest.writeInt(this.mAclTxQueueLength);
            dest.writeInt(this.mLinkQuality);
        }

        public String toString() {
            String str = "  BqrVsA2dpChoppy: {\n, cnt_lv0: " + this.mCnt_lv0 + ", cnt_lv1: " + this.mCnt_lv1 + ", cnt_lv2: " + this.mCnt_lv2 + "    mArrivalTime: " + String.format("0x%08X", Long.valueOf(this.mArrivalTime)) + ", mScheduleTime: " + String.format("0x%08X", Long.valueOf(this.mScheduleTime)) + ", mGlitchCount: " + this.mGlitchCount + ", mTxCxmDenials: " + this.mTxCxmDenials + ", mRxCxmDenials: " + this.mRxCxmDenials + ", mAclTxQueueLength: " + this.mAclTxQueueLength + ", mLinkQuality: " + linkQualityToString(this.mLinkQuality) + "(" + String.format("0x%02X", Integer.valueOf(this.mLinkQuality)) + ")\n  }";
            return str;
        }
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class BqrVsScoChoppy implements Parcelable {
        private static final int BQR_VS_SCO_LEN_V4 = 88;
        private static final int BQR_VS_SCO_LEN_V4_2 = 96;
        private static final int BQR_VS_SCO_LEN_V4_3 = 33;

        @SystemApi
        public static final Parcelable.Creator<BqrVsScoChoppy> CREATOR = new Parcelable.Creator<BqrVsScoChoppy>() { // from class: android.bluetooth.BluetoothQualityReport.BqrVsScoChoppy.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrVsScoChoppy createFromParcel(Parcel in) {
                return new BqrVsScoChoppy(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrVsScoChoppy[] newArray(int size) {
                return new BqrVsScoChoppy[size];
            }
        };
        private static final String TAG = "BluetoothQualityReport.BqrVsScoChoppy";
        private int mAirFormat;
        int mCodecId;
        int mDut_no_tx_anchor_cnt;
        private int mGlitchCount;
        private int mGoodRxFrameCount;
        private int mInstanceCount;
        int mInterval;
        private int mIntervalEsco;
        private int mLateDispatch;
        private int mLpaIntrMiss;
        private int mMicIntrMiss;
        private int mMissedInstanceCount;
        int mNo_pkt_anchor_cnt;
        int mPacketType;
        int mPeer_nak_anchor_cnt;
        private int mPlcDiscardCount;
        private int mPlcFillCount;
        private int mRxCxmDenials;
        private int mRxRetransmitSlotCount;
        int mRx_choppy_point_cnt;
        int[] mRx_choppy_point_info_for_choppy_point_1;
        int[] mRx_choppy_point_info_for_choppy_point_2;
        int mRx_crc_error_anchor_cnt;
        int mRx_hec_error_anchor_cnt;
        int mRx_invalid_anchor_cnt;
        int mRx_poll_null_anchor_cnt;
        int mScheduler_skip_anchor_cnt;
        private int mSprIntrMiss;
        int mTotal_anchor_cnt;
        int mTransWindow;
        private int mTxAbortCount;
        private int mTxCxmDenials;
        private int mTxRetransmitSlotCount;
        int mTx_choppy_point_cnt;
        int[] mTx_choppy_point_info_for_choppy_point_1;
        int[] mTx_choppy_point_info_for_choppy_point_2;
        int mTx_invalid_anchor_cnt;
        int mTx_ok_peer_no_rsp_anchor_cnt;
        int mTx_poll_null_anchor_cnt;
        int mWifi_preempted_anchor_cnt;
        private int mWindowEsco;

        private BqrVsScoChoppy(byte[] rawData, int offset) {
            if (rawData == null || rawData.length < offset + 33) {
                throw new IllegalArgumentException("BluetoothQualityReport.BqrVsScoChoppy: BQR raw data length is abnormal.");
            }
            ByteBuffer bqrBuf = ByteBuffer.wrap(rawData, offset, rawData.length - offset).asReadOnlyBuffer();
            bqrBuf.order(ByteOrder.LITTLE_ENDIAN);
            this.mRx_choppy_point_info_for_choppy_point_1 = new int[2];
            this.mRx_choppy_point_info_for_choppy_point_2 = new int[2];
            this.mTx_choppy_point_info_for_choppy_point_1 = new int[2];
            this.mTx_choppy_point_info_for_choppy_point_2 = new int[2];
            if (rawData.length == offset + 88) {
                this.mCodecId = bqrBuf.get() & 255;
                this.mInterval = bqrBuf.get() & 255;
                this.mTransWindow = bqrBuf.get() & 255;
                this.mPacketType = bqrBuf.get() & 255;
                this.mTotal_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_invalid_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_poll_null_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_crc_error_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_hec_error_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mNo_pkt_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mScheduler_skip_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mWifi_preempted_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mTx_invalid_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mTx_poll_null_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mTx_ok_peer_no_rsp_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mPeer_nak_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mDut_no_tx_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_choppy_point_cnt = bqrBuf.getInt() & (-1);
                this.mTx_choppy_point_cnt = bqrBuf.getInt() & (-1);
                return;
            }
            if (rawData.length == offset + 96) {
                this.mCodecId = bqrBuf.get() & 255;
                this.mInterval = bqrBuf.get() & 255;
                this.mTransWindow = bqrBuf.get() & 255;
                this.mPacketType = bqrBuf.get() & 255;
                this.mTotal_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_invalid_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_poll_null_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_crc_error_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_hec_error_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mNo_pkt_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mScheduler_skip_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mWifi_preempted_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mTx_invalid_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mTx_poll_null_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mTx_ok_peer_no_rsp_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mPeer_nak_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mDut_no_tx_anchor_cnt = bqrBuf.getInt() & (-1);
                this.mRx_choppy_point_cnt = bqrBuf.getInt() & (-1);
                this.mTx_choppy_point_cnt = bqrBuf.getInt() & (-1);
                this.mRx_choppy_point_info_for_choppy_point_1[0] = bqrBuf.getInt() & (-1);
                this.mRx_choppy_point_info_for_choppy_point_1[1] = bqrBuf.getInt() & (-1);
                this.mRx_choppy_point_info_for_choppy_point_2[0] = bqrBuf.getInt() & (-1);
                this.mRx_choppy_point_info_for_choppy_point_2[1] = bqrBuf.getInt() & (-1);
                this.mTx_choppy_point_info_for_choppy_point_1[0] = bqrBuf.getInt() & (-1);
                this.mTx_choppy_point_info_for_choppy_point_1[1] = bqrBuf.getInt() & (-1);
                this.mTx_choppy_point_info_for_choppy_point_2[0] = bqrBuf.getInt() & (-1);
                this.mTx_choppy_point_info_for_choppy_point_2[1] = bqrBuf.getInt() & (-1);
                return;
            }
            if (rawData.length == offset + 33) {
                this.mGlitchCount = bqrBuf.getShort() & 65535;
                this.mIntervalEsco = bqrBuf.get() & 255;
                this.mWindowEsco = bqrBuf.get() & 255;
                this.mAirFormat = bqrBuf.get() & 255;
                this.mInstanceCount = bqrBuf.getShort() & 65535;
                this.mTxCxmDenials = bqrBuf.getShort() & 65535;
                this.mRxCxmDenials = bqrBuf.getShort() & 65535;
                this.mTxAbortCount = bqrBuf.getShort() & 65535;
                this.mLateDispatch = bqrBuf.getShort() & 65535;
                this.mMicIntrMiss = bqrBuf.getShort() & 65535;
                this.mLpaIntrMiss = bqrBuf.getShort() & 65535;
                this.mSprIntrMiss = bqrBuf.getShort() & 65535;
                this.mPlcFillCount = bqrBuf.getShort() & 65535;
                this.mPlcDiscardCount = bqrBuf.getShort() & 65535;
                this.mMissedInstanceCount = bqrBuf.getShort() & 65535;
                this.mTxRetransmitSlotCount = bqrBuf.getShort() & 65535;
                this.mRxRetransmitSlotCount = bqrBuf.getShort() & 65535;
                this.mGoodRxFrameCount = bqrBuf.getShort() & 65535;
                return;
            }
            throw new IllegalArgumentException("BluetoothQualityReport.BqrVsScoChoppy: BQR raw data length is abnormal.");
        }

        private BqrVsScoChoppy(Parcel in) {
            this.mRx_choppy_point_info_for_choppy_point_1 = new int[2];
            this.mRx_choppy_point_info_for_choppy_point_2 = new int[2];
            this.mTx_choppy_point_info_for_choppy_point_1 = new int[2];
            this.mTx_choppy_point_info_for_choppy_point_2 = new int[2];
            this.mCodecId = in.readInt();
            this.mInterval = in.readInt();
            this.mTransWindow = in.readInt();
            this.mPacketType = in.readInt();
            this.mTotal_anchor_cnt = in.readInt();
            this.mRx_invalid_anchor_cnt = in.readInt();
            this.mRx_poll_null_anchor_cnt = in.readInt();
            this.mRx_crc_error_anchor_cnt = in.readInt();
            this.mRx_hec_error_anchor_cnt = in.readInt();
            this.mNo_pkt_anchor_cnt = in.readInt();
            this.mScheduler_skip_anchor_cnt = in.readInt();
            this.mWifi_preempted_anchor_cnt = in.readInt();
            this.mTx_invalid_anchor_cnt = in.readInt();
            this.mTx_poll_null_anchor_cnt = in.readInt();
            this.mTx_ok_peer_no_rsp_anchor_cnt = in.readInt();
            this.mPeer_nak_anchor_cnt = in.readInt();
            this.mDut_no_tx_anchor_cnt = in.readInt();
            this.mRx_choppy_point_cnt = in.readInt();
            this.mTx_choppy_point_cnt = in.readInt();
            this.mRx_choppy_point_info_for_choppy_point_1[0] = in.readInt();
            this.mRx_choppy_point_info_for_choppy_point_1[1] = in.readInt();
            this.mRx_choppy_point_info_for_choppy_point_2[0] = in.readInt();
            this.mRx_choppy_point_info_for_choppy_point_2[1] = in.readInt();
            this.mTx_choppy_point_info_for_choppy_point_1[0] = in.readInt();
            this.mTx_choppy_point_info_for_choppy_point_1[1] = in.readInt();
            this.mTx_choppy_point_info_for_choppy_point_2[0] = in.readInt();
            this.mTx_choppy_point_info_for_choppy_point_2[1] = in.readInt();
            this.mGlitchCount = in.readInt();
            this.mIntervalEsco = in.readInt();
            this.mWindowEsco = in.readInt();
            this.mAirFormat = in.readInt();
            this.mInstanceCount = in.readInt();
            this.mTxCxmDenials = in.readInt();
            this.mRxCxmDenials = in.readInt();
            this.mTxAbortCount = in.readInt();
            this.mLateDispatch = in.readInt();
            this.mMicIntrMiss = in.readInt();
            this.mLpaIntrMiss = in.readInt();
            this.mSprIntrMiss = in.readInt();
            this.mPlcFillCount = in.readInt();
            this.mPlcDiscardCount = in.readInt();
            this.mMissedInstanceCount = in.readInt();
            this.mTxRetransmitSlotCount = in.readInt();
            this.mRxRetransmitSlotCount = in.readInt();
            this.mGoodRxFrameCount = in.readInt();
        }

        @SystemApi
        public int getGlitchCount() {
            return this.mGlitchCount + this.mRx_choppy_point_cnt + this.mTx_choppy_point_cnt;
        }

        @SystemApi
        public int getIntervalEsco() {
            return this.mIntervalEsco;
        }

        @SystemApi
        public int getWindowEsco() {
            return this.mWindowEsco;
        }

        @SystemApi
        public int getAirFormat() {
            return this.mAirFormat;
        }

        @SystemApi
        public static String airFormatToString(int airFormat) {
            AirMode m = AirMode.fromOrdinal(airFormat);
            return m.toString();
        }

        @SystemApi
        public int getInstanceCount() {
            return this.mInstanceCount;
        }

        @SystemApi
        public int getTxCxmDenials() {
            return this.mTxCxmDenials;
        }

        @SystemApi
        public int getRxCxmDenials() {
            return this.mRxCxmDenials;
        }

        @SystemApi
        public int getTxAbortCount() {
            return this.mTxAbortCount;
        }

        @SystemApi
        public int getLateDispatch() {
            return this.mLateDispatch;
        }

        @SystemApi
        public int getMicIntrMiss() {
            return this.mMicIntrMiss;
        }

        @SystemApi
        public int getLpaIntrMiss() {
            return this.mLpaIntrMiss;
        }

        @SystemApi
        public int getSprIntrMiss() {
            return this.mSprIntrMiss;
        }

        @SystemApi
        public int getPlcFillCount() {
            return this.mPlcFillCount;
        }

        @SystemApi
        public int getPlcDiscardCount() {
            return this.mPlcDiscardCount;
        }

        @SystemApi
        public int getMissedInstanceCount() {
            return this.mMissedInstanceCount;
        }

        @SystemApi
        public int getTxRetransmitSlotCount() {
            return this.mTxRetransmitSlotCount;
        }

        @SystemApi
        public int getRxRetransmitSlotCount() {
            return this.mRxRetransmitSlotCount;
        }

        @SystemApi
        public int getGoodRxFrameCount() {
            return this.mGoodRxFrameCount;
        }

        public int getCodecId() {
            return this.mInterval;
        }

        public int getTotalTxAnchorCount() {
            return this.mTotal_anchor_cnt;
        }

        public int getRxLostAnchorCount() {
            return this.mRx_invalid_anchor_cnt;
        }

        public int getRxPullNullAnchorCount() {
            return this.mRx_poll_null_anchor_cnt;
        }

        public int getRxCrcErrorAnchorCount() {
            return this.mRx_crc_error_anchor_cnt;
        }

        public int getRxHecErrorAnchorCount() {
            return this.mRx_hec_error_anchor_cnt;
        }

        public int getRxNoPacketAnchorCount() {
            return this.mNo_pkt_anchor_cnt;
        }

        public int getSchedulerSkipAnchorCount() {
            return this.mScheduler_skip_anchor_cnt;
        }

        public int getWifiPreemptedAnchorCount() {
            return this.mWifi_preempted_anchor_cnt;
        }

        public int getTxLostAnchorCount() {
            return this.mTx_invalid_anchor_cnt;
        }

        public int getTxPullNullAnchorCount() {
            return this.mTx_poll_null_anchor_cnt;
        }

        public int getTxNoResponseAnchorCount() {
            return this.mTx_ok_peer_no_rsp_anchor_cnt;
        }

        public int getTxNakAnchorCount() {
            return this.mPeer_nak_anchor_cnt;
        }

        public int getDutNoTxAnchorCount() {
            return this.mDut_no_tx_anchor_cnt;
        }

        public int getRxGlitchCount() {
            return this.mRx_choppy_point_cnt;
        }

        public int getTxGlitchCount() {
            return this.mTx_choppy_point_cnt;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        @SystemApi
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mCodecId);
            dest.writeInt(this.mInterval);
            dest.writeInt(this.mTransWindow);
            dest.writeInt(this.mPacketType);
            dest.writeInt(this.mTotal_anchor_cnt);
            dest.writeInt(this.mRx_invalid_anchor_cnt);
            dest.writeInt(this.mRx_poll_null_anchor_cnt);
            dest.writeInt(this.mRx_crc_error_anchor_cnt);
            dest.writeInt(this.mRx_hec_error_anchor_cnt);
            dest.writeInt(this.mNo_pkt_anchor_cnt);
            dest.writeInt(this.mScheduler_skip_anchor_cnt);
            dest.writeInt(this.mWifi_preempted_anchor_cnt);
            dest.writeInt(this.mTx_invalid_anchor_cnt);
            dest.writeInt(this.mTx_poll_null_anchor_cnt);
            dest.writeInt(this.mTx_ok_peer_no_rsp_anchor_cnt);
            dest.writeInt(this.mPeer_nak_anchor_cnt);
            dest.writeInt(this.mDut_no_tx_anchor_cnt);
            dest.writeInt(this.mRx_choppy_point_cnt);
            dest.writeInt(this.mTx_choppy_point_cnt);
            dest.writeInt(this.mRx_choppy_point_info_for_choppy_point_1[0]);
            dest.writeInt(this.mRx_choppy_point_info_for_choppy_point_1[1]);
            dest.writeInt(this.mRx_choppy_point_info_for_choppy_point_2[0]);
            dest.writeInt(this.mRx_choppy_point_info_for_choppy_point_2[1]);
            dest.writeInt(this.mTx_choppy_point_info_for_choppy_point_1[0]);
            dest.writeInt(this.mTx_choppy_point_info_for_choppy_point_1[1]);
            dest.writeInt(this.mTx_choppy_point_info_for_choppy_point_2[0]);
            dest.writeInt(this.mTx_choppy_point_info_for_choppy_point_2[1]);
            dest.writeInt(this.mGlitchCount);
            dest.writeInt(this.mIntervalEsco);
            dest.writeInt(this.mWindowEsco);
            dest.writeInt(this.mAirFormat);
            dest.writeInt(this.mInstanceCount);
            dest.writeInt(this.mTxCxmDenials);
            dest.writeInt(this.mRxCxmDenials);
            dest.writeInt(this.mTxAbortCount);
            dest.writeInt(this.mLateDispatch);
            dest.writeInt(this.mMicIntrMiss);
            dest.writeInt(this.mLpaIntrMiss);
            dest.writeInt(this.mSprIntrMiss);
            dest.writeInt(this.mPlcFillCount);
            dest.writeInt(this.mPlcDiscardCount);
            dest.writeInt(this.mMissedInstanceCount);
            dest.writeInt(this.mTxRetransmitSlotCount);
            dest.writeInt(this.mRxRetransmitSlotCount);
            dest.writeInt(this.mGoodRxFrameCount);
        }

        public String toString() {
            String str = "  BqrVsScoChoppy: {\nmCodecId: " + this.mCodecId + ", mInterval: " + this.mInterval + ", mTransWindow: " + this.mTransWindow + ", mPacketType: " + this.mPacketType + ",\n, mTotal_anchor_cnt: " + this.mTotal_anchor_cnt + ", mRx_invalid_anchor_cnt: " + this.mRx_invalid_anchor_cnt + ", mRx_poll_null_anchor_cnt: " + this.mRx_poll_null_anchor_cnt + ", mRx_crc_error_anchor_cnt: " + this.mRx_crc_error_anchor_cnt + ", mRx_hec_error_anchor_cnt: " + this.mRx_hec_error_anchor_cnt + ", mNo_pkt_anchor_cnt: " + this.mNo_pkt_anchor_cnt + ", mScheduler_skip_anchor_cnt: " + this.mScheduler_skip_anchor_cnt + ", mWifi_preempted_anchor_cnt: " + this.mWifi_preempted_anchor_cnt + ", mTx_invalid_anchor_cnt: " + this.mTx_invalid_anchor_cnt + ", mTx_poll_null_anchor_cnt: " + this.mTx_poll_null_anchor_cnt + ", mTx_ok_peer_no_rsp_anchor_cnt: " + this.mTx_ok_peer_no_rsp_anchor_cnt + ", mPeer_nak_anchor_cnt: " + this.mPeer_nak_anchor_cnt + ", mDut_no_tx_anchor_cnt: " + this.mDut_no_tx_anchor_cnt + ",\n, mRx_choppy_point_cnt: " + this.mRx_choppy_point_cnt + ", mTx_choppy_point_cnt: " + this.mTx_choppy_point_cnt + "    mGlitchCount: " + this.mGlitchCount + ", mIntervalEsco: " + this.mIntervalEsco + ", mWindowEsco: " + this.mWindowEsco + ", mAirFormat: " + airFormatToString(this.mAirFormat) + "(" + String.format("0x%02X", Integer.valueOf(this.mAirFormat)) + "), mInstanceCount: " + this.mInstanceCount + ", mTxCxmDenials: " + this.mTxCxmDenials + ", mRxCxmDenials: " + this.mRxCxmDenials + ", mTxAbortCount: " + this.mTxAbortCount + ",\n    mLateDispatch: " + this.mLateDispatch + ", mMicIntrMiss: " + this.mMicIntrMiss + ", mLpaIntrMiss: " + this.mLpaIntrMiss + ", mSprIntrMiss: " + this.mSprIntrMiss + ", mPlcFillCount: " + this.mPlcFillCount + ", mPlcDiscardCount: " + this.mPlcDiscardCount + ", mMissedInstanceCount: " + this.mMissedInstanceCount + ", mTxRetransmitSlotCount: " + this.mTxRetransmitSlotCount + ",\n    mRxRetransmitSlotCount: " + this.mRxRetransmitSlotCount + ", mGoodRxFrameCount: " + this.mGoodRxFrameCount + "\n  }";
            return str;
        }
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class BqrConnectFail implements Parcelable {

        @SystemApi
        public static final int CONNECT_FAIL_ID_ACL_ALREADY_EXIST = 11;

        @SystemApi
        public static final int CONNECT_FAIL_ID_CONNECTION_TIMEOUT = 8;

        @SystemApi
        public static final int CONNECT_FAIL_ID_CONTROLLER_BUSY = 58;

        @SystemApi
        public static final int CONNECT_FAIL_ID_NO_ERROR = 0;

        @SystemApi
        public static final int CONNECT_FAIL_ID_PAGE_TIMEOUT = 4;

        @SystemApi
        public static final Parcelable.Creator<BqrConnectFail> CREATOR = new Parcelable.Creator<BqrConnectFail>() { // from class: android.bluetooth.BluetoothQualityReport.BqrConnectFail.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrConnectFail createFromParcel(Parcel in) {
                return new BqrConnectFail(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BqrConnectFail[] newArray(int size) {
                return new BqrConnectFail[size];
            }
        };
        private static final String TAG = "BluetoothQualityReport.BqrConnectFail";
        private int mFailReason;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface ConnectFailId {
        }

        private BqrConnectFail(byte[] rawData, int offset) {
            if (rawData == null || rawData.length <= offset) {
                throw new IllegalArgumentException("BluetoothQualityReport.BqrConnectFail: BQR raw data length is abnormal.");
            }
            ByteBuffer bqrBuf = ByteBuffer.wrap(rawData, offset, rawData.length - offset).asReadOnlyBuffer();
            bqrBuf.order(ByteOrder.LITTLE_ENDIAN);
            this.mFailReason = bqrBuf.get() & 255;
        }

        private BqrConnectFail(Parcel in) {
            this.mFailReason = in.readInt();
        }

        @SystemApi
        public int getFailReason() {
            return this.mFailReason;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        @SystemApi
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mFailReason);
        }

        @SystemApi
        public static String connectFailIdToString(int id) {
            switch (id) {
                case 0:
                    return "No error";
                case 4:
                    return "Page Timeout";
                case 8:
                    return "Connection Timeout";
                case 11:
                    return "ACL already exists";
                case 58:
                    return "Controller busy";
                default:
                    return "INVALID";
            }
        }

        public String toString() {
            String str = "  BqrConnectFail: {\n    mFailReason: " + connectFailIdToString(this.mFailReason) + " (" + String.format("0x%02X", Integer.valueOf(this.mFailReason)) + ")\n  }";
            return str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public class BqrAntennaSwitch implements Parcelable {
        private static final String TAG = "BluetoothQualityReport.BqrAntennaSwitch";
        public int ant0_no_nak_count;
        public int ant0_no_rx_count;
        public int ant0_retransmission_count;
        public int ant0_rssi;
        public int ant0_switch_count;
        public int ant0_tx_count;
        public int ant0_tx_time;
        public int ant1_no_nak_count;
        public int ant1_no_rx_count;
        public int ant1_retransmission_count;
        public int ant1_rssi;
        public int ant1_switch_count;
        public int ant1_tx_count;
        public int ant1_tx_time;
        public int ant2_no_nak_count;
        public int ant2_no_rx_count;
        public int ant2_retransmission_count;
        public int ant2_rssi;
        public int ant2_switch_count;
        public int ant2_tx_count;
        public int ant2_tx_time;

        private BqrAntennaSwitch(byte[] rawData, int offset) {
            if (rawData == null || rawData.length < offset) {
                throw new IllegalArgumentException("BluetoothQualityReport.BqrAntennaSwitch: BQR raw data length is abnormal.");
            }
            ByteBuffer bqrBuf = ByteBuffer.wrap(rawData, offset, rawData.length - offset).asReadOnlyBuffer();
            bqrBuf.order(ByteOrder.LITTLE_ENDIAN);
            this.ant0_switch_count = bqrBuf.getInt() & (-1);
            this.ant0_rssi = bqrBuf.getInt() & (-1);
            this.ant0_tx_time = bqrBuf.getInt() & (-1);
            this.ant0_tx_count = bqrBuf.getInt() & (-1);
            this.ant0_retransmission_count = bqrBuf.getInt() & (-1);
            this.ant0_no_rx_count = bqrBuf.getInt() & (-1);
            this.ant0_no_nak_count = bqrBuf.getInt() & (-1);
            this.ant1_switch_count = bqrBuf.getInt() & (-1);
            this.ant1_rssi = bqrBuf.getInt() & (-1);
            this.ant1_tx_time = bqrBuf.getInt() & (-1);
            this.ant1_tx_count = bqrBuf.getInt() & (-1);
            this.ant1_retransmission_count = bqrBuf.getInt() & (-1);
            this.ant1_no_rx_count = bqrBuf.getInt() & (-1);
            this.ant1_no_nak_count = bqrBuf.getInt() & (-1);
            this.ant2_switch_count = bqrBuf.getInt() & (-1);
            this.ant2_rssi = bqrBuf.getInt() & (-1);
            this.ant2_tx_time = bqrBuf.getInt() & (-1);
            this.ant2_tx_count = bqrBuf.getInt() & (-1);
            this.ant2_retransmission_count = bqrBuf.getInt() & (-1);
            this.ant2_no_rx_count = bqrBuf.getInt() & (-1);
            this.ant2_no_nak_count = bqrBuf.getInt() & (-1);
        }

        private BqrAntennaSwitch(Parcel in) {
            this.ant0_switch_count = in.readInt();
            this.ant0_rssi = in.readInt();
            this.ant0_tx_time = in.readInt();
            this.ant0_tx_count = in.readInt();
            this.ant0_retransmission_count = in.readInt();
            this.ant0_no_rx_count = in.readInt();
            this.ant0_no_nak_count = in.readInt();
            this.ant1_switch_count = in.readInt();
            this.ant1_rssi = in.readInt();
            this.ant1_tx_time = in.readInt();
            this.ant1_tx_count = in.readInt();
            this.ant1_retransmission_count = in.readInt();
            this.ant1_no_rx_count = in.readInt();
            this.ant1_no_nak_count = in.readInt();
            this.ant2_switch_count = in.readInt();
            this.ant2_rssi = in.readInt();
            this.ant2_tx_time = in.readInt();
            this.ant2_tx_count = in.readInt();
            this.ant2_retransmission_count = in.readInt();
            this.ant2_no_rx_count = in.readInt();
            this.ant2_no_nak_count = in.readInt();
        }

        public int getAnt0SwitchCount() {
            return this.ant0_switch_count;
        }

        public int getAnt0Rssi() {
            return this.ant0_rssi;
        }

        public int getAnt0TxTime() {
            return this.ant0_tx_time;
        }

        public int getAnt0TxCount() {
            return this.ant0_tx_count;
        }

        public int getAnt0RetransmissionCount() {
            return this.ant0_retransmission_count;
        }

        public int getAnt0NoRxCount() {
            return this.ant0_no_rx_count;
        }

        public int getAnt0NoNakCount() {
            return this.ant0_no_nak_count;
        }

        public int getAnt1SwitchCount() {
            return this.ant1_switch_count;
        }

        public int getAnt1Rssi() {
            return this.ant1_rssi;
        }

        public int getAnt1TxTime() {
            return this.ant1_tx_time;
        }

        public int getAnt1TxCount() {
            return this.ant1_tx_count;
        }

        public int getAnt1RetransmissionCount() {
            return this.ant1_retransmission_count;
        }

        public int getAnt1NoRxCount() {
            return this.ant1_no_rx_count;
        }

        public int getAnt1NoNakCount() {
            return this.ant1_no_nak_count;
        }

        public int getAnt2SwitchCount() {
            return this.ant2_switch_count;
        }

        public int getAnt2Rssi() {
            return this.ant2_rssi;
        }

        public int getAnt2TxTime() {
            return this.ant2_tx_time;
        }

        public int getAnt2TxCount() {
            return this.ant2_tx_count;
        }

        public int getAnt2RetransmissionCount() {
            return this.ant2_retransmission_count;
        }

        public int getAnt2NoRxCount() {
            return this.ant2_no_rx_count;
        }

        public int getAnt2NoNakCount() {
            return this.ant2_no_nak_count;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.ant0_switch_count);
            dest.writeInt(this.ant0_rssi);
            dest.writeInt(this.ant0_tx_time);
            dest.writeInt(this.ant0_tx_count);
            dest.writeInt(this.ant0_retransmission_count);
            dest.writeInt(this.ant0_no_rx_count);
            dest.writeInt(this.ant0_no_nak_count);
            dest.writeInt(this.ant1_switch_count);
            dest.writeInt(this.ant1_rssi);
            dest.writeInt(this.ant1_tx_time);
            dest.writeInt(this.ant1_tx_count);
            dest.writeInt(this.ant1_retransmission_count);
            dest.writeInt(this.ant1_no_rx_count);
            dest.writeInt(this.ant1_no_nak_count);
            dest.writeInt(this.ant2_switch_count);
            dest.writeInt(this.ant2_rssi);
            dest.writeInt(this.ant2_tx_time);
            dest.writeInt(this.ant2_tx_count);
            dest.writeInt(this.ant2_retransmission_count);
            dest.writeInt(this.ant2_no_rx_count);
            dest.writeInt(this.ant2_no_nak_count);
        }

        public String toString() {
            String str = "  BqrAntennaSwitch: {\n, ant0_switch_count: " + this.ant0_switch_count + ", ant0_rssi: " + this.ant0_rssi + ", ant0_tx_time: " + this.ant0_tx_time + ", ant0_tx_count: " + this.ant0_tx_count + ", ant0_retransmission_count: " + this.ant0_retransmission_count + ", ant0_no_rx_count: " + this.ant0_no_rx_count + ", ant0_no_nak_count: " + this.ant0_no_nak_count + ", ant1_switch_count: " + this.ant1_switch_count + ", ant1_rssi: " + this.ant1_rssi + ", ant1_switch_count: " + this.ant1_switch_count + ", ant1_rssi: " + this.ant1_rssi + ", ant1_tx_time: " + this.ant1_tx_time + ", ant1_tx_count: " + this.ant1_tx_count + ", ant1_retransmission_count: " + this.ant1_retransmission_count + ", ant1_no_rx_count: " + this.ant1_no_rx_count + ", ant1_no_nak_count: " + this.ant1_no_nak_count + ", ant2_switch_count: " + this.ant2_switch_count + ", ant2_rssi: " + this.ant2_rssi + ", ant2_tx_time: " + this.ant2_tx_time + ", ant2_tx_count: " + this.ant2_tx_count + ", ant2_retransmission_count: " + this.ant2_retransmission_count + ", ant2_no_rx_count: " + this.ant2_no_rx_count + ", ant2_no_nak_count: " + this.ant2_no_nak_count + "\n  }";
            return str;
        }
    }
}
