package com.yunke.helper.ui.materialHome.adapter;
public final class HomeMaterialAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable = 0;
    public static final com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter$Companion Companion = None;
    public static final int MATERIAL_COMMODITY = 4;
    public static final int MATERIAL_NEWS = 1;
    public static final int MATERIAL_SNS = 2;

    static HomeMaterialAdapter()
    {
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter.Companion = new com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter$Companion(0);
        return;
    }

    public HomeMaterialAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.HomeMaterialSnsProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.HomeMaterialNewsProvider());
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.MaterialPageListEntity p5)
    {
        int v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        super.convert(p4, p5);
        p4.setText(2131365595, p5.getName());
        if ((p5.getType() != 1) && (!android.text.TextUtils.isEmpty(p5.getDesc()))) {
            v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        int v5_1;
        p4.setGone(2131365770, v0_4);
        if (p5.getStats() == null) {
            v5_1 = "";
        } else {
            int v5_3 = p5.getStats().getSharePeopleNum();
            int v0_8 = new StringBuilder();
            v0_8.append(v5_3);
            v0_8.append("人分享过");
            v5_1 = v0_8.toString();
        }
        int v5_6;
        p4.setText(2131365225, v5_1);
        if (p4.getItemViewType() != 1) {
            v5_6 = 2131100586;
        } else {
            v5_6 = 2131100500;
        }
        int v5_8;
        p4.setBackgroundResource(2131362451, v5_6);
        if (p4.getItemViewType() != 1) {
            v5_8 = "朋友圈";
        } else {
            v5_8 = "对话消息";
        }
        int v5_11;
        int v2_1;
        p4.setText(2131365455, v5_8);
        if (p4.getItemViewType() != 1) {
            v5_11 = this.getContext().getResources();
            v2_1 = 2131099735;
        } else {
            v5_11 = this.getContext().getResources();
            v2_1 = 2131100498;
        }
        int v5_15;
        p4.setTextColor(2131365455, v5_11.getColor(v2_1));
        if (p4.getItemViewType() != 1) {
            v5_15 = 2131231582;
        } else {
            v5_15 = 2131231581;
        }
        p4.setImageResource(2131363605, v5_15);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MaterialPageListEntity) p2));
        return;
    }

    public final int getCount(com.yunke.common.net.entity.MaterialPageListEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        if ((p4.getType() != 2) && ((p4.getType() != 4) && ((p4.getType() != 5) && (p4.getType() != 3)))) {
            return p4.getType();
        } else {
            return 2;
        }
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return this.getCount(((com.yunke.common.net.entity.MaterialPageListEntity) p2.get(p3)));
    }
}
