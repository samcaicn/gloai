package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.aa;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: LiveGameMsgContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R+\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0011\u0010\nR+\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0014\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/msgwindow/LiveGameMsgContext;", "Lcom/bytedance/live/datacontext/DataContext;", "initState", "", "(I)V", "giftMsgList", "Lcom/bytedance/live/datacontext/IMutableNonNull;", "", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "getGiftMsgList", "()Lcom/bytedance/live/datacontext/IMutableNonNull;", "giftMsgList$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "panelMaxHeight", "getPanelMaxHeight", "panelMaxHeight$delegate", "state", "getState", "state$delegate", "uniMsgList", "getUniMsgList", "uniMsgList$delegate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.msgwindow.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGameMsgContext extends com.bytedance.live.datacontext.DataContext {
    static final /* synthetic */ h[] a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(LiveGameMsgContext.class), "uniMsgList", "getUniMsgList()Lcom/bytedance/live/datacontext/IMutableNonNull;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(LiveGameMsgContext.class), "giftMsgList", "getGiftMsgList()Lcom/bytedance/live/datacontext/IMutableNonNull;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(LiveGameMsgContext.class), "state", "getState()Lcom/bytedance/live/datacontext/IMutableNonNull;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(LiveGameMsgContext.class), "panelMaxHeight", "getPanelMaxHeight()Lcom/bytedance/live/datacontext/IMutableNonNull;")), h.class, "com.byted.broadcast.lite")};
    private final z d;
    private final z b = aa.a(this, s.a(), (Function1) null, 2, (Object) null);
    private final z c = aa.a(this, s.a(), (Function1) null, 2, (Object) null);
    private final z e = aa.a(this, 0, (Function1) null, 2, (Object) null);

    public final w<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> a() {
        return (w) ZeusTransformUtils.preCheckCast(this.b.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[0]), w.class, "com.byted.broadcast.lite");
    }

    public final w<List<com.bytedance.android.livesdk.chatroom.textmessage.b<?>>> b() {
        return (w) ZeusTransformUtils.preCheckCast(this.c.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[1]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Integer> c() {
        return (w) ZeusTransformUtils.preCheckCast(this.d.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[2]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Integer> d() {
        return (w) ZeusTransformUtils.preCheckCast(this.e.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(this, com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), a[3]), w.class, "com.byted.broadcast.lite");
    }

    public LiveGameMsgContext(int i) {
        this.d = aa.a(this, Integer.valueOf(i), (Function1) null, 2, (Object) null);
    }
}
