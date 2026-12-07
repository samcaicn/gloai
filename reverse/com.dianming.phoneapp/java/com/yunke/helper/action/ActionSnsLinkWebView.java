package com.yunke.helper.action;
 class ActionSnsLinkWebView implements com.yunke.helper.action.Action {

    ActionSnsLinkWebView()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.w0.j();
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        com.yunke.helper.w0.i();
        String v0_7 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
        if (v0_7 != null) {
            com.yunke.helper.accessibility.n.N0(v0_7);
            com.yunke.helper.w0.i();
            String v0_0 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
            android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.T("发送给朋友");
            if (((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.webview.ui.tools.WebViewUI")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewTooLMpUI"))) && ((v0_0 != null) && (v1_1 != null))) {
                com.yunke.helper.task.TaskId.stop("暂不支持转发此类型");
            }
        }
        if (com.yunke.helper.accessibility.n.T("你的微信头像、昵称、地区和性别信息") != null) {
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("允许"));
            com.yunke.helper.w0.j();
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("分享到朋友圈"));
        }
        return;
    }
}
