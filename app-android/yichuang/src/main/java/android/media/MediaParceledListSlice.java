package android.media;

import android.annotation.NonNull;
import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RequiresApi;
import java.util.Collections;
import java.util.List;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
@RequiresApi(TranscodingSessionPriority.kHigh)
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class MediaParceledListSlice<T extends Parcelable> extends BaseMediaParceledListSlice<T> {

    @NonNull
    public static final Parcelable.ClassLoaderCreator<MediaParceledListSlice> CREATOR = new Parcelable.ClassLoaderCreator<MediaParceledListSlice>() { // from class: android.media.MediaParceledListSlice.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public MediaParceledListSlice createFromParcel(Parcel parcel) {
            return new MediaParceledListSlice(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.ClassLoaderCreator
        public MediaParceledListSlice createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new MediaParceledListSlice(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        public MediaParceledListSlice[] newArray(int i) {
            return new MediaParceledListSlice[i];
        }
    };

    @Override // android.media.BaseMediaParceledListSlice
    public /* bridge */ /* synthetic */ List getList() {
        return super.getList();
    }

    @Override // android.media.BaseMediaParceledListSlice
    public /* bridge */ /* synthetic */ void setInlineCountLimit(int i) {
        super.setInlineCountLimit(i);
    }

    @Override // android.media.BaseMediaParceledListSlice, android.os.Parcelable
    public /* bridge */ /* synthetic */ void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    public MediaParceledListSlice(@NonNull List<T> list) {
        super(list);
    }

    private MediaParceledListSlice(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
    }

    @NonNull
    public static <T extends Parcelable> MediaParceledListSlice<T> emptyList() {
        return new MediaParceledListSlice<>(Collections.emptyList());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        List list = getList();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            i |= ((Parcelable) list.get(i2)).describeContents();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.media.BaseMediaParceledListSlice
    public void writeElement(T t, Parcel parcel, int i) {
        t.writeToParcel(parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.media.BaseMediaParceledListSlice
    public void writeParcelableCreator(T t, Parcel parcel) {
        parcel.writeParcelableCreator(t);
    }

    @Override // android.media.BaseMediaParceledListSlice
    Parcelable.Creator<?> readParcelableCreator(Parcel parcel, ClassLoader classLoader) {
        return parcel.readParcelableCreator(classLoader);
    }
}
