package com.bytedance.android.live.liveinteract.pk.b;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: PkLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private boolean a;
    private boolean b;
    private Room c;
    private com.bytedance.android.live.linkpk.c d;

    public b(boolean z, Room room, com.bytedance.android.live.linkpk.c cVar) {
        this.b = z;
        this.c = room;
        this.d = cVar;
    }

    public void a(c.f fVar) {
        if (this.b) {
            HashMap hashMap = new HashMap();
            hashMap.put("is_oncemore", fVar == c.f.e ? "oncemore" : "not_oncemore");
            h a = h.a();
            Object[] objArr = new Object[4];
            objArr[0] = new s().b("live_take").a("live_detail");
            objArr[1] = new i().d(this.a ? this.c.getOwner().getId() : this.d.e).c(this.a ? this.d.e : this.c.getOwner().getId());
            objArr[2] = com.bytedance.android.live.linkpk.c.h().l();
            objArr[3] = Room.class;
            a.a("pk_start", hashMap, objArr);
            this.a = false;
        }
        if (!this.b && fVar == c.f.e) {
            i iVar = new i();
            if (this.d.N == 0) {
                iVar.a(this.d.g);
            }
            h.a().a("pk_transform", new Object[]{new s().b("live_function").a("live_detail"), iVar, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        }
        if (this.b && fVar == c.f.e) {
            i iVar2 = new i();
            if (this.d.N == 0) {
                iVar2.a(this.d.g);
            }
            this.d.S = true;
            HashMap hashMap2 = new HashMap();
            hashMap2.put("anchor_type", this.d.i ? "inviter" : "invitee");
            hashMap2.put("pk_id", String.valueOf(this.d.d));
            h a2 = h.a();
            Object[] objArr2 = new Object[4];
            objArr2[0] = new s().a("live_detail").f("other").b("live");
            objArr2[1] = iVar2.d(this.a ? this.c.getOwner().getId() : this.d.e);
            objArr2[2] = com.bytedance.android.live.linkpk.c.h().l();
            objArr2[3] = Room.class;
            a2.a("connection_success", hashMap2, objArr2);
            if (this.d.i) {
                iVar2.c(this.c.getOwner().getId());
                iVar2.d(this.d.e);
            } else {
                iVar2.c(this.d.e);
                iVar2.d(this.c.getOwner().getId());
            }
            h.a().a("punish_end", new Object[]{iVar2.e("disconnect").a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().W) / 1000)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        }
    }

    public void a(Throwable th) {
        HashMap hashMap = new HashMap();
        i iVar = new i();
        if (th == null) {
            hashMap.put("invitee_status", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        } else if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            if (((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 31002) {
                hashMap.put("invitee_status", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            } else {
                hashMap.put("invitee_status", IHostAction.IBeautyValueChangeService.GENDER_ALL);
            }
        } else {
            hashMap.put("invitee_status", IHostAction.IBeautyValueChangeService.GENDER_ALL);
        }
        h.a().a("connection_invite", hashMap, new Object[]{this.d.l(), new s().b("live").f("other").a("live_detail"), iVar.c(this.c.getOwner().getId()).d(this.d.e).b((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite")).a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()).a(this.d.g), Room.class});
    }

    public void a(boolean z) {
        i e = new i().e("initiative");
        if (this.d.i) {
            e.c(this.c.getOwner().getId());
            e.d(this.d.e);
        } else {
            e.c(this.d.e);
            e.d(this.c.getOwner().getId());
        }
        if (this.b && this.d.e("data_pk_state") == c.f.b) {
            if (com.bytedance.android.live.linkpk.c.h().j > 0 && com.bytedance.android.live.linkpk.c.h().N == 0) {
                e.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            HashMap hashMap = new HashMap();
            if (z) {
                hashMap.put("end_type", "in_advance");
                hashMap.put("end_anchor_type", "active");
                hashMap.put("is_feedback", com.bytedance.android.live.linkpk.c.h().al ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.put("in_advance_reason", com.bytedance.android.live.linkpk.c.h().ak.toString());
            } else {
                hashMap.put("end_type", "timer");
            }
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.d.b("data_pk_anchor_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(this.d.b("data_pk_guest_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
            hashMap.put("total_diamond", String.valueOf(intValue + intValue2));
            hashMap.put("invitor_diamond", String.valueOf(intValue));
            hashMap.put("right_user_diamond", String.valueOf(intValue2));
            hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            h a = h.a();
            Object[] objArr = new Object[3];
            objArr[0] = e.e(z ? "disconnect" : "time_out").a(z ? String.valueOf((System.currentTimeMillis() - this.d.U) / 1000) : "120");
            objArr[1] = this.d.l();
            objArr[2] = Room.class;
            a.a("livesdk_pk_end", hashMap, objArr);
        }
    }

    public void a(boolean z, boolean z2, boolean z3) {
        HashMap hashMap = new HashMap();
        i iVar = new i();
        if (this.d.j > 0 && this.d.N == 0) {
            iVar.a(this.d.g);
        }
        if (z3) {
            hashMap.put("end_type", "top_smash");
        } else if (z2) {
            hashMap.put("end_type", "time_out");
        } else {
            hashMap.put("end_type", "in_advance");
        }
        boolean z4 = this.d.bm;
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("is_top_smash", (z4 || z3) ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("2in3win_sequence", String.valueOf(this.d.aH));
        hashMap.put("pk_mode", "2in3win");
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.d.b("data_pk_anchor_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(this.d.b("data_pk_guest_score", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        hashMap.put("total_diamond", String.valueOf(intValue + intValue2));
        hashMap.put("invitor_diamond", String.valueOf(intValue));
        hashMap.put("right_user_diamond", String.valueOf(intValue2));
        hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eB.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        hashMap.put("is_cutoff", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        if (!this.d.bo) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("is_transform", str);
        hashMap.put("pk_type", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("pk_anchor_cnt", IHostAction.IBeautyValueChangeService.GENDER_ALL);
        hashMap.put("connection_anchor_cnt", IHostAction.IBeautyValueChangeService.GENDER_ALL);
        hashMap.put("guest_in", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        h.a().a("livesdk_2in3win_pk_end", hashMap, new Object[]{new s().a("live_detail").b("live").f("other"), iVar.a(String.valueOf((System.currentTimeMillis() - this.d.U) / 1000)), this.d.l(), Room.class});
        if (z) {
            h.a().a("livesdk_pk_end", hashMap, new Object[]{new s().a("live_detail").b("live").f("other"), iVar.a(String.valueOf((System.currentTimeMillis() - this.d.U) / 1000)), this.d.l(), Room.class});
        }
    }

    public void a(long j) {
        if (this.b) {
            i iVar = new i();
            if (this.d.i) {
                iVar.c(this.c.getOwner().getId());
                iVar.d(this.d.e);
            } else {
                iVar.c(this.d.e);
                iVar.d(this.c.getOwner().getId());
            }
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            h.a().a("punish_end", new Object[]{iVar.e("time_out").a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().W) / 1000)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        }
    }

    public void a() {
        HashMap hashMap = new HashMap();
        hashMap.put("selection", "accept");
        hashMap.put("connection_type", "manual_pk");
        hashMap.put("is_oncemore", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        i iVar = new i();
        if (this.d.N == 0) {
            iVar.a(this.d.g);
        }
        h.a().a("connection_invited", hashMap, new Object[]{Room.class, this.d.l(), new s(), iVar.c(this.d.e).d(this.c.getOwner().getId()).a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue())});
    }

    public void b() {
        HashMap hashMap = new HashMap();
        hashMap.put("selection", "reject");
        i iVar = new i();
        if (this.d.N == 0) {
            iVar.a(this.d.g);
        }
        hashMap.put("connection_type", "manual_pk");
        hashMap.put("is_oncemore", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        h.a().a("connection_invited", hashMap, new Object[]{Room.class, this.d.l(), new s().b("live").f("other").a("live_detail"), iVar.c(this.d.e).d(this.c.getOwner().getId()).a(((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue())});
    }

    public void b(boolean z) {
        this.a = z;
    }
}
