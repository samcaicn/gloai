package android.net.thread;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.net.thread.ActiveOperationalDataset;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class PendingOperationalDataset implements Parcelable {
    public static final Parcelable.Creator<PendingOperationalDataset> CREATOR = new Parcelable.Creator<PendingOperationalDataset>() { // from class: android.net.thread.PendingOperationalDataset.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendingOperationalDataset createFromParcel(Parcel in) {
            return PendingOperationalDataset.fromThreadTlvs(in.createByteArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendingOperationalDataset[] newArray(int size) {
            return new PendingOperationalDataset[size];
        }
    };
    private static final int LENGTH_DELAY_TIMER_BYTES = 4;
    private static final int TYPE_DELAY_TIMER = 52;
    private static final int TYPE_PENDING_TIMESTAMP = 51;
    private final ActiveOperationalDataset mActiveOpDataset;
    private final Duration mDelayTimer;
    private final OperationalDatasetTimestamp mPendingTimestamp;

    public PendingOperationalDataset(ActiveOperationalDataset activeOpDataset, OperationalDatasetTimestamp pendingTimestamp, Duration delayTimer) {
        Objects.requireNonNull(activeOpDataset, "activeOpDataset cannot be null");
        Objects.requireNonNull(pendingTimestamp, "pendingTimestamp cannot be null");
        Objects.requireNonNull(delayTimer, "delayTimer cannot be null");
        this.mActiveOpDataset = activeOpDataset;
        this.mPendingTimestamp = pendingTimestamp;
        this.mDelayTimer = delayTimer;
    }

    public static PendingOperationalDataset fromThreadTlvs(byte[] tlvs) {
        Objects.requireNonNull(tlvs, "tlvs cannot be null");
        SparseArray<byte[]> newUnknownTlvs = new SparseArray<>();
        OperationalDatasetTimestamp pendingTimestamp = null;
        Duration delayTimer = null;
        ActiveOperationalDataset activeDataset = ActiveOperationalDataset.fromThreadTlvs(tlvs);
        SparseArray<byte[]> unknownTlvs = activeDataset.getUnknownTlvs();
        for (int i = 0; i < unknownTlvs.size(); i++) {
            int key = unknownTlvs.keyAt(i);
            byte[] value = unknownTlvs.valueAt(i);
            switch (key) {
                case TYPE_PENDING_TIMESTAMP /* 51 */:
                    pendingTimestamp = OperationalDatasetTimestamp.fromTlvValue(value);
                    break;
                case TYPE_DELAY_TIMER /* 52 */:
                    Preconditions.checkArgument(value.length == 4, "Invalid delay timer (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(value.length), 4});
                    int millis = ByteBuffer.wrap(value).getInt();
                    delayTimer = Duration.ofMillis(Integer.toUnsignedLong(millis));
                    break;
                default:
                    newUnknownTlvs.put(key, value);
                    break;
            }
        }
        if (pendingTimestamp == null) {
            throw new IllegalArgumentException("Pending Timestamp is missing");
        }
        if (delayTimer == null) {
            throw new IllegalArgumentException("Delay Timer is missing");
        }
        return new PendingOperationalDataset(new ActiveOperationalDataset.Builder(activeDataset).setUnknownTlvs(newUnknownTlvs).build(), pendingTimestamp, delayTimer);
    }

    public ActiveOperationalDataset getActiveOperationalDataset() {
        return this.mActiveOpDataset;
    }

    public OperationalDatasetTimestamp getPendingTimestamp() {
        return this.mPendingTimestamp;
    }

    public Duration getDelayTimer() {
        return this.mDelayTimer;
    }

    public byte[] toThreadTlvs() {
        ByteArrayOutputStream dataset = new ByteArrayOutputStream();
        byte[] activeDatasetBytes = this.mActiveOpDataset.toThreadTlvs();
        dataset.write(activeDatasetBytes, 0, activeDatasetBytes.length);
        dataset.write(TYPE_PENDING_TIMESTAMP);
        byte[] pendingTimestampBytes = this.mPendingTimestamp.toTlvValue();
        dataset.write(pendingTimestampBytes.length);
        dataset.write(pendingTimestampBytes, 0, pendingTimestampBytes.length);
        dataset.write(TYPE_DELAY_TIMER);
        byte[] delayTimerBytes = new byte[4];
        ByteBuffer.wrap(delayTimerBytes).putInt((int) this.mDelayTimer.toMillis());
        dataset.write(delayTimerBytes.length);
        dataset.write(delayTimerBytes, 0, delayTimerBytes.length);
        return dataset.toByteArray();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingOperationalDataset)) {
            return false;
        }
        PendingOperationalDataset otherDataset = (PendingOperationalDataset) other;
        return this.mActiveOpDataset.equals(otherDataset.mActiveOpDataset) && this.mPendingTimestamp.equals(otherDataset.mPendingTimestamp) && this.mDelayTimer.equals(otherDataset.mDelayTimer);
    }

    public int hashCode() {
        return Objects.hash(this.mActiveOpDataset, this.mPendingTimestamp, this.mDelayTimer);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{activeDataset=").append(getActiveOperationalDataset()).append(", pendingTimestamp=").append(getPendingTimestamp()).append(", delayTimer=").append(getDelayTimer()).append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByteArray(toThreadTlvs());
    }
}
