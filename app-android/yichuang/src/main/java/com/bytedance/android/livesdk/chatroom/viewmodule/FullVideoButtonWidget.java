package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.view.View;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.bb;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FullVideoButtonWidget extends LiveWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private long a;
    private boolean b = false;
    private boolean c = false;
    private boolean d = true;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private boolean h = true;
    private com.bytedance.android.livesdkapi.base.Observer<Integer> i;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_obs_full_video_widget, "layout", "ttlive_layout_obs_full_video_widget");
    }

    public void onCreate() {
        super.onCreate();
        boolean z = true;
        this.dataCenter.a("data_keyboard_status", this).a("cmd_pk_state_change", this, true).a("multi_anchor_sei_update", this, true).a("multi_anchor_sei_close", this, true).a("cmd_video_orientation_changed", this, true).a("data_media_introduction_showing", this);
        this.a = ((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue();
        this.contentView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$FullVideoButtonWidget$f5_eV34K3FIA_q7Suod3srAezF4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FullVideoButtonWidget.this.a(view);
            }
        });
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.h = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (room != null && room.getRoomAuthStatus() != null && !room.getRoomAuthStatus().isEnableSwitchLandscape()) {
            z = false;
        }
        this.d = z;
        if (!z) {
            this.contentView.setVisibility(8);
        }
        this.i = new com.bytedance.android.livesdkapi.base.Observer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$FullVideoButtonWidget$5hd-xu-sPRlXs5Etrr3y-t4w7n8
            public final void onChanged(Object obj) {
                FullVideoButtonWidget.this.a((Integer) obj);
            }
        };
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (com.bytedance.android.livesdk.al.h.k().j().isRecording()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_recording_horizontal_change_tip, "string", "ttlive_record_recording_horizontal_change_tip"));
            return;
        }
        if (this.g) {
            return;
        }
        com.bytedance.android.livesdk.log.h.a = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(2));
        HashMap hashMap = new HashMap();
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.a));
        hashMap.put("type", "portrait_to_landscape");
        com.bytedance.android.livesdk.log.h.a().a("screen_rotate", hashMap, new Object[]{new s().f("click").b("live").a("live_detail"), Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            this.g = false;
            this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_full_video, "drawable", "ttlive_ic_full_video"));
        } else {
            this.g = true;
            this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_full_video_disable, "drawable", "ttlive_ic_full_video_disable"));
        }
    }

    public void onDestroy() {
        this.dataCenter.a(this);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.i);
        super.onDestroy();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        u uVar;
        if (!isViewValid() || dVar == null || dVar.b() == null || !isViewValid()) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        switch (a.hashCode()) {
            case -1540323875:
                if (a.equals("cmd_pk_state_change")) {
                    c = 0;
                    break;
                }
                break;
            case 61848565:
                if (a.equals("multi_anchor_sei_update")) {
                    c = 1;
                    break;
                }
                break;
            case 262358348:
                if (a.equals("multi_anchor_sei_close")) {
                    c = 2;
                    break;
                }
                break;
            case 309908432:
                if (a.equals("data_media_introduction_showing")) {
                    c = 3;
                    break;
                }
                break;
            case 1060055221:
                if (a.equals("data_keyboard_status")) {
                    c = 4;
                    break;
                }
                break;
            case 1631824572:
                if (a.equals("cmd_video_orientation_changed")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (this.h && (uVar = (u) ZeusTransformUtils.preCheckCast(dVar.b(), u.class, "com.byted.broadcast.lite")) != null) {
                    if (uVar.a == 0) {
                        this.e = true;
                    } else if (uVar.a == 1) {
                        this.e = false;
                    }
                    b((this.c || !this.b || this.e || this.f) ? false : true);
                    return;
                }
                return;
            case 1:
                if (this.h) {
                    a(true);
                    return;
                }
                return;
            case 2:
                if (this.h) {
                    a(false);
                    return;
                }
                return;
            case 3:
                if (this.d) {
                    UIUtils.setViewVisibility(this.contentView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                    return;
                }
                return;
            case 4:
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                this.c = booleanValue;
                b((booleanValue || !this.b || this.e || this.f) ? false : true);
                return;
            case 5:
                boolean a2 = ((bb) ZeusTransformUtils.preCheckCast(dVar.b(), bb.class, "com.byted.broadcast.lite")).a();
                this.b = a2;
                b((this.c || !a2 || this.e || this.f) ? false : true);
                return;
            default:
                return;
        }
    }

    private void a(boolean z) {
        this.f = z;
        b((this.c || !this.b || this.e || z) ? false : true);
    }

    private void b(boolean z) {
        if (isViewValid()) {
            this.contentView.setVisibility((z && this.d) ? 0 : 8);
            this.dataCenter.a("data_full_video_button_is_showing", Boolean.valueOf(this.contentView.getVisibility() == 0));
        }
    }
}
