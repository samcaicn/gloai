package android.bluetooth.le;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class ChannelSoundingParams implements Parcelable {
    public static final Parcelable.Creator<ChannelSoundingParams> CREATOR = new Parcelable.Creator<ChannelSoundingParams>() { // from class: android.bluetooth.le.ChannelSoundingParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChannelSoundingParams createFromParcel(Parcel in) {
            Builder builder = new Builder();
            builder.setSightType(in.readInt());
            builder.setLocationType(in.readInt());
            builder.setCsSecurityLevel(in.readInt());
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChannelSoundingParams[] newArray(int size) {
            return new ChannelSoundingParams[size];
        }
    };

    @SystemApi
    public static final int CS_SECURITY_LEVEL_FOUR = 4;

    @SystemApi
    public static final int CS_SECURITY_LEVEL_ONE = 1;

    @SystemApi
    public static final int CS_SECURITY_LEVEL_THREE = 3;

    @SystemApi
    public static final int CS_SECURITY_LEVEL_TWO = 2;

    @SystemApi
    public static final int CS_SECURITY_LEVEL_UNKNOWN = 0;

    @SystemApi
    public static final int LOCATION_TYPE_INDOOR = 1;

    @SystemApi
    public static final int LOCATION_TYPE_OUTDOOR = 2;

    @SystemApi
    public static final int LOCATION_TYPE_UNKNOWN = 0;

    @SystemApi
    public static final int SIGHT_TYPE_LINE_OF_SIGHT = 1;

    @SystemApi
    public static final int SIGHT_TYPE_NON_LINE_OF_SIGHT = 2;

    @SystemApi
    public static final int SIGHT_TYPE_UNKNOWN = 0;
    private int mCsSecurityLevel;
    private int mLocationType;
    private int mSightType;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface CsSecurityLevel {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface LocationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface SightType {
    }

    public ChannelSoundingParams(int sightType, int locationType, int csSecurityLevel) {
        this.mSightType = sightType;
        this.mLocationType = locationType;
        this.mCsSecurityLevel = csSecurityLevel;
    }

    @SystemApi
    public int getSightType() {
        return this.mSightType;
    }

    @SystemApi
    public int getLocationType() {
        return this.mLocationType;
    }

    @SystemApi
    public int getCsSecurityLevel() {
        return this.mCsSecurityLevel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mSightType);
        out.writeInt(this.mLocationType);
        out.writeInt(this.mCsSecurityLevel);
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private int mSightType = 0;
        private int mLocationType = 0;
        private int mCsSecurityLevel = 1;

        @SystemApi
        public Builder setSightType(int sightType) {
            switch (sightType) {
                case 0:
                case 1:
                case 2:
                    this.mSightType = sightType;
                    return this;
                default:
                    throw new IllegalArgumentException("unknown sight type " + sightType);
            }
        }

        @SystemApi
        public Builder setLocationType(int locationType) {
            switch (locationType) {
                case 0:
                case 1:
                case 2:
                    this.mLocationType = locationType;
                    return this;
                default:
                    throw new IllegalArgumentException("unknown location type " + locationType);
            }
        }

        @SystemApi
        public Builder setCsSecurityLevel(int csSecurityLevel) {
            switch (csSecurityLevel) {
                case 1:
                case 2:
                case 3:
                case 4:
                    this.mCsSecurityLevel = csSecurityLevel;
                    return this;
                default:
                    throw new IllegalArgumentException("unknown CS security level " + csSecurityLevel);
            }
        }

        @SystemApi
        public ChannelSoundingParams build() {
            return new ChannelSoundingParams(this.mSightType, this.mLocationType, this.mCsSecurityLevel);
        }
    }
}
