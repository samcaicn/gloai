package com.yunke.helper.newScript.nodes;
public final class WechatNodes$LABEL_SETTING_DIALOG$1 implements com.yunke.helper.newScript.core.PageNode {

    WechatNodes$LABEL_SETTING_DIALOG$1()
    {
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p2)
    {
        Boolean v2_1;
        Boolean v2_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        if ((v2_3 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.accessibility.n.g0(v2_3), "选择标签"))) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_1);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.WechatNodes.a.c();
    }

    public String getName()
    {
        return "选择标签弹窗页";
    }
}
