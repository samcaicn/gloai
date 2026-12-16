package com.bytedance.android.livesdk.rank;

import com.bytedance.android.live.base.model.user.User;

/* compiled from: RankInternalUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k {
    public static boolean a(User user) {
        return user != null && (user.isVcdContentAuthorized() || user.isVcdRelationAuthorized());
    }
}
