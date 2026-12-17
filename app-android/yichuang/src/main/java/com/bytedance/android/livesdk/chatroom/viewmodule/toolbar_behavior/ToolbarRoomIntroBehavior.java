package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ba;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ToolbarRoomIntroBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0006\u0010\u000b\u001a\u00020\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarRoomIntroBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onClick", "", v.a, "Landroid/view/View;", "onShow", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.af, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarRoomIntroBehavior implements n.b {
    private final Room a;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(View view, a aVar) {
        n.b.CC.$default$a(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(View view, a aVar) {
        n.b.CC.$default$b(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public ToolbarRoomIntroBehavior(Room room) {
        this.a = room;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        String str;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a(v != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(v.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null && ZeusTransformUtils.instanceOf(activity, FragmentActivity.class)) {
            ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).openRoomIntroDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(activity, FragmentActivity.class, "com.byted.broadcast.lite"), this.a, (LiveMode) null, (Long) null);
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("action_type", "click");
        Room room = this.a;
        if (room == null || (str = room.getOwnerUserId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        map.put("request_page", "live_room");
        h.a().a("livesdk_room_detail_setting", map, new Object[0]);
    }

    public final void a() {
        String str;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("action_type", "show");
        Room room = this.a;
        if (room == null || (str = room.getOwnerUserId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        map.put("request_page", "live_room");
        h.a().a("livesdk_room_detail_setting", map, new Object[0]);
    }
}
