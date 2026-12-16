package com.bytedance.android.live.base.model.user;

import java.util.ArrayList;

/* compiled from: _User_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class x implements com.bytedance.android.tools.pbadapter.a.b<User> {
    public static User a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        User user = new User();
        user.badgeImageList = new ArrayList();
        user.badgeImageListV2 = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 == -1) {
                gVar.a(a2);
                return user;
            }
            if (b2 == 24) {
                user.hostInfo = s.a(gVar);
            } else if (b2 == 25) {
                user.border = o.a(gVar);
            } else if (b2 == 48) {
                user.xiguaInfo = y.a(gVar);
            } else if (b2 == 49) {
                user.badgeImageListV2.add(com.bytedance.android.live.base.model.m.a(gVar));
            } else if (b2 != 95) {
                switch (b2) {
                    case 1:
                        user.id = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 2:
                        user.unionId = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                        user.nickName = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        user.gender = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 5:
                        user.signature = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        user.avatarThumb = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 7:
                        user.avatarMedium = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 8:
                        user.avatarLarge = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 9:
                        user.city = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 10:
                        user.secret = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 11:
                        user.followInfo = r.a(gVar);
                        break;
                    case 12:
                        user.userHonor = v.a(gVar);
                        break;
                    case 13:
                        user.fansClub = com.bytedance.android.live.base.model.k.a(gVar);
                        break;
                    case 14:
                        user.userAttr = u.a(gVar);
                        break;
                    case 15:
                        user.ownRoom = w.a(gVar);
                        break;
                    case 16:
                        user.mAuthenticationInfo = n.a(gVar);
                        break;
                    case 17:
                        user.badgeImageList.add(com.bytedance.android.live.base.model.m.a(gVar));
                        break;
                    case 18:
                        user.poiInfo = t.a(gVar);
                        break;
                    case 19:
                        user.authorizationInfo = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 20:
                        user.adversaryAuthorizationInfo = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 21:
                        user.adversaryUserStatus = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 22:
                        user.enableShowCommerceSale = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                user.linkMicStats = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final User decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
