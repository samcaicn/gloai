package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.util;

import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class IPAddressUtils {
    private static Pattern ipv4Pattern = Pattern.compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$");
    private static final Pattern IPV6_STD_PATTERN = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    private static final Pattern IPV6_HEX_COMPRESSED_PATTERN = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

    public static boolean isIpv6HexCompressedAddress(String str) {
        return IPV6_HEX_COMPRESSED_PATTERN.matcher(str).matches();
    }

    public static boolean isIpv6StdAddress(String str) {
        return IPV6_STD_PATTERN.matcher(str).matches();
    }

    public static boolean isValidIpv4(String str) {
        int i;
        int indexOf;
        int i2;
        int indexOf2;
        if (str != null) {
            try {
                if (str.length() >= 7 && str.length() <= 15 && !str.equals("")) {
                    if (ipv4Pattern.matcher(str).matches()) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
                try {
                    int indexOf3 = str.indexOf(46);
                    if (indexOf3 != -1 && str.charAt(0) != '-' && Integer.parseInt(str.substring(0, indexOf3)) <= 255 && (indexOf = str.indexOf(46, (i = indexOf3 + 1))) != -1 && str.charAt(i) != '-' && Integer.parseInt(str.substring(i, indexOf)) <= 255 && (indexOf2 = str.indexOf(46, (i2 = indexOf + 1))) != -1 && str.charAt(i2) != '-' && Integer.parseInt(str.substring(i2, indexOf2)) <= 255) {
                        int i3 = indexOf2 + 1;
                        if (str.charAt(i3) != '-' && Integer.parseInt(str.substring(i3, str.length())) <= 255) {
                            if (str.charAt(str.length() - 1) != '.') {
                                return true;
                            }
                        }
                    }
                    return false;
                } catch (Exception unused2) {
                }
            }
        }
        return false;
        return false;
    }

    public static boolean isValidIpv6(String str) {
        return isIpv6StdAddress(str) || isIpv6HexCompressedAddress(str);
    }
}
