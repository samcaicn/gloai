package com.yunke.helper.task.wework;
public class g {

    public g()
    {
        return;
    }

    public static boolean a()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("消息").P(100);
        com.yunke.rpa.uni.UiObject v3_2 = v0_0.q("TextView").n0("通讯录").P(50);
        com.yunke.rpa.uni.UiObject v6_2 = v0_0.q("TextView").n0("工作台").P(50);
        com.yunke.rpa.uni.UiObject v7_3 = v0_0.q("TextView").n0("我的企业").P(50);
        com.yunke.rpa.uni.UiObject v8_3 = v0_0.q("TextView").n0("全新创建企业").P(50);
        int v0_3 = v0_0.q("TextView").n0("加入其他企业").P(50);
        if ((v3_2 != null) && ((v6_2 != null) && (v2_2 == null))) {
            com.yunke.util.j.d("消息为空，但是通讯录和工作台都存在，也当作首页吧");
        }
        if (((v2_2 == null) || ((v3_2 == null) || (v6_2 == null))) && (((v7_3 == null) || ((v8_3 == null) || (v0_3 == 0))) && ((v2_2 != null) || ((v3_2 == null) || (v6_2 == null))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean b()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").r0("添加").P(50);
        com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("TextView").n0("搜索客户手机号添加").P(50);
        if (v5_2 == null) {
            v5_2 = v0_0.q("TextView").n0("搜索手机号添加").P(50);
        }
        if ((v2_2 == null) || (v5_2 == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean c()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("个人信息").P(50);
        com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("TextView").n0("客户信息").P(50);
        com.yunke.rpa.uni.UiObject v6_3 = v0_0.q("TextView").n0("发消息").P(50);
        int v0_3 = v0_0.q("TextView").n0("添加为联系人").P(50);
        if (((v2_2 == null) && (v5_2 == null)) || ((v6_3 == null) && (v0_3 == 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean d()
    {
        int v0_4 = com.yunke.rpa.api.By.a.q("EditText").P(50);
        com.yunke.rpa.uni.UiObject vtmp3 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_CHATTING_BACK_BUTTON);
        if ((v0_4 == 0) || (vtmp3 == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean e()
    {
        int v0_2 = com.yunke.rpa.api.By.E("com.tencent.wework:id/e51");
        com.yunke.rpa.uni.UiObject vtmp2 = com.yunke.rpa.api.By.E("com.tencent.wework:id/az5");
        if ((v0_2 == 0) || (vtmp2 == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean f()
    {
        if (com.yunke.rpa.api.By.a.q("TextView").n0("对方同时使用微信和企业微信").P(50) == null) {
            return 0;
        } else {
            return 1;
        }
    }
}
