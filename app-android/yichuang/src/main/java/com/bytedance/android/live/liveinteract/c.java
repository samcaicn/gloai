package com.bytedance.android.live.liveinteract;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.e;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: InteractAudienceImp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements e {
    @Override // com.bytedance.android.live.liveinteract.api.e
    public boolean a() {
        return com.bytedance.android.live.liveinteract.plantform.a.d.a.a() != null ? com.bytedance.android.live.liveinteract.plantform.a.d.a.a().c() != 0 : (com.bytedance.android.live.liveinteract.plantform.a.e.b.a() == null || com.bytedance.android.live.liveinteract.plantform.a.e.b.a().g() == 0) ? false : true;
    }

    @Override // com.bytedance.android.live.liveinteract.api.e
    public boolean a(boolean z, User user) {
        List<com.bytedance.android.live.liveinteract.plantform.model.d> a2 = a(z);
        if (user != null && !Lists.isEmpty(a2)) {
            Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = a2.iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), user.getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List<com.bytedance.android.live.liveinteract.plantform.model.d> a(boolean z) {
        h linkUserCenter;
        if (z) {
            com.bytedance.android.live.liveinteract.plantform.a.d a2 = com.bytedance.android.live.liveinteract.plantform.a.d.a.a();
            if (a2 != null) {
                linkUserCenter = a2.getLinkUserCenter();
            }
            linkUserCenter = null;
        } else {
            com.bytedance.android.live.liveinteract.plantform.a.c a3 = com.bytedance.android.live.liveinteract.plantform.a.c.a.a();
            if (a3 != null) {
                linkUserCenter = a3.getLinkUserCenter();
            }
            linkUserCenter = null;
        }
        if (linkUserCenter == null || Lists.isEmpty(linkUserCenter.c())) {
            return null;
        }
        return linkUserCenter.c();
    }

    @Override // com.bytedance.android.live.liveinteract.api.e
    public boolean b(boolean z, User user) {
        h hVar = null;
        if (z) {
            com.bytedance.android.live.liveinteract.plantform.a.d a2 = com.bytedance.android.live.liveinteract.plantform.a.d.a.a();
            if (a2 != null) {
                hVar = a2.getLinkUserCenter();
            }
        } else {
            com.bytedance.android.live.liveinteract.plantform.a.c a3 = com.bytedance.android.live.liveinteract.plantform.a.c.a.a();
            if (a3 != null) {
                hVar = a3.getLinkUserCenter();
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

    @Override // com.bytedance.android.live.liveinteract.api.e
    public void b(boolean z) {
        if (com.bytedance.android.live.liveinteract.plantform.a.e.b.a() != null) {
            com.bytedance.android.live.liveinteract.plantform.a.e.b.a().b(z);
        }
    }
}
