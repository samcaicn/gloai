package com.bytedance.android.live.liveinteract;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService;
import com.bytedance.android.live.liveinteract.plantform.d.u;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: AudioTalkImp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements com.bytedance.android.live.liveinteract.api.c {
    @Override // com.bytedance.android.live.liveinteract.api.c
    public String b() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.api.c
    public boolean a(boolean z, String str) {
        List<com.bytedance.android.live.liveinteract.plantform.model.d> c2 = c();
        if (Lists.isEmpty(c2)) {
            return false;
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = c2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.c
    public boolean a(boolean z, User user) {
        u k;
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        if (a2 == null || user == null || (k = a2.k()) == null || Lists.isEmpty(k.e())) {
            return false;
        }
        Iterator it = k.e().iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), user.getId())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.c
    public void a() {
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        if (a2 == null) {
            return;
        }
        a2.a(-1, com.bytedance.android.live.liveinteract.plantform.c.a.d);
    }

    public static List<com.bytedance.android.live.liveinteract.plantform.model.d> c() {
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        u k = a2 != null ? a2.k() : null;
        if (k == null || Lists.isEmpty(k.c())) {
            return null;
        }
        return k.c();
    }
}
