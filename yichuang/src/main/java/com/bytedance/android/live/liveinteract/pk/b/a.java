package com.bytedance.android.live.liveinteract.pk.b;

import android.os.SystemClock;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: AnchorPkLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private Room a;
    private boolean b;
    private com.bytedance.android.live.linkpk.c c;

    public a(Room room, boolean z, com.bytedance.android.live.linkpk.c cVar) {
        this.a = room;
        this.b = z;
        this.c = cVar;
    }

    public void a() {
        if (this.a.getLinkMicInfo() == null) {
            i iVar = new i();
            if (this.b) {
                if (this.c.i) {
                    iVar.c(this.a.getOwner().getId()).d(this.c.e);
                } else {
                    iVar.c(this.c.e).d(this.a.getOwner().getId());
                }
                HashMap hashMap = new HashMap();
                if (this.c.N == 0) {
                    iVar.a(com.bytedance.android.live.linkpk.c.h().g);
                }
                hashMap.put("anchor_type", this.c.i ? "inviter" : "invitee");
                hashMap.put("pk_id", String.valueOf(this.c.d));
                if (this.c.g == 5) {
                    hashMap.put("invitee_list", "search");
                } else if (this.c.g == 6) {
                    hashMap.put("invitee_list", "search_hourly");
                } else if (this.c.g == 7) {
                    hashMap.put("invitee_list", "search_regional");
                }
                com.bytedance.android.live.linkpk.c.h().T = SystemClock.elapsedRealtime();
                h.a().a("connection_success", hashMap, new Object[]{new s().a("live_detail").f("other").b("live"), iVar.a(Boolean.valueOf(this.c.V)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
                return;
            }
            h.a().a("connection_transform", new Object[]{new s().b("live").f("other").a("live_detail"), iVar, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
            if (this.c.j > 0) {
                if (this.c.N == 0) {
                    iVar.a(this.c.g);
                }
                h.a().a("pk_transform", new Object[]{new s().b("live_function").a("live_detail"), iVar, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
            }
        }
    }

    public void b() {
        i iVar = new i();
        if (this.c.j > 0 && this.c.N == 0) {
            iVar.a(com.bytedance.android.live.linkpk.c.h().g);
        }
        if (this.b) {
            HashMap hashMap = new HashMap();
            hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            h.a().a("connection_over", hashMap, new Object[]{iVar.a(String.valueOf((System.currentTimeMillis() - this.c.T) / 1000)), new s().b("live").f("other"), this.c.l(), this.a});
            if (this.c.e("data_pk_state") == c.f.b) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("end_type", "room_close");
                hashMap2.put("end_anchor_type", "passive");
                if (com.bytedance.android.live.linkpk.c.h().j > 0 && com.bytedance.android.live.linkpk.c.h().N == 0) {
                    iVar.a(com.bytedance.android.live.linkpk.c.h().g);
                }
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.c.b("data_pk_anchor_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(this.c.b("data_pk_guest_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
                hashMap2.put("total_diamond", String.valueOf(intValue + intValue2));
                hashMap2.put("invitor_diamond", String.valueOf(intValue));
                hashMap2.put("right_user_diamond", String.valueOf(intValue2));
                hashMap2.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
                h.a().a("livesdk_pk_end", hashMap2, new Object[]{new s().a("live_detail").b("live").f("other"), iVar.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.c.U) / 1000)), this.c.l(), Room.class});
                return;
            }
            if (this.c.e("data_pk_state") == c.f.e) {
                h.a().a("punish_end", new Object[]{iVar.e("disconnect").a(String.valueOf((System.currentTimeMillis() - this.c.W) / 1000)), this.c.l(), Room.class});
            }
        }
    }
}
