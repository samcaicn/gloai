package com.lynx.tasm.behavior.utils;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;

/* compiled from: UnicodeFontUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    public static String a(String str) {
        int i;
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            if (str.charAt(i2) == '\\' && (i = i2 + 1) < length) {
                StringBuilder sb2 = new StringBuilder();
                for (i = i2 + 1; i < length && i < i2 + 5; i++) {
                    char charAt = str.charAt(i);
                    if ((charAt >= '0' && charAt <= '9') || ((charAt >= 'A' && charAt <= 'Z') || (charAt >= 'a' && charAt <= 'z'))) {
                        sb2.append(charAt);
                    }
                }
                try {
                    sb.append((char) Integer.parseInt(sb2.toString(), 16));
                    i2 += sb2.length();
                } catch (Exception unused) {
                    sb.append(str.charAt(i2));
                }
            } else {
                sb.append(str.charAt(i2));
            }
            i2++;
        }
        return sb.toString();
    }

    public static String b(String str) {
        int i;
        int i2;
        int i3;
        int parseInt;
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i4 = 0;
        while (i4 < length) {
            if (str.charAt(i4) == '&' && (i3 = i4 + 1) < length && str.charAt(i3) == '#') {
                int i5 = i4 + 2;
                i2 = i5;
                while (i2 < length && i2 < i5 + 5 + 1) {
                    if (str.charAt(i2) == ';') {
                        break;
                    }
                    i2++;
                }
                i2 = -1;
                if (i2 == -1) {
                    sb.append(str.charAt(i4));
                } else {
                    try {
                        if (str.charAt(i5) == 'x') {
                            parseInt = Integer.parseInt(str.subSequence(i4 + 3, i2).toString(), 16);
                        } else {
                            parseInt = Integer.parseInt(str.subSequence(i5, i2).toString(), 10);
                        }
                        sb.append((char) parseInt);
                    } catch (Exception unused) {
                        sb.append(str.charAt(i4));
                    }
                }
                i4++;
            } else {
                if (str.charAt(i4) != '&' || (i = i4 + 1) >= length) {
                    sb.append(str.charAt(i4));
                } else {
                    i2 = i;
                    while (i2 < length && i2 < i4 + 7 + 1) {
                        char charAt = str.charAt(i2);
                        if (charAt == ';') {
                            break;
                        }
                        if ((charAt < 'A' || charAt > 'Z') && (charAt < 'a' || charAt > 'z')) {
                            break;
                        }
                        i2++;
                    }
                    i2 = -1;
                    if (i2 == -1) {
                        sb.append(str.charAt(i4));
                    } else {
                        int c = c(str.subSequence(i, i2).toString());
                        if (c > 0) {
                            sb.append((char) c);
                        }
                    }
                }
                i4++;
            }
            i4 = i2;
            i4++;
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static int c(String str) {
        char c;
        str.hashCode();
        switch (str.hashCode()) {
            case -1339299958:
                if (str.equals("dagger")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1220935388:
                if (str.equals("hellip")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1093812015:
                if (str.equals("lsaquo")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -991722477:
                if (str.equals("permil")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -922037109:
                if (str.equals("rsaquo")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -874702154:
                if (str.equals("thinsp")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 96708:
                if (str.equals("amp")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 107431:
                if (str.equals("lrm")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 113011:
                if (str.equals("rlm")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 121037:
                if (str.equals("zwj")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 3035411:
                if (str.equals("bull")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 3117317:
                if (str.equals("emsp")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 3118278:
                if (str.equals("ensp")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 3374865:
                if (str.equals("nbsp")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 3752377:
                if (str.equals("zwnj")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 77382239:
                if (str.equals("Prime")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 93596489:
                if (str.equals("bdquo")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 97692206:
                if (str.equals("frasl")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 102831699:
                if (str.equals("ldquo")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 103278564:
                if (str.equals("lsquo")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 104663296:
                if (str.equals("ndash")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 105832675:
                if (str.equals("oline")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 106934911:
                if (str.equals("prime")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 108372825:
                if (str.equals("rdquo")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 108819690:
                if (str.equals("rsquo")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 109236764:
                if (str.equals("sbquo")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 2039534506:
                if (str.equals("Dagger")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 8224;
            case 1:
                return 8230;
            case 2:
                return 8249;
            case 3:
                return 8240;
            case 4:
                return 8250;
            case 5:
                return 8201;
            case 6:
                return 38;
            case 7:
                return 8206;
            case '\b':
                return 8207;
            case '\t':
                return 8205;
            case '\n':
                return 8226;
            case 11:
                return 8195;
            case '\f':
                return 8194;
            case '\r':
                return 160;
            case 14:
                return 8204;
            case 15:
                return 8243;
            case 16:
                return 8222;
            case 17:
                return 8260;
            case 18:
                return 8220;
            case 19:
                return 8216;
            case 20:
                return 8211;
            case 21:
                return 8254;
            case 22:
                return 8242;
            case NewToolbarButtonConstants.TOOLBAR_VR /* 23 */:
                return 8221;
            case NewToolbarButtonConstants.TOOLBAR_MORE /* 24 */:
                return 8217;
            case 25:
                return 8218;
            case 26:
                return 8225;
            default:
                return -1;
        }
    }
}
