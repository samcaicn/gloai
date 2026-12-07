package com.yunke.helper.ui.function.fragment;
final class FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment a;

    FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$2(com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.demon.core.DeMonActivityResult v0_0 = this.a;
        android.content.Intent v1_1 = new android.content.Intent();
        int v2_0 = this.a;
        v1_1.putExtra("type", "1");
        int v4_2 = ((String) com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment.q(v2_0).k().get(Integer.valueOf(com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment.q(v2_0).n())));
        if (v4_2 == 0) {
            v4_2 = "";
        }
        v1_1.putStringArrayListExtra("data", new java.util.ArrayList(kotlin.text.StringsKt.split$default(v4_2, new String[] {","}), 0, 0, 6, 0)));
        v1_1.putExtra("key", "key_wechat_friend_label");
        v1_1.putExtra("function", 1);
        v1_1.setClass(v2_0.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
        int v2_2 = this.a;
        com.demon.core.DeMonActivityResult v0_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v0_0);
        if (v0_1 != null) {
            v0_1.c(v1_1, 0, new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$2$invoke$$inlined$forActivityResult$default$1(v2_2));
            return;
        } else {
            return;
        }
    }
}
