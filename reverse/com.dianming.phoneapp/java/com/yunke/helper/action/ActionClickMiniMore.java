package com.yunke.helper.action;
public class ActionClickMiniMore implements com.yunke.helper.action.Action {

    public ActionClickMiniMore()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if (com.yunke.helper.task.data.k.m) {
            com.yunke.helper.a0.n().p().c0(0);
        } else {
            com.yunke.helper.task.data.k.m = 1;
            com.yunke.helper.a0.n().p().c0("请选择您要群发的小程序");
        }
        com.yunke.helper.w0.j();
        com.yunke.helper.w0.j();
        com.yunke.helper.w0.j();
        com.yunke.helper.a0$i v2_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_MORE);
        if (v2_4 == null) {
            com.yunke.helper.a0.n().p().c0("当前小程序不支持转发");
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v2_4);
            return;
        }
    }
}
