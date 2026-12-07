package com.yunke.helper.action;
public class ActionClickAddressBookNewFriendsAddFriendMenu implements com.yunke.helper.action.Action {

    public ActionClickAddressBookNewFriendsAddFriendMenu()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.action.WechatCurrentActivity v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW);
        if (v0_2 != null) {
            String v1_1 = (v0_2.getChildCount() - 1);
            while (v1_1 >= null) {
                android.view.accessibility.AccessibilityNodeInfo v3 = v0_2.getChild(v1_1);
                boolean v4_1 = com.yunke.helper.accessibility.n.N(v3, com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SUCCESS);
                String v5_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v3, com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_REMARK));
                if ((android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v4_1), "已添加")) && (!android.text.TextUtils.isEmpty(v5_2))) {
                    boolean v4_8 = com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getWechatFriendInformationDao().wechatFriendInformationQueryQuickFriendFromModel(1, v5_2, com.yunke.common.i.d().getUserId());
                    if ((com.yunke.helper.task.data.g.t(v5_2)) || ((v4_8) && (!android.text.TextUtils.isEmpty(v4_8.getFriendWxId())))) {
                        com.yunke.helper.w0.g();
                    } else {
                        com.yunke.helper.task.data.g.D(v5_2);
                        com.yunke.helper.accessibility.n.N0(v3);
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                        return;
                    }
                }
                v1_1--;
            }
            if (!com.yunke.helper.accessibility.n.F1(v0_2)) {
                com.yunke.helper.w0.i();
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stop();
            } else {
                com.yunke.helper.w0.i();
                this.b();
                return;
            }
        }
        return;
    }

    private void c(int p7, com.yunke.util.h p8)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW);
        if (v0_1 != 0) {
            p8.b = "";
            boolean v1_5 = 0;
            while (v1_5 < v0_1.getChildCount()) {
                boolean v2_0 = v0_1.getChild(v1_5);
                com.yunke.repository.db.dao.WechatFriendInformationDao v3_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SUCCESS);
                boolean v2_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_REMARK));
                p8.b = v2_2;
                if ((android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v3_1), "已添加")) && (!android.text.TextUtils.isEmpty(v2_2))) {
                    boolean v2_3 = com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getWechatFriendInformationDao().wechatFriendInformationQueryQuickFriendFromModel(1, v2_2, com.yunke.common.i.d().getUserId());
                    if ((v2_3) && (!android.text.TextUtils.isEmpty(v2_3.getFriendWxId()))) {
                        p7++;
                    }
                }
                v1_5++;
            }
            if (p7 < 3) {
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p8.c())) {
                    com.yunke.helper.w0.i();
                    this.b();
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_1);
                    com.yunke.helper.w0.h(1300);
                    this.c(p7, p8);
                    return;
                }
            } else {
                com.yunke.helper.w0.i();
                this.b();
                return;
            }
        }
        return;
    }

    private void d(com.yunke.util.h p3)
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW);
        if (v0_2 != 0) {
            p3.b = com.yunke.util.h.b(v0_2);
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p3.c())) {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.d(p3);
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(128)) {
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("添加朋友"));
            return;
        } else {
            com.yunke.helper.w0.i();
            com.yunke.util.h v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_NEW_FIRENDS_LISTVIEW);
            if ((v2_2 == null) || (v2_2.getChildCount() <= 0)) {
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                if (!com.yunke.helper.task.data.g.r()) {
                    this.c(1, new com.yunke.util.h());
                    return;
                } else {
                    this.d(new com.yunke.util.h());
                    com.yunke.helper.w0.j();
                    this.b();
                    return;
                }
            }
        }
    }
}
