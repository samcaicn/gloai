package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.text.TextUtils;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.message.model.ak;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.RecreationItem;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ToolbarDriveBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r extends ac {
    private ak h;

    public r(RecreationItem recreationItem) {
        super(recreationItem);
    }

    public void a(ak akVar) {
        this.h = akVar;
        h();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        super.a(view, aVar);
        i();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac
    public void a() {
        super.a();
        a(this.g.getIconUrl());
        if (this.e == null || this.b == null || this.d == null) {
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.e.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        if (room != null && room.getRoomAuthStatus() != null && !room.getRoomAuthStatus().enableGift) {
            this.b.setAlpha(0.5f);
            this.d.setAlpha(0.5f);
        } else {
            this.b.setAlpha(1.0f);
            this.d.setAlpha(1.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac
    public void b() {
        g();
    }

    private void g() {
        Long l = (Long) ZeusTransformUtils.preCheckCast(b.bV.getValue(), Long.class, "com.byted.broadcast.lite");
        if (l == null || l.longValue() == 0 || TextUtils.isEmpty(this.g.getDriveNewIcon())) {
            return;
        }
        a(this.g.getDriveNewIcon());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac, android.view.View.OnClickListener
    public void onClick(View view) {
        Room room;
        if (this.e != null && (room = (Room) ZeusTransformUtils.preCheckCast(this.e.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite")) != null && room.getRoomAuthStatus() != null && !room.getRoomAuthStatus().enableGift) {
            if (room.getRoomAuthStatus().offReason != null && !TextUtils.isEmpty(room.getRoomAuthStatus().offReason.gift)) {
                au.a(room.getRoomAuthStatus().offReason.gift);
                return;
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_disable_send_gift, "string", "ttlive_disable_send_gift"));
                return;
            }
        }
        super.onClick(view);
        a(this.g.getIconUrl());
        b.bV.setValue(0L);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac
    public void c() {
        c("livesdk_vehicle_icon_click");
    }

    private void h() {
        if (this.a == null || !f() || this.h.a().longValue() <= 0) {
            return;
        }
        b.bV.setValue(this.h.a());
        g();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ac, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        super.b(view, aVar);
    }

    private void i() {
        c("livesdk_vehicle_icon_show");
    }

    private void c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("action_type", "click");
        h.a().a(str, hashMap, new Object[]{Room.class, s.class});
    }
}
