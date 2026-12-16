package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewbinder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkRecordContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.PkInviteListMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.PKRecordViewHolder;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRecord;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.a.a.c;

/* compiled from: PKRecordViewBinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB!\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRecordViewBinder;", "Lme/drakeet/multitype/ItemViewBinder;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRecordViewBinder$PKRecordViewBinderData;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKRecordViewHolder;", "monitor", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "listener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$InviteListener;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkRecordContract$InviteListener;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getMonitor", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "PKRecordViewBinderData", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRecordViewBinder extends c<a, PKRecordViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    private final PkInviteListMonitor f5138a;

    /* renamed from: b, reason: collision with root package name */
    private final InteractDialogPkRecordContract.a f5139b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5140c;

    public PKRecordViewBinder(PkInviteListMonitor pkInviteListMonitor, InteractDialogPkRecordContract.a aVar, com.bytedance.ies.sdk.widgets.a aVar2) {
        InteractDialogPkRecordContract.a aVar3 = (InteractDialogPkRecordContract.a) ZeusTransformUtils.wrapperContextForParams(aVar, InteractDialogPkRecordContract.a.class, "com.byted.broadcast.lite");
        l.d(aVar3, "listener");
        this.f5138a = pkInviteListMonitor;
        this.f5139b = aVar3;
        this.f5140c = aVar2;
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((PKRecordViewHolder) ZeusTransformUtils.preCheckCast(viewHolder, PKRecordViewHolder.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(a(layoutInflater, viewGroup), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public PKRecordViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        l.d(layoutInflater, "inflater");
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_pk_record, "layout", "ttlive_item_pk_record"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "inflater.inflate(R.layou…pk_record, parent, false)");
        return new PKRecordViewHolder(inflate, this.f5139b, this.f5140c);
    }

    public void a(PKRecordViewHolder pKRecordViewHolder, a aVar) {
        l.d(pKRecordViewHolder, "holder");
        l.d(aVar, "item");
        pKRecordViewHolder.a(aVar.getF5141a(), aVar.getF5142b(), aVar.getF5143c(), aVar.getD());
        PkInviteListMonitor pkInviteListMonitor = this.f5138a;
        if (pkInviteListMonitor != null) {
            pkInviteListMonitor.b();
        }
    }

    /* compiled from: PKRecordViewBinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewbinder/PKRecordViewBinder$PKRecordViewBinderData;", "", "()V", "battleRecord", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "getBattleRecord", "()Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "setBattleRecord", "(Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;)V", "consecutiveVictoryCount", "", "getConsecutiveVictoryCount", "()Ljava/lang/Integer;", "setConsecutiveVictoryCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "inviteType", "getInviteType", "()I", "setInviteType", "(I)V", "skinType", "getSkinType", "setSkinType", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.h.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        private BattleRecord f5142b;

        /* renamed from: c, reason: collision with root package name */
        private int f5143c;

        /* renamed from: a, reason: collision with root package name */
        private int f5141a = 8;
        private Integer d = 0;

        /* renamed from: a, reason: from getter */
        public final int getF5141a() {
            return this.f5141a;
        }

        public final void a(int i) {
            this.f5141a = i;
        }

        public final void a(BattleRecord battleRecord) {
            this.f5142b = battleRecord;
        }

        /* renamed from: b, reason: from getter */
        public final BattleRecord getF5142b() {
            return this.f5142b;
        }

        public final void b(int i) {
            this.f5143c = i;
        }

        /* renamed from: c, reason: from getter */
        public final int getF5143c() {
            return this.f5143c;
        }

        public final void a(Integer num) {
            this.d = num;
        }

        /* renamed from: d, reason: from getter */
        public final Integer getD() {
            return this.d;
        }
    }
}
