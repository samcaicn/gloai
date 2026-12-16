package android.media;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public class TranscodingRequestParcel implements Parcelable {
    public static final Parcelable.Creator<TranscodingRequestParcel> CREATOR = new Parcelable.Creator<TranscodingRequestParcel>() { // from class: android.media.TranscodingRequestParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodingRequestParcel createFromParcel(Parcel parcel) {
            TranscodingRequestParcel transcodingRequestParcel = new TranscodingRequestParcel();
            transcodingRequestParcel.readFromParcel(parcel);
            return transcodingRequestParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodingRequestParcel[] newArray(int i) {
            return new TranscodingRequestParcel[i];
        }
    };
    public String clientPackageName;
    public ParcelFileDescriptor destinationFd;
    public String destinationFilePath;
    public int priority;
    public TranscodingVideoTrackFormat requestedVideoTrackFormat;
    public ParcelFileDescriptor sourceFd;
    public String sourceFilePath;
    public TranscodingTestConfig testConfig;
    public int transcodingType;
    public int clientUid = -1;
    public int clientPid = -1;
    public boolean requestProgressUpdate = false;
    public boolean requestSessionEventUpdate = false;
    public boolean isForTesting = false;
    public boolean enableStats = false;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeString(this.sourceFilePath);
        parcel.writeTypedObject(this.sourceFd, i);
        parcel.writeString(this.destinationFilePath);
        parcel.writeTypedObject(this.destinationFd, i);
        parcel.writeInt(this.clientUid);
        parcel.writeInt(this.clientPid);
        parcel.writeString(this.clientPackageName);
        parcel.writeInt(this.transcodingType);
        parcel.writeTypedObject(this.requestedVideoTrackFormat, i);
        parcel.writeInt(this.priority);
        parcel.writeBoolean(this.requestProgressUpdate);
        parcel.writeBoolean(this.requestSessionEventUpdate);
        parcel.writeBoolean(this.isForTesting);
        parcel.writeTypedObject(this.testConfig, i);
        parcel.writeBoolean(this.enableStats);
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
                this.sourceFilePath = parcel.readString();
                if (parcel.dataPosition() - dataPosition < readInt) {
                    Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
                    this.sourceFd = (ParcelFileDescriptor) parcel.readTypedObject(creator);
                    if (parcel.dataPosition() - dataPosition < readInt) {
                        this.destinationFilePath = parcel.readString();
                        if (parcel.dataPosition() - dataPosition < readInt) {
                            this.destinationFd = (ParcelFileDescriptor) parcel.readTypedObject(creator);
                            if (parcel.dataPosition() - dataPosition < readInt) {
                                this.clientUid = parcel.readInt();
                                if (parcel.dataPosition() - dataPosition < readInt) {
                                    this.clientPid = parcel.readInt();
                                    if (parcel.dataPosition() - dataPosition < readInt) {
                                        this.clientPackageName = parcel.readString();
                                        if (parcel.dataPosition() - dataPosition < readInt) {
                                            this.transcodingType = parcel.readInt();
                                            if (parcel.dataPosition() - dataPosition < readInt) {
                                                this.requestedVideoTrackFormat = (TranscodingVideoTrackFormat) parcel.readTypedObject(TranscodingVideoTrackFormat.CREATOR);
                                                if (parcel.dataPosition() - dataPosition < readInt) {
                                                    this.priority = parcel.readInt();
                                                    if (parcel.dataPosition() - dataPosition < readInt) {
                                                        this.requestProgressUpdate = parcel.readBoolean();
                                                        if (parcel.dataPosition() - dataPosition < readInt) {
                                                            this.requestSessionEventUpdate = parcel.readBoolean();
                                                            if (parcel.dataPosition() - dataPosition < readInt) {
                                                                this.isForTesting = parcel.readBoolean();
                                                                if (parcel.dataPosition() - dataPosition < readInt) {
                                                                    this.testConfig = (TranscodingTestConfig) parcel.readTypedObject(TranscodingTestConfig.CREATOR);
                                                                    if (parcel.dataPosition() - dataPosition < readInt) {
                                                                        this.enableStats = parcel.readBoolean();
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return describeContents(this.testConfig) | describeContents(this.sourceFd) | describeContents(this.destinationFd) | describeContents(this.requestedVideoTrackFormat);
    }

    private int describeContents(Object obj) {
        if (obj != null && (obj instanceof Parcelable)) {
            return ((Parcelable) obj).describeContents();
        }
        return 0;
    }
}
