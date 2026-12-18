package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.websocket.IWSMessage;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.google.gson.annotations.Expose;

/* compiled from: BaseLiveMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class i extends BaseMessage implements IWSMessage, com.ss.ugc.live.b.a.a_.b {
    public static final int MESSAGE_FROM_HOST_FRONTIER = 2;
    public static final int MESSAGE_FROM_HTTP_POLLING = 0;
    public static final int MESSAGE_FROM_ROOM_WS = 1;
    public boolean isLocalInsertMsg;
    private boolean isTooMuchMsg = false;

    @Expose
    protected transient MessageType type = MessageType.DEFAULT;

    public boolean supportDisplayText() {
        return false;
    }

    public boolean isTooMuchMsg() {
        return this.isTooMuchMsg;
    }

    public void setTooMuchMsg(boolean z) {
        this.isTooMuchMsg = z;
    }

    public int getIntType() {
        return this.type.getIntType();
    }

    public void setType(MessageType messageType) {
        this.type = messageType;
    }

    public MessageType getMessageType() {
        return this.type;
    }
}
