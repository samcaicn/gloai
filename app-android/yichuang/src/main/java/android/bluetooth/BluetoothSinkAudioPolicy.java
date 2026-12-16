package android.bluetooth;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothSinkAudioPolicy implements Parcelable {
    public static final Parcelable.Creator<BluetoothSinkAudioPolicy> CREATOR = new Parcelable.Creator<BluetoothSinkAudioPolicy>() { // from class: android.bluetooth.BluetoothSinkAudioPolicy.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothSinkAudioPolicy createFromParcel(Parcel in) {
            return new BluetoothSinkAudioPolicy(in.readInt(), in.readInt(), in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothSinkAudioPolicy[] newArray(int size) {
            return new BluetoothSinkAudioPolicy[size];
        }
    };
    public static final String HFP_SET_SINK_AUDIO_POLICY_ID = "SINKAUDIOPOLICY";

    @SystemApi
    public static final int POLICY_ALLOWED = 1;

    @SystemApi
    public static final int POLICY_NOT_ALLOWED = 2;

    @SystemApi
    public static final int POLICY_UNCONFIGURED = 0;
    private final int mCallEstablishPolicy;
    private final int mConnectingTimePolicy;
    private final int mInBandRingtonePolicy;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AudioPolicyValues {
    }

    public BluetoothSinkAudioPolicy(int callEstablishPolicy, int connectingTimePolicy, int inBandRingtonePolicy) {
        this.mCallEstablishPolicy = callEstablishPolicy;
        this.mConnectingTimePolicy = connectingTimePolicy;
        this.mInBandRingtonePolicy = inBandRingtonePolicy;
    }

    @SystemApi
    public int getCallEstablishPolicy() {
        return this.mCallEstablishPolicy;
    }

    @SystemApi
    public int getActiveDevicePolicyAfterConnection() {
        return this.mConnectingTimePolicy;
    }

    @SystemApi
    public int getInBandRingtonePolicy() {
        return this.mInBandRingtonePolicy;
    }

    public String toString() {
        return "BluetoothSinkAudioPolicy{mCallEstablishPolicy: " + this.mCallEstablishPolicy + ", mConnectingTimePolicy: " + this.mConnectingTimePolicy + ", mInBandRingtonePolicy: " + this.mInBandRingtonePolicy + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mCallEstablishPolicy);
        out.writeInt(this.mConnectingTimePolicy);
        out.writeInt(this.mInBandRingtonePolicy);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (!(o instanceof BluetoothSinkAudioPolicy)) {
            return false;
        }
        BluetoothSinkAudioPolicy other = (BluetoothSinkAudioPolicy) o;
        return other.mCallEstablishPolicy == this.mCallEstablishPolicy && other.mConnectingTimePolicy == this.mConnectingTimePolicy && other.mInBandRingtonePolicy == this.mInBandRingtonePolicy;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mCallEstablishPolicy), Integer.valueOf(this.mConnectingTimePolicy), Integer.valueOf(this.mInBandRingtonePolicy));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private int mCallEstablishPolicy;
        private int mConnectingTimePolicy;
        private int mInBandRingtonePolicy;

        public Builder() {
            this.mCallEstablishPolicy = 0;
            this.mConnectingTimePolicy = 0;
            this.mInBandRingtonePolicy = 0;
        }

        public Builder(BluetoothSinkAudioPolicy policies) {
            this.mCallEstablishPolicy = 0;
            this.mConnectingTimePolicy = 0;
            this.mInBandRingtonePolicy = 0;
            this.mCallEstablishPolicy = policies.mCallEstablishPolicy;
            this.mConnectingTimePolicy = policies.mConnectingTimePolicy;
            this.mInBandRingtonePolicy = policies.mInBandRingtonePolicy;
        }

        @SystemApi
        public Builder setCallEstablishPolicy(int callEstablishPolicy) {
            this.mCallEstablishPolicy = callEstablishPolicy;
            return this;
        }

        @SystemApi
        public Builder setActiveDevicePolicyAfterConnection(int connectingTimePolicy) {
            this.mConnectingTimePolicy = connectingTimePolicy;
            return this;
        }

        @SystemApi
        public Builder setInBandRingtonePolicy(int inBandRingtonePolicy) {
            this.mInBandRingtonePolicy = inBandRingtonePolicy;
            return this;
        }

        @SystemApi
        public BluetoothSinkAudioPolicy build() {
            return new BluetoothSinkAudioPolicy(this.mCallEstablishPolicy, this.mConnectingTimePolicy, this.mInBandRingtonePolicy);
        }
    }
}
