package com.yunke.yunxiaozhi.data;
public final class HttpUrlNormalizer {

    private HttpUrlNormalizer()
    {
        return;
    }

    public static String normalize(String p3)
    {
        if ((p3 != null) && (p3.trim().length() != 0)) {
            String v3_1 = p3.trim();
            while (v3_1.endsWith("/")) {
                v3_1 = v3_1.substring(0, (v3_1.length() - 1));
            }
            if ((v3_1.startsWith("http://")) || (v3_1.startsWith("https://"))) {
                return v3_1;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }
}
