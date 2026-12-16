package android.bluetooth.le;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class DistanceMeasurementParams implements Parcelable {
    public static final Parcelable.Creator<DistanceMeasurementParams> CREATOR = new Parcelable.Creator<DistanceMeasurementParams>() { // from class: android.bluetooth.le.DistanceMeasurementParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DistanceMeasurementParams createFromParcel(Parcel in) {
            Builder builder = new Builder((BluetoothDevice) in.readParcelable(null));
            builder.setDurationSeconds(in.readInt());
            builder.setFrequency(in.readInt());
            builder.setMethodId(in.readInt());
            builder.setChannelSoundingParams((ChannelSoundingParams) in.readParcelable(null));
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DistanceMeasurementParams[] newArray(int size) {
            return new DistanceMeasurementParams[size];
        }
    };
    private static final int REPORT_DURATION_DEFAULT = 60;
    private static final int REPORT_DURATION_MAX = 3600;

    @SystemApi
    public static final int REPORT_FREQUENCY_HIGH = 2;

    @SystemApi
    public static final int REPORT_FREQUENCY_LOW = 0;

    @SystemApi
    public static final int REPORT_FREQUENCY_MEDIUM = 1;
    private ChannelSoundingParams mChannelSoundingParams;
    private BluetoothDevice mDevice;
    private int mDuration;
    private int mFrequency;
    private int mMethodId;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface ReportFrequency {
    }

    public DistanceMeasurementParams(BluetoothDevice device, int duration, int frequency, int methodId, ChannelSoundingParams channelSoundingParams) {
        this.mDevice = null;
        this.mChannelSoundingParams = null;
        this.mDevice = (BluetoothDevice) Objects.requireNonNull(device);
        this.mDuration = duration;
        this.mFrequency = frequency;
        this.mMethodId = methodId;
        this.mChannelSoundingParams = channelSoundingParams;
    }

    @SystemApi
    public BluetoothDevice getDevice() {
        return this.mDevice;
    }

    @SystemApi
    public int getDurationSeconds() {
        return this.mDuration;
    }

    @SystemApi
    public int getFrequency() {
        return this.mFrequency;
    }

    @SystemApi
    public int getMethodId() {
        return this.mMethodId;
    }

    @SystemApi
    public ChannelSoundingParams getChannelSoundingParams() {
        return this.mChannelSoundingParams;
    }

    @SystemApi
    public static int getDefaultDurationSeconds() {
        return 60;
    }

    @SystemApi
    public static int getMaxDurationSeconds() {
        return REPORT_DURATION_MAX;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeParcelable(this.mDevice, 0);
        out.writeInt(this.mDuration);
        out.writeInt(this.mFrequency);
        out.writeInt(this.mMethodId);
        out.writeParcelable(this.mChannelSoundingParams, 0);
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private BluetoothDevice mDevice;
        private int mDuration = 60;
        private int mFrequency = 0;
        private int mMethodId = 1;
        private ChannelSoundingParams mChannelSoundingParams = null;

        public Builder(BluetoothDevice device) {
            this.mDevice = null;
            this.mDevice = (BluetoothDevice) Objects.requireNonNull(device);
        }

        @SystemApi
        public Builder setDurationSeconds(int duration) {
            if (duration < 0 || duration > DistanceMeasurementParams.getMaxDurationSeconds()) {
                throw new IllegalArgumentException("illegal duration " + duration);
            }
            this.mDuration = duration;
            return this;
        }

        @SystemApi
        public Builder setFrequency(int frequency) {
            switch (frequency) {
                case 0:
                case 1:
                case 2:
                    this.mFrequency = frequency;
                    return this;
                default:
                    throw new IllegalArgumentException("unknown frequency " + frequency);
            }
        }

        @SystemApi
        public Builder setMethodId(int methodId) {
            switch (methodId) {
                case 0:
                case 1:
                case 2:
                    this.mMethodId = methodId;
                    return this;
                default:
                    throw new IllegalArgumentException("unknown method id " + methodId);
            }
        }

        @SystemApi
        public Builder setChannelSoundingParams(ChannelSoundingParams channelSoundingParams) {
            this.mChannelSoundingParams = channelSoundingParams;
            return this;
        }

        @SystemApi
        public DistanceMeasurementParams build() {
            return new DistanceMeasurementParams(this.mDevice, this.mDuration, this.mFrequency, this.mMethodId, this.mChannelSoundingParams);
        }
    }
}
