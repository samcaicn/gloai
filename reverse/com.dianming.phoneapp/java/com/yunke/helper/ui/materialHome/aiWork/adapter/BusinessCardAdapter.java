package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class BusinessCardAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;
    private final boolean isEditable;
    private final kotlin.jvm.functions.Function2 onDeleteClick;
    private final kotlin.jvm.functions.Function2 onEditClick;

    static BusinessCardAdapter()
    {
        return;
    }

    public BusinessCardAdapter(boolean p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function2 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onEditClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onDeleteClick");
        super(2131559565, 0, 2, 0);
        super.isEditable = p4;
        super.onEditClick = p5;
        super.onDeleteClick = p6;
        return;
    }

    public synthetic BusinessCardAdapter(boolean p1, kotlin.jvm.functions.Function2 p2, kotlin.jvm.functions.Function2 p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 1;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p0, com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter p1, com.yunke.common.net.WecomModel p2, android.view.View p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter.convert$lambda$0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void b(com.chad.library.adapter.base.viewholder.BaseViewHolder p0, com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter p1, com.yunke.common.net.WecomModel p2, android.view.View p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter.convert$lambda$1(p0, p1, p2, p3);
        return;
    }

    private static final void convert$lambda$0(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter p3, com.yunke.common.net.WecomModel p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$item");
        String v5_4 = p2.getLayoutPosition();
        String v0_2 = new StringBuilder();
        v0_2.append("点击企微信息编辑按钮，位置：");
        v0_2.append(v5_4);
        com.yunke.util.j.a("BusinessCardAdapter", v0_2.toString());
        p3.onEditClick.invoke(Integer.valueOf(p2.getLayoutPosition()), p4);
        return;
    }

    private static final void convert$lambda$1(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.ui.materialHome.aiWork.adapter.BusinessCardAdapter p3, com.yunke.common.net.WecomModel p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$item");
        String v5_4 = p2.getLayoutPosition();
        String v0_2 = new StringBuilder();
        v0_2.append("点击删除按钮，位置：");
        v0_2.append(v5_4);
        com.yunke.util.j.a("BusinessCardAdapter", v0_2.toString());
        p3.onDeleteClick.invoke(Integer.valueOf(p2.getLayoutPosition()), p4);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.common.net.WecomModel p8)
    {
        String v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        String v0_17 = (p7.getLayoutPosition() + 1);
        com.yunke.helper.ui.materialHome.aiWork.adapter.b v1_9 = new StringBuilder();
        v1_9.append("名片");
        v1_9.append(v0_17);
        p7.setText(2131365115, v1_9.toString());
        if (p8.getNickname().length() <= 0) {
            v0_5 = "未设置昵称";
        } else {
            v0_5 = p8.getNickname();
        }
        String v0_10;
        p7.setText(2131365191, v0_5);
        if (p8.getCompanyName().length() <= 0) {
            if (p8.getNickname().length() <= 0) {
                v0_10 = "未设置公司信息";
            } else {
                String v0_11 = p8.getNickname();
                com.yunke.helper.ui.materialHome.aiWork.adapter.b v1_3 = new StringBuilder();
                v1_3.append(v0_11);
                v1_3.append("的企微信息");
                v0_10 = v1_3.toString();
            }
        } else {
            v0_10 = p8.getCompanyName();
        }
        p7.setText(2131365193, v0_10);
        p7.setText(2131365116, "企业微信信息");
        String v0_16 = p7.getView(2131365278);
        com.yunke.helper.ui.materialHome.aiWork.adapter.b v1_7 = p7.getView(2131365298);
        if (!this.isEditable) {
            v0_16.setVisibility(8);
            v1_7.setVisibility(8);
            String v7_2 = (p7.getLayoutPosition() + 1);
            StringBuilder v8_3 = new StringBuilder();
            v8_3.append("企微信息");
            v8_3.append(v7_2);
            v8_3.append("：不可编辑状态，隐藏编辑删除按钮");
            com.yunke.util.j.a("BusinessCardAdapter", v8_3.toString());
            return;
        } else {
            v0_16.setVisibility(0);
            v1_7.setVisibility(0);
            com.yunke.helper.ui.materialHome.aiWork.adapter.a v2_3 = (p7.getLayoutPosition() + 1);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("企微信息");
            v5_1.append(v2_3);
            v5_1.append("：可编辑状态，显示编辑删除按钮");
            com.yunke.util.j.a("BusinessCardAdapter", v5_1.toString());
            v1_7.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.adapter.a(p7, this, p8));
            v0_16.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.adapter.b(p7, this, p8));
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.WecomModel) p2));
        return;
    }

    public final boolean isEditable()
    {
        return this.isEditable;
    }
}
