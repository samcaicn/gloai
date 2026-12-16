package com.bytedance.android.live.base.model.user;

/* compiled from: _FollowInfo_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class r implements com.bytedance.android.tools.pbadapter.a.b<FollowInfo> {
    public static FollowInfo a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        FollowInfo followInfo = new FollowInfo();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return followInfo;
            }
            if (b2 == 1) {
                followInfo.followingCount = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b2 == 2) {
                followInfo.followerCount = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else if (b2 == 3) {
                followInfo.followStatus = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
            } else {
                com.bytedance.android.tools.pbadapter.a.h.f(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final FollowInfo decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
