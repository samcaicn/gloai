package com.bytedance.android.livesdkapi.message;

import android.os.SystemClock;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.live.b.a.a_.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BaseMessage implements b {

    @SerializedName("common")
    public CommonMessageData baseMessage;
    private long consumeTime;
    private long decodeEndTime;
    private long decodeStartTime;
    private long enqueueDispatchTime;
    private long httpSendTime;
    private boolean isInsert;
    private int messageFrom;
    private String messageMethod;
    private long receiveTime;
    public transient long timestamp;
    private boolean currUserIsAnchor = false;
    private int generalMessageType = 0;
    private long offset = 0;
    public volatile long localTimestamp = SystemClock.elapsedRealtime();

    public boolean canText() {
        return false;
    }

    public void checkValid() {
    }

    public int getPriority() {
        return 0;
    }

    public CommonMessageData getBaseMessage() {
        return this.baseMessage;
    }

    public void setBaseMessage(CommonMessageData commonMessageData) {
        this.baseMessage = commonMessageData;
    }

    public boolean isCurrentRoom(long j) {
        CommonMessageData commonMessageData = this.baseMessage;
        return j != 0 && j == (commonMessageData != null ? commonMessageData.roomId : 0L);
    }

    public boolean currUserIsAnchor() {
        return this.currUserIsAnchor;
    }

    public void setCurrUserIsAnchor(boolean z) {
        this.currUserIsAnchor = z;
    }

    public void setMessageFrom(int i) {
        this.messageFrom = i;
    }

    public void setGeneralMessageType(int i) {
        this.generalMessageType = i;
    }

    public long getMessageId() {
        if (getBaseMessage() != null) {
            return getBaseMessage().messageId;
        }
        return 0L;
    }

    public boolean needMonitor() {
        return (getBaseMessage() == null || getBaseMessage().monitor == 0) ? false : true;
    }

    public int getGeneralMessageType() {
        return this.generalMessageType;
    }

    public int getMessageFrom() {
        return this.messageFrom;
    }

    public void setOffset(long j) {
        this.offset = j;
    }

    public long getOffset() {
        return this.offset;
    }

    public String getMessageMethod() {
        return this.messageMethod;
    }

    public boolean isInsert() {
        return this.isInsert;
    }

    public long getHttpSendTime() {
        return this.httpSendTime;
    }

    public long getReceiveTime() {
        return this.receiveTime;
    }

    public long getDecodeStartTime() {
        return this.decodeStartTime;
    }

    public long getDecodeEndTime() {
        return this.decodeEndTime;
    }

    public long getEnqueueDispatchTime() {
        return this.enqueueDispatchTime;
    }

    public long getConsumeTime() {
        return this.consumeTime;
    }

    public boolean isTimeCostCanUse() {
        if (this.isInsert) {
            return false;
        }
        long j = this.httpSendTime;
        if (j > 0 && this.receiveTime <= j) {
            return false;
        }
        long j2 = this.decodeEndTime;
        if (j2 <= this.decodeStartTime) {
            return false;
        }
        long j3 = this.enqueueDispatchTime;
        return j3 > j2 && this.consumeTime > j3;
    }
}
