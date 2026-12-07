package com.yunke.helper.ui.wxWindows.adapter;
public final class WechatLastMessageAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int $stable = 0;
    public static final int AI_RESULT_FILE = 3;
    public static final int AI_RESULT_IMAGE_OR_VIDEO = 2;
    public static final int AI_RESULT_TEXT = 1;
    public static final com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter$Companion Companion;

    static WechatLastMessageAdapter()
    {
        com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter.Companion = new com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter$Companion(0);
        return;
    }

    public WechatLastMessageAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.adapter.provider.ItemLastMessageTextProvider());
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.adapter.provider.ItemLastMessagePhotoOrVideoProvider());
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.adapter.provider.ItemLastMessageFileProvider());
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.entity.LastMessageMqttItemEntity p3)
    {
        String v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        super.convert(p2, p3);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getReplyer(), "FAQ")) {
            v3_1 = "来自AI回复";
        } else {
            v3_1 = "来自FAQ";
        }
        p2.setText(2131365359, v3_1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p2));
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        int v2_9 = ((com.yunke.helper.entity.LastMessageMqttItemEntity) p2.get(p3)).getAnswer_type();
        switch (v2_9.hashCode()) {
            case 50:
                if (v2_9.equals("2")) {
                    return 2;
                } else {
                }
            case 51:
                if (v2_9.equals("3")) {
                    return 2;
                } else {
                }
            case 52:
                if (v2_9.equals("4")) {
                    return 3;
                } else {
                }
            default:
        }
        return 1;
    }
}
