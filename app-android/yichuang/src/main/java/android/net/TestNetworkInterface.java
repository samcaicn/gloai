package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import java.net.NetworkInterface;
import java.net.SocketException;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class TestNetworkInterface implements Parcelable {
    public static final Parcelable.Creator<TestNetworkInterface> CREATOR = new Parcelable.Creator<TestNetworkInterface>() { // from class: android.net.TestNetworkInterface.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestNetworkInterface createFromParcel(Parcel in) {
            return new TestNetworkInterface(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestNetworkInterface[] newArray(int size) {
            return new TestNetworkInterface[size];
        }
    };
    private static final String TAG = "TestNetworkInterface";
    private final ParcelFileDescriptor mFileDescriptor;
    private final String mInterfaceName;
    private final MacAddress mMacAddress;
    private final int mMtu;

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.mFileDescriptor != null ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeParcelable(this.mFileDescriptor, flags);
        out.writeString(this.mInterfaceName);
        out.writeParcelable(this.mMacAddress, flags);
        out.writeInt(this.mMtu);
    }

    public TestNetworkInterface(ParcelFileDescriptor pfd, String intf) {
        this.mFileDescriptor = pfd;
        this.mInterfaceName = intf;
        int mtu = 1500;
        try {
            NetworkInterface nif = NetworkInterface.getByName(this.mInterfaceName);
            byte[] hardwareAddress = nif.getHardwareAddress();
            macAddress = hardwareAddress != null ? MacAddress.fromBytes(nif.getHardwareAddress()) : null;
            mtu = nif.getMTU();
        } catch (SocketException e) {
            Log.e(TAG, "Failed to fetch MacAddress or MTU size from NetworkInterface", e);
        }
        this.mMacAddress = macAddress;
        this.mMtu = mtu;
    }

    private TestNetworkInterface(Parcel in) {
        this.mFileDescriptor = (ParcelFileDescriptor) in.readParcelable(ParcelFileDescriptor.class.getClassLoader());
        this.mInterfaceName = in.readString();
        this.mMacAddress = (MacAddress) in.readParcelable(MacAddress.class.getClassLoader());
        this.mMtu = in.readInt();
    }

    public ParcelFileDescriptor getFileDescriptor() {
        return this.mFileDescriptor;
    }

    public String getInterfaceName() {
        return this.mInterfaceName;
    }

    public MacAddress getMacAddress() {
        return this.mMacAddress;
    }

    public int getMtu() {
        return this.mMtu;
    }
}
