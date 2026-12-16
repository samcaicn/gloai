package android.net;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class EthernetNetworkManagementException extends RuntimeException implements Parcelable {
    public static final Parcelable.Creator<EthernetNetworkManagementException> CREATOR = new Parcelable.Creator<EthernetNetworkManagementException>() { // from class: android.net.EthernetNetworkManagementException.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EthernetNetworkManagementException[] newArray(int size) {
            return new EthernetNetworkManagementException[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EthernetNetworkManagementException createFromParcel(Parcel source) {
            return new EthernetNetworkManagementException(source.readString());
        }
    };

    public EthernetNetworkManagementException(String errorMessage) {
        super(errorMessage);
    }

    public int hashCode() {
        return Objects.hash(getMessage());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EthernetNetworkManagementException that = (EthernetNetworkManagementException) obj;
        return Objects.equals(getMessage(), that.getMessage());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getMessage());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
