package com.bytedance.android.livesdk.rank.entrance.datasource;

import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.message.model.RankEntranceMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdk.message.model.dd;
import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.ss.ugc.live.b.a.a.b;
import com.ss.ugc.live.b.a.c.d;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: RankEntranceMsgSource.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u001f\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/datasource/RankEntranceMsgSource;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", Api.KEY_V1, "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "kotlin.jvm.PlatformType", "getEvent", "()Lio/reactivex/subjects/PublishSubject;", "isAwardMessageCanShown", "", "rankListAwardMessage", "Lcom/bytedance/android/livesdk/message/model/RankListAwardMessage;", "onMessage", "", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankEntranceMsgSource implements g {
    private final PublishSubject<RankEntranceInfo> a;
    private final i b;

    /* compiled from: RankEntranceMsgSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.b.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AnonymousClass1 extends m implements Function1<d, ab> {
        AnonymousClass1() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(d dVar) {
            d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(dVar2, "it");
            dVar2.a(MessageType.RANK_ENTRANCE.getIntType(), (g) ZeusTransformUtils.preCheckCast(RankEntranceMsgSource.this, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            dVar2.a(MessageType.DAILY_RANK_AWARD.getIntType(), (g) ZeusTransformUtils.preCheckCast(RankEntranceMsgSource.this, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public RankEntranceMsgSource(i iVar) {
        l.d(iVar, "roomContext");
        this.b = iVar;
        PublishSubject<RankEntranceInfo> create = PublishSubject.create();
        l.b(create, "PublishSubject.create<RankEntranceInfo>()");
        this.a = create;
        iVar.i().a((Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final PublishSubject<RankEntranceInfo> a() {
        return this.a;
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(bVar2, RankEntranceMessage.class)) {
            RankEntranceInfo rankEntranceInfo = ((RankEntranceMessage) ZeusTransformUtils.preCheckCast(bVar2, RankEntranceMessage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).rankEntranceInfo;
            if (rankEntranceInfo != null) {
                this.a.onNext(rankEntranceInfo);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, RankListAwardMessage.class) && a((RankListAwardMessage) ZeusTransformUtils.preCheckCast(bVar2, RankListAwardMessage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            dd ddVar = new dd();
            ddVar.a = ((RankListAwardMessage) ZeusTransformUtils.preCheckCast(bVar2, RankListAwardMessage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getGiftAssetId();
            ddVar.baseMessage = ((RankListAwardMessage) ZeusTransformUtils.preCheckCast(bVar2, RankListAwardMessage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).baseMessage;
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.b.i().c(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar != null) {
                dVar.a((b) ZeusTransformUtils.preCheckCast(ddVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
            }
        }
    }

    private final boolean a(RankListAwardMessage rankListAwardMessage) {
        return 12 == rankListAwardMessage.getRankType();
    }
}
