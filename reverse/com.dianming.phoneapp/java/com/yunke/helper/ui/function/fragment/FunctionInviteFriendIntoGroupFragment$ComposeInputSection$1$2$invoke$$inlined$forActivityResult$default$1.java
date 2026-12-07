package com.yunke.helper.ui.function.fragment;
public final class FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$2$invoke$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment a;

    public FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$2$invoke$$inlined$forActivityResult$default$1(com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p11)
    {
        com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v11_3;
        com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v11_1 = p11.getData();
        if (v11_1 == null) {
            v11_3 = 0;
        } else {
            v11_3 = v11_1.getStringArrayListExtra("labels");
        }
        String v0_0;
        String v0_2 = v11_3;
        com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v11_2 = com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment.q(this.a);
        int v9 = com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment.q(this.a).n();
        if ((v0_2 == null) || (v0_2.size() <= 0)) {
            v0_0 = "";
        } else {
            v0_0 = kotlin.collections.CollectionsKt.joinToString$default(v0_2, ",", 0, 0, 0, 0, 0, 62, 0);
        }
        v11_2.J(v9, v0_0);
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
