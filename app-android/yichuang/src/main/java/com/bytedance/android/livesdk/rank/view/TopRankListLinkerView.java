package com.bytedance.android.livesdk.rank.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.rank.model.e;
import com.bytedance.android.livesdk.rank.model.i;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: TopRankListLinkerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ<\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0018\u00010\u0012R\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\nJ:\u0010\u001f\u001a\u00020\u001d2\f\u0010\u0011\u001a\b\u0018\u00010\u0012R\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/rank/view/TopRankListLinkerView;", "Lcom/bytedance/android/livesdk/rank/view/TopRankListAnchorView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "checkLogin", "", "linkerInfo", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse$Rank;", "Lcom/bytedance/android/livesdk/rank/model/LinkerRankListResponse;", "currency", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "toUser", "Lcom/bytedance/android/live/base/model/user/User;", "sendGiftCallback", "Ljava/lang/Runnable;", "setDataCenter", "", "dataCenter", "updateLinker", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TopRankListLinkerView extends com.bytedance.android.livesdk.rank.view.b {
    private com.bytedance.ies.sdk.widgets.a c;

    public TopRankListLinkerView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, 4, null);
    }

    public /* synthetic */ TopRankListLinkerView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TopRankListLinkerView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.view.TopRankListLinkerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getMDataCenter, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getC() {
        return this.c;
    }

    public final void setMDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        this.c = aVar;
    }

    public final void setDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        this.c = aVar;
    }

    public final void a(e.a aVar, String str, Room room, User user, Runnable runnable) {
        RoomAuthStatus roomAuthStatus;
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(runnable2, "sendGiftCallback");
        if (b(aVar, str, room, user, runnable2) && aVar != null) {
            i iVar = new i();
            iVar.a = aVar.a;
            iVar.b = aVar.b;
            StringBuilder sb = new StringBuilder();
            sb.append(j.f(aVar.b));
            sb.append((Object) (str != null ? str : ""));
            iVar.j = sb.toString();
            iVar.c = aVar.c;
            iVar.d = aVar.d;
            a(iVar, (View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(this, str, room, user, runnable2), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), l.a(user != null ? user.getId() : null, room != null ? room.getOwnerUserId() : null), 0);
            a((room == null || (roomAuthStatus = room.getRoomAuthStatus()) == null) ? true : roomAuthStatus.enableGift);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TopRankListLinkerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/rank/view/TopRankListLinkerView$updateLinker$1$sendGiftListener$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ TopRankListLinkerView a;
        final /* synthetic */ String b;
        final /* synthetic */ Room c;
        final /* synthetic */ User d;
        final /* synthetic */ Runnable e;

        b(TopRankListLinkerView topRankListLinkerView, String str, Room room, User user, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = topRankListLinkerView;
            this.b = str;
            this.c = room;
            this.d = user;
            this.e = runnable2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            String id;
            Integer num;
            RoomAuthStatus roomAuthStatus;
            RoomAuthStatus.OffReason offReason;
            RoomAuthStatus.OffReason offReason2;
            Room room = this.c;
            if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && !roomAuthStatus.enableGift) {
                RoomAuthStatus roomAuthStatus2 = this.c.getRoomAuthStatus();
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((roomAuthStatus2 == null || (offReason2 = roomAuthStatus2.offReason) == null) ? null : offReason2.gift, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    RoomAuthStatus roomAuthStatus3 = this.c.getRoomAuthStatus();
                    if (roomAuthStatus3 != null && (offReason = roomAuthStatus3.offReason) != null) {
                        r1 = offReason.gift;
                    }
                    au.a(r1);
                    return;
                }
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
                return;
            }
            HashMap hashMap = new HashMap();
            Room room2 = this.c;
            if (room2 != null) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String ownerUserId = room2.getOwnerUserId();
                l.b(ownerUserId, "ownerUserId");
                map.put("anchor_id", ownerUserId);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(IPerformanceManager.Params.room_id, String.valueOf(room2.getId()));
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                User user = this.d;
                map2.put("to_user_type", l.a(user != null ? user.getId() : null, room2.getOwnerUserId()) ? "anchor" : "guest");
            }
            com.bytedance.ies.sdk.widgets.a c = this.a.getC();
            String changeMode2String = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).changeMode2String((c == null || (num = (Integer) ZeusTransformUtils.preCheckCast(c.b("data_link_state", (String) 0), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? 0 : num.intValue());
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(changeMode2String, "giftScene");
            map3.put("send_gift_scene", changeMode2String);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            User user2 = this.d;
            if (user2 == null || (id = user2.getId()) == null || (str = id.toString()) == null) {
                str = "";
            }
            map4.put("to_user_id", str);
            h.a().a("contribution_ranklist_support_click", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LiveShareLog.class, s.class, Room.class);
            if (com.bytedance.android.live.m.e.a(IGiftCoreService.class) == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_rank_gift_not_support, "string", "ttlive_rank_gift_not_support"));
            } else {
                ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openGiftDialog("gift", this.d);
            }
            this.e.run();
        }
    }

    private final boolean b(e.a aVar, String str, Room room, User user, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d()) {
            return true;
        }
        View view = this.a;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.b;
        if (view3 != null) {
            view3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(this, aVar, str, room, user, runnable2), View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TopRankListLinkerView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ TopRankListLinkerView a;
        final /* synthetic */ e.a b;
        final /* synthetic */ String c;
        final /* synthetic */ Room d;
        final /* synthetic */ User e;
        final /* synthetic */ Runnable f;

        a(TopRankListLinkerView topRankListLinkerView, e.a aVar, String str, Room room, User user, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = topRankListLinkerView;
            this.b = aVar;
            this.c = str;
            this.d = room;
            this.e = user;
            this.f = runnable2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LoginParams.a().setMsg(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setFromType(0).setEnterFrom("live_detail").setActionType("audience_list").setSource("ranklist").build()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.rank.view.TopRankListLinkerView.a.1
                public /* synthetic */ void accept(Object obj) {
                    a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public final void a(com.bytedance.android.live.base.model.user.h hVar) {
                    com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d()) {
                        e.a aVar = a.this.b;
                        if (aVar != null) {
                            aVar.a = User.from(hVar2);
                        }
                        a.this.a.a(a.this.b, a.this.c, a.this.d, a.this.e, a.this.f);
                    }
                }
            }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.livesdk.rank.view.TopRankListLinkerView.a.2
                public final void a(Throwable th) {
                }

                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
