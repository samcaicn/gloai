package com.yunke.helper.condition;
public class ConditionMain implements com.yunke.helper.condition.Condition {

    public ConditionMain()
    {
        return;
    }

    public boolean c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_4 = java.util.Arrays.asList(new String[] {"设置", "通用", "辅助功能", "添加朋友"}));
        int v1_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        if (v1_1 != 0) {
            int v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                boolean v4_2 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v1_2.next()));
                if ((!android.text.TextUtils.isEmpty(v4_2)) && (v0_4.contains(v4_2))) {
                    return 0;
                }
            }
        }
        int v1_4;
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
        int v1_3 = com.yunke.helper.accessibility.n.T("添加朋友");
        android.view.accessibility.AccessibilityNodeInfo vtmp7 = com.yunke.helper.accessibility.n.T("添加或邀请通讯录中的朋友");
        if ((v1_3 == 0) || (vtmp7 == null)) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        if ((v0_2 != null) && (v1_4 == 0)) {
            int v1_6 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM_TEXT);
            if (v1_6.size() == 4) {
                int v1_7 = v1_6.iterator();
                int v3_0 = 0;
                while (v1_7.hasNext()) {
                    boolean v11_8 = ((android.view.accessibility.AccessibilityNodeInfo) v1_7.next());
                    v11_8.isVisibleToUser();
                    boolean v11_9 = com.yunke.helper.accessibility.n.g0(v11_8);
                    if ((!android.text.TextUtils.isEmpty(v11_9)) && (("微信".equals(v11_9)) || (("WeChat".equals(v11_9)) || (("通讯录".equals(v11_9)) || (("发现".equals(v11_9)) || ("我".equals(v11_9))))))) {
                        v3_0++;
                    }
                }
                if (v3_0 == 4) {
                    return 1;
                }
            }
            int v1_8 = 0;
            int v3_5 = 0;
            while (v1_8 < v0_2.getChildCount()) {
                boolean v11_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v0_2.getChild(v1_8), com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM_TEXT));
                if ((!android.text.TextUtils.isEmpty(v11_5)) && (("微信".equals(v11_5)) || (("WeChat".equals(v11_5)) || (("通讯录".equals(v11_5)) || (("发现".equals(v11_5)) || ("我".equals(v11_5))))))) {
                    v3_5++;
                }
                v1_8++;
            }
            if (v3_5 == 4) {
                return 1;
            }
        }
        return 0;
    }
}
