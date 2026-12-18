package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.h;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.PkInviteListMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.j;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: PKListUserViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0014J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKListUserViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKListUserViewBinder$PKListUserViewBinderData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKListUserViewHolder;", "monitor", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "mListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPKUserListContract$InviteListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPKUserListContract$InviteListener;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getMonitor", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "onViewDetachedFromWindow", "onViewRecycled", "PKListUserViewBinderData", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKListUserViewBinder extends c<a, d> {

    /* renamed from: a, reason: collision with root package name */
    private final PkInviteListMonitor f5130a;

    /* renamed from: b, reason: collision with root package name */
    private final h.a f5131b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5132c;

    public PKListUserViewBinder(PkInviteListMonitor pkInviteListMonitor, h.a aVar, com.bytedance.ies.sdk.widgets.a aVar2) {
        h.a aVar3 = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        l.d(aVar3, "mListener");
        l.d(aVar2, "dataCenter");
        this.f5130a = pkInviteListMonitor;
        this.f5131b = aVar3;
        this.f5132c = aVar2;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(viewHolder, d.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        a((d) ZeusTransformUtils.preCheckCast(viewHolder, d.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        b((d) ZeusTransformUtils.preCheckCast(viewHolder, d.class, "com.byted.broadcast.lite"));
    }

    public d a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        return new d(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_interact_pk_user, "layout", "ttlive_item_interact_pk_user"), viewGroup, false, "com.byted.broadcast.lite"), this.f5131b, this.f5132c);
    }

    public void a(d dVar, a aVar) {
        l.d(dVar, "holder");
        l.d(aVar, "item");
        dVar.a(aVar);
        PkInviteListMonitor pkInviteListMonitor = this.f5130a;
        if (pkInviteListMonitor != null) {
            pkInviteListMonitor.b();
        }
    }

    /* compiled from: PKListUserViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010\u001a¨\u0006B"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKListUserViewBinder$PKListUserViewBinderData;", "", "()V", "battleRival", "Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;", "getBattleRival", "()Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;", "setBattleRival", "(Lcom/bytedance/android/livesdk/chatroom/interact/model/BattleRival;)V", "clickListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKListUserViewHolder$UserViewHolderClickListener;", "getClickListener", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKListUserViewHolder$UserViewHolderClickListener;", "setClickListener", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKListUserViewHolder$UserViewHolderClickListener;)V", "imprId", "", "getImprId", "()Ljava/lang/String;", "setImprId", "(Ljava/lang/String;)V", "inviteType", "", "getInviteType", "()I", "setInviteType", "(I)V", "isRecommendUser", "", "()Z", "setRecommendUser", "(Z)V", "previewLiveStream", "getPreviewLiveStream", "setPreviewLiveStream", "rivalExtraInfo", "Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalExtraInfo;", "getRivalExtraInfo", "()Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalExtraInfo;", "setRivalExtraInfo", "(Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalExtraInfo;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "showDivider", "getShowDivider", "setShowDivider", "skinType", "", "getSkinType", "()J", "setSkinType", "(J)V", "tagList", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRivalTag;", "getTagList", "()Ljava/util/List;", "setTagList", "(Ljava/util/List;)V", "type", "getType", "setType", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private j f5133a;

        /* renamed from: b, reason: collision with root package name */
        private Room f5134b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f5135c;
        private int d;
        private u e;
        private int f;
        private long g;
        private List<? extends BattleRivalTag> h;
        private String i = "";
        private d.b j;
        private boolean k;
        private boolean l;

        /* renamed from: a, reason: from getter */
        public final j getF5133a() {
            return this.f5133a;
        }

        public final void a(j jVar) {
            this.f5133a = jVar;
        }

        public final void a(Room room) {
            this.f5134b = room;
        }

        /* renamed from: b, reason: from getter */
        public final Room getF5134b() {
            return this.f5134b;
        }

        public final void a(boolean z) {
            this.f5135c = z;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getF5135c() {
            return this.f5135c;
        }

        public final void a(int i) {
            this.d = i;
        }

        /* renamed from: d, reason: from getter */
        public final int getD() {
            return this.d;
        }

        public final void a(u uVar) {
            this.e = uVar;
        }

        /* renamed from: e, reason: from getter */
        public final u getE() {
            return this.e;
        }

        public final void b(int i) {
            this.f = i;
        }

        /* renamed from: getType, reason: from getter */
        public final int getF() {
            return this.f;
        }

        public final void a(long j) {
            this.g = j;
        }

        /* renamed from: f, reason: from getter */
        public final long getG() {
            return this.g;
        }

        public final void a(List<? extends BattleRivalTag> list) {
            this.h = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        }

        public final List<BattleRivalTag> g() {
            return this.h;
        }

        public final void a(String str) {
            l.d(str, "<set-?>");
            this.i = str;
        }

        /* renamed from: h, reason: from getter */
        public final String getI() {
            return this.i;
        }

        public final void a(d.b bVar) {
            this.j = (d.b) ZeusTransformUtils.wrapperContextForParams(bVar, d.b.class, "com.byted.broadcast.lite");
        }

        /* renamed from: i, reason: from getter */
        public final d.b getJ() {
            return this.j;
        }

        public final void b(boolean z) {
            this.k = z;
        }

        /* renamed from: j, reason: from getter */
        public final boolean getK() {
            return this.k;
        }

        public final void c(boolean z) {
            this.l = z;
        }

        /* renamed from: k, reason: from getter */
        public final boolean getL() {
            return this.l;
        }
    }

    public void a(d dVar) {
        l.d(dVar, "holder");
        super.onViewDetachedFromWindow((RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(dVar, RecyclerView.ViewHolder.class, "com.byted.broadcast.lite"));
        dVar.a();
    }

    public void b(d dVar) {
        l.d(dVar, "holder");
        super.onViewRecycled((RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(dVar, RecyclerView.ViewHolder.class, "com.byted.broadcast.lite"));
        dVar.f();
    }
}
