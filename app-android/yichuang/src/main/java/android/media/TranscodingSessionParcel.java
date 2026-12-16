package android.media;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public class TranscodingSessionParcel implements Parcelable {
    public static final Parcelable.Creator<TranscodingSessionParcel> CREATOR = new Parcelable.Creator<TranscodingSessionParcel>() { // from class: android.media.TranscodingSessionParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodingSessionParcel createFromParcel(Parcel parcel) {
            TranscodingSessionParcel transcodingSessionParcel = new TranscodingSessionParcel();
            transcodingSessionParcel.readFromParcel(parcel);
            return transcodingSessionParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodingSessionParcel[] newArray(int i) {
            return new TranscodingSessionParcel[i];
        }
    };
    public TranscodingRequestParcel request;
    public TranscodingVideoTrackFormat videoTrackFormat;
    public int sessionId = 0;
    public int awaitNumberOfSessions = 0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeInt(this.sessionId);
        parcel.writeTypedObject(this.request, i);
        parcel.writeTypedObject(this.videoTrackFormat, i);
        parcel.writeInt(this.awaitNumberOfSessions);
        int dataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(dataPosition);
        parcel.writeInt(dataPosition2 - dataPosition);
        parcel.setDataPosition(dataPosition2);
    }

    public final void readFromParcel(Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        int readInt = parcel.readInt();
        try {
            if (readInt < 4) {
                throw new BadParcelableException("Parcelable too small");
            }
            if (parcel.dataPosition() - dataPosition < readInt) {
                this.sessionId = parcel.readInt();
                if (parcel.dataPosition() - dataPosition < readInt) {
                    this.request = (TranscodingRequestParcel) parcel.readTypedObject(TranscodingRequestParcel.CREATOR);
                    if (parcel.dataPosition() - dataPosition < readInt) {
                        this.videoTrackFormat = (TranscodingVideoTrackFormat) parcel.readTypedObject(TranscodingVideoTrackFormat.CREATOR);
                        if (parcel.dataPosition() - dataPosition < readInt) {
                            this.awaitNumberOfSessions = parcel.readInt();
                            if (dataPosition > Integer.MAX_VALUE - readInt) {
                                throw new BadParcelableException("Overflow in the size of parcelable");
                            }
                            parcel.setDataPosition(dataPosition + readInt);
                            return;
                        }
                        if (dataPosition > Integer.MAX_VALUE - readInt) {
                            throw new BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (dataPosition > Integer.MAX_VALUE - readInt) {
                        throw new BadParcelableException("Overflow in the size of parcelable");
                    }
                } else if (dataPosition > Integer.MAX_VALUE - readInt) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
            } else if (dataPosition > Integer.MAX_VALUE - readInt) {
                throw new BadParcelableException("Overflow in the size of parcelable");
            }
            parcel.setDataPosition(dataPosition + readInt);
        } catch (Throwable th) {
            if (dataPosition > Integer.MAX_VALUE - readInt) {
                throw new BadParcelableException("Overflow in the size of parcelable");
            }
            parcel.setDataPosition(dataPosition + readInt);
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return describeContents(this.videoTrackFormat) | describeContents(this.request);
    }

    private int describeContents(Object obj) {
        if (obj != null && (obj instanceof Parcelable)) {
            return ((Parcelable) obj).describeContents();
        }
        return 0;
    }
}
