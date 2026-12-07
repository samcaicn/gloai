package com.yunke.helper.ui.materialHome.utils;
public final class AiNumericalEmployeesTwoUtils {
    public static final com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils a;
    public static final int b;

    static AiNumericalEmployeesTwoUtils()
    {
        com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a = new com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils();
        return;
    }

    private AiNumericalEmployeesTwoUtils()
    {
        return;
    }

    public final boolean a()
    {
        String v0_0 = com.yunke.common.net.PrivateDomainAddress.a;
        if (!v0_0.a()) {
            if (v0_0.m()) {
                com.yunke.util.j.a("数智员工==", "当前私部---显示2.0数智员工");
                return 1;
            }
        } else {
            if (com.yunke.login.l0.A().x()) {
                String v0_6 = com.yunke.login.l0.A().x();
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("显示2.0数智员工");
                v1_2.append(v0_6);
                com.yunke.util.j.a("数智员工==", v1_2.toString());
                return 1;
            }
        }
        com.yunke.util.j.a("数智员工==", "显示1.0数智员工");
        return 0;
    }
}
