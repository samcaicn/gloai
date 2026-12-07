package com.yunke.lib_common.util;
public final class PromptTextSanitizer {
    public static final com.yunke.lib_common.util.PromptTextSanitizer INSTANCE = None;
    private static final char RS_CHAR = 30;

    static PromptTextSanitizer()
    {
        com.yunke.lib_common.util.PromptTextSanitizer.INSTANCE = new com.yunke.lib_common.util.PromptTextSanitizer();
        return;
    }

    private PromptTextSanitizer()
    {
        return;
    }

    public final String stripRsChars(String p9)
    {
        p9.getClass();
        if (kotlin.text.StringsKt.y(p9, 30, 0, 6) >= 0) {
            String v8_3 = new StringBuilder;
            v8_3(p9.length());
            int v2_0 = p9.length();
            int v3 = 0;
            while (v3 < v2_0) {
                int v4_0 = p9.charAt(v3);
                if (v4_0 == 30) {
                    int v5_3;
                    int v4_1 = 1;
                    if ((v3 <= 0) || (!Character.isDigit(p9.charAt((v3 - 1))))) {
                        v5_3 = 0;
                    } else {
                        v5_3 = 1;
                    }
                    boolean v6_0 = (v3 + 1);
                    if ((v6_0 >= p9.length()) || (!Character.isDigit(p9.charAt(v6_0)))) {
                        v4_1 = 0;
                    }
                    if ((v5_3 != 0) && (v4_1 != 0)) {
                        v8_3.append(45);
                    }
                } else {
                    v8_3.append(v4_0);
                }
                v3++;
            }
            return v8_3.toString();
        } else {
            return p9;
        }
    }
}
