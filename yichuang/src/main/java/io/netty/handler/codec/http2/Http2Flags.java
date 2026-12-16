package io.netty.handler.codec.http2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class Http2Flags {
    public static final short ACK = 1;
    public static final short END_HEADERS = 4;
    public static final short END_STREAM = 1;
    public static final short PADDED = 8;
    public static final short PRIORITY = 32;
    private short value;

    public Http2Flags() {
    }

    public Http2Flags(short s2) {
        this.value = s2;
    }

    public Http2Flags ack(boolean z) {
        return setFlag(z, (short) 1);
    }

    public boolean ack() {
        return isFlagSet((short) 1);
    }

    public Http2Flags endOfHeaders(boolean z) {
        return setFlag(z, (short) 4);
    }

    public boolean endOfHeaders() {
        return isFlagSet((short) 4);
    }

    public Http2Flags endOfStream(boolean z) {
        return setFlag(z, (short) 1);
    }

    public boolean endOfStream() {
        return isFlagSet((short) 1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Http2Flags.class == obj.getClass() && this.value == ((Http2Flags) obj).value;
    }

    public int getNumPriorityBytes() {
        return priorityPresent() ? 5 : 0;
    }

    public int getPaddingPresenceFieldLength() {
        return paddingPresent() ? 1 : 0;
    }

    public int hashCode() {
        return 31 + this.value;
    }

    public boolean isFlagSet(short s2) {
        return (s2 & this.value) != 0;
    }

    public Http2Flags paddingPresent(boolean z) {
        return setFlag(z, (short) 8);
    }

    public boolean paddingPresent() {
        return isFlagSet((short) 8);
    }

    public Http2Flags priorityPresent(boolean z) {
        return setFlag(z, (short) 32);
    }

    public boolean priorityPresent() {
        return isFlagSet((short) 32);
    }

    public Http2Flags setFlag(boolean z, short s2) {
        if (z) {
            this.value = (short) (this.value | s2);
        } else {
            this.value = (short) (this.value & (~s2));
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("value = ");
        sb.append((int) this.value);
        sb.append(" (");
        if (ack()) {
            sb.append("ACK,");
        }
        if (endOfHeaders()) {
            sb.append("END_OF_HEADERS,");
        }
        if (endOfStream()) {
            sb.append("END_OF_STREAM,");
        }
        if (priorityPresent()) {
            sb.append("PRIORITY_PRESENT,");
        }
        if (paddingPresent()) {
            sb.append("PADDING_PRESENT,");
        }
        sb.append(')');
        return sb.toString();
    }

    public short value() {
        return this.value;
    }
}
