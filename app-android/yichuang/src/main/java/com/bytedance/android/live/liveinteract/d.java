package com.bytedance.android.live.liveinteract;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.h;
import com.bytedance.android.live.liveinteract.commontalkroom.CommonTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.plantform.a.l;
import com.bytedance.android.live.liveinteract.plantform.a.m;
import com.bytedance.android.live.liveinteract.plantform.a.n;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: VideoTalkImp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements h {
    @Override // com.bytedance.android.live.liveinteract.api.h
    public LiveWidget a() {
        return new CommonTalkRoomGuestWidget();
    }

    @Override // com.bytedance.android.live.liveinteract.api.h
    public void a(String str) {
        n a2 = n.b.a();
        if (a2 == null) {
            return;
        }
        a2.apply(-1, com.bytedance.android.live.liveinteract.plantform.c.a.d, str);
    }

    @Override // com.bytedance.android.live.liveinteract.api.h
    public boolean a(boolean z, String str) {
        List<com.bytedance.android.live.liveinteract.plantform.model.d> a2 = a(z);
        if (Lists.isEmpty(a2)) {
            return false;
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = a2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), str)) {
                return true;
            }
        }
        return false;
    }

    public static List<com.bytedance.android.live.liveinteract.plantform.model.d> a(boolean z) {
        com.bytedance.android.live.liveinteract.plantform.a.h linkUserInfoCenter;
        if (z) {
            m a2 = m.a.a();
            if (a2 != null) {
                linkUserInfoCenter = a2.getLinkUserInfoCenter();
            }
            linkUserInfoCenter = null;
        } else {
            l a3 = l.a.a();
            if (a3 != null) {
                linkUserInfoCenter = a3.getLinkUserInfoCenter();
            }
            linkUserInfoCenter = null;
        }
        if (linkUserInfoCenter == null || Lists.isEmpty(linkUserInfoCenter.c())) {
            return null;
        }
        return linkUserInfoCenter.c();
    }

    @Override // com.bytedance.android.live.liveinteract.api.h
    public boolean a(boolean z, User user) {
        com.bytedance.android.live.liveinteract.plantform.a.h hVar = null;
        if (z) {
            m a2 = m.a.a();
            if (a2 != null) {
                hVar = a2.getLinkUserInfoCenter();
            }
        } else {
            l a3 = l.a.a();
            if (a3 != null) {
                hVar = a3.getLinkUserInfoCenter();
            }
        }
        if (user == null || hVar == null || Lists.isEmpty(hVar.d())) {
            return false;
        }
        Iterator it = hVar.d().iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), user.getId())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.api.h
    public boolean b(boolean z, User user) {
        com.bytedance.android.live.liveinteract.plantform.a.h hVar = null;
        if (z) {
            m a2 = m.a.a();
            if (a2 != null) {
                hVar = a2.getLinkUserInfoCenter();
            }
        } else {
            l a3 = l.a.a();
            if (a3 != null) {
                hVar = a3.getLinkUserInfoCenter();
            }
        }
        if (hVar == null) {
            return false;
        }
        return hVar.f(user.getId());
    }
}
