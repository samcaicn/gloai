package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class HomeTaskXhsAiPhotoProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeTaskXhsAiPhotoProvider()
    {
        return;
    }

    public HomeTaskXhsAiPhotoProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.entity.TaskMultiEntity p4)
    {
        String v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        int v4_4 = p4.getTaskEntity().getTui();
        if (v4_4.getAiGenerateStatus() != 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        String v0_6;
        p3.setGone(2131362230, v0_1);
        if (v4_4.getAiGenerateStatus() != 0) {
            if (android.text.TextUtils.isEmpty(v4_4.getRemark())) {
                v0_6 = v4_4.getTitle();
            } else {
                v0_6 = v4_4.getRemark();
            }
        } else {
            v0_6 = "点击进入详情，去生成笔记内容";
        }
        p3.setText(2131365033, v0_6);
        p3.setText(2131365032, v4_4.getContent());
        p3.setText(2131366207, v0_6);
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
        return 2131559624;
    }
}
