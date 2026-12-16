package com.bytedance.android.livesdk.dislike.event;

import com.bytedance.android.live.base.model.user.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DislikeMenuEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/event/DislikeMenuEvent;", "", "type", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterFrom", "", "(ILcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;)V", "contactUser", "Lcom/bytedance/android/live/base/model/user/ContactUser;", "getContactUser", "()Lcom/bytedance/android/live/base/model/user/ContactUser;", "setContactUser", "(Lcom/bytedance/android/live/base/model/user/ContactUser;)V", "getEnterFrom", "()Ljava/lang/String;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.b.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class DislikeMenuEvent {
    public static final a a = new a(null);
    private e b;

    /* renamed from: c, reason: from toString */
    private final int type;

    /* renamed from: d, reason: from toString */
    private final Room room;

    /* renamed from: e, reason: from toString */
    private final String enterFrom;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, DislikeMenuEvent.class)) {
            return false;
        }
        DislikeMenuEvent dislikeMenuEvent = (DislikeMenuEvent) ZeusTransformUtils.preCheckCast(other, DislikeMenuEvent.class, "com.byted.broadcast.lite");
        return this.type == dislikeMenuEvent.type && l.a(this.room, dislikeMenuEvent.room) && l.a(this.enterFrom, dislikeMenuEvent.enterFrom);
    }

    public int hashCode() {
        int i = this.type * 31;
        Room room = this.room;
        int hashCode = (i + (room != null ? room.hashCode() : 0)) * 31;
        String str = this.enterFrom;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "DislikeMenuEvent(type=" + this.type + ", room=" + this.room + ", enterFrom=" + this.enterFrom + ")";
    }

    public DislikeMenuEvent(int i, Room room, String str) {
        this.type = i;
        this.room = room;
        this.enterFrom = str;
    }

    /* renamed from: b, reason: from getter */
    public final Room getRoom() {
        return this.room;
    }

    /* renamed from: c, reason: from getter */
    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final int getType() {
        return this.type;
    }

    /* renamed from: a, reason: from getter */
    public final e getB() {
        return this.b;
    }

    public final void a(e eVar) {
        this.b = eVar;
    }

    /* compiled from: DislikeMenuEvent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/event/DislikeMenuEvent$Companion;", "", "()V", "TYPE_DISLIKE", "", "TYPE_FOLLOW", "TYPE_IM_SHARE", "TYPE_UNFOLLOW", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.dislike.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
