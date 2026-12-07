package com.yunke.helper.ui.materialHome.aiWork;
public final class BaseAutomaticFriendVerificationActivity$handleItemEdit$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity a;

    public BaseAutomaticFriendVerificationActivity$handleItemEdit$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p6)
    {
        String v1_1;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v6_1 = p6.getData();
        if (v6_1 == null) {
            v1_1 = "";
        } else {
            v1_1 = v6_1.getStringExtra("message");
            if (v1_1 == null) {
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "result?.getStringExtra(\"message\") ?: \"\"");
        int v2_0 = -1;
        if (v6_1 != null) {
            v2_0 = v6_1.getIntExtra("editPosition", -1);
        }
        String v3_2 = new StringBuilder();
        v3_2.append("编辑页面返回值：message=");
        v3_2.append(v1_1);
        v3_2.append(", position=");
        v3_2.append(v2_0);
        com.yunke.util.LogUtils.a.c(v3_2.toString());
        if ((!android.text.TextUtils.isEmpty(v1_1)) && ((v2_0 >= 0) && (v2_0 < this.a.getMNewsAdapter().getData().size()))) {
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v6_9 = new com.yunke.common.net.entity.MaterialMsgsEntity();
            v6_9.setType("1");
            v6_9.setContent(v1_1);
            v6_9.setDesc("");
            v6_9.setFileName("");
            this.a.getMNewsAdapter().setData(v2_0, v6_9);
            this.a.getMNewsAdapter().notifyItemChanged(v2_0);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
