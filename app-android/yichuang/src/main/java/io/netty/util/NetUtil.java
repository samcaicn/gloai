package io.netty.util;

import com.android.internal.accessibility.common.ShortcutConstants;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class NetUtil {
    private static final int IPV4_MAX_CHAR_BETWEEN_SEPARATOR = 3;
    private static final boolean IPV4_PREFERRED;
    private static final int IPV4_SEPARATORS = 3;
    private static final boolean IPV6_ADDRESSES_PREFERRED;
    private static final int IPV6_BYTE_COUNT = 16;
    private static final int IPV6_MAX_CHAR_BETWEEN_SEPARATOR = 4;
    private static final int IPV6_MAX_CHAR_COUNT = 39;
    private static final int IPV6_MAX_SEPARATORS = 8;
    private static final int IPV6_MIN_SEPARATORS = 2;
    private static final int IPV6_WORD_COUNT = 8;
    public static final InetAddress LOCALHOST;
    public static final Inet4Address LOCALHOST4;
    public static final Inet6Address LOCALHOST6;
    public static final NetworkInterface LOOPBACK_IF;
    public static final int SOMAXCONN;
    private static final InternalLogger logger;

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0130, code lost:
    
        if (r10 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        r10 = r8.nextElement();
        r6 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010e  */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.netty.util.internal.logging.InternalLogger] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.net.InetAddress] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.net.Inet6Address, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.net.InetAddress] */
    static {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.<clinit>():void");
    }

    private NetUtil() {
    }

    public static String bytesToIpAddress(byte[] bArr) {
        return bytesToIpAddress(bArr, 0, bArr.length);
    }

    public static String bytesToIpAddress(byte[] bArr, int i2, int i3) {
        if (i3 != 4) {
            if (i3 == 16) {
                return toAddressString(bArr, i2, false);
            }
            throw new IllegalArgumentException("length: " + i3 + " (expected: 4 or 16)");
        }
        StringBuilder sb = new StringBuilder(15);
        sb.append(bArr[i2] & 255);
        sb.append('.');
        sb.append(bArr[i2 + 1] & 255);
        sb.append('.');
        sb.append(bArr[i2 + 2] & 255);
        sb.append('.');
        sb.append(bArr[i2 + 3] & 255);
        return sb.toString();
    }

    public static byte[] createByteArrayFromIpAddressString(String str) {
        if (isValidIpV4Address(str)) {
            return validIpV4ToBytes(str);
        }
        if (!isValidIpV6Address(str)) {
            return null;
        }
        if (str.charAt(0) == '[') {
            str = str.substring(1, str.length() - 1);
        }
        int indexOf = str.indexOf(37);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return getIPv6ByName(str, true);
    }

    private static int decimalDigit(String str, int i2) {
        return str.charAt(i2) - '0';
    }

    public static Inet6Address getByName(CharSequence charSequence) {
        return getByName(charSequence, true);
    }

    public static Inet6Address getByName(CharSequence charSequence, boolean z) {
        byte[] iPv6ByName = getIPv6ByName(charSequence, z);
        if (iPv6ByName == null) {
            return null;
        }
        try {
            return Inet6Address.getByAddress((String) null, iPv6ByName, -1);
        } catch (UnknownHostException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static String getHostname(InetSocketAddress inetSocketAddress) {
        return PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0168, code lost:
    
        if ((r6 - r9) <= 3) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0186, code lost:
    
        if (r19.charAt(0) == ':') goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0199, code lost:
    
        if (r7 <= 2) goto L127;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] getIPv6ByName(java.lang.CharSequence r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.getIPv6ByName(java.lang.CharSequence, boolean):byte[]");
    }

    private static boolean inRangeEndExclusive(int i2, int i3, int i4) {
        return i2 >= i3 && i2 < i4;
    }

    public static String intToIpAddress(int i2) {
        StringBuilder sb = new StringBuilder(15);
        sb.append((i2 >> 24) & 255);
        sb.append('.');
        sb.append((i2 >> 16) & 255);
        sb.append('.');
        sb.append((i2 >> 8) & 255);
        sb.append('.');
        sb.append(i2 & 255);
        return sb.toString();
    }

    private static byte ipv4WordToByte(String str, int i2, int i3) {
        int decimalDigit = decimalDigit(str, i2);
        int i4 = i2 + 1;
        if (i4 == i3) {
            return (byte) decimalDigit;
        }
        int decimalDigit2 = (decimalDigit * 10) + decimalDigit(str, i4);
        int i5 = i4 + 1;
        return i5 == i3 ? (byte) decimalDigit2 : (byte) ((decimalDigit2 * 10) + decimalDigit(str, i5));
    }

    public static boolean isIpV4StackPreferred() {
        return IPV4_PREFERRED;
    }

    public static boolean isIpV6AddressesPreferred() {
        return IPV6_ADDRESSES_PREFERRED;
    }

    private static boolean isValidHexChar(char c2) {
        return (c2 >= '0' && c2 <= '9') || (c2 >= 'A' && c2 <= 'F') || (c2 >= 'a' && c2 <= 'f');
    }

    private static boolean isValidIPv4Mapped(byte[] bArr, int i2, int i3, int i4) {
        boolean z = i4 + i3 >= 14;
        return i2 <= 12 && i2 >= 2 && (!z || i3 < 12) && isValidIPv4MappedSeparators(bArr[i2 + (-1)], bArr[i2 + (-2)], z) && PlatformDependent.isZero(bArr, 0, i2 + (-3));
    }

    private static boolean isValidIPv4MappedChar(char c2) {
        return c2 == 'f' || c2 == 'F';
    }

    private static boolean isValidIPv4MappedSeparators(byte b2, byte b3, boolean z) {
        return b2 == b3 && (b2 == 0 || (!z && b3 == -1));
    }

    private static boolean isValidIpV4Address(AsciiString asciiString, int i2, int i3) {
        int indexOf;
        int i4;
        int indexOf2;
        int i5;
        int indexOf3;
        int i6 = i3 - i2;
        return i6 <= 15 && i6 >= 7 && (indexOf = asciiString.indexOf('.', i2 + 1)) > 0 && isValidIpV4Word(asciiString, i2, indexOf) && (indexOf2 = asciiString.indexOf('.', (i4 = indexOf + 2))) > 0 && isValidIpV4Word(asciiString, i4 - 1, indexOf2) && (indexOf3 = asciiString.indexOf('.', (i5 = indexOf2 + 2))) > 0 && isValidIpV4Word(asciiString, i5 - 1, indexOf3) && isValidIpV4Word(asciiString, indexOf3 + 1, i3);
    }

    public static boolean isValidIpV4Address(CharSequence charSequence) {
        return isValidIpV4Address(charSequence, 0, charSequence.length());
    }

    private static boolean isValidIpV4Address(CharSequence charSequence, int i2, int i3) {
        return charSequence instanceof String ? isValidIpV4Address((String) charSequence, i2, i3) : charSequence instanceof AsciiString ? isValidIpV4Address((AsciiString) charSequence, i2, i3) : isValidIpV4Address0(charSequence, i2, i3);
    }

    public static boolean isValidIpV4Address(String str) {
        return isValidIpV4Address(str, 0, str.length());
    }

    private static boolean isValidIpV4Address(String str, int i2, int i3) {
        int indexOf;
        int i4;
        int indexOf2;
        int i5;
        int indexOf3;
        int i6 = i3 - i2;
        return i6 <= 15 && i6 >= 7 && (indexOf = str.indexOf(46, i2 + 1)) > 0 && isValidIpV4Word(str, i2, indexOf) && (indexOf2 = str.indexOf(46, (i4 = indexOf + 2))) > 0 && isValidIpV4Word(str, i4 - 1, indexOf2) && (indexOf3 = str.indexOf(46, (i5 = indexOf2 + 2))) > 0 && isValidIpV4Word(str, i5 - 1, indexOf3) && isValidIpV4Word(str, indexOf3 + 1, i3);
    }

    private static boolean isValidIpV4Address0(CharSequence charSequence, int i2, int i3) {
        int indexOf;
        int i4;
        int indexOf2;
        int i5;
        int indexOf3;
        int i6 = i3 - i2;
        return i6 <= 15 && i6 >= 7 && (indexOf = AsciiString.indexOf(charSequence, '.', i2 + 1)) > 0 && isValidIpV4Word(charSequence, i2, indexOf) && (indexOf2 = AsciiString.indexOf(charSequence, '.', (i4 = indexOf + 2))) > 0 && isValidIpV4Word(charSequence, i4 - 1, indexOf2) && (indexOf3 = AsciiString.indexOf(charSequence, '.', (i5 = indexOf2 + 2))) > 0 && isValidIpV4Word(charSequence, i5 - 1, indexOf3) && isValidIpV4Word(charSequence, indexOf3 + 1, i3);
    }

    private static boolean isValidIpV4Word(CharSequence charSequence, int i2, int i3) {
        char charAt;
        char charAt2;
        int i4 = i3 - i2;
        if (i4 < 1 || i4 > 3 || (charAt = charSequence.charAt(i2)) < '0') {
            return false;
        }
        if (i4 != 3) {
            if (charAt <= '9') {
                return i4 == 1 || isValidNumericChar(charSequence.charAt(i2 + 1));
            }
            return false;
        }
        char charAt3 = charSequence.charAt(i2 + 1);
        if (charAt3 < '0' || (charAt2 = charSequence.charAt(i2 + 2)) < '0') {
            return false;
        }
        if (charAt > '1' || charAt3 > '9' || charAt2 > '9') {
            if (charAt != '2' || charAt3 > '5') {
                return false;
            }
            if (charAt2 > '5' && (charAt3 >= '5' || charAt2 > '9')) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidIpV6Address(CharSequence charSequence) {
        int i2;
        int i3;
        int length = charSequence.length();
        int i4 = 2;
        if (length < 2) {
            return false;
        }
        char charAt = charSequence.charAt(0);
        if (charAt == '[') {
            length--;
            if (charSequence.charAt(length) != ']') {
                return false;
            }
            charAt = charSequence.charAt(1);
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (charAt != ':') {
            i4 = 0;
            i3 = -1;
        } else {
            if (charSequence.charAt(i2 + 1) != ':') {
                return false;
            }
            int i5 = i2;
            i2 += 2;
            i3 = i5;
        }
        int i6 = i2;
        int i7 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            char charAt2 = charSequence.charAt(i6);
            if (!isValidHexChar(charAt2)) {
                if (charAt2 == '%') {
                    length = i6;
                    break;
                }
                if (charAt2 == '.') {
                    if ((i3 < 0 && i4 != 6) || ((i4 == 7 && i3 >= i2) || i4 > 7)) {
                        return false;
                    }
                    int i8 = i6 - i7;
                    int i9 = i8 - 2;
                    if (isValidIPv4MappedChar(charSequence.charAt(i9))) {
                        if (!isValidIPv4MappedChar(charSequence.charAt(i9 - 1)) || !isValidIPv4MappedChar(charSequence.charAt(i9 - 2)) || !isValidIPv4MappedChar(charSequence.charAt(i9 - 3))) {
                            return false;
                        }
                        i9 -= 5;
                    }
                    while (i9 >= i2) {
                        char charAt3 = charSequence.charAt(i9);
                        if (charAt3 != '0' && charAt3 != ':') {
                            return false;
                        }
                        i9--;
                    }
                    int indexOf = AsciiString.indexOf(charSequence, '%', i8 + 7);
                    if (indexOf >= 0) {
                        length = indexOf;
                    }
                    return isValidIpV4Address(charSequence, i8, length);
                }
                if (charAt2 != ':' || i4 > 7) {
                    return false;
                }
                int i10 = i6 - 1;
                if (charSequence.charAt(i10) != ':') {
                    i7 = 0;
                } else {
                    if (i3 >= 0) {
                        return false;
                    }
                    i3 = i10;
                }
                i4++;
            } else {
                if (i7 >= 4) {
                    return false;
                }
                i7++;
            }
            i6++;
        }
        if (i3 < 0) {
            return i4 == 7 && i7 > 0;
        }
        if (i3 + 2 != length) {
            if (i7 <= 0) {
                return false;
            }
            if (i4 >= 8 && i3 > i2) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidIpV6Address(String str) {
        return isValidIpV6Address((CharSequence) str);
    }

    private static boolean isValidNumericChar(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    private static StringBuilder newSocketAddressStringBuilder(String str, String str2, boolean z) {
        int length = str.length();
        if (z) {
            StringBuilder sb = new StringBuilder(length + 1 + str2.length());
            sb.append(str);
            return sb;
        }
        StringBuilder sb2 = new StringBuilder(length + 3 + str2.length());
        if (length > 1 && str.charAt(0) == '[' && str.charAt(length - 1) == ']') {
            sb2.append(str);
            return sb2;
        }
        sb2.append('[');
        sb2.append(str);
        sb2.append(']');
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Integer sysctlGetInt(String str) {
        Process start = new ProcessBuilder("sysctl", str).start();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(start.getInputStream()));
            try {
                String readLine = bufferedReader.readLine();
                if (readLine.startsWith(str)) {
                    for (int length = readLine.length() - 1; length > str.length(); length--) {
                        if (!Character.isDigit(readLine.charAt(length))) {
                            return Integer.valueOf(readLine.substring(length + 1, readLine.length()));
                        }
                    }
                }
                if (start != null) {
                    start.destroy();
                }
                return null;
            } finally {
                bufferedReader.close();
            }
        } finally {
            if (start != null) {
                start.destroy();
            }
        }
    }

    public static String toAddressString(InetAddress inetAddress) {
        return toAddressString(inetAddress, false);
    }

    public static String toAddressString(InetAddress inetAddress, boolean z) {
        if (inetAddress instanceof Inet4Address) {
            return inetAddress.getHostAddress();
        }
        if (inetAddress instanceof Inet6Address) {
            return toAddressString(inetAddress.getAddress(), 0, z);
        }
        throw new IllegalArgumentException("Unhandled type: " + ((Object) inetAddress));
    }

    private static String toAddressString(byte[] bArr, int i2, boolean z) {
        int i3;
        int i4;
        int[] iArr = new int[8];
        int i5 = i2 + 8;
        while (true) {
            i3 = 1;
            if (i2 >= i5) {
                break;
            }
            int i6 = i2 << 1;
            iArr[i2] = (bArr[i6 + 1] & 255) | ((bArr[i6] & 255) << 8);
            i2++;
        }
        int i7 = -1;
        boolean z2 = false;
        int i8 = 0;
        int i9 = -1;
        int i10 = 0;
        int i11 = -1;
        while (i8 < 8) {
            if (iArr[i8] == 0) {
                if (i9 < 0) {
                    i9 = i8;
                }
            } else if (i9 >= 0) {
                int i12 = i8 - i9;
                if (i12 > i10) {
                    i10 = i12;
                } else {
                    i9 = i11;
                }
                i11 = i9;
                i9 = -1;
            }
            i8++;
        }
        if (i9 < 0 || (i4 = i8 - i9) <= i10) {
            i9 = i11;
        } else {
            i10 = i4;
        }
        if (i10 == 1) {
            i10 = 0;
        } else {
            i7 = i9;
        }
        int i13 = i10 + i7;
        StringBuilder sb = new StringBuilder(39);
        if (i13 < 0) {
            sb.append(Integer.toHexString(iArr[0]));
            while (i3 < 8) {
                sb.append(ShortcutConstants.SERVICES_SEPARATOR);
                sb.append(Integer.toHexString(iArr[i3]));
                i3++;
            }
        } else {
            if (inRangeEndExclusive(0, i7, i13)) {
                sb.append("::");
                if (z && i13 == 5 && iArr[5] == 65535) {
                    z2 = true;
                }
            } else {
                sb.append(Integer.toHexString(iArr[0]));
            }
            while (i3 < 8) {
                if (!inRangeEndExclusive(i3, i7, i13)) {
                    if (!inRangeEndExclusive(i3 - 1, i7, i13)) {
                        if (!z2 || i3 == 6) {
                            sb.append(ShortcutConstants.SERVICES_SEPARATOR);
                        } else {
                            sb.append('.');
                        }
                    }
                    if (!z2 || i3 <= 5) {
                        sb.append(Integer.toHexString(iArr[i3]));
                    } else {
                        sb.append(iArr[i3] >> 8);
                        sb.append('.');
                        sb.append(iArr[i3] & 255);
                    }
                } else if (!inRangeEndExclusive(i3 - 1, i7, i13)) {
                    sb.append("::");
                }
                i3++;
            }
        }
        return sb.toString();
    }

    public static String toSocketAddressString(String str, int i2) {
        String valueOf = String.valueOf(i2);
        StringBuilder newSocketAddressStringBuilder = newSocketAddressStringBuilder(str, valueOf, !isValidIpV6Address(str));
        newSocketAddressStringBuilder.append(ShortcutConstants.SERVICES_SEPARATOR);
        newSocketAddressStringBuilder.append(valueOf);
        return newSocketAddressStringBuilder.toString();
    }

    public static String toSocketAddressString(InetSocketAddress inetSocketAddress) {
        StringBuilder newSocketAddressStringBuilder;
        String valueOf = String.valueOf(inetSocketAddress.getPort());
        if (inetSocketAddress.isUnresolved()) {
            newSocketAddressStringBuilder = newSocketAddressStringBuilder(getHostname(inetSocketAddress), valueOf, !isValidIpV6Address(r2));
        } else {
            InetAddress address = inetSocketAddress.getAddress();
            newSocketAddressStringBuilder = newSocketAddressStringBuilder(toAddressString(address), valueOf, address instanceof Inet4Address);
        }
        newSocketAddressStringBuilder.append(ShortcutConstants.SERVICES_SEPARATOR);
        newSocketAddressStringBuilder.append(valueOf);
        return newSocketAddressStringBuilder.toString();
    }

    public static byte[] validIpV4ToBytes(String str) {
        int indexOf = str.indexOf(46, 1);
        int i2 = indexOf + 1;
        int indexOf2 = str.indexOf(46, indexOf + 2);
        int indexOf3 = str.indexOf(46, indexOf2 + 2);
        return new byte[]{ipv4WordToByte(str, 0, indexOf), ipv4WordToByte(str, i2, indexOf2), ipv4WordToByte(str, indexOf2 + 1, indexOf3), ipv4WordToByte(str, indexOf3 + 1, str.length())};
    }
}
