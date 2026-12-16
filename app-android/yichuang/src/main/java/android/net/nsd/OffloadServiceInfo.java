package android.net.nsd;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.net.module.util.HexDump;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class OffloadServiceInfo implements Parcelable {
    public static final Parcelable.Creator<OffloadServiceInfo> CREATOR = new Parcelable.Creator<OffloadServiceInfo>() { // from class: android.net.nsd.OffloadServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OffloadServiceInfo createFromParcel(Parcel in) {
            return new OffloadServiceInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OffloadServiceInfo[] newArray(int size) {
            return new OffloadServiceInfo[size];
        }
    };
    private final String mHostname;
    private final Key mKey;
    private final byte[] mOffloadPayload;
    private final long mOffloadType;
    private final int mPriority;
    final List<String> mSubtypes;

    public OffloadServiceInfo(Key key, List<String> subtypes, String hostname, byte[] offloadPayload, int priority, long offloadType) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(subtypes);
        Objects.requireNonNull(hostname);
        this.mKey = key;
        this.mSubtypes = subtypes;
        this.mHostname = hostname;
        this.mOffloadPayload = offloadPayload;
        this.mPriority = priority;
        this.mOffloadType = offloadType;
    }

    public OffloadServiceInfo(Parcel in) {
        this.mKey = (Key) in.readParcelable(Key.class.getClassLoader(), Key.class);
        this.mSubtypes = in.createStringArrayList();
        this.mHostname = in.readString();
        this.mOffloadPayload = in.createByteArray();
        this.mPriority = in.readInt();
        this.mOffloadType = in.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mKey, flags);
        dest.writeStringList(this.mSubtypes);
        dest.writeString(this.mHostname);
        dest.writeByteArray(this.mOffloadPayload);
        dest.writeInt(this.mPriority);
        dest.writeLong(this.mOffloadType);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Key getKey() {
        return this.mKey;
    }

    public String getHostname() {
        return this.mHostname;
    }

    public List<String> getSubtypes() {
        return Collections.unmodifiableList(this.mSubtypes);
    }

    public byte[] getOffloadPayload() {
        if (this.mOffloadPayload == null) {
            return null;
        }
        return (byte[]) this.mOffloadPayload.clone();
    }

    public OffloadServiceInfo withOffloadPayload(byte[] offloadPayload) {
        return new OffloadServiceInfo(getKey(), getSubtypes(), getHostname(), offloadPayload, getPriority(), getOffloadType());
    }

    public long getOffloadType() {
        return this.mOffloadType;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public String toString() {
        return String.format("OffloadServiceInfo{ mOffloadServiceInfoKey=%s, mHostName=%s, mOffloadPayload=%s, mPriority=%d, mOffloadType=%d, mSubTypes=%s }", this.mKey, this.mHostname, HexDump.dumpHexString(this.mOffloadPayload), Integer.valueOf(this.mPriority), Long.valueOf(this.mOffloadType), this.mSubtypes.toString());
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OffloadServiceInfo)) {
            return false;
        }
        OffloadServiceInfo that = (OffloadServiceInfo) o;
        return this.mPriority == that.mPriority && this.mOffloadType == that.mOffloadType && this.mKey.equals(that.mKey) && this.mHostname.equals(that.mHostname) && Arrays.equals(this.mOffloadPayload, that.mOffloadPayload) && this.mSubtypes.equals(that.mSubtypes);
    }

    public int hashCode() {
        int result = Objects.hash(this.mKey, this.mHostname, Integer.valueOf(this.mPriority), Long.valueOf(this.mOffloadType), this.mSubtypes);
        return (result * 31) + Arrays.hashCode(this.mOffloadPayload);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Key implements Parcelable {
        public static final Parcelable.Creator<Key> CREATOR = new Parcelable.Creator<Key>() { // from class: android.net.nsd.OffloadServiceInfo.Key.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Key createFromParcel(Parcel in) {
                return new Key(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Key[] newArray(int size) {
                return new Key[size];
            }
        };
        private final String mServiceName;
        private final String mServiceType;

        public Key(String serviceName, String serviceType) {
            Objects.requireNonNull(serviceName);
            Objects.requireNonNull(serviceType);
            this.mServiceName = serviceName;
            this.mServiceType = serviceType;
        }

        public Key(Parcel in) {
            this.mServiceName = in.readString();
            this.mServiceType = in.readString();
        }

        public String getServiceName() {
            return this.mServiceName;
        }

        public String getServiceType() {
            return this.mServiceType;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.mServiceName);
            dest.writeString(this.mServiceType);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Key)) {
                return false;
            }
            Key that = (Key) o;
            return Objects.equals(this.mServiceName, that.mServiceName) && Objects.equals(this.mServiceType, that.mServiceType);
        }

        public int hashCode() {
            return Objects.hash(this.mServiceName, this.mServiceType);
        }

        public String toString() {
            return String.format("OffloadServiceInfoKey{ mServiceName=%s, mServiceType=%s }", this.mServiceName, this.mServiceType);
        }
    }
}
