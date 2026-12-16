package android.net.thread;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class OperationalDatasetTimestamp {
    public static final int LENGTH_TIMESTAMP = 8;
    private static final int TICKS_UPPER_BOUND = 32768;
    private final boolean mIsAuthoritativeSource;
    private final long mSeconds;
    private final int mTicks;

    public static OperationalDatasetTimestamp fromInstant(Instant instant) {
        int ticks = getRoundedTicks(instant.getNano());
        long seconds = instant.getEpochSecond() + (ticks / TICKS_UPPER_BOUND);
        return new OperationalDatasetTimestamp(seconds, ticks % TICKS_UPPER_BOUND, true);
    }

    public Instant toInstant() {
        long nanos = Math.round((this.mTicks * 1.0E9d) / 32768.0d);
        return Instant.ofEpochSecond(this.mSeconds, nanos);
    }

    public static OperationalDatasetTimestamp fromTlvValue(byte[] encodedTimestamp) {
        Objects.requireNonNull(encodedTimestamp, "encodedTimestamp cannot be null");
        Preconditions.checkArgument(encodedTimestamp.length == 8, "Invalid Thread OperationalDatasetTimestamp length (length = %d, expectedLength=%d)", new Object[]{Integer.valueOf(encodedTimestamp.length), 8});
        long longTimestamp = ByteBuffer.wrap(encodedTimestamp).getLong();
        return new OperationalDatasetTimestamp((longTimestamp >> 16) & 281474976710655L, (int) ((longTimestamp >> 1) & 32767), (1 & longTimestamp) != 0);
    }

    public byte[] toTlvValue() {
        byte[] bArr = new byte[8];
        ByteBuffer.wrap(bArr).putLong((this.mSeconds << 16) | (this.mTicks << 1) | (this.mIsAuthoritativeSource ? 1L : 0L));
        return bArr;
    }

    public OperationalDatasetTimestamp(long seconds, int ticks, boolean isAuthoritativeSource) {
        Preconditions.checkArgument(seconds >= 0 && seconds <= 281474976710655L, "seconds exceeds allowed range (seconds = %d, allowedRange = [0x0, 0xffffffffffffL])", new Object[]{Long.valueOf(seconds)});
        Preconditions.checkArgument(ticks >= 0 && ticks <= 32767, "ticks exceeds allowed ranged (ticks = %d, allowedRange = [0x0, 0x7fff])", new Object[]{Integer.valueOf(ticks)});
        this.mSeconds = seconds;
        this.mTicks = ticks;
        this.mIsAuthoritativeSource = isAuthoritativeSource;
    }

    private static int getRoundedTicks(long nanos) {
        return (int) Math.round((nanos * 32768.0d) / 1.0E9d);
    }

    public long getSeconds() {
        return this.mSeconds;
    }

    public int getTicks() {
        return this.mTicks;
    }

    public boolean isAuthoritativeSource() {
        return this.mIsAuthoritativeSource;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{seconds=").append(getSeconds()).append(", ticks=").append(getTicks()).append(", isAuthoritativeSource=").append(isAuthoritativeSource()).append(", instant=").append(toInstant()).append("}");
        return sb.toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OperationalDatasetTimestamp)) {
            return false;
        }
        OperationalDatasetTimestamp otherTimestamp = (OperationalDatasetTimestamp) other;
        return this.mSeconds == otherTimestamp.mSeconds && this.mTicks == otherTimestamp.mTicks && this.mIsAuthoritativeSource == otherTimestamp.mIsAuthoritativeSource;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.mSeconds), Integer.valueOf(this.mTicks), Boolean.valueOf(this.mIsAuthoritativeSource));
    }
}
