package com.bytedance.android.live.liveinteract.pk.b;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ReMatchLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private boolean a;
    private Room b;
    private com.bytedance.android.live.linkpk.c c;

    public c(boolean z, Room room, com.bytedance.android.live.linkpk.c cVar) {
        this.a = z;
        this.b = room;
        this.c = cVar;
    }

    public void a(String str, String str2) {
        String str3;
        HashMap hashMap = new HashMap();
        hashMap.put("pop_type", str);
        hashMap.put("pop_choice", str2);
        hashMap.put("is_oncemore", com.bytedance.android.live.linkpk.c.h().S ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("right_user_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().e));
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        if (fVar == c.f.e) {
            str3 = "time_out";
        } else {
            str3 = fVar == c.f.f ? "disconnect" : "in_advance";
        }
        hashMap.put("end_type", str3);
        hashMap.put("pk_time", String.valueOf(com.bytedance.android.live.linkpk.c.h().j));
        hashMap.put("connection_time", String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().T) / 1000));
        hashMap.put("anchor_type", this.c.i ? "inviter" : "invitee");
        hashMap.put("invitee_list", (((int) this.c.g) - 1 >= 7 || ((int) this.c.g) - 1 < 0) ? "" : new String[]{"mutual_follow", "recommend", "recent", "other_follow", "search", "search_hourly", "search_regional"}[((int) this.c.g) - 1]);
        h.a().a("livesdk_pk_end_choice", hashMap, new Object[]{s.class, com.bytedance.android.live.linkpk.c.h().l(), Room.class});
    }

    public void a(String str, String str2, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("pop_type", str);
        hashMap.put("pop_choice", str2);
        hashMap.put("is_oncemore", com.bytedance.android.live.linkpk.c.h().S ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("anchor_type", this.c.i ? "inviter" : "invitee");
        hashMap.put("invitee_list", (((int) this.c.g) - 1 >= 7 || ((int) this.c.g) - 1 < 0) ? "" : new String[]{"mutual_follow", "recommend", "recent", "other_follow", "search", "search_hourly", "search_regional"}[((int) this.c.g) - 1]);
        h.a().a("livesdk_pk_end_choice", hashMap, new Object[]{s.class, Room.class});
    }

    public void a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("request_page", str);
        hashMap.put("invitee_id", this.c.e);
        hashMap.put("invitee_list", (((int) this.c.g) - 1 >= 7 || ((int) this.c.g) - 1 < 0) ? "" : new String[]{"mutual_follow", "recommend", "recent", "other_follow", "search", "search_hourly", "search_regional"}[((int) this.c.g) - 1]);
        h.a().a("match_cancel_click", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().l(), Room.class});
    }
}
