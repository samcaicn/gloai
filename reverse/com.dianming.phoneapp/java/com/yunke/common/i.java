package com.yunke.common;
public class i {
    public static final String d = "https://www.yunkecn.com/fileupload/fileupload";
    private static final com.yunke.common.i e;
    private int a;
    private com.yunke.common.i$a b;
    private com.yunke.common.net.entity.UserEntity c;

    static i()
    {
        com.yunke.common.i.e = new com.yunke.common.i();
        return;
    }

    private i()
    {
        this.c = new com.yunke.common.net.entity.UserEntity();
        return;
    }

    public static com.yunke.common.i a()
    {
        return com.yunke.common.i.e;
    }

    public static com.yunke.common.i$a c()
    {
        return com.yunke.common.i.e.b;
    }

    public static com.yunke.common.net.entity.UserEntity d()
    {
        return com.yunke.common.i.e.c;
    }

    public static com.yunke.common.net.entity.UserEntity g(com.yunke.common.net.entity.APPUser p2)
    {
        com.yunke.common.net.entity.UserEntity v0_1 = new com.yunke.common.net.entity.UserEntity();
        if (p2 != null) {
            try {
                v0_1.setToken(p2.getToken());
                v0_1.setCompany(p2.getCompany());
                v0_1.setUserId(p2.getUserId());
                v0_1.setName(p2.getName());
                v0_1.setBindState(p2.getBindState());
                v0_1.setPhone(p2.getPhone());
                v0_1.setHeadUrl(p2.getHeadUrl());
                v0_1.setCompanyName(p2.getCompany());
                v0_1.setUserCompanyId(p2.getCompanyCode());
            } catch (Exception v2_2) {
                v2_2.getMessage();
            }
        }
        com.yunke.common.i.e.c = v0_1;
        return v0_1;
    }

    public static com.yunke.common.net.entity.UserEntity h(com.yunke.common.net.entity.UserEntity p1)
    {
        com.yunke.common.i.e.c = p1;
        return p1;
    }

    public int b()
    {
        return this.a;
    }

    public void e(android.content.Context p1, int p2, com.yunke.common.i$a p3, boolean p4)
    {
        this.b = p3;
        com.yunke.common.utils.b0.l(p1);
        if (!p4) {
            com.yunke.common.module.update.AppUpdateService.k(p1);
        }
        this.a = p2;
        return;
    }

    public void f(android.content.Context p1, com.yunke.common.i$a p2)
    {
        this.b = p2;
        com.yunke.common.utils.b0.l(p1);
        return;
    }
}
