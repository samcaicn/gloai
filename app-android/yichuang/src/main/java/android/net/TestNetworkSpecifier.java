package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class TestNetworkSpecifier extends NetworkSpecifier implements Parcelable {
    public static final Parcelable.Creator<TestNetworkSpecifier> CREATOR = new Parcelable.Creator<TestNetworkSpecifier>() { // from class: android.net.TestNetworkSpecifier.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestNetworkSpecifier createFromParcel(Parcel in) {
            return new TestNetworkSpecifier(in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestNetworkSpecifier[] newArray(int size) {
            return new TestNetworkSpecifier[size];
        }
    };
    private final String mInterfaceName;

    public TestNetworkSpecifier(String interfaceName) {
        if (TextUtils.isEmpty(interfaceName)) {
            throw new IllegalArgumentException("Empty interfaceName");
        }
        this.mInterfaceName = interfaceName;
    }

    public String getInterfaceName() {
        return this.mInterfaceName;
    }

    public boolean canBeSatisfiedBy(NetworkSpecifier other) {
        return equals(other);
    }

    public boolean equals(Object o) {
        if (o instanceof TestNetworkSpecifier) {
            return TextUtils.equals(this.mInterfaceName, ((TestNetworkSpecifier) o).mInterfaceName);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.mInterfaceName);
    }

    public String toString() {
        return "TestNetworkSpecifier (" + this.mInterfaceName + ")";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mInterfaceName);
    }
}
