package com.bytedance.android.live.textmessage.messagefilter;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MessageFilterViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/textmessage/messagefilter/DataChangeEvent;", "", "state", "Lcom/bytedance/android/live/textmessage/messagefilter/DataChangeState;", "removedMessageId", "", "newMessage", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "(Lcom/bytedance/android/live/textmessage/messagefilter/DataChangeState;JLcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;)V", "getNewMessage", "()Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "getRemovedMessageId", "()J", "getState", "()Lcom/bytedance/android/live/textmessage/messagefilter/DataChangeState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.messagefilter.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class DataChangeEvent {

    /* renamed from: a, reason: from toString */
    private final DataChangeState state;

    /* renamed from: b, reason: from toString */
    private final long removedMessageId;

    /* renamed from: c, reason: from toString */
    private final com.bytedance.android.livesdk.chatroom.textmessage.b<i> newMessage;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, DataChangeEvent.class)) {
            return false;
        }
        DataChangeEvent dataChangeEvent = (DataChangeEvent) ZeusTransformUtils.preCheckCast(other, DataChangeEvent.class, "com.byted.broadcast.lite");
        return l.a(this.state, dataChangeEvent.state) && this.removedMessageId == dataChangeEvent.removedMessageId && l.a(this.newMessage, dataChangeEvent.newMessage);
    }

    public int hashCode() {
        DataChangeState dataChangeState = this.state;
        int hashCode = (((dataChangeState != null ? dataChangeState.hashCode() : 0) * 31) + hashCode.hashCode(this.removedMessageId)) * 31;
        com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar = this.newMessage;
        return hashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "DataChangeEvent(state=" + this.state + ", removedMessageId=" + this.removedMessageId + ", newMessage=" + this.newMessage + ")";
    }

    public DataChangeEvent(DataChangeState dataChangeState, long j, com.bytedance.android.livesdk.chatroom.textmessage.b<i> bVar) {
        l.d(dataChangeState, "state");
        this.state = dataChangeState;
        this.removedMessageId = j;
        this.newMessage = bVar;
    }

    /* renamed from: a, reason: from getter */
    public final DataChangeState getState() {
        return this.state;
    }

    /* renamed from: b, reason: from getter */
    public final long getRemovedMessageId() {
        return this.removedMessageId;
    }

    public final com.bytedance.android.livesdk.chatroom.textmessage.b<i> c() {
        return this.newMessage;
    }
}
