package com.bytedance.android.livesdk.chatroom.ui.behavior;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: ToolbarLandscapeShareBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/behavior/ToolbarLandscapeShareBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "onClick", "", v.a, "Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarLandscapeShareBehavior implements n.b {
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

    public ToolbarLandscapeShareBehavior(Room room) {
        this.a = room;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (h.k().j().isRecording()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_horizontal_change_tip, "string", "ttlive_record_recording_horizontal_change_tip"));
            return;
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_click_share_button", ak.a(), new Object[]{new s().b("live").f("click").a("live_detail"), Room.class});
        com.bytedance.android.livesdk.log.h.a = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1, "source_for_share_request_landscape"));
        com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
        kotlin.n[] nVarArr = new kotlin.n[2];
        Room room = this.a;
        nVarArr[0] = t.a(DefaultLivePlayerActivity.ROOM_ID, room != null ? String.valueOf(room.getId()) : null);
        nVarArr[1] = t.a("type", "landscape_to_portrait");
        a.a("screen_rotate", ak.a(nVarArr), new Object[]{new s().b("live").f("click").a("live_detail"), Room.class});
    }
}
