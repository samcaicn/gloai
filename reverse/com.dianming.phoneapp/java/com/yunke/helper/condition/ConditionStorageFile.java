package com.yunke.helper.condition;
public class ConditionStorageFile implements com.yunke.helper.condition.Condition {

    public ConditionStorageFile()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        boolean v1_3 = com.yunke.helper.accessibility.n.I("androidx.appcompat.app.a");
        if ((!v0_4) || ((v0_4.getText() == null) || ((!android.text.TextUtils.equals("选择文件", v0_4.getText())) || (!v1_3)))) {
            boolean v1_8;
            boolean v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            boolean v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT);
            String v3_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_SEARCH);
            if (!com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) {
                if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                    if (!v1_1) {
                        v1_8 = 0;
                    } else {
                        boolean v1_4 = com.yunke.helper.accessibility.n.g0(v1_1);
                        if ((!android.text.TextUtils.equals("聊天中的文件", v1_4)) && ((!android.text.TextUtils.equals("收藏中的文件", v1_4)) && (!android.text.TextUtils.equals("手机存储", v1_4)))) {
                        } else {
                            v1_8 = 1;
                        }
                    }
                } else {
                    if (!v1_1) {
                    }
                }
            } else {
                boolean v1_6 = com.yunke.helper.accessibility.n.g0(v1_1);
                if ((android.text.TextUtils.isEmpty(v1_6)) || ((!android.text.TextUtils.equals("聊天中的文件", v1_6)) && ((!android.text.TextUtils.equals("收藏中的文件", v1_6)) && (!android.text.TextUtils.equals("手机存储", v1_6))))) {
                }
            }
            boolean v4_13 = com.yunke.helper.accessibility.n.g0(v0_5);
            if ((!v0_5) || ((!v4_13.contains("发送")) || ((!v1_8) || (v3_2 == null)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }
}
