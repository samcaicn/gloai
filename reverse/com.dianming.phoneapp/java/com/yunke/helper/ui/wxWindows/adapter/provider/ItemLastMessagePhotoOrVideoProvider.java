package com.yunke.helper.ui.wxWindows.adapter.provider;
public final class ItemLastMessagePhotoOrVideoProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static ItemLastMessagePhotoOrVideoProvider()
    {
        return;
    }

    public ItemLastMessagePhotoOrVideoProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.helper.entity.LastMessageMqttItemEntity p6)
    {
        int v0_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        p5.setText(2131365517, p6.getAnswer());
        com.yunke.common.h.a().l(this.getContext(), p6.getFile_url(), ((android.widget.ImageView) p5.getView(2131363584)));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getAnswer_type(), "2")) {
            v0_6 = 2131232296;
        } else {
            v0_6 = 2131232291;
        }
        String v6_3;
        p5.setImageResource(2131363816, v0_6);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getAnswer_type(), "2")) {
            v6_3 = "视频";
        } else {
            v6_3 = "图片";
        }
        int v0_8 = new StringBuilder();
        v0_8.append(v6_3);
        v0_8.append("内容不可编辑");
        p5.setText(2131365301, v0_8.toString());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559639;
    }
}
