package com.yunke.helper.action;
public class ActionVerifyWechatVersion implements com.yunke.helper.action.Action {

    public ActionVerifyWechatVersion()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.util.j.c("ActionVerifyWechatVersion", "---检测版本校验---");
        com.yunke.helper.a0$i v6_15 = com.yunke.helper.util.g.b.keySet().iterator();
        do {
            com.yunke.helper.a0$i v6_1;
            com.google.gson.Gson v1_0 = 1;
            if (!v6_15.hasNext()) {
                v6_1 = 0;
            } else {
                String v0_2 = ((String) v6_15.next());
                boolean v2_0 = com.yunke.helper.accessibility.n.O(v0_2);
            }
            String v0_6 = com.yunke.common.utils.b0.h("key_wechat_high_version_file", "");
            if (!android.text.TextUtils.isEmpty(v0_6)) {
                String v0_8 = ((com.yunke.common.net.entity.WechatInitVersionEntity) new com.google.gson.Gson().fromJson(v0_6, com.yunke.common.net.entity.WechatInitVersionEntity));
                if (v0_8 != null) {
                    if (v6_1 == null) {
                        v1_0 = 2;
                    }
                    v0_8.setInitType(v1_0);
                    com.yunke.common.utils.b0.s("key_wechat_high_version_file", new com.google.gson.Gson().toJson(v0_8));
                    if (v6_1 == null) {
                        com.yunke.helper.a0.n().p().f("微信版本校对失败，请联系管理员适配微信");
                    }
                }
            }
            com.yunke.helper.task.TaskId.stop(15);
            return;
        } while((!v2_0) || (v2_0.getClassName() == null));
        if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
            if ("com.tencent.mm.ui.mogic.WxViewPager".equals(v2_0.getClassName())) {
            }
        } else {
            if ("android.view.ViewGroup".equals(v2_0.getClassName())) {
            }
        }
        com.yunke.helper.util.g.b.get(v0_2);
        com.yunke.common.utils.b0.s("key_wechat_id_config_file_name", ((String) com.yunke.helper.util.g.b.get(v0_2)));
        if (com.yunke.helper.util.g.L(com.yunke.helper.a0.n().p().a())) {
            com.yunke.helper.a0.n().p().f("微信版本校对成功");
        }
        v6_1 = 1;
    }
}
