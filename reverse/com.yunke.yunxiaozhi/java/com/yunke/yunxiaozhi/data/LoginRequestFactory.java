package com.yunke.yunxiaozhi.data;
public final class LoginRequestFactory {

    private LoginRequestFactory()
    {
        return;
    }

    public static java.util.Map appLogin(String p3, String p4, boolean p5, String p6, String p7)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("channelId", "YUNKE");
        v0_1.put("device", "android");
        v0_1.put("phone", p3);
        v0_1.put("platform", "android");
        v0_1.put("version", p7);
        v0_1.put("loginType", "yxzapp");
        if (!p5) {
            v0_1.put("yCode", p4);
        } else {
            if ((p6 != null) && (p6.length() > 0)) {
                v0_1.put("companyCode", p6);
            }
            v0_1.put("password", p4);
        }
        return v0_1;
    }

    public static java.util.Map checkCode(String p0, String p1, String p2, String p3, String p4)
    {
        java.util.Map v0_1 = com.yunke.yunxiaozhi.data.LoginRequestFactory.sendCode(p0, p1, p2, p3);
        v0_1.put("code", p4);
        return v0_1;
    }

    public static java.util.Map checkPhone(String p2)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("phone", p2);
        v0_1.put("phones", p2);
        return v0_1;
    }

    public static java.util.Map checkUsers(String p2, String p3, boolean p4)
    {
        String v2_6;
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("phone", p2);
        v0_1.put("account", p2);
        if (!p4) {
            v2_6 = "SMSCODE";
        } else {
            v2_6 = "PASSWD";
        }
        v0_1.put("method", v2_6);
        v0_1.put("scope", "all");
        if (!p4) {
            v0_1.put("smsCode", p3);
        } else {
            v0_1.put("passwd", p3);
            v0_1.put("passwdEncrypt", Boolean.valueOf(0));
        }
        return v0_1;
    }

    public static java.util.Map listUserByPhone(String p2)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("phone", p2);
        return v0_1;
    }

    public static java.util.Map passwordForgot(String p2, String p3, String p4)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("phone", p2);
        v0_1.put("ycode", p3);
        v0_1.put("password", p4);
        return v0_1;
    }

    public static java.util.Map sendCode(String p2, String p3, String p4, String p5)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("phone", p2);
        v0_1.put("type", p3);
        v0_1.put("timestamp", p4);
        v0_1.put("security", p5);
        return v0_1;
    }

    public static java.util.Map switchSubject(String p2, String p3)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("companyCode", p2);
        v0_1.put("loginType", "yxzapp");
        if ((p3 != null) && (p3.length() > 0)) {
            v0_1.put("targetUseId", p3);
        }
        return v0_1;
    }
}
