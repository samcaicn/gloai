package com.bytedance.android.livesdk.gift.effect.entry.a;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MemberMessageAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    public com.bytedance.android.livesdk.gift.effect.entry.e.a a(ex exVar) {
        String str;
        ImageModel imageModel;
        String str2;
        int i;
        ImageModel imageModel2;
        int i2;
        ImageModel imageModel3;
        int i3;
        User user = exVar.a;
        String str3 = "";
        if (user == null) {
            return new com.bytedance.android.livesdk.gift.effect.entry.e.a("", "", "");
        }
        String id = user.getId();
        String nickName = user.getNickName();
        int level = user.getLevel();
        ImageModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb == null || CollectionUtils.isEmpty(avatarThumb.getUrls())) {
            str = "";
            imageModel = null;
        } else {
            str = (String) ZeusTransformUtils.preCheckCast(avatarThumb.getUrls().get(0), String.class, "com.byted.broadcast.lite");
            imageModel = user.getAvatarThumb();
        }
        if (user.getUserHonor() == null || user.getUserHonor().e() == null || Lists.isEmpty(user.getUserHonor().e().getUrls())) {
            str2 = "";
            i = 0;
            imageModel2 = null;
        } else {
            str2 = (String) ZeusTransformUtils.preCheckCast(user.getUserHonor().e().getUrls().get(0), String.class, "com.byted.broadcast.lite");
            i = user.getUserHonor().f();
            imageModel2 = user.getUserHonor().e();
        }
        if (user.getFansClub() != null) {
            FansClubData data = user.getFansClub().getData();
            Map preferData = user.getFansClub().getPreferData();
            if (!FansClubData.isValid(data) && preferData != null && !preferData.isEmpty()) {
                data = (FansClubData) ZeusTransformUtils.preCheckCast(preferData.get(1), FansClubData.class, "com.byted.broadcast.lite");
            }
            if (FansClubData.isValid(data)) {
                i2 = data.level;
                str3 = data.clubName;
                if (data.badge != null && data.badge.icons != null && !data.badge.icons.isEmpty()) {
                    Iterator it = data.badge.icons.keySet().iterator();
                    while (it.hasNext()) {
                        ImageModel imageModel4 = (ImageModel) ZeusTransformUtils.preCheckCast(data.badge.icons.get((Integer) ZeusTransformUtils.preCheckCast(it.next(), Integer.class, "com.byted.broadcast.lite")), ImageModel.class, "com.byted.broadcast.lite");
                        if (imageModel4 != null) {
                            imageModel3 = imageModel4;
                            break;
                        }
                    }
                }
                imageModel3 = null;
                i3 = data.userFansClubStatus;
                return new com.bytedance.android.livesdk.gift.effect.entry.e.a(id, nickName, str).b(level).b(imageModel).c(imageModel2).c(str2).c(i).d(-1).e(0).a(i2).a(str3).a(imageModel3).a(i3).a(exVar.a());
            }
        }
        i2 = 0;
        imageModel3 = null;
        i3 = 0;
        return new com.bytedance.android.livesdk.gift.effect.entry.e.a(id, nickName, str).b(level).b(imageModel).c(imageModel2).c(str2).c(i).d(-1).e(0).a(i2).a(str3).a(imageModel3).a(i3).a(exVar.a());
    }
}
