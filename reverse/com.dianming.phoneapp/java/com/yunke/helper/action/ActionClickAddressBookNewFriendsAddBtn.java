package com.yunke.helper.action;
public class ActionClickAddressBookNewFriendsAddBtn implements com.yunke.helper.action.Action {

    public ActionClickAddressBookNewFriendsAddBtn()
    {
        return;
    }

    public static void b(com.yunke.util.h p5)
    {
        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI")) && (com.yunke.helper.task.TaskId.assertTaskId(16))) {
            boolean v1_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW);
            if (v1_0) {
                p5.b = "";
                int v2_1 = 0;
                while (v2_1 < v1_0.getChildCount()) {
                    String v3_1 = v1_0.getChild(v2_1);
                    android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WechatUI.ID_NEW_ADD_FRIEND);
                    p5.b = com.yunke.util.h.b(v3_1);
                    if (v4_1 == null) {
                        v2_1++;
                    } else {
                        if (com.yunke.helper.o0.a(com.yunke.common.utils.b0.d())) {
                            com.yunke.helper.accessibility.n.N0(v4_1);
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.j();
                            com.yunke.helper.action.ActionClickAddressBookNewFriendsAddBtn.b(p5);
                            return;
                        }
                    }
                }
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p5.c())) {
                    com.yunke.helper.task.TaskId.stop(16, "添加通讯录好友完毕。");
                } else {
                    com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW));
                    com.yunke.helper.w0.h(1300);
                    com.yunke.helper.action.ActionClickAddressBookNewFriendsAddBtn.b(p5);
                    return;
                }
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        com.yunke.helper.action.ActionClickAddressBookNewFriendsAddBtn.b(new com.yunke.util.h());
        return;
    }
}
