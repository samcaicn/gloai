package com.yunke.helper.newScript.nodes;
public final class WechatNodes$CHATTING$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    WechatNodes$CHATTING$1()
    {
        this.a = "聊天界面";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p5)
    {
        Boolean v5_2;
        Boolean v5_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.T("无法在已退出的群聊中发送消息");
        android.view.accessibility.AccessibilityNodeInfo v2_0 = com.yunke.helper.accessibility.n.T("步数排行榜");
        android.view.accessibility.AccessibilityNodeInfo vtmp5 = com.yunke.helper.accessibility.n.T("无法在已停用的群聊中发送消息");
        if ((v5_1 == null) || ((v0_1 == null) && ((v1_1 == null) && ((v2_0 == null) && (vtmp5 == null))))) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_2);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.WechatNodes.a.e();
    }

    public String getName()
    {
        return this.a;
    }
}
