package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.PkInviteListMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.h;
import com.bytedance.android.livesdk.chatroom.g.a.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: PKRivalsRankViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRivalsRankViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRivalsRankViewBinder$PKRivalsRankViewBinderData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKRivalsRankViewHolder;", "monitor", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "mListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPKSearchContract$InviteRankRivalListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPKSearchContract$InviteRankRivalListener;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getMonitor", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "onViewRecycled", "PKRivalsRankViewBinderData", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRivalsRankViewBinder extends c<a, h> {

    /* renamed from: a, reason: collision with root package name */
    private final PkInviteListMonitor f5144a;

    /* renamed from: b, reason: collision with root package name */
    private final f.b f5145b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5146c;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((h) ZeusTransformUtils.preCheckCast(viewHolder, h.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        a((h) ZeusTransformUtils.preCheckCast(viewHolder, h.class, "com.byted.broadcast.lite"));
    }

    public PKRivalsRankViewBinder(PkInviteListMonitor pkInviteListMonitor, f.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
        f.b bVar2 = (f.b) ZeusTransformUtils.wrapperContextForParams(bVar, f.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "mListener");
        l.d(aVar, "dataCenter");
        this.f5144a = pkInviteListMonitor;
        this.f5145b = bVar2;
        this.f5146c = aVar;
    }

    public h a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        return new h(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_pk_rival_rank, "layout", "ttlive_item_pk_rival_rank"), viewGroup, false, "com.byted.broadcast.lite"), this.f5145b, this.f5146c);
    }

    public void a(h hVar, a aVar) {
        l.d(hVar, "holder");
        l.d(aVar, "item");
        hVar.a(aVar.getF5147a(), aVar.getF5148b());
        PkInviteListMonitor pkInviteListMonitor = this.f5144a;
        if (pkInviteListMonitor != null) {
            pkInviteListMonitor.b();
        }
    }

    /* compiled from: PKRivalsRankViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRivalsRankViewBinder$PKRivalsRankViewBinderData;", "", "()V", "battleRival", "Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;", "getBattleRival", "()Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;", "setBattleRival", "(Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;)V", "inviteType", "", "getInviteType", "()I", "setInviteType", "(I)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int f5147a = 6;

        /* renamed from: b, reason: collision with root package name */
        private j f5148b;

        /* renamed from: a, reason: from getter */
        public final int getF5147a() {
            return this.f5147a;
        }

        public final void a(int i) {
            this.f5147a = i;
        }

        public final void a(j jVar) {
            this.f5148b = jVar;
        }

        /* renamed from: b, reason: from getter */
        public final j getF5148b() {
            return this.f5148b;
        }
    }

    public void a(h hVar) {
        l.d(hVar, "holder");
        super.onViewRecycled((RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(hVar, RecyclerView.ViewHolder.class, "com.byted.broadcast.lite"));
        hVar.a();
    }
}
