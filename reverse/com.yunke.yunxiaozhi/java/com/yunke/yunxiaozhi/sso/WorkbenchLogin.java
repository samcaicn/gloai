package com.yunke.yunxiaozhi.sso;
public final class WorkbenchLogin {
    public final boolean admin;
    public final String companyCode;
    public final String name;
    public final String phone;
    public final String token;
    public final String userId;

    private WorkbenchLogin(String p1, String p2, String p3, String p4, String p5, boolean p6)
    {
        this.userId = p1;
        this.token = p2;
        this.companyCode = p3;
        this.name = p4;
        this.phone = p5;
        this.admin = p6;
        return;
    }

    public static com.yunke.yunxiaozhi.sso.WorkbenchLogin create(String p8, String p9, String p10, String p11, String p12, int p13)
    {
        int v6;
        com.yunke.yunxiaozhi.sso.WorkbenchLogin v7 = new com.yunke.yunxiaozhi.sso.WorkbenchLogin;
        if (p13 != 1) {
            v6 = 0;
        } else {
            v6 = 1;
        }
        v7(p8, p9, p10, p11, p12, v6);
        return v7;
    }

    public static boolean isValid(String p0, String p1)
    {
        if ((p0 == 0) || ((p0.length() <= 0) || ((p1 == null) || (p1.length() <= 0)))) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }

    public boolean isValid()
    {
        return com.yunke.yunxiaozhi.sso.WorkbenchLogin.isValid(this.userId, this.token);
    }
}
