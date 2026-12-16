package com.bytedance.android.livesdk.customize.api;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: UserSetting.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/customize/api/UserSetting;", "", "()V", "allowFollowSyncToHost", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class UserSetting {
    public static final long NO = 2;
    public static final long YES = 1;

    @SerializedName("relation_sync_to_host")
    public long allowFollowSyncToHost;
}
