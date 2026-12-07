package com.yunke.helper.newScript.wechat;
public final class WechatAddGroupScript$startPickerAndChoose$$inlined$sortedByDescending$1 implements java.util.Comparator {

    public WechatAddGroupScript$startPickerAndChoose$$inlined$sortedByDescending$1()
    {
        return;
    }

    public final int compare(Object p4, Object p5)
    {
        Boolean v5_4;
        int v0 = 0;
        if (((com.yunke.common.net.entity.GroupFriendsEntity) p5).getAction() != 3) {
            v5_4 = 0;
        } else {
            v5_4 = 1;
        }
        Boolean v5_2 = Boolean.valueOf(v5_4);
        if (((com.yunke.common.net.entity.GroupFriendsEntity) p4).getAction() == 3) {
            v0 = 1;
        }
        return kotlin.comparisons.ComparisonsKt.compareValues(v5_2, Boolean.valueOf(v0));
    }
}
