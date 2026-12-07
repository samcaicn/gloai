package com.yunke.helper;
public class x0 {

    public x0()
    {
        return;
    }

    public static String a(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if ((p4.length() <= 0) || (p4.length() > 7)) {
                StringBuilder v0_3 = new StringBuilder(p4);
                v0_3.replace(3, 7, "****");
                String v4_3 = new StringBuilder();
                v4_3.append(v0_3);
                v4_3.append("");
                return v4_3.toString();
            } else {
                return "****";
            }
        } else {
            return "";
        }
    }

    public static boolean b(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return java.util.regex.Pattern.matches("^[A-Za-z0-9\一-\龥]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", p1);
        } else {
            return 1;
        }
    }

    public static boolean c(String p2)
    {
        if ((!android.text.TextUtils.isEmpty(p2)) && (p2.length() > 4)) {
            return java.util.regex.Pattern.matches("(\\+86)?\\d*", p2);
        } else {
            return 0;
        }
    }

    public static String d(String p3)
    {
        if ((p3 != null) && (p3.length() > 11)) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p3.substring(0, 11));
            v0_2.append("...");
            p3 = v0_2.toString();
        }
        return p3;
    }

    public static String e(String p3)
    {
        if ((p3 != null) && (p3.length() > 13)) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p3.substring(0, 13));
            v0_2.append("...");
            p3 = v0_2.toString();
        }
        return p3;
    }

    public static String f(String p3)
    {
        if ((p3 != null) && (p3.length() > 7)) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p3.substring(0, 7));
            v0_2.append("...");
            p3 = v0_2.toString();
        }
        return p3;
    }

    public static String g(String p3)
    {
        if ((p3 != null) && (p3.length() > 9)) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p3.substring(0, 9));
            v0_2.append("...");
            p3 = v0_2.toString();
        }
        return p3;
    }

    public static String h(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if ((p3.length() <= 0) || (p3.length() > 4)) {
                String v0_3 = ((p3.length() - 4) / 2);
                if (android.text.TextUtils.isEmpty(p3)) {
                    return "";
                } else {
                    String v1_2 = new StringBuilder();
                    v1_2.append("(\\d{");
                    v1_2.append(v0_3);
                    v1_2.append("})\\d{4}(\\d)");
                    return p3.replaceAll(v1_2.toString(), "$1****$2");
                }
            } else {
                return "****";
            }
        } else {
            return "";
        }
    }
}
