package com.yunke.helper.utils;
public class n {
    private static final String a = "n";

    static n()
    {
        return;
    }

    public n()
    {
        return;
    }

    public static String a(android.content.Context p3)
    {
        if (android.text.TextUtils.isEmpty("YUN_XIAO_ZHU")) {
            String v0_1 = 0;
            if (p3 != null) {
                try {
                    StringBuilder v1_4 = p3.getPackageManager();
                } catch (String v3_3) {
                    v3_3.getMessage();
                    if (android.text.TextUtils.isEmpty(v0_1)) {
                        v0_1 = "WEI_XIAO_ZHU";
                    }
                    return v0_1;
                }
                if (v1_4 == null) {
                } else {
                    String v3_2 = v1_4.getApplicationInfo(p3.getPackageName(), 128);
                    if ((v3_2 == null) || (v3_2.metaData == null)) {
                    } else {
                        StringBuilder v1_3 = new StringBuilder();
                        v1_3.append(v3_2.metaData.get("UMENG_CHANNEL"));
                        v1_3.append("");
                        v0_1 = v1_3.toString();
                    }
                }
            } else {
                return 0;
            }
        } else {
            return "YUN_XIAO_ZHU";
        }
    }

    public static void b(android.content.Context p4)
    {
        com.umeng.commonsdk.UMConfigure.init(p4, "5ccfa63f3fc195f120000ceb", com.yunke.helper.utils.n.a(p4), 1, "d62bc26d355c72b696c69d9be558cc0b");
        boolean v0_2 = com.umeng.message.PushAgent.getInstance(p4);
        v0_2.setPushIntentServiceClass(com.yunke.helper.umeng.PushService);
        v0_2.register(new com.yunke.helper.utils.n$a());
        if (com.yunke.helper.utils.n.c(p4)) {
            com.yunke.helper.utils.n.e(p4);
        }
        return;
    }

    public static boolean c(android.content.Context p0)
    {
        return com.umeng.commonsdk.utils.UMUtils.isMainProgress(p0);
    }

    public static void d(android.content.Context p3)
    {
        String v1_2 = new com.taobao.accs.AccsClientConfig$Builder();
        v1_2.setAppKey("umeng:5ccfa63f3fc195f120000ceb");
        v1_2.setAppSecret("d62bc26d355c72b696c69d9be558cc0b");
        v1_2.setTag("default");
        com.taobao.accs.ACCSClient.init(p3, v1_2.build());
        com.taobao.agoo.TaobaoRegister.setAccsConfigTag(p3, "default");
        com.umeng.commonsdk.UMConfigure.preInit(p3, "5ccfa63f3fc195f120000ceb", "YUN_XIAO_ZHU");
        if (!com.yunke.helper.utils.n.c(p3)) {
            com.yunke.helper.utils.n.b(p3);
        }
        return;
    }

    private static void e(android.content.Context p2)
    {
        org.android.agoo.xiaomi.MiPushRegistar.register(p2, "2882303761518047547", "5961804721547");
        return;
    }
}
