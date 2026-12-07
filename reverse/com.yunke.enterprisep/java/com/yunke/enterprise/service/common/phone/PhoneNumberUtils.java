package com.yunke.enterprise.service.common.phone;
public class PhoneNumberUtils {

    public PhoneNumberUtils()
    {
        return;
    }

    public static String format(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if (p4.contains(" ")) {
                p4 = p4.replace(" ", "");
            }
            if ((!p4.startsWith("+86")) || (p4.length() <= 11)) {
                if ((p4.startsWith("86")) && (p4.length() > 11)) {
                    p4 = p4.replaceFirst("86", "");
                }
            } else {
                p4 = p4.replaceFirst("\\+86", "");
            }
            if (p4.contains("-")) {
                p4 = p4.replace("-", "");
            }
            return p4;
        } else {
            return "";
        }
    }
}
