package android.net;

import android.net.connectivity.com.android.net.module.util.MacAddressUtils;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.Inet6Address;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class MacAddress implements Parcelable {
    private static final int ETHER_ADDR_LEN = 6;
    public static final int TYPE_BROADCAST = 3;
    public static final int TYPE_MULTICAST = 2;
    public static final int TYPE_UNICAST = 1;
    public static final int TYPE_UNKNOWN = 0;
    private static final long VALID_LONG_MASK = 281474976710655L;
    private final long mAddr;
    private static final byte[] ETHER_ADDR_BROADCAST = addr(255, 255, 255, 255, 255, 255);
    public static final MacAddress BROADCAST_ADDRESS = fromBytes(ETHER_ADDR_BROADCAST);
    public static final MacAddress ALL_ZEROS_ADDRESS = new MacAddress(0);
    private static final long LOCALLY_ASSIGNED_MASK = fromString("2:0:0:0:0:0").mAddr;
    private static final long MULTICAST_MASK = fromString("1:0:0:0:0:0").mAddr;
    private static final long OUI_MASK = fromString("ff:ff:ff:0:0:0").mAddr;
    private static final long NIC_MASK = fromString("0:0:0:ff:ff:ff").mAddr;
    private static final MacAddress BASE_GOOGLE_MAC = fromString("da:a1:19:0:0:0");
    private static final MacAddress DEFAULT_MAC_ADDRESS = fromString("02:00:00:00:00:00");
    public static final Parcelable.Creator<MacAddress> CREATOR = new Parcelable.Creator<MacAddress>() { // from class: android.net.MacAddress.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MacAddress createFromParcel(Parcel in) {
            return new MacAddress(in.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MacAddress[] newArray(int size) {
            return new MacAddress[size];
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface MacAddressType {
    }

    private MacAddress(long addr) {
        this.mAddr = VALID_LONG_MASK & addr;
    }

    public int getAddressType() {
        if (equals(BROADCAST_ADDRESS)) {
            return 3;
        }
        if ((this.mAddr & MULTICAST_MASK) != 0) {
            return 2;
        }
        return 1;
    }

    public boolean isLocallyAssigned() {
        return (this.mAddr & LOCALLY_ASSIGNED_MASK) != 0;
    }

    public byte[] toByteArray() {
        return byteAddrFromLongAddr(this.mAddr);
    }

    public String toString() {
        return stringAddrFromLongAddr(this.mAddr);
    }

    public String toOuiString() {
        return String.format("%02x:%02x:%02x", Long.valueOf((this.mAddr >> 40) & 255), Long.valueOf((this.mAddr >> 32) & 255), Long.valueOf(255 & (this.mAddr >> 24)));
    }

    public int hashCode() {
        return (int) ((this.mAddr >> 32) ^ this.mAddr);
    }

    public boolean equals(Object o) {
        return (o instanceof MacAddress) && ((MacAddress) o).mAddr == this.mAddr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeLong(this.mAddr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static boolean isMacAddress(byte[] addr) {
        return MacAddressUtils.isMacAddress(addr);
    }

    public static int macAddressType(byte[] addr) {
        if (!isMacAddress(addr)) {
            return 0;
        }
        return fromBytes(addr).getAddressType();
    }

    public static byte[] byteAddrFromStringAddr(String addr) {
        Objects.requireNonNull(addr);
        String[] parts = addr.split(":");
        if (parts.length != 6) {
            throw new IllegalArgumentException(addr + " was not a valid MAC address");
        }
        byte[] bytes = new byte[6];
        for (int i = 0; i < 6; i++) {
            int x = Integer.valueOf(parts[i], 16).intValue();
            if (x < 0 || 255 < x) {
                throw new IllegalArgumentException(addr + "was not a valid MAC address");
            }
            bytes[i] = (byte) x;
        }
        return bytes;
    }

    public static String stringAddrFromByteAddr(byte[] addr) {
        if (!isMacAddress(addr)) {
            return null;
        }
        return String.format("%02x:%02x:%02x:%02x:%02x:%02x", Byte.valueOf(addr[0]), Byte.valueOf(addr[1]), Byte.valueOf(addr[2]), Byte.valueOf(addr[3]), Byte.valueOf(addr[4]), Byte.valueOf(addr[5]));
    }

    private static byte[] byteAddrFromLongAddr(long addr) {
        return MacAddressUtils.byteAddrFromLongAddr(addr);
    }

    private static long longAddrFromByteAddr(byte[] addr) {
        return MacAddressUtils.longAddrFromByteAddr(addr);
    }

    private static long longAddrFromStringAddr(String addr) {
        Objects.requireNonNull(addr);
        String[] parts = addr.split(":");
        if (parts.length != 6) {
            throw new IllegalArgumentException(addr + " was not a valid MAC address");
        }
        long longAddr = 0;
        for (String str : parts) {
            int x = Integer.valueOf(str, 16).intValue();
            if (x < 0 || 255 < x) {
                throw new IllegalArgumentException(addr + "was not a valid MAC address");
            }
            longAddr = x + (longAddr << 8);
        }
        return longAddr;
    }

    private static String stringAddrFromLongAddr(long addr) {
        return String.format("%02x:%02x:%02x:%02x:%02x:%02x", Long.valueOf((addr >> 40) & 255), Long.valueOf((addr >> 32) & 255), Long.valueOf((addr >> 24) & 255), Long.valueOf((addr >> 16) & 255), Long.valueOf((addr >> 8) & 255), Long.valueOf(addr & 255));
    }

    public static MacAddress fromString(String addr) {
        return new MacAddress(longAddrFromStringAddr(addr));
    }

    public static MacAddress fromBytes(byte[] addr) {
        return new MacAddress(longAddrFromByteAddr(addr));
    }

    public static MacAddress createRandomUnicastAddressWithGoogleBase() {
        return MacAddressUtils.createRandomUnicastAddress(BASE_GOOGLE_MAC, new SecureRandom());
    }

    private static byte[] addr(int... in) {
        if (in.length != 6) {
            throw new IllegalArgumentException(Arrays.toString(in) + " was not an array with length equal to 6");
        }
        byte[] out = new byte[6];
        for (int i = 0; i < 6; i++) {
            out[i] = (byte) in[i];
        }
        return out;
    }

    public boolean matches(MacAddress baseAddress, MacAddress mask) {
        Objects.requireNonNull(baseAddress);
        Objects.requireNonNull(mask);
        return (this.mAddr & mask.mAddr) == (baseAddress.mAddr & mask.mAddr);
    }

    public Inet6Address getLinkLocalIpv6FromEui48Mac() {
        byte[] macEui48Bytes = toByteArray();
        byte[] addr = {-2, Byte.MIN_VALUE, 0, 0, 0, 0, 0, 0, (byte) (macEui48Bytes[0] ^ 2), macEui48Bytes[1], macEui48Bytes[2], -1, -2, macEui48Bytes[3], macEui48Bytes[4], macEui48Bytes[5]};
        try {
            return Inet6Address.getByAddress((String) null, addr, 0);
        } catch (UnknownHostException e) {
            return null;
        }
    }
}
