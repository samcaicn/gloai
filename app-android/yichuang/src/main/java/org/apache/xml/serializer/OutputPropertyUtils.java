package org.apache.xml.serializer;

import java.util.Properties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public final class OutputPropertyUtils {
    public static boolean getBooleanProperty(String key, Properties props) {
        String s = props.getProperty(key);
        if (s == null || !s.equals("yes")) {
            return false;
        }
        return true;
    }

    public static int getIntProperty(String key, Properties props) {
        String s = props.getProperty(key);
        if (s == null) {
            return 0;
        }
        return Integer.parseInt(s);
    }
}
