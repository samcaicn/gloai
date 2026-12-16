package android.nearby;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class BroadcastRequestParcelable implements Parcelable {
    public static final Parcelable.Creator<BroadcastRequestParcelable> CREATOR = new Parcelable.Creator<BroadcastRequestParcelable>() { // from class: android.nearby.BroadcastRequestParcelable.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastRequestParcelable createFromParcel(Parcel in) {
            return new BroadcastRequestParcelable(BroadcastRequest.createFromParcel(in));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BroadcastRequestParcelable[] newArray(int size) {
            return new BroadcastRequestParcelable[size];
        }
    };
    private final BroadcastRequest mBroadcastRequest;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BroadcastRequestParcelable(BroadcastRequest broadcastRequest) {
        this.mBroadcastRequest = broadcastRequest;
    }

    public BroadcastRequest getBroadcastRequest() {
        return this.mBroadcastRequest;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        this.mBroadcastRequest.writeToParcel(dest, flags);
    }
}
