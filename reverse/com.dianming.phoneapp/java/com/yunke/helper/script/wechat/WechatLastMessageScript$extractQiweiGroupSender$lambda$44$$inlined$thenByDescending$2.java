package com.yunke.helper.script.wechat;
public final class WechatLastMessageScript$extractQiweiGroupSender$lambda$44$$inlined$thenByDescending$2 implements java.util.Comparator {
    final synthetic java.util.Comparator a;

    public WechatLastMessageScript$extractQiweiGroupSender$lambda$44$$inlined$thenByDescending$2(java.util.Comparator p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        int v0_1 = this.a.compare(p2, p3);
        if (v0_1 == 0) {
            return kotlin.comparisons.ComparisonsKt.compareValues(Integer.valueOf(((com.yunke.rpa.uni.UiObject) p3).l().bottom), Integer.valueOf(((com.yunke.rpa.uni.UiObject) p2).l().bottom));
        } else {
            return v0_1;
        }
    }
}
