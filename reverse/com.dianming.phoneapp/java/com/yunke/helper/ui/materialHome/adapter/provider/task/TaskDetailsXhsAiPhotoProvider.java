package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class TaskDetailsXhsAiPhotoProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskDetailsXhsAiPhotoProvider()
    {
        return;
    }

    public TaskDetailsXhsAiPhotoProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.helper.entity.TaskMultiEntity p6)
    {
        int v6_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        com.yunke.common.net.entity.XhsSmartEntity v0_3 = p6.getTaskEntity().getTui();
        int v2_1 = 1;
        int v3 = 0;
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getTaskEntity().getTaskStatus(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getTaskEntity().getTaskStatus(), "6")) || ((v0_3.getAiGenerateStatus() != 2) || (!android.text.TextUtils.isEmpty(v0_3.getRemark()))))) {
            v6_7 = 0;
        } else {
            v6_7 = 1;
        }
        int v6_9;
        p5.setVisible(2131362592, v6_7);
        if (v0_3.getAiGenerateStatus() != 0) {
            v6_9 = 0;
        } else {
            v6_9 = 1;
        }
        p5.setGone(2131362230, v6_9);
        if (v0_3.getAiGenerateStatus() == 0) {
            v2_1 = 0;
        }
        int v6_14;
        p5.setGone(2131362233, v2_1);
        if (android.text.TextUtils.isEmpty(v0_3.getRemark())) {
            v6_14 = v0_3.getTitle();
        } else {
            v6_14 = v0_3.getRemark();
        }
        p5.setText(2131365014, v6_14);
        int v6_15 = v0_3.getGimmick();
        if (v6_15 == 0) {
            v6_15 = "";
        }
        p5.setText(2131365030, v6_15);
        p5.setText(2131365021, v0_3.getContent());
        p5.setText(2131365031, v0_3.getTopic());
        if (v0_3.getAiGenerateStatus() == 0) {
            v3 = 2131232948;
        }
        p5.setBackgroundResource(2131362234, v3);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.m();
    }

    public int getLayoutId()
    {
        return 2131559728;
    }
}
