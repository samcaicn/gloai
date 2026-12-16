package io.netty.handler.codec.http;

import io.netty.handler.codec.DateFormatter;
import io.netty.handler.codec.http.cookie.CookieHeaderNames;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class CookieDecoder {
    private static final String COMMENT = "Comment";
    private static final String COMMENTURL = "CommentURL";
    private static final String DISCARD = "Discard";
    private static final String PORT = "Port";
    private static final String VERSION = "Version";
    private final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CookieDecoder.class);
    private final boolean strict;
    private static final CookieDecoder STRICT = new CookieDecoder(true);
    private static final CookieDecoder LAX = new CookieDecoder(false);

    private CookieDecoder(boolean z) {
        this.strict = z;
    }

    public static Set<Cookie> decode(String str) {
        return decode(str, true);
    }

    private Set<Cookie> doDecode(String str) {
        int i2;
        int i3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList(8);
        ArrayList arrayList4 = new ArrayList(8);
        extractKeyValuePairs(str, arrayList3, arrayList4);
        if (arrayList3.isEmpty()) {
            return Collections.emptySet();
        }
        if (((String) arrayList3.get(0)).equalsIgnoreCase(VERSION)) {
            try {
                i2 = Integer.parseInt((String) arrayList4.get(0));
            } catch (NumberFormatException unused) {
                i2 = 0;
            }
            i3 = 1;
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (arrayList3.size() <= i3) {
            return Collections.emptySet();
        }
        TreeSet treeSet = new TreeSet();
        while (i3 < arrayList3.size()) {
            String str2 = (String) arrayList3.get(i3);
            String str3 = (String) arrayList4.get(i3);
            if (str3 == null) {
                str3 = "";
            }
            DefaultCookie initCookie = initCookie(str2, str3);
            if (initCookie == null) {
                break;
            }
            long j2 = Long.MIN_VALUE;
            ArrayList arrayList5 = new ArrayList(2);
            int i4 = i3 + 1;
            String str4 = null;
            TreeSet treeSet2 = treeSet;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                if (i4 >= arrayList3.size()) {
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                    break;
                }
                String str8 = (String) arrayList3.get(i4);
                arrayList = arrayList3;
                String str9 = (String) arrayList4.get(i4);
                arrayList2 = arrayList4;
                if (!DISCARD.equalsIgnoreCase(str8)) {
                    if (!CookieHeaderNames.SECURE.equalsIgnoreCase(str8)) {
                        if (!CookieHeaderNames.HTTPONLY.equalsIgnoreCase(str8)) {
                            if (!COMMENT.equalsIgnoreCase(str8)) {
                                if (!COMMENTURL.equalsIgnoreCase(str8)) {
                                    if (!CookieHeaderNames.DOMAIN.equalsIgnoreCase(str8)) {
                                        if (!CookieHeaderNames.PATH.equalsIgnoreCase(str8)) {
                                            if ("Expires".equalsIgnoreCase(str8)) {
                                                Date parseHttpDate = DateFormatter.parseHttpDate(str9);
                                                if (parseHttpDate != null) {
                                                    long time = parseHttpDate.getTime() - System.currentTimeMillis();
                                                    j2 = (time / 1000) + (time % 1000 != 0 ? 1 : 0);
                                                }
                                            } else if (CookieHeaderNames.MAX_AGE.equalsIgnoreCase(str8)) {
                                                j2 = Integer.parseInt(str9);
                                            } else if (VERSION.equalsIgnoreCase(str8)) {
                                                i2 = Integer.parseInt(str9);
                                            } else {
                                                if (!PORT.equalsIgnoreCase(str8)) {
                                                    break;
                                                }
                                                String[] split = str9.split(",");
                                                int length = split.length;
                                                int i5 = 0;
                                                while (i5 < length) {
                                                    String[] strArr = split;
                                                    try {
                                                        arrayList5.add(Integer.valueOf(split[i5]));
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    i5++;
                                                    split = strArr;
                                                }
                                            }
                                        } else {
                                            str6 = str9;
                                        }
                                    } else {
                                        str5 = str9;
                                    }
                                } else {
                                    str7 = str9;
                                }
                            } else {
                                str4 = str9;
                            }
                        } else {
                            z2 = true;
                        }
                    } else {
                        z = true;
                    }
                } else {
                    z3 = true;
                }
                i4++;
                i3++;
                arrayList4 = arrayList2;
                arrayList3 = arrayList;
            }
            initCookie.setVersion(i2);
            initCookie.setMaxAge(j2);
            initCookie.setPath(str6);
            initCookie.setDomain(str5);
            initCookie.setSecure(z);
            initCookie.setHttpOnly(z2);
            if (i2 > 0) {
                initCookie.setComment(str4);
            }
            if (i2 > 1) {
                initCookie.setCommentUrl(str7);
                initCookie.setPorts(arrayList5);
                initCookie.setDiscard(z3);
            }
            treeSet2.add(initCookie);
            i3++;
            treeSet = treeSet2;
            arrayList4 = arrayList2;
            arrayList3 = arrayList;
        }
        return treeSet;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0019. Please report as an issue. */
    private static void extractKeyValuePairs(String str, List<String> list, List<String> list2) {
        String substring;
        String str2;
        String sb;
        String substring2;
        int length = str.length();
        int i2 = 0;
        while (i2 != length) {
            char charAt = str.charAt(i2);
            if (charAt != ' ' && charAt != ',' && charAt != ';') {
                switch (charAt) {
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        while (i2 != length) {
                            if (str.charAt(i2) == '$') {
                                i2++;
                            } else {
                                String str3 = null;
                                if (i2 == length) {
                                    str2 = null;
                                } else {
                                    int i3 = i2;
                                    while (true) {
                                        char charAt2 = str.charAt(i3);
                                        if (charAt2 == ';') {
                                            substring = str.substring(i2, i3);
                                        } else if (charAt2 != '=') {
                                            i3++;
                                            if (i3 == length) {
                                                substring = str.substring(i2);
                                            }
                                        } else {
                                            String substring3 = str.substring(i2, i3);
                                            int i4 = i3 + 1;
                                            if (i4 == length) {
                                                sb = "";
                                            } else {
                                                char charAt3 = str.charAt(i4);
                                                if (charAt3 != '\"' && charAt3 != '\'') {
                                                    i2 = str.indexOf(59, i4);
                                                    if (i2 > 0) {
                                                        substring2 = str.substring(i4, i2);
                                                    } else {
                                                        substring2 = str.substring(i4);
                                                        i2 = length;
                                                    }
                                                    str2 = substring2;
                                                    str3 = substring3;
                                                } else {
                                                    StringBuilder sb2 = new StringBuilder(str.length() - i4);
                                                    i4++;
                                                    while (true) {
                                                        boolean z = false;
                                                        while (i4 != length) {
                                                            if (z) {
                                                                int i5 = i4 + 1;
                                                                char charAt4 = str.charAt(i4);
                                                                if (charAt4 != '\"' && charAt4 != '\'' && charAt4 != '\\') {
                                                                    sb2.append(charAt4);
                                                                } else {
                                                                    sb2.setCharAt(sb2.length() - 1, charAt4);
                                                                }
                                                                i4 = i5;
                                                            } else {
                                                                int i6 = i4 + 1;
                                                                char charAt5 = str.charAt(i4);
                                                                if (charAt5 == charAt3) {
                                                                    str2 = sb2.toString();
                                                                    str3 = substring3;
                                                                    i2 = i6;
                                                                } else {
                                                                    sb2.append(charAt5);
                                                                    if (charAt5 == '\\') {
                                                                        i4 = i6;
                                                                        z = true;
                                                                    } else {
                                                                        i4 = i6;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        sb = sb2.toString();
                                                    }
                                                }
                                            }
                                            str2 = sb;
                                            i2 = i4;
                                            str3 = substring3;
                                        }
                                    }
                                    str2 = null;
                                    str3 = substring;
                                    i2 = i3;
                                }
                                list.add(str3);
                                list2.add(str2);
                            }
                        }
                        return;
                }
            }
            i2++;
        }
    }

    private DefaultCookie initCookie(String str, String str2) {
        int firstInvalidCookieValueOctet;
        int firstInvalidCookieNameOctet;
        if (str == null || str.length() == 0) {
            this.logger.debug("Skipping cookie with null name");
            return null;
        }
        if (str2 == null) {
            this.logger.debug("Skipping cookie with null value");
            return null;
        }
        CharSequence unwrapValue = CookieUtil.unwrapValue(str2);
        if (unwrapValue == null) {
            this.logger.debug("Skipping cookie because starting quotes are not properly balanced in '{}'", unwrapValue);
            return null;
        }
        if (this.strict && (firstInvalidCookieNameOctet = CookieUtil.firstInvalidCookieNameOctet(str)) >= 0) {
            if (this.logger.isDebugEnabled()) {
                this.logger.debug("Skipping cookie because name '{}' contains invalid char '{}'", str, Character.valueOf(str.charAt(firstInvalidCookieNameOctet)));
            }
            return null;
        }
        boolean z = unwrapValue.length() != str2.length();
        if (this.strict && (firstInvalidCookieValueOctet = CookieUtil.firstInvalidCookieValueOctet(unwrapValue)) >= 0) {
            if (this.logger.isDebugEnabled()) {
                this.logger.debug("Skipping cookie because value '{}' contains invalid char '{}'", unwrapValue, Character.valueOf(unwrapValue.charAt(firstInvalidCookieValueOctet)));
            }
            return null;
        }
        DefaultCookie defaultCookie = new DefaultCookie(str, unwrapValue.toString());
        defaultCookie.setWrap(z);
        return defaultCookie;
    }

    public static Set<Cookie> decode(String str, boolean z) {
        return (z ? STRICT : LAX).doDecode(str);
    }
}
