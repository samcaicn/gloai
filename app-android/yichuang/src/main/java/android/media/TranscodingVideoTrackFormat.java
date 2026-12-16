package android.media;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public class TranscodingVideoTrackFormat implements Parcelable {
    public static final Parcelable.Creator<TranscodingVideoTrackFormat> CREATOR = new Parcelable.Creator<TranscodingVideoTrackFormat>() { // from class: android.media.TranscodingVideoTrackFormat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodingVideoTrackFormat createFromParcel(Parcel parcel) {
            TranscodingVideoTrackFormat transcodingVideoTrackFormat = new TranscodingVideoTrackFormat();
            transcodingVideoTrackFormat.readFromParcel(parcel);
            return transcodingVideoTrackFormat;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodingVideoTrackFormat[] newArray(int i) {
            return new TranscodingVideoTrackFormat[i];
        }
    };
    public int codecType;
    public int width = -1;
    public int height = -1;
    public int bitrateBps = -1;
    public int profile = -1;
    public int level = -1;
    public int decoderOperatingRate = -1;
    public int encoderOperatingRate = -1;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeInt(this.codecType);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.bitrateBps);
        parcel.writeInt(this.profile);
        parcel.writeInt(this.level);
        parcel.writeInt(this.decoderOperatingRate);
        parcel.writeInt(this.encoderOperatingRate);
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
                this.codecType = parcel.readInt();
                if (parcel.dataPosition() - dataPosition < readInt) {
                    this.width = parcel.readInt();
                    if (parcel.dataPosition() - dataPosition < readInt) {
                        this.height = parcel.readInt();
                        if (parcel.dataPosition() - dataPosition < readInt) {
                            this.bitrateBps = parcel.readInt();
                            if (parcel.dataPosition() - dataPosition < readInt) {
                                this.profile = parcel.readInt();
                                if (parcel.dataPosition() - dataPosition < readInt) {
                                    this.level = parcel.readInt();
                                    if (parcel.dataPosition() - dataPosition < readInt) {
                                        this.decoderOperatingRate = parcel.readInt();
                                        if (parcel.dataPosition() - dataPosition < readInt) {
                                            this.encoderOperatingRate = parcel.readInt();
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
                        } else if (dataPosition > Integer.MAX_VALUE - readInt) {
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
}
