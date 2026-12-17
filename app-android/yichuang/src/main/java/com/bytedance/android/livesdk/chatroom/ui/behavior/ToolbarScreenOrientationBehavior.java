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
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: ToolbarScreenOrientationBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/behavior/ToolbarScreenOrientationBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "isLinkState", "", "linkPlayerStateObserver", "Lcom/bytedance/android/livesdkapi/base/Observer;", "", "onClick", "", v.a, "Landroid/view/View;", "onLoad", "view", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarScreenOrientationBehavior implements n.b {
    private Observer<Integer> a;
    private boolean b;
    private final Room c;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    /* compiled from: ToolbarScreenOrientationBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "state", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Observer<Integer> {
        final /* synthetic */ View b;

        a(View view) {
            this.b = view;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            if (num == null) {
                return;
            }
            if (num.intValue() == 0) {
                this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_switch_to_portrait, "drawable", "ttlive_selector_action_btn_switch_to_portrait"));
                ToolbarScreenOrientationBehavior.this.b = false;
            } else {
                this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_live_switch_to_portrait_disable, "drawable", "ttlive_ic_live_switch_to_portrait_disable"));
                ToolbarScreenOrientationBehavior.this.b = true;
            }
        }
    }

    public ToolbarScreenOrientationBehavior(Room room) {
        this.c = room;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$a(this, view, aVar);
        this.a = (Observer) ZeusTransformUtils.preCheckCast(new a(view), Observer.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.a);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        if (this.a != null) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.a);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (this.b) {
            return;
        }
        if (h.k().j().isRecording()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_horizontal_change_tip, "string", "ttlive_record_recording_horizontal_change_tip"));
            return;
        }
        com.bytedance.android.livesdk.log.h.a = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        j.b().b("ttlive_room_exit", "ToolbarScreenOrientationBehavior cause to hide interaction");
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1));
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        kotlin.n[] nVarArr = new kotlin.n[2];
        Room room = this.c;
        nVarArr[0] = t.a(DefaultLivePlayerActivity.ROOM_ID, room != null ? String.valueOf(room.getId()) : null);
        nVarArr[1] = t.a("type", "landscape_to_portrait");
        a2.a("screen_rotate", ak.a(nVarArr), new Object[]{new s().b("live").f("click").a("live_detail"), Room.class});
    }
}
