package android.net;

import android.net.connectivity.com.android.net.module.util.HexDump;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class IpSecTransformState implements Parcelable {
    public static final Parcelable.Creator<IpSecTransformState> CREATOR = new Parcelable.Creator<IpSecTransformState>() { // from class: android.net.IpSecTransformState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpSecTransformState createFromParcel(Parcel in) {
            return new IpSecTransformState(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpSecTransformState[] newArray(int size) {
            return new IpSecTransformState[size];
        }
    };
    private final long mByteCount;
    private final long mPacketCount;
    private final byte[] mReplayBitmap;
    private final long mRxHighestSequenceNumber;
    private final long mTimestamp;
    private final long mTxHighestSequenceNumber;

    private IpSecTransformState(long timestamp, long txHighestSequenceNumber, long rxHighestSequenceNumber, long packetCount, long byteCount, byte[] replayBitmap) {
        this.mTimestamp = timestamp;
        this.mTxHighestSequenceNumber = txHighestSequenceNumber;
        this.mRxHighestSequenceNumber = rxHighestSequenceNumber;
        this.mPacketCount = packetCount;
        this.mByteCount = byteCount;
        Objects.requireNonNull(replayBitmap, "replayBitmap is null");
        this.mReplayBitmap = (byte[]) replayBitmap.clone();
        validate();
    }

    private void validate() {
        Objects.requireNonNull(this.mReplayBitmap, "mReplayBitmap is null");
    }

    public IpSecTransformState(Parcel in) {
        Objects.requireNonNull(in, "The input PersistableBundle is null");
        this.mTimestamp = in.readLong();
        this.mTxHighestSequenceNumber = in.readLong();
        this.mRxHighestSequenceNumber = in.readLong();
        this.mPacketCount = in.readLong();
        this.mByteCount = in.readLong();
        this.mReplayBitmap = HexDump.hexStringToByteArray(in.readString());
        validate();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeLong(this.mTimestamp);
        out.writeLong(this.mTxHighestSequenceNumber);
        out.writeLong(this.mRxHighestSequenceNumber);
        out.writeLong(this.mPacketCount);
        out.writeLong(this.mByteCount);
        out.writeString(HexDump.toHexString(this.mReplayBitmap));
    }

    public long getTimestampMillis() {
        return this.mTimestamp;
    }

    public long getTxHighestSequenceNumber() {
        return this.mTxHighestSequenceNumber;
    }

    public long getRxHighestSequenceNumber() {
        return this.mRxHighestSequenceNumber;
    }

    public long getPacketCount() {
        return this.mPacketCount;
    }

    public long getByteCount() {
        return this.mByteCount;
    }

    public byte[] getReplayBitmap() {
        return (byte[]) this.mReplayBitmap.clone();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private long mByteCount;
        private long mPacketCount;
        private byte[] mReplayBitmap;
        private long mRxHighestSequenceNumber;
        private long mTimestamp = SystemClock.elapsedRealtime();
        private long mTxHighestSequenceNumber;

        public Builder setTimestampMillis(long timestamp) {
            this.mTimestamp = timestamp;
            return this;
        }

        public Builder setTxHighestSequenceNumber(long seqNum) {
            this.mTxHighestSequenceNumber = seqNum;
            return this;
        }

        public Builder setRxHighestSequenceNumber(long seqNum) {
            this.mRxHighestSequenceNumber = seqNum;
            return this;
        }

        public Builder setPacketCount(long packetCount) {
            this.mPacketCount = packetCount;
            return this;
        }

        public Builder setByteCount(long byteCount) {
            this.mByteCount = byteCount;
            return this;
        }

        public Builder setReplayBitmap(byte[] bitMap) {
            this.mReplayBitmap = (byte[]) bitMap.clone();
            return this;
        }

        public IpSecTransformState build() {
            return new IpSecTransformState(this.mTimestamp, this.mTxHighestSequenceNumber, this.mRxHighestSequenceNumber, this.mPacketCount, this.mByteCount, this.mReplayBitmap);
        }
    }
}
