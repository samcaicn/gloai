package com.bytedance.android.livesdk.rank.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.rank.model.i;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TopWatchUserView extends FrameLayout implements View.OnClickListener {
    private HSImageView a;
    private ImageView b;
    private com.bytedance.ies.sdk.widgets.a c;
    private i d;

    private int getLayoutResource() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_top_watch_user_view, "layout", "ttlive_top_watch_user_view");
    }

    public TopWatchUserView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TopWatchUserView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = r2.getLayoutResource()
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r3, r4, r2, r1)
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.view.TopWatchUserView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a() {
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.avatar_view, "id", "avatar_view")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.border_view, "id", "border_view")), ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a.setOnClickListener(this);
    }

    public i getData() {
        return this.d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Room room;
        Room room2;
        i iVar = this.d;
        if (iVar == null || iVar.a == null) {
            return;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar != null ? ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", (String) false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() : false) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_belong", "live_take");
            hashMap.put("event_type", "click");
            hashMap.put("event_page", "live_take_detail");
            hashMap.put("path", "top_online_pic");
            h.a().a("pm_live_take_anchor_c_audience", hashMap, new v());
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.c;
        if (aVar2 == null || (room2 = (Room) ZeusTransformUtils.preCheckCast(aVar2.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || !room2.isKoiRoom()) {
            com.bytedance.ies.sdk.widgets.a aVar3 = this.c;
            if (aVar3 != null && (room = (Room) ZeusTransformUtils.preCheckCast(aVar3.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && room.isStar()) {
                Logger.d("TopWatchUserView", "skip user profile event in star room.");
                return;
            }
            i iVar2 = this.d;
            if (iVar2 == null || iVar2.a == null) {
                return;
            }
            UserProfileEvent userProfileEvent = new UserProfileEvent(this.d.a.getId());
            userProfileEvent.setClickUserPosition("top_single_room_rank");
            com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
        }
    }
}
