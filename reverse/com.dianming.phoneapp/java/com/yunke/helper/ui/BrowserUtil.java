package com.yunke.helper.ui;
public class BrowserUtil {

    public BrowserUtil()
    {
        return;
    }

    public static void a(android.app.Activity p2, String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("http://testwxz.et-b.cn/share/development.html?userId=");
        v0_1.append(p3);
        v0_1.append(p3);
        v0_1.append("&token=");
        v0_1.append(p4);
        com.yunke.helper.ui.BrowserUtil.e(p2, v0_1.toString());
        return;
    }

    public static void b(android.app.Activity p1)
    {
        com.yunke.helper.ui.BrowserUtil.e(p1, "https://www.kancloud.cn/yunkecncom/weixiaozhu/1533646");
        return;
    }

    public static void c(android.app.Activity p2, String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("http://testwxz.et-b.cn/share/originality.html?userId=");
        v0_1.append(p3);
        v0_1.append("&token=");
        v0_1.append(p4);
        com.yunke.helper.ui.BrowserUtil.e(p2, v0_1.toString());
        return;
    }

    public static void d(android.app.Activity p6)
    {
        int v3_2;
        String v1_0;
        String v0_1 = new StringBuilder();
        String v1_4 = com.yunke.common.utils.b0.h("key_vip_info", "");
        v0_1.append("account=");
        v0_1.append(com.yunke.common.i.d().getPhone());
        if (android.text.TextUtils.isEmpty(v1_4)) {
            v3_2 = 0;
            v1_0 = "";
        } else {
            com.yunke.common.net.entity.VipProductEntity v4_6;
            String v1_3 = ((com.yunke.common.net.entity.VipInfoEntity) new com.google.gson.Gson().fromJson(v1_4, com.yunke.common.net.entity.VipInfoEntity));
            v3_2 = "1".equals(v1_3.getIsVip());
            v0_1.append("&isVip=");
            v0_1.append(v1_3.getIsVip());
            v0_1.append("&time=");
            if (v1_3.getDeadLine() != null) {
                v4_6 = v1_3.getDeadLine();
            } else {
                v4_6 = "";
            }
            v0_1.append(v4_6);
            v1_0 = v1_3.getVipType();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v0_1.append("&");
        }
        String v2_1 = com.yunke.common.utils.b0.h("key_vip_product_list", "");
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            String v2_4 = ((java.util.List) new com.google.gson.Gson().fromJson(v2_1, new com.yunke.helper.ui.BrowserUtil$1().getType())).iterator();
            while (v2_4.hasNext()) {
                com.yunke.common.net.entity.VipProductEntity v4_15 = ((com.yunke.common.net.entity.VipProductEntity) v2_4.next());
                if (v4_15.getId().equals(v1_0)) {
                    v0_1.append("vipLevel=");
                    v0_1.append(v4_15.getName());
                    v0_1.append("&money=");
                    v0_1.append(v4_15.getFee());
                }
            }
            if (v3_2 != 0) {
                v0_1.append("vipLevel=企业会员");
            }
        }
        String v1_11 = new StringBuilder();
        v1_11.append("http://wxz.et-b.cn/share/privileges.html?");
        v1_11.append(v0_1.toString());
        com.yunke.helper.ui.BrowserUtil.e(p6, v1_11.toString());
        return;
    }

    public static void e(android.app.Activity p2, String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if ((!p3.startsWith("http://")) && (!p3.startsWith("https://"))) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("http://");
                v1_1.append(p3);
                p3 = v1_1.toString();
            }
            com.yunke.common.module.web.WebActivity.N(p2, p3);
            return;
        } else {
            return;
        }
    }
}
