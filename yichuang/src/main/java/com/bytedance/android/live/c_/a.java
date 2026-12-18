package com.bytedance.android.live.c_;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;

/* compiled from: IFansService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a extends IService {
    void insertFakeFanClubPushMessage(long j, String str, String str2);

    void setLiveContext(Context context);

    void showFansClubPage(Context context, String str, long j, long j2, boolean z, boolean z2, String str2, String str3, String str4);

    void showFansEntranceDialogForDH(Context context, String str, long j, String str2, boolean z, boolean z2, String str3, String str4, String str5, Map<String, String> map);

    void showFansEntranceDialogForXT(Context context, String str, long j, String str2, boolean z, boolean z2, int i, String str3, long j2, boolean z3, String str4, String str5, String str6, String str7, String str8, String str9, String str10);

    void showJoinFansDialog(Context context, Room room, String str, String str2, boolean z, Map<String, String> map);
}
