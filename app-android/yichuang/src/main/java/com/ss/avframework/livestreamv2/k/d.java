package com.ss.avframework.livestreamv2.k;

import java.net.URLDecoder;

/* compiled from: UrlUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    public static String a(String str) {
        try {
            int lastIndexOf = str.lastIndexOf(47) + 1;
            String substring = str.substring(lastIndexOf);
            if (substring.contains("%")) {
                substring = URLDecoder.decode(substring);
            }
            return str.substring(0, lastIndexOf) + substring;
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public static String a(String str, String str2, String str3) {
        String str4;
        try {
            int length = str.length();
            String str5 = "";
            if (str.lastIndexOf("?") >= 0) {
                length = str.lastIndexOf("?") + 1;
                boolean z = false;
                for (String str6 : str.substring(length).split("&")) {
                    String[] split = str6.split("=");
                    if (split.length != 2) {
                        str5 = str5 + str6 + "&";
                    } else {
                        if (split[0].equals(str2)) {
                            split[1] = str3;
                            z = true;
                        }
                        str5 = str5 + split[0] + "=" + split[1] + "&";
                    }
                }
                if (!z) {
                    str5 = str5 + str2 + "=" + str3;
                }
                if (str5.endsWith("&")) {
                    str5 = str5.substring(0, str5.length() - 1);
                }
            } else if (str.toLowerCase().lastIndexOf("%3f") >= 0) {
                length = str.toLowerCase().lastIndexOf("%3f") + 3;
                String[] split2 = str.substring(length).split("%26");
                int length2 = split2.length;
                int i = 0;
                boolean z2 = false;
                while (i < length2) {
                    String str7 = split2[i];
                    String[] split3 = str7.split("(%3d|%3D)");
                    if (split3.length != 2) {
                        str4 = str5 + str7 + "%26";
                    } else {
                        if (split3[0].equals(str2)) {
                            split3[1] = str3;
                            z2 = true;
                        }
                        str4 = str5 + split3[0] + "%3d" + split3[1] + "%26";
                    }
                    i++;
                    str5 = str4;
                }
                if (!z2) {
                    str5 = str5 + str2 + "%3d" + str3;
                }
                if (str5.endsWith("%26")) {
                    str5 = str5.substring(0, str5.length() - 3);
                }
            } else {
                str5 = "?" + str2 + "=" + str3;
            }
            return str.substring(0, length) + str5;
        } catch (Exception unused) {
            return str;
        }
    }
}
