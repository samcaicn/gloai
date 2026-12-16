package io.netty.handler.codec.socksx.v4;

import com.bytedance.sdk.open.aweme.core.net.OpenNetMethod;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Socks4CommandType implements Comparable<Socks4CommandType> {
    private final byte byteValue;
    private final String name;
    private String text;
    public static final Socks4CommandType CONNECT = new Socks4CommandType(1, OpenNetMethod.CONNECT);
    public static final Socks4CommandType BIND = new Socks4CommandType(2, "BIND");

    public Socks4CommandType(int i2) {
        this(i2, "UNKNOWN");
    }

    public Socks4CommandType(int i2, String str) {
        Objects.requireNonNull(str, "name");
        this.byteValue = (byte) i2;
        this.name = str;
    }

    public static Socks4CommandType valueOf(byte b2) {
        return b2 != 1 ? b2 != 2 ? new Socks4CommandType(b2) : BIND : CONNECT;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    @Override // java.lang.Comparable
    public int compareTo(Socks4CommandType socks4CommandType) {
        return this.byteValue - socks4CommandType.byteValue;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Socks4CommandType) && this.byteValue == ((Socks4CommandType) obj).byteValue;
    }

    public int hashCode() {
        return this.byteValue;
    }

    public String toString() {
        String str = this.text;
        if (str != null) {
            return str;
        }
        String str2 = this.name + '(' + (this.byteValue & 255) + ')';
        this.text = str2;
        return str2;
    }
}
