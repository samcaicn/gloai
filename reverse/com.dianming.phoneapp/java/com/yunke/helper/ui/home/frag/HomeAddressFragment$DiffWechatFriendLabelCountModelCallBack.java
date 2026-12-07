package com.yunke.helper.ui.home.frag;
public final class HomeAddressFragment$DiffWechatFriendLabelCountModelCallBack extends androidx.recyclerview.widget.DiffUtil$ItemCallback {
    public static final int a;

    static HomeAddressFragment$DiffWechatFriendLabelCountModelCallBack()
    {
        return;
    }

    public HomeAddressFragment$DiffWechatFriendLabelCountModelCallBack()
    {
        return;
    }

    public boolean a(com.yunke.repository.db.table.WechatFriendLabelCountModel p8, com.yunke.repository.db.table.WechatFriendLabelCountModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newItem");
        int v1_6 = p8.getLabelName();
        String v2 = p9.getLabelName();
        int v3 = p8.getLabelCount();
        int v4 = p9.getLabelCount();
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("DiffUtil areContentsTheSame= oldItem= ");
        v5_1.append(v1_6);
        v5_1.append(" newItem= ");
        v5_1.append(v2);
        v5_1.append(" oldCount= ");
        v5_1.append(v3);
        v5_1.append(" newCount= ");
        v5_1.append(v4);
        com.yunke.util.LogUtils.a.c(v5_1.toString());
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p8.getLabelName(), p9.getLabelName())) || ((p8.getLabelCount() != p9.getLabelCount()) || (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getBackgroundColor(), p9.getBackgroundColor())))) {
            return 0;
        } else {
            return 1;
        }
    }

    public bridge synthetic boolean areContentsTheSame(Object p1, Object p2)
    {
        return this.a(((com.yunke.repository.db.table.WechatFriendLabelCountModel) p1), ((com.yunke.repository.db.table.WechatFriendLabelCountModel) p2));
    }

    public bridge synthetic boolean areItemsTheSame(Object p1, Object p2)
    {
        return this.b(((com.yunke.repository.db.table.WechatFriendLabelCountModel) p1), ((com.yunke.repository.db.table.WechatFriendLabelCountModel) p2));
    }

    public boolean b(com.yunke.repository.db.table.WechatFriendLabelCountModel p6, com.yunke.repository.db.table.WechatFriendLabelCountModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "newItem");
        String v1_2 = p6.getLabelName();
        String v2 = p7.getLabelName();
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("DiffUtil areItemsTheSame= oldItem= ");
        v3_0.append(v1_2);
        v3_0.append(" newItem= ");
        v3_0.append(v2);
        com.yunke.util.LogUtils.a.c(v3_0.toString());
        return kotlin.jvm.internal.Intrinsics.areEqual(p6.getLabelName(), p7.getLabelName());
    }
}
