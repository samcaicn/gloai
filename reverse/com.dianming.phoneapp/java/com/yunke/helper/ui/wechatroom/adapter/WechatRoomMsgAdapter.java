package com.yunke.helper.ui.wechatroom.adapter;
public final class WechatRoomMsgAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static WechatRoomMsgAdapter()
    {
        return;
    }

    public WechatRoomMsgAdapter()
    {
        super(2131559740, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.repository.db.table.WechatRoomMsgModel p5)
    {
        int v0_9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        p4.setText(2131365860, p5.getSendName());
        int v0_13 = p5.getSendId();
        int v1_1 = new StringBuilder();
        v1_1.append("ID: ");
        v1_1.append(v0_13);
        p4.setText(2131365859, v1_1.toString());
        p4.setText(2131365804, p5.getRoomName());
        int v0_4 = p5.getContent();
        int v1_5 = new StringBuilder();
        v1_5.append("消息内容：");
        v1_5.append(v0_4);
        p4.setText(2131365207, v1_5.toString());
        int v0_6 = p5.getContentReply();
        int v1_8 = new StringBuilder();
        v1_8.append("回复内容：");
        v1_8.append(v0_6);
        p4.setText(2131365215, v1_8.toString());
        if (!p5.isSend()) {
            v0_9 = "未发送";
        } else {
            v0_9 = "已发送";
        }
        p4.setText(2131365433, v0_9);
        p4.setText(2131366034, com.blankj.utilcode.util.p1.S0(p5.getTime(), new java.text.SimpleDateFormat("MM/dd HH:mm")));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.db.table.WechatRoomMsgModel) p2));
        return;
    }
}
