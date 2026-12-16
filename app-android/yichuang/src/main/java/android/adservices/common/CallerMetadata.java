package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class CallerMetadata implements Parcelable {
    public static final Parcelable.Creator<CallerMetadata> CREATOR = new Parcelable.Creator<CallerMetadata>() { // from class: android.adservices.common.CallerMetadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CallerMetadata createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new CallerMetadata(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CallerMetadata[] newArray(int size) {
            return new CallerMetadata[size];
        }
    };
    private long mBinderElapsedTimestamp;

    private CallerMetadata(long binderElapsedTimestamp) {
        this.mBinderElapsedTimestamp = binderElapsedTimestamp;
    }

    private CallerMetadata(Parcel in) {
        this.mBinderElapsedTimestamp = in.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeLong(this.mBinderElapsedTimestamp);
    }

    public long getBinderElapsedTimestamp() {
        return this.mBinderElapsedTimestamp;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private long mBinderElapsedTimestamp;

        public Builder setBinderElapsedTimestamp(long binderElapsedTimestamp) {
            this.mBinderElapsedTimestamp = binderElapsedTimestamp;
            return this;
        }

        public CallerMetadata build() {
            return new CallerMetadata(this.mBinderElapsedTimestamp);
        }
    }
}
