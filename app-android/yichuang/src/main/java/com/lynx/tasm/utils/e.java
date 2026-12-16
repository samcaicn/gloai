package com.lynx.tasm.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: FontFaceParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("\"")) {
            int indexOf = str.indexOf("\"", 1);
            if (indexOf == -1) {
                return null;
            }
            return str.substring(1, indexOf);
        }
        if (!str.startsWith("'")) {
            return str;
        }
        int indexOf2 = str.indexOf("'", 1);
        if (indexOf2 == -1) {
            return null;
        }
        return str.substring(1, indexOf2);
    }

    public static com.lynx.tasm.c.a a(com.lynx.tasm.behavior.j jVar, String str) {
        Map c;
        int i;
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite");
        String a = a(str);
        if (a == null || (c = jVar2.c(a)) == null) {
            return null;
        }
        com.lynx.tasm.c.a aVar = new com.lynx.tasm.c.a();
        aVar.a(a);
        for (Object obj : c.values()) {
            if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
                int i2 = 0;
                int length = str2.length();
                while (i2 < length) {
                    int indexOf = str2.indexOf("url(", i2);
                    int indexOf2 = str2.indexOf("local(", i2);
                    if (indexOf != -1 || indexOf2 != -1) {
                        if (indexOf == -1 || indexOf2 == -1) {
                            if (indexOf != -1) {
                                int indexOf3 = str2.indexOf(")", indexOf);
                                if (indexOf3 != -1) {
                                    i = indexOf3 + 2;
                                    String b = b(str2.substring(indexOf + 4, indexOf3));
                                    if (b == null) {
                                        break;
                                    }
                                    aVar.b(b);
                                    i2 = i;
                                }
                            } else {
                                int indexOf4 = str2.indexOf(")", indexOf2);
                                if (indexOf4 != -1) {
                                    i = indexOf4 + 2;
                                    String b2 = b(str2.substring(indexOf2 + 6, indexOf4));
                                    if (b2 == null) {
                                        break;
                                    }
                                    aVar.c(b2);
                                    i2 = i;
                                }
                            }
                        } else if (indexOf < indexOf2) {
                            int indexOf5 = str2.indexOf(")", indexOf);
                            if (indexOf5 != -1) {
                                i = indexOf5 + 2;
                                String b3 = b(str2.substring(indexOf + 4, indexOf5));
                                if (b3 == null) {
                                    break;
                                }
                                aVar.b(b3);
                                i2 = i;
                            }
                        } else {
                            int indexOf6 = str2.indexOf(")", indexOf2);
                            if (indexOf6 != -1) {
                                i = indexOf6 + 2;
                                String b4 = b(str2.substring(indexOf2 + 6, indexOf6));
                                if (b4 == null) {
                                    break;
                                }
                                aVar.c(b4);
                                i2 = i;
                            }
                        }
                    }
                }
            }
        }
        return aVar;
    }

    private static String b(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i = (str.startsWith("'") || str.startsWith("\"")) ? 1 : 0;
        if (str.endsWith("'") || str.endsWith("\"")) {
            length--;
        }
        if (i > length) {
            return null;
        }
        return str.substring(i, length);
    }
}
