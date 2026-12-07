package com.yunke.helper.action;
public class ActionInputCollectionKeyword implements com.yunke.helper.action.Action {

    public ActionInputCollectionKeyword()
    {
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo b()
    {
        return com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.w0.j();
        com.yunke.helper.w0.j();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fav.ui.FavSearchUI")) {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(85)) && (!com.yunke.helper.task.TaskId.assertTaskId(84))) {
                if ((com.yunke.helper.task.data.h0.J()) || ((com.yunke.helper.task.TaskId.assertTaskId(63)) && (com.yunke.helper.task.data.w.A()))) {
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.C1(this.b(), com.yunke.helper.task.data.h0.Z());
                    com.yunke.helper.w0.g();
                    boolean v4_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COLLECTION_SEARCH_LISTVIEW);
                    if (com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                        v4_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COLLECT_SEARCH_LIST);
                    }
                    if ((!v4_8) || (v4_8.getChildCount() <= 1)) {
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v4_8.getChild(1));
                        com.yunke.helper.task.data.h0.l();
                        if (com.yunke.helper.task.TaskId.assertTaskId(63)) {
                            com.yunke.helper.task.data.w.f();
                            return;
                        }
                    }
                }
            } else {
                if (com.yunke.helper.task.data.w.m() != null) {
                    com.yunke.helper.accessibility.n.C1(this.b(), com.yunke.helper.task.data.w.m().k());
                    com.yunke.helper.w0.i();
                    boolean v4_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COLLECTION_SEARCH_LISTVIEW);
                    if (com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                        v4_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COLLECT_SEARCH_LIST);
                    }
                    if ((v4_18) && (v4_18.getChildCount() > 1)) {
                        com.yunke.helper.accessibility.n.N0(v4_18.getChild(1));
                    }
                    com.yunke.helper.task.data.w.O(0);
                }
            }
        }
        return;
    }
}
