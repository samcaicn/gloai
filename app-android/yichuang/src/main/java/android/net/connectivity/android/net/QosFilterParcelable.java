package android.net.connectivity.android.net;

import android.net.QosFilter;
import android.net.QosSocketInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class QosFilterParcelable implements Parcelable {
    private static final int NO_FILTER_PRESENT = 0;
    private static final int QOS_SOCKET_FILTER = 1;
    private final QosFilter mQosFilter;
    private static final String LOG_TAG = QosFilterParcelable.class.getSimpleName();
    public static final Parcelable.Creator<QosFilterParcelable> CREATOR = new Parcelable.Creator<QosFilterParcelable>() { // from class: android.net.connectivity.android.net.QosFilterParcelable.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QosFilterParcelable createFromParcel(Parcel in) {
            return new QosFilterParcelable(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public QosFilterParcelable[] newArray(int size) {
            return new QosFilterParcelable[size];
        }
    };

    public QosFilter getQosFilter() {
        return this.mQosFilter;
    }

    public QosFilterParcelable(QosFilter qosFilter) {
        Objects.requireNonNull(qosFilter, "qosFilter must be non-null");
        this.mQosFilter = qosFilter;
    }

    private QosFilterParcelable(Parcel in) {
        int filterParcelType = in.readInt();
        switch (filterParcelType) {
            case 1:
                this.mQosFilter = new QosSocketFilter(QosSocketInfo.CREATOR.createFromParcel(in));
                return;
            default:
                this.mQosFilter = null;
                return;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        if (this.mQosFilter instanceof QosSocketFilter) {
            dest.writeInt(1);
            QosSocketFilter qosSocketFilter = (QosSocketFilter) this.mQosFilter;
            qosSocketFilter.getQosSocketInfo().writeToParcelWithoutFd(dest, 0);
        } else {
            dest.writeInt(0);
            Log.e(LOG_TAG, "Parceling failed, unknown type of filter present: " + this.mQosFilter);
        }
    }
}
