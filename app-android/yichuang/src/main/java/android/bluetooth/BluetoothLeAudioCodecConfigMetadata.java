package android.bluetooth;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothLeAudioCodecConfigMetadata;
import android.bluetooth.BluetoothUtils;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.bluetooth.flags.Flags;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothLeAudioCodecConfigMetadata implements Parcelable {
    private static final int AUDIO_CHANNEL_LOCATION_TYPE = 3;
    private static final int CONFIG_FRAME_DURATION_10000 = 1;
    private static final int CONFIG_FRAME_DURATION_7500 = 0;
    private static final int CONFIG_FRAME_DURATION_UNKNOWN = -1;
    private static final int CONFIG_SAMPLING_FREQUENCY_11025 = 9;
    private static final int CONFIG_SAMPLING_FREQUENCY_16000 = 3;
    private static final int CONFIG_SAMPLING_FREQUENCY_176400 = 13;
    private static final int CONFIG_SAMPLING_FREQUENCY_192000 = 14;
    private static final int CONFIG_SAMPLING_FREQUENCY_22050 = 10;
    private static final int CONFIG_SAMPLING_FREQUENCY_24000 = 5;
    private static final int CONFIG_SAMPLING_FREQUENCY_32000 = 6;
    private static final int CONFIG_SAMPLING_FREQUENCY_384000 = 15;
    private static final int CONFIG_SAMPLING_FREQUENCY_44100 = 7;
    private static final int CONFIG_SAMPLING_FREQUENCY_48000 = 8;
    private static final int CONFIG_SAMPLING_FREQUENCY_8000 = 1;
    private static final int CONFIG_SAMPLING_FREQUENCY_88200 = 11;
    private static final int CONFIG_SAMPLING_FREQUENCY_96000 = 12;
    private static final int CONFIG_SAMPLING_FREQUENCY_UNKNOWN = 0;

    @SystemApi
    public static final Parcelable.Creator<BluetoothLeAudioCodecConfigMetadata> CREATOR = new Parcelable.Creator<BluetoothLeAudioCodecConfigMetadata>() { // from class: android.bluetooth.BluetoothLeAudioCodecConfigMetadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothLeAudioCodecConfigMetadata createFromParcel(Parcel in) {
            byte[] rawMetadata;
            long audioLocation = in.readLong();
            int rawMetadataLen = in.readInt();
            if (rawMetadataLen != -1) {
                byte[] rawMetadata2 = new byte[rawMetadataLen];
                in.readByteArray(rawMetadata2);
                rawMetadata = rawMetadata2;
            } else {
                rawMetadata = new byte[0];
            }
            int sampleRate = in.readInt();
            int frameDuration = in.readInt();
            int octetsPerFrame = in.readInt();
            return new BluetoothLeAudioCodecConfigMetadata(audioLocation, sampleRate, frameDuration, octetsPerFrame, rawMetadata);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BluetoothLeAudioCodecConfigMetadata[] newArray(int size) {
            return new BluetoothLeAudioCodecConfigMetadata[size];
        }
    };
    private static final int FRAME_DURATION_TYPE = 2;
    private static final int OCTETS_PER_FRAME_TYPE = 4;
    private static final int SAMPLING_FREQUENCY_TYPE = 1;
    private final long mAudioLocation;
    private final int mFrameDuration;
    private final int mOctetsPerFrame;
    private final byte[] mRawMetadata;
    private final int mSampleRate;

    private BluetoothLeAudioCodecConfigMetadata(long audioLocation, int sampleRate, int frameDuration, int octetsPerFrame, byte[] rawMetadata) {
        this.mAudioLocation = audioLocation;
        this.mSampleRate = sampleRate;
        this.mFrameDuration = frameDuration;
        this.mOctetsPerFrame = octetsPerFrame;
        this.mRawMetadata = rawMetadata;
    }

    public boolean equals(Object o) {
        if (o == null || !(o instanceof BluetoothLeAudioCodecConfigMetadata)) {
            return false;
        }
        BluetoothLeAudioCodecConfigMetadata oth = (BluetoothLeAudioCodecConfigMetadata) o;
        return this.mAudioLocation == oth.getAudioLocation() && this.mSampleRate == oth.getSampleRate() && this.mFrameDuration == oth.getFrameDuration() && this.mOctetsPerFrame == oth.getOctetsPerFrame() && Arrays.equals(this.mRawMetadata, oth.getRawMetadata());
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mAudioLocation), Integer.valueOf(this.mSampleRate), Integer.valueOf(this.mFrameDuration), Integer.valueOf(this.mOctetsPerFrame), Integer.valueOf(Arrays.hashCode(this.mRawMetadata)));
    }

    public String toString() {
        return "BluetoothLeAudioCodecConfigMetadata{audioLocation=" + this.mAudioLocation + ", sampleRate=" + this.mSampleRate + ", frameDuration=" + this.mFrameDuration + ", octetsPerFrame=" + this.mOctetsPerFrame + ", rawMetadata=" + Arrays.toString(this.mRawMetadata) + '}';
    }

    @SystemApi
    public long getAudioLocation() {
        return this.mAudioLocation;
    }

    @SystemApi
    public int getSampleRate() {
        return this.mSampleRate;
    }

    @SystemApi
    public int getFrameDuration() {
        return this.mFrameDuration;
    }

    @SystemApi
    public int getOctetsPerFrame() {
        return this.mOctetsPerFrame;
    }

    @SystemApi
    public byte[] getRawMetadata() {
        return this.mRawMetadata;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeLong(this.mAudioLocation);
        if (this.mRawMetadata != null) {
            out.writeInt(this.mRawMetadata.length);
            out.writeByteArray(this.mRawMetadata);
        } else {
            out.writeInt(-1);
        }
        out.writeInt(this.mSampleRate);
        out.writeInt(this.mFrameDuration);
        out.writeInt(this.mOctetsPerFrame);
    }

    @SystemApi
    public static BluetoothLeAudioCodecConfigMetadata fromRawBytes(byte[] rawBytes) {
        if (rawBytes == null) {
            throw new IllegalArgumentException("Raw bytes cannot be null");
        }
        List<BluetoothUtils.TypeValueEntry> entries = BluetoothUtils.parseLengthTypeValueBytes(rawBytes);
        if (rawBytes.length > 0 && rawBytes[0] > 0 && entries.isEmpty()) {
            throw new IllegalArgumentException("No LTV entries are found from rawBytes of size " + rawBytes.length);
        }
        long audioLocation = 0;
        int samplingFrequency = 0;
        int frameDuration = -1;
        int octetsPerFrame = 0;
        for (BluetoothUtils.TypeValueEntry entry : entries) {
            if (entry.getType() == 3) {
                byte[] bytes = entry.getValue();
                audioLocation = ((bytes[2] & 255) << 16) | ((bytes[1] & 255) << 8) | ((bytes[0] & 255) << 0) | ((bytes[3] & 255) << 24);
            } else if (entry.getType() == 1) {
                samplingFrequency = entry.getValue()[0] & 255;
            } else if (entry.getType() == 2) {
                frameDuration = entry.getValue()[0] & 255;
            } else if (entry.getType() == 4) {
                byte[] bytes2 = entry.getValue();
                octetsPerFrame = ((bytes2[0] & 255) << 0) | ((bytes2[1] & 255) << 8);
            }
        }
        return new BluetoothLeAudioCodecConfigMetadata(audioLocation, convertToSampleRateBitset(samplingFrequency), convertToFrameDurationBitset(frameDuration), octetsPerFrame, rawBytes);
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private long mAudioLocation;
        private int mFrameDuration;
        private int mOctetsPerFrame;
        private byte[] mRawMetadata;
        private int mSampleRate;

        @SystemApi
        public Builder() {
            this.mAudioLocation = 0L;
            this.mSampleRate = 0;
            this.mFrameDuration = 0;
            this.mOctetsPerFrame = 0;
            this.mRawMetadata = null;
        }

        @SystemApi
        public Builder(BluetoothLeAudioCodecConfigMetadata original) {
            this.mAudioLocation = 0L;
            this.mSampleRate = 0;
            this.mFrameDuration = 0;
            this.mOctetsPerFrame = 0;
            this.mRawMetadata = null;
            this.mAudioLocation = original.getAudioLocation();
            this.mSampleRate = original.getSampleRate();
            this.mFrameDuration = original.getFrameDuration();
            this.mOctetsPerFrame = original.getOctetsPerFrame();
            this.mRawMetadata = original.getRawMetadata();
        }

        @SystemApi
        public Builder setAudioLocation(long audioLocation) {
            this.mAudioLocation = audioLocation;
            return this;
        }

        @SystemApi
        public Builder setSampleRate(int sampleRate) {
            if (sampleRate != 0 && sampleRate != 1 && sampleRate != 4 && sampleRate != 16 && sampleRate != 32 && sampleRate != 64 && sampleRate != 128) {
                if (Flags.leaudioAddSamplingFrequencies()) {
                    if (sampleRate != 2 && sampleRate != 8 && sampleRate != 256 && sampleRate != 512 && sampleRate != 1024 && sampleRate != 2048 && sampleRate != 4096) {
                        throw new IllegalArgumentException("Invalid sample rate " + sampleRate);
                    }
                } else {
                    throw new IllegalArgumentException("Invalid sample rate " + sampleRate);
                }
            }
            this.mSampleRate = sampleRate;
            return this;
        }

        @SystemApi
        public Builder setFrameDuration(int frameDuration) {
            if (frameDuration != 0 && frameDuration != 1 && frameDuration != 2) {
                throw new IllegalArgumentException("Invalid frame duration " + frameDuration);
            }
            this.mFrameDuration = frameDuration;
            return this;
        }

        @SystemApi
        public Builder setOctetsPerFrame(int octetsPerFrame) {
            if (octetsPerFrame < 0) {
                throw new IllegalArgumentException("Invalid octetsPerFrame " + octetsPerFrame);
            }
            this.mOctetsPerFrame = octetsPerFrame;
            return this;
        }

        @SystemApi
        public BluetoothLeAudioCodecConfigMetadata build() {
            List<BluetoothUtils.TypeValueEntry> entries = new ArrayList<>();
            if (this.mRawMetadata != null) {
                entries = BluetoothUtils.parseLengthTypeValueBytes(this.mRawMetadata);
                if (this.mRawMetadata.length > 0 && this.mRawMetadata[0] > 0 && entries.isEmpty()) {
                    throw new IllegalArgumentException("No LTV entries are found from rawBytes of size " + this.mRawMetadata.length + " please check the original object passed to Builder's copy constructor");
                }
            }
            if (this.mSampleRate != 0) {
                int samplingFrequency = BluetoothLeAudioCodecConfigMetadata.convertToSamplingFrequencyValue(this.mSampleRate);
                entries.removeIf(new Predicate() { // from class: android.bluetooth.BluetoothLeAudioCodecConfigMetadata$Builder$$ExternalSyntheticLambda0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return BluetoothLeAudioCodecConfigMetadata.Builder.lambda$build$0((BluetoothUtils.TypeValueEntry) obj);
                    }
                });
                entries.add(new BluetoothUtils.TypeValueEntry(1, ByteBuffer.allocate(1).put((byte) (samplingFrequency & 255)).array()));
            }
            int samplingFrequency2 = this.mFrameDuration;
            if (samplingFrequency2 != 0) {
                int frameDuration = BluetoothLeAudioCodecConfigMetadata.convertToFrameDurationValue(this.mFrameDuration);
                entries.removeIf(new Predicate() { // from class: android.bluetooth.BluetoothLeAudioCodecConfigMetadata$Builder$$ExternalSyntheticLambda1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return BluetoothLeAudioCodecConfigMetadata.Builder.lambda$build$1((BluetoothUtils.TypeValueEntry) obj);
                    }
                });
                entries.add(new BluetoothUtils.TypeValueEntry(2, ByteBuffer.allocate(1).put((byte) (frameDuration & 255)).array()));
            }
            if (this.mAudioLocation != -1) {
                entries.removeIf(new Predicate() { // from class: android.bluetooth.BluetoothLeAudioCodecConfigMetadata$Builder$$ExternalSyntheticLambda2
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return BluetoothLeAudioCodecConfigMetadata.Builder.lambda$build$2((BluetoothUtils.TypeValueEntry) obj);
                    }
                });
                entries.add(new BluetoothUtils.TypeValueEntry(3, ByteBuffer.allocate(4).putInt((int) ((-1) & this.mAudioLocation)).array()));
            }
            if (this.mOctetsPerFrame != 0) {
                entries.removeIf(new Predicate() { // from class: android.bluetooth.BluetoothLeAudioCodecConfigMetadata$Builder$$ExternalSyntheticLambda3
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return BluetoothLeAudioCodecConfigMetadata.Builder.lambda$build$3((BluetoothUtils.TypeValueEntry) obj);
                    }
                });
                entries.add(new BluetoothUtils.TypeValueEntry(4, ByteBuffer.allocate(2).putShort((short) (this.mOctetsPerFrame & 65535)).array()));
            }
            byte[] rawBytes = BluetoothUtils.serializeTypeValue(entries);
            if (rawBytes == null) {
                throw new IllegalArgumentException("Failed to serialize entries to bytes");
            }
            return new BluetoothLeAudioCodecConfigMetadata(this.mAudioLocation, this.mSampleRate, this.mFrameDuration, this.mOctetsPerFrame, rawBytes);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ boolean lambda$build$0(BluetoothUtils.TypeValueEntry entry) {
            return entry.getType() == 1;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ boolean lambda$build$1(BluetoothUtils.TypeValueEntry entry) {
            return entry.getType() == 2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ boolean lambda$build$2(BluetoothUtils.TypeValueEntry entry) {
            return entry.getType() == 3;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ boolean lambda$build$3(BluetoothUtils.TypeValueEntry entry) {
            return entry.getType() == 4;
        }
    }

    private static int convertToSampleRateBitset(int samplingFrequencyValue) {
        switch (samplingFrequencyValue) {
            case 1:
                return 1;
            case 2:
            case 4:
            default:
                if (Flags.leaudioAddSamplingFrequencies()) {
                    switch (samplingFrequencyValue) {
                        case 9:
                            return 2;
                        case 10:
                            return 8;
                        case 11:
                            return 256;
                        case 12:
                            return 512;
                        case 13:
                            return 1024;
                        case 14:
                            return 2048;
                        case 15:
                            return 4096;
                        default:
                            return 0;
                    }
                }
                return 0;
            case 3:
                return 4;
            case 5:
                return 16;
            case 6:
                return 32;
            case 7:
                return 64;
            case 8:
                return 128;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int convertToSamplingFrequencyValue(int sampleRateBitSet) {
        switch (sampleRateBitSet) {
            case 1:
                return 1;
            case 4:
                return 3;
            case 16:
                return 5;
            case 32:
                return 6;
            case 64:
                return 7;
            case 128:
                return 8;
            default:
                if (Flags.leaudioAddSamplingFrequencies()) {
                    switch (sampleRateBitSet) {
                        case 2:
                            return 9;
                        case 8:
                            return 10;
                        case 256:
                            return 11;
                        case 512:
                            return 12;
                        case 1024:
                            return 13;
                        case 2048:
                            return 14;
                        case 4096:
                            return 15;
                        default:
                            return 0;
                    }
                }
                return 0;
        }
    }

    private static int convertToFrameDurationBitset(int frameDurationValue) {
        switch (frameDurationValue) {
            case 0:
                return 1;
            case 1:
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int convertToFrameDurationValue(int frameDurationBitset) {
        switch (frameDurationBitset) {
            case 1:
                return 0;
            case 2:
                return 1;
            default:
                return -1;
        }
    }
}
