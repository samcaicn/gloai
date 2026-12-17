package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.utils.UriQueryView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: PKLastBattleResultLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010\r\u001a\u00020\fR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/PKLastBattleResultLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hint", "Landroid/widget/TextView;", "onClick", "", "onVisible", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PKLastBattleResultLayout extends LinearLayout {
    private TextView a;

    public PKLastBattleResultLayout(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ PKLastBattleResultLayout(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PKLastBattleResultLayout(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_view_pk_last_battle_result
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_view_pk_last_battle_result"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            java.lang.Class<android.view.ViewGroup> r5 = android.view.ViewGroup.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r0 = 1
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r5, r0, r1)
            int r3 = com.byted.broadcast.lite.R.id.ttlive_last_battle_result_hint
            java.lang.String r4 = "id"
            java.lang.String r5 = "ttlive_last_battle_result_hint"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.Class<android.widget.TextView> r4 = android.widget.TextView.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r2.a = r3
            if (r3 == 0) goto L5f
            com.bytedance.android.live.liveinteract.widget.widget.PKLastBattleResultLayout$1 r4 = new com.bytedance.android.live.liveinteract.widget.widget.PKLastBattleResultLayout$1
            r4.<init>()
            java.lang.Class<android.view.View$OnClickListener> r5 = android.view.View.OnClickListener.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.view.View$OnClickListener r4 = (android.view.View.OnClickListener) r4
            r3.setOnClickListener(r4)
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.PKLastBattleResultLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a() {
        com.bytedance.live.datacontext.IConstantNonNull<Boolean> h;
        HashMap hashMap = new HashMap();
        com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_id", String.valueOf(h2.d));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_list", com.bytedance.android.live.linkpk.e.a.d((int) h2.g));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(h2.c));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        RoomContext a = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        map.put("is_anchor", (a == null || (h = a.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        String linkConnectionType = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType();
        kotlin.jvm.internal.l.b(linkConnectionType, "ServiceManager.getServic….java).linkConnectionType");
        map2.put("connection_type", linkConnectionType);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_result_icon_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        String str;
        String str2;
        User owner;
        String secUid;
        User owner2;
        w<Room> a;
        SettingKey<String> settingKey = LiveSettingKeys.LIVE_LAST_PK_RESULT_DETAILS_LYNX_URL;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_LAS…K_RESULT_DETAILS_LYNX_URL");
        String str3 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        if (str3 != null) {
            RoomContext a2 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
            Room room = (a2 == null || (a = a2.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a.a(), Room.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
            kotlin.jvm.internal.l.b(s, "ILinkInternalService.getInstance()");
            int k = s.k();
            String str4 = "";
            if (com.bytedance.android.live.liveinteract.api.l.b(k, 4)) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            } else {
                str = com.bytedance.android.live.liveinteract.api.l.b(k, 64) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : "";
            }
            bt btVar = new bt(str3);
            bt b = btVar.b(IHostAction.BUNDLE_URL);
            b.a("pk_type", str);
            b.a("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
            b.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room != null ? Long.valueOf(room.getId()) : null));
            if (room == null || (owner2 = room.getOwner()) == null || (str2 = owner2.getIdStr()) == null) {
                str2 = "";
            }
            b.a("anchor_id", str2);
            if (room != null && (owner = room.getOwner()) != null && (secUid = owner.getSecUid()) != null) {
                str4 = secUid;
            }
            b.a("sec_anchor_id", str4);
            ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), btVar.a());
        }
    }
}
