package com.yunke.common.utils;
public class f {
    private static android.app.Dialog a;

    private f()
    {
        return;
    }

    public static void a()
    {
        try {
            android.app.Dialog v0_0 = com.yunke.common.utils.f.a;
        } catch (Exception) {
            return;
        }
        if ((v0_0 == null) || (!v0_0.isShowing())) {
            return;
        } else {
            com.yunke.common.utils.f.a.dismiss();
            return;
        }
    }

    public static void b()
    {
        com.yunke.common.utils.f.c(0);
        return;
    }

    public static void c(android.app.Activity p2)
    {
        try {
            if (com.yunke.common.utils.f.a != null) {
                if (!com.yunke.common.utils.f.a.isShowing()) {
                    com.yunke.common.utils.f.a.show();
                }
            } else {
                android.app.Dialog v2_7 = new android.app.Dialog(com.yunke.common.i.c().a(), com.yunke.enterprise.R$style.Theme_MaterialComponents_Dialog_MinWidth);
                com.yunke.common.utils.f.a = v2_7;
                android.app.Dialog v2_1 = v2_7.getWindow();
                if (v2_1 != null) {
                    v2_1.setDimAmount(0);
                    v2_1.setLayout(-2, -2);
                    v2_1.setType(2038);
                }
                com.yunke.common.utils.f.a.setContentView(com.yunke.enterprise.R$layout.dialog_layout);
            }
        } catch (Exception) {
        }
        return;
    }
}
