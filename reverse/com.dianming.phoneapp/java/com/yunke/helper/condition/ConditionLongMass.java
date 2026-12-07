package com.yunke.helper.condition;
public class ConditionLongMass implements com.yunke.helper.condition.Condition {

    public ConditionLongMass()
    {
        return;
    }

    public boolean c()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEND_TEXT_HINT);
        if ((v0_3 == 0) || (!android.text.TextUtils.equals("长按拍照按钮发文字，为内部体验功能。后续版本可能取消，也有可能保留，请勿过于依赖此方法。", com.yunke.helper.accessibility.n.g0(v0_3)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
