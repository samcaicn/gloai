package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class Barrage {

    @SerializedName("content")
    private String content;

    @SerializedName("left_diamond")
    private int leftDiamond;

    @SerializedName("msg_id")
    private long msgId;

    @SerializedName("order_id")
    private String orderId;

    @SerializedName("msg")
    private String screenChatMsg;

    public int getLeftDiamond() {
        return this.leftDiamond;
    }

    public void setLeftDiamond(int i) {
        this.leftDiamond = i;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public String getScreenChatMsg() {
        return this.screenChatMsg;
    }

    public void setScreenChatMsg(String str) {
        this.screenChatMsg = str;
    }
}
