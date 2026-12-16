package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class PlatformIdWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private Room a;
    private TextView b;

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
    }

    public void a_() {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_interaction_platform_id_layout, "layout", "ttlive_interaction_platform_id_layout");
    }

    public void a(Object[] objArr) {
        this.b = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.interaction_platform_id, "id", "interaction_platform_id")), TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.a = room;
        if (room == null || room.getOwner() == null) {
            return;
        }
        this.b.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interaction_platform_id, "string", "ttlive_live_interaction_platform_id"), new Object[]{this.a.getOwner().displayId}));
    }
}
