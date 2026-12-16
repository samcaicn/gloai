package android.nearby;

import android.annotation.SystemApi;
import android.os.Parcel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public abstract class BroadcastRequest {
    public static final int BROADCAST_TYPE_NEARBY_PRESENCE = 3;
    public static final int BROADCAST_TYPE_UNKNOWN = -1;
    public static final int MEDIUM_BLE = 1;
    public static final int PRESENCE_VERSION_UNKNOWN = -1;
    public static final int PRESENCE_VERSION_V0 = 0;
    public static final int PRESENCE_VERSION_V1 = 1;
    public static final int UNKNOWN_TX_POWER = -127;
    private final List<Integer> mMediums;
    private final int mTxPower;
    private final int mType;
    private final int mVersion;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface BroadcastType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface BroadcastVersion {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface Medium {
    }

    public static BroadcastRequest createFromParcel(Parcel in) {
        int type = in.readInt();
        switch (type) {
            case 3:
                return PresenceBroadcastRequest.createFromParcelBody(in);
            default:
                throw new IllegalStateException("Unexpected broadcast type (value " + type + ") in parcel.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BroadcastRequest(int type, int version, int txPower, List<Integer> mediums) {
        this.mType = type;
        this.mVersion = version;
        this.mTxPower = txPower;
        this.mMediums = mediums;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BroadcastRequest(int type, Parcel in) {
        this.mType = type;
        this.mVersion = in.readInt();
        this.mTxPower = in.readInt();
        this.mMediums = new ArrayList();
        in.readList(this.mMediums, Integer.class.getClassLoader(), Integer.class);
    }

    public int getType() {
        return this.mType;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public int getTxPower() {
        return this.mTxPower;
    }

    public List<Integer> getMediums() {
        return this.mMediums;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mType);
        dest.writeInt(this.mVersion);
        dest.writeInt(this.mTxPower);
        dest.writeList(this.mMediums);
    }
}
