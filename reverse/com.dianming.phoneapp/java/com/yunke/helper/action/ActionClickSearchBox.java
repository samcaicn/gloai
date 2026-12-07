package com.yunke.helper.action;
public class ActionClickSearchBox implements com.yunke.helper.action.Action {

    public ActionClickSearchBox()
    {
        return;
    }

    private void b()
    {
        if (com.yunke.helper.task.TaskId.assertTaskId(103)) {
            String v1_4 = com.yunke.helper.action.SayHelloMem.D();
            com.yunke.helper.w0.j();
            boolean v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
            if (!v2_2) {
                com.yunke.helper.w0.h(2000);
                v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
            }
            com.yunke.helper.accessibility.n.N0(v2_2);
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.C1(v2_2, v1_4);
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            boolean v2_5 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD).iterator();
            while (v2_5.hasNext()) {
                String v3_3 = ((android.view.accessibility.AccessibilityNodeInfo) v2_5.next());
                boolean v4_0 = com.yunke.helper.accessibility.n.g0(v3_3);
                if ((!android.text.TextUtils.isEmpty(v4_0)) && (v4_0.equals(v1_4))) {
                    com.yunke.helper.accessibility.n.N0(v3_3);
                    com.yunke.helper.w0.j();
                    com.yunke.helper.task.TaskId.stop();
                    this.e();
                    return;
                }
            }
            String v1_2 = com.yunke.helper.accessibility.n.T("更多联系人");
            if ((v1_2 == null) || (!v1_2.getClassName().toString().equals("android.widget.TextView"))) {
                com.yunke.helper.task.TaskId.stop(103, "暂未发现好友");
            } else {
                com.yunke.helper.accessibility.n.N0(v1_2);
                return;
            }
        }
        return;
    }

    private boolean c(String p6)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("---当前输入聊天界面查看--");
        v0_1.append(p6);
        com.yunke.util.j.d(v0_1.toString());
        long v0_4 = com.yunke.helper.util.h.q();
        if (v0_4 != 0) {
            int v2 = 0;
            while (v2 < v0_4.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = v0_4.getChild(v2);
                if (!android.text.TextUtils.equals(p6, com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG)))) {
                    v2++;
                } else {
                    com.yunke.helper.w0.h(2500);
                    com.yunke.helper.accessibility.n.N0(v3_1);
                    return 1;
                }
            }
        }
        return 0;
    }

    private String d(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            com.yunke.helper.accessibility.n.N0(p2.getChild(3));
            com.yunke.helper.w0.j();
            String v2_1 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID));
            if (!android.text.TextUtils.isEmpty(v2_1)) {
                return v2_1.substring(4).trim();
            }
        }
        return "";
    }

    private void e()
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.action.ActionClickSearchBox$1(this));
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.util.j.d("----ActionClickSearchBox--111");
        if (((!com.yunke.helper.task.TaskId.assertTaskId(89)) || (com.yunke.helper.action.SyncLableBySearchMem.a != null)) && ((!com.yunke.helper.task.TaskId.assertTaskId(12)) || (!com.yunke.helper.task.data.k.d()))) {
            if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) || (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d()))) {
                com.yunke.helper.action.WechatCurrentActivity v8_32 = "";
            } else {
                com.yunke.util.j.d("----ActionClickSearchBox--222");
                v8_32 = com.yunke.helper.util.h.r();
                if (!android.text.TextUtils.isEmpty(v8_32)) {
                    String v3_2 = new StringBuilder();
                    v3_2.append("----ActionClickSearchBox--myId--");
                    v3_2.append(v8_32);
                    com.yunke.util.j.d(v3_2.toString());
                    com.yunke.common.utils.b0.s("key_current_login_wxid", v8_32);
                    com.yunke.helper.w0.h(500);
                    com.yunke.helper.accessibility.n.E1(0);
                    com.yunke.helper.w0.h(500);
                } else {
                    com.yunke.util.j.d("----ActionClickSearchBox--333");
                    com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.assertTaskId(127)) && (com.yunke.helper.task.data.v0.k())) {
                com.yunke.util.j.d("----ActionClickSearchBox--444");
                com.yunke.helper.a0.n().p().T(1);
            }
            com.yunke.util.j.d("----ActionClickSearchBox--555");
            com.yunke.helper.a0$i v4_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
            if (v4_8 != null) {
                com.yunke.util.j.d("----ActionClickSearchBox--666");
                if ((com.yunke.helper.task.TaskId.assertTaskId(127)) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.t0.c()))) {
                    String v5_6 = new StringBuilder();
                    v5_6.append("----ActionClickSearchBox--777--myId--");
                    v5_6.append(v8_32);
                    com.yunke.util.j.d(v5_6.toString());
                    if (android.text.TextUtils.isEmpty(v8_32)) {
                        v8_32 = com.yunke.helper.util.h.r();
                        String v5_10 = new StringBuilder();
                        v5_10.append("----ActionClickSearchBox--888--myId--");
                        v5_10.append(v8_32);
                        com.yunke.util.j.d(v5_10.toString());
                        com.yunke.helper.w0.h(500);
                    }
                    com.yunke.helper.task.data.t0.i(v8_32);
                    com.yunke.helper.w0.i();
                }
                com.yunke.util.j.d("----ActionClickSearchBox--888---111");
                if ((com.yunke.helper.task.TaskId.assertTaskId(133)) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.t.g()))) {
                    com.yunke.util.j.d("----ActionClickSearchBox--888");
                    com.yunke.helper.task.data.t.r(v8_32);
                    com.yunke.helper.w0.i();
                }
                com.yunke.util.j.d("----ActionClickSearchBox--888---222");
                com.yunke.helper.accessibility.n.d1(v4_8.getChild(0));
                com.yunke.util.j.d("----ActionClickSearchBox--888---333");
            }
            com.yunke.util.j.d("----ActionClickSearchBox--999");
            if ((!com.yunke.helper.task.TaskId.assertTaskId(127)) && ((!com.yunke.helper.task.TaskId.assertTaskId(163)) && (!com.yunke.helper.task.TaskId.assertTaskId(164)))) {
                com.yunke.util.j.d("----ActionClickSearchBox--13-13-13");
                if (b3.h.d()) {
                    com.yunke.util.j.d("----ActionClickSearchBox--14-14-14");
                    this.b();
                }
                com.yunke.util.j.d("----ActionClickSearchBox--15-15-15");
                return;
            } else {
                com.yunke.util.j.d("----ActionClickSearchBox--101010");
                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                    com.yunke.util.j.d("----ActionClickSearchBox--11-11-11");
                    com.yunke.helper.w0.i();
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(164)) || (!this.c(com.yunke.helper.task.data.s0.a()))) {
                        if (b3.h.d()) {
                            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fts.ui.FTSMainUI");
                        }
                    } else {
                        return;
                    }
                }
                com.yunke.util.j.d("----ActionClickSearchBox--12-12-12");
                return;
            }
        } else {
            return;
        }
    }
}
