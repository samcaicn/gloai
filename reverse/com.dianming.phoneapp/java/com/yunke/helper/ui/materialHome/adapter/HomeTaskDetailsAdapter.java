package com.yunke.helper.ui.materialHome.adapter;
public final class HomeTaskDetailsAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int $stable;

    static HomeTaskDetailsAdapter()
    {
        return;
    }

    public HomeTaskDetailsAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsImgProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsVideoProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsTextProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsNewsProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsPhraseryProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsMaterialProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsDefaultProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsXhsAiPhotoProvider());
        return;
    }

    private final String getContent(com.yunke.helper.entity.TaskMultiEntity p1)
    {
        android.text.TextUtils.isEmpty("");
        return "";
    }

    private final String getTitle(com.yunke.helper.entity.TaskMultiEntity p2)
    {
        String v2_3 = p2.getTaskEntity().getTitle();
        if (!android.text.TextUtils.isEmpty(v2_3)) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "title");
            return v2_3;
        } else {
            return "";
        }
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p10, com.yunke.helper.entity.TaskMultiEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        super.convert(p10, p11);
        String v1_0 = 1;
        p10.setGone(2131362500, 1);
        String v0_1 = com.yunke.login.m1.a().name;
        if (v0_1 == null) {
            v0_1 = "微小助";
        }
        String v0_14;
        p10.setText(2131365595, v0_1);
        if (p11.getType() != 7) {
            v0_14 = 0;
        } else {
            v0_14 = 1;
        }
        String v0_27;
        p10.setGone(2131362703, v0_14);
        if (((!kotlin.jvm.internal.Intrinsics.areEqual(p11.getTaskEntity().getTaskType(), "15")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p11.getTaskEntity().getIsCondition(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getTaskEntity().getIsCondition(), "2")))) || (p11.getTaskEntity().getTui() != null)) {
            v0_27 = 0;
        } else {
            v0_27 = 1;
        }
        if ((v0_27 == null) || (android.text.TextUtils.isEmpty(this.getTitle(p11)))) {
            int v2_8 = 0;
        } else {
            v2_8 = 1;
        }
        if ((v0_27 == null) || (android.text.TextUtils.isEmpty(p11.getTaskEntity().getTopic()))) {
            int v4_8 = 0;
        } else {
            v4_8 = 1;
        }
        String v0_29;
        p10.setGone(2131366208, (v2_8 ^ 1));
        p10.setGone(2131366086, (v4_8 ^ 1));
        if (v0_27 == null) {
            v0_29 = p11.getTaskEntity().getContent();
        } else {
            v0_29 = p11.getTaskEntity().getRemark();
        }
        if (android.text.TextUtils.isEmpty(v0_29)) {
            v0_29 = this.getContent(p11);
        }
        int v7_3 = new StringBuilder();
        v7_3.append("--text-");
        v7_3.append(v0_29);
        com.yunke.util.LogUtils.a.c(v7_3.toString());
        if (p11.getTaskEntity().getTui() == null) {
            v1_0 = 0;
        }
        String v0_10;
        p10.setGone(2131365770, v1_0);
        p10.setText(2131365770, v0_29);
        String v1_1 = "";
        if (!android.text.TextUtils.isEmpty(p11.getTaskEntity().getTopic())) {
            String v0_6 = p11.getTaskEntity().getTopic();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "item.taskEntity.topic");
            if (!kotlin.text.StringsKt.startsWith$default(v0_6, "#", 0, 2, 0)) {
                String v0_9 = p11.getTaskEntity().getTopic();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("#");
                v3_1.append(v0_9);
                v0_10 = v3_1.toString();
            } else {
                v0_10 = p11.getTaskEntity().getTopic();
            }
        } else {
            v0_10 = "";
        }
        p10.setText(2131366086, v0_10);
        if (v2_8 != 0) {
            v1_1 = this.getTitle(p11);
        }
        p10.setText(2131366208, v1_1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return ((com.yunke.helper.entity.TaskMultiEntity) p2.get(p3)).getType();
    }
}
