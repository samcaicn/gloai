package com.yunke.helper.ui.materialHome.windowReply.adapter;
public final class WindowNotificationAnswerSchemeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;
    private final kotlin.jvm.functions.Function2 onSwChatting;

    static WindowNotificationAnswerSchemeAdapter()
    {
        return;
    }

    public WindowNotificationAnswerSchemeAdapter(kotlin.jvm.functions.Function2 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onSwChatting");
        super(2131559744, 0, 2, 0);
        super.onSwChatting = p4;
        return;
    }

    public static final synthetic kotlin.jvm.functions.Function2 access$getOnSwChatting$p(com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter p0)
    {
        return p0.onSwChatting;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.common.net.entity.AutoReplyEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        p7.setText(2131365595, p8.getName());
        int v0_2 = ((com.yunke.view.switchButton.SwitchButton) p7.getView(2131364732));
        boolean v2 = 0;
        StringBuilder v3_0 = 1;
        if (p8.getStatus() != 1) {
            v3_0 = 0;
        }
        int v0_12;
        v0_2.setChecked(v3_0);
        v0_2.u(new com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter$convert$1(this, p7));
        int v0_4 = p8.getStartTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "item.startTime");
        if (!kotlin.text.StringsKt.startsWith$default(v0_4, "00:00", 0, 2, 0)) {
            int v0_9 = com.yunke.common.utils.e.J(p8.getStartTime(), "HH:mm:ss", "HH:mm");
            int v1_6 = com.yunke.common.utils.e.J(p8.getEndTime(), "HH:mm:ss", "HH:mm");
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append(v0_9);
            v3_4.append("-");
            v3_4.append(v1_6);
            v0_12 = v3_4.toString();
        } else {
            int v0_6 = p8.getEndTime();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "item.endTime");
            if (!kotlin.text.StringsKt.startsWith$default(v0_6, "00:00", 0, 2, 0)) {
            } else {
                v0_12 = "全天方案";
            }
        }
        int v0_14;
        p7.setText(2131365267, v0_12);
        int v0_13 = p8.getDefReply();
        if (v0_13 != 0) {
            v0_14 = v0_13.booleanValue();
        } else {
            v0_14 = 0;
        }
        int v0_15;
        if (v0_14 == 0) {
            v0_15 = "应答方案";
        } else {
            v0_15 = "默认回复";
        }
        p7.setText(2131365944, v0_15);
        int v0_16 = p8.getDefReply();
        if (v0_16 != 0) {
            v2 = v0_16.booleanValue();
        }
        int v0_17;
        if (!v2) {
            v0_17 = 2131231360;
        } else {
            v0_17 = 2131232086;
        }
        int v0_19;
        p7.setImageResource(2131363392, v0_17);
        String v8_1 = p8.getTriggerCount();
        if (v8_1 != null) {
            v0_19 = v8_1.longValue();
        } else {
            v0_19 = 0;
        }
        p7.setText(2131365225, String.valueOf(v0_19));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AutoReplyEntity) p2));
        return;
    }
}
