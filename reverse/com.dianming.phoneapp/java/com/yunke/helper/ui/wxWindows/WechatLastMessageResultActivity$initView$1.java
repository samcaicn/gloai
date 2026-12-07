package com.yunke.helper.ui.wxWindows;
final class WechatLastMessageResultActivity$initView$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity a;

    WechatLastMessageResultActivity$initView$1(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p6)
    {
        com.yunke.util.j.c("辅助回复", "当前启动WechatLastMessageResultActivity-----");
        this.a.b0();
        java.util.List v0_12 = com.yunke.util.GsonUtils.a.d(p6);
        StringBuilder v2_11 = new StringBuilder();
        v2_11.append("---EventBus---");
        v2_11.append(v0_12);
        com.yunke.util.j.d(v2_11.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getThirdFriendId(), com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.O(this.a))) {
            com.yunke.util.j.c("辅助回复", "----当前微信号不一致，不处理");
        }
        java.util.List v0_8 = ((Iterable) com.blankj.utilcode.util.k0.i(p6.getText(), com.blankj.utilcode.util.k0.n(com.yunke.helper.entity.LastMessageMqttItemEntity)));
        StringBuilder v2_4 = v0_8.iterator();
        while (v2_4.hasNext()) {
            ((com.yunke.helper.entity.LastMessageMqttItemEntity) v2_4.next()).setReplyer(p6.getReplyer());
        }
        java.util.List v0_9 = ((java.util.List) v0_8);
        String v6_1 = v0_9.iterator();
        while (v6_1.hasNext()) {
            StringBuilder v2_8 = v6_1.next();
            int v4_0 = 1;
            if (v0_9.size() != 1) {
                v4_0 = 0;
            }
            ((com.yunke.helper.entity.LastMessageMqttItemEntity) v2_8).setEdit(v4_0);
        }
        String v6_2 = v0_9.size();
        StringBuilder v2_7 = new StringBuilder();
        v2_7.append("---list--list---");
        v2_7.append(v6_2);
        com.yunke.util.j.c("辅助回复", v2_7.toString());
        this.a.T();
        String v6_6 = com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.M(this.a);
        if (v6_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_6 = 0;
        }
        v6_6.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_9));
        com.yunke.util.j.c("辅助回复", "---刷新界面---");
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p1));
        return;
    }
}
