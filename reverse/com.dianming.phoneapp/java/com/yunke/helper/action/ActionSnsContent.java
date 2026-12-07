package com.yunke.helper.action;
public class ActionSnsContent implements com.yunke.helper.action.Action {

    public ActionSnsContent()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.util.j.d("--ActionSnsContent-----");
        com.yunke.helper.w0.h(1000);
        if (com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("拍照分享").P(-1) == null) {
            String v5_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME));
            if ((android.text.TextUtils.isEmpty(v5_5)) || (!"朋友圈".equals(v5_5))) {
                com.yunke.util.j.d("---当前不是朋友圈界面，重复进入--");
                return;
            }
        }
        if (!"loading".equals(com.yunke.helper.task.data.m0.q())) {
            com.yunke.util.j.d("--ActionSnsContent-----11111");
            com.yunke.helper.task.data.m0.F();
            com.yunke.helper.task.data.m0.m(com.yunke.helper.task.data.m0.q(), new com.yunke.util.h(), 0);
            return;
        } else {
            com.yunke.util.j.d("--ActionSnsContent-----处于等待中");
            com.yunke.helper.w0.h(3000);
            if (com.yunke.helper.task.data.m0.w()) {
                com.yunke.util.j.d("---收到推送超时，自动去拉---");
                com.yunke.helper.task.data.m0.A();
                com.yunke.helper.w0.h(1000);
            }
            return;
        }
    }
}
