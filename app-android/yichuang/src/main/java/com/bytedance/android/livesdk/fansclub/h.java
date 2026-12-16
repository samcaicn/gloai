package com.bytedance.android.livesdk.fansclub;

import com.bytedance.android.live.base.model.user.FansClubData;
import com.google.gson.annotations.SerializedName;

/* compiled from: UserFansClubData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {

    @SerializedName("club_name")
    public String a;

    @SerializedName("level")
    public int b;

    @SerializedName("status")
    public int c;

    public static FansClubData a(h hVar) {
        FansClubData fansClubData = new FansClubData();
        if (hVar == null) {
            return null;
        }
        fansClubData.clubName = hVar.a;
        fansClubData.level = hVar.b;
        fansClubData.userFansClubStatus = hVar.c;
        return fansClubData;
    }
}
