package com.yunke.helper.action;
public class ActionClickAddressBookNewFriendsAccept implements com.yunke.helper.action.Action {

    public ActionClickAddressBookNewFriendsAccept()
    {
        return;
    }

    public static void b(com.yunke.util.h p9)
    {
        com.yunke.helper.w0.g();
        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI")) && (com.yunke.helper.task.TaskId.assertTaskId(30))) {
            boolean v1_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW);
            if (v1_0) {
                if (com.yunke.helper.task.data.b.D()) {
                    p9.b = "";
                    int v2_3 = (v1_0.getChildCount() - 1);
                    while (v2_3 >= 0) {
                        android.view.accessibility.AccessibilityNodeInfo v5_2 = com.yunke.helper.accessibility.n.N(v1_0.getChild(v2_3), com.yunke.helper.util.WechatUI.ID_NEW_FRIENDS_ACCEPT_APPLY);
                        String v7_4 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v1_0.getChild(v2_3), com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_REMARK));
                        p9.b = v7_4;
                        if ((v5_2 == null) || ((android.text.TextUtils.isEmpty(v7_4)) || (com.yunke.helper.task.data.h0.K(v7_4)))) {
                            v2_3--;
                        } else {
                            com.yunke.helper.task.data.h0.c(v7_4);
                            if (com.yunke.helper.o0.i(com.yunke.common.utils.b0.d())) {
                                com.yunke.helper.task.data.b.N(0);
                                com.yunke.helper.accessibility.n.N0(v5_2);
                                return;
                            }
                        }
                    }
                    if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p9.c())) {
                        com.yunke.helper.task.TaskId.stop(30);
                    } else {
                        com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW));
                        com.yunke.helper.w0.h(1300);
                        com.yunke.helper.action.ActionClickAddressBookNewFriendsAccept.b(p9);
                        return;
                    }
                } else {
                    p9.b = "";
                    int v2_0 = 0;
                    while (v2_0 < v1_0.getChildCount()) {
                        android.view.accessibility.AccessibilityNodeInfo v5_5 = com.yunke.helper.accessibility.n.N(v1_0.getChild(v2_0), com.yunke.helper.util.WechatUI.ID_NEW_FRIENDS_ACCEPT_APPLY);
                        String v7_0 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v1_0.getChild(v2_0), com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_REMARK));
                        p9.b = v7_0;
                        if ((v5_5 == null) || ((android.text.TextUtils.isEmpty(v7_0)) || (com.yunke.helper.task.data.h0.K(v7_0)))) {
                            v2_0++;
                        } else {
                            com.yunke.helper.task.data.h0.c(v7_0);
                            if (com.yunke.helper.o0.i(com.yunke.common.utils.b0.d())) {
                                com.yunke.helper.task.data.b.N(0);
                                com.yunke.helper.accessibility.n.N0(v5_5);
                                return;
                            }
                        }
                    }
                    if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p9.c())) {
                        com.yunke.helper.task.TaskId.stop(30);
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW));
                        com.yunke.helper.w0.h(1300);
                        com.yunke.helper.action.ActionClickAddressBookNewFriendsAccept.b(p9);
                        return;
                    }
                }
            }
        }
        return;
    }

    private static void c(android.view.accessibility.AccessibilityNodeInfo p2, com.yunke.util.h p3)
    {
        if (p2 != null) {
            p3.b = "";
            p3.b = com.yunke.util.h.b(p2);
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && ((p3.c()) && (p3.c <= 15))) {
                com.yunke.helper.accessibility.n.z0(p2);
                com.yunke.helper.w0.h(1300);
                com.yunke.helper.action.ActionClickAddressBookNewFriendsAccept.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW), p3);
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if (com.yunke.helper.task.data.b.D()) {
            com.yunke.helper.action.ActionClickAddressBookNewFriendsAccept.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW), new com.yunke.util.h());
        }
        com.yunke.helper.action.ActionClickAddressBookNewFriendsAccept.b(new com.yunke.util.h());
        return;
    }
}
