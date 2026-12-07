package com.yunke.helper.ui.materialHome.aiWork;
public final class AutoAnswerSchemeActivity$onItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity a;

    AutoAnswerSchemeActivity$onItemClickListener$1(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p8, android.view.View p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "view");
        com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity v8_2 = this.a;
        android.content.Intent v9_2 = new android.content.Intent();
        com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity v0_1 = this.a;
        String v2_0 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(v0_1);
        com.yunke.helper.ui.materialHome.aiWork.adapter.AutoAnswerSchemeAdapter v3 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_0 = 0;
        }
        String v2_4 = ((com.yunke.repository.db.table.AutoReplySchemeModel) v2_0.getData().get(p10)).getId();
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("mAdapter.data[position].id: ");
        v5_1.append(v2_4);
        com.yunke.util.LogUtils.a.c(v5_1.toString());
        String v1_0 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(v0_1);
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v9_2.putExtra("groupId", ((com.yunke.repository.db.table.AutoReplySchemeModel) v1_0.getData().get(p10)).getId());
        String v1_5 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.L(v0_1);
        if (v1_5 != null) {
            v3 = v1_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.AutoReplySchemeModel) v3.getData().get(p10)).getGroupName(), "默认应答")) {
            v9_2.putExtra("type", "2");
        }
        v9_2.setClass(v0_1, com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity);
        v8_2.startActivity(v9_2);
        return;
    }
}
