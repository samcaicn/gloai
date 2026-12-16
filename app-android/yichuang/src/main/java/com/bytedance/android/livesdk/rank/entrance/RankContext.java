package com.bytedance.android.livesdk.rank.entrance;

import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.rank.IRankContext;
import com.bytedance.android.livesdk.rank.entrance.repository.AllRankEntranceRepository;
import com.bytedance.android.livesdk.rank.entrance.repository.GlobalRankEntranceRepository;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: RankContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/RankContext;", "Lcom/bytedance/live/datacontext/DataContext;", "Lcom/bytedance/android/livesdk/rank/IRankContext;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "globalRankEntranceRepo", "Lcom/bytedance/live/datacontext/IConstantNonNull;", "Lcom/bytedance/android/livesdk/rank/entrance/repository/GlobalRankEntranceRepository;", "getGlobalRankEntranceRepo", "()Lcom/bytedance/live/datacontext/IConstantNonNull;", "globalRankEntranceRepo$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "rankEntranceRepo", "Lcom/bytedance/android/livesdk/rank/entrance/repository/AllRankEntranceRepository;", "getRankEntranceRepo", "rankEntranceRepo$delegate", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "openParticipateRankSettingDialog", "", "context", "Landroid/content/Context;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankContext extends DataContext implements IRankContext {
    static final /* synthetic */ h[] a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RankContext.class), "rankEntranceRepo", "getRankEntranceRepo()Lcom/bytedance/live/datacontext/IConstantNonNull;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(RankContext.class), "globalRankEntranceRepo", "getGlobalRankEntranceRepo()Lcom/bytedance/live/datacontext/IConstantNonNull;")), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    private final MemberDelegate b;
    private final MemberDelegate c;
    private final i d;

    public final IConstantNonNull<AllRankEntranceRepository> a() {
        return (IConstantNonNull) ZeusTransformUtils.preCheckCast(this.b.a((DataContext) ZeusTransformUtils.preCheckCast(this, DataContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a[0]), IConstantNonNull.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final IConstantNonNull<GlobalRankEntranceRepository> b() {
        return (IConstantNonNull) ZeusTransformUtils.preCheckCast(this.c.a((DataContext) ZeusTransformUtils.preCheckCast(this, DataContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a[1]), IConstantNonNull.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public RankContext(i iVar) {
        l.d(iVar, "roomContext");
        this.d = iVar;
        this.b = com.bytedance.live.datacontext.a.a(this, new AllRankEntranceRepository(this), null, 2, null);
        this.c = com.bytedance.live.datacontext.a.a(this, new GlobalRankEntranceRepository(this), null, 2, null);
    }

    /* renamed from: c, reason: from getter */
    public final i getD() {
        return this.d;
    }
}
