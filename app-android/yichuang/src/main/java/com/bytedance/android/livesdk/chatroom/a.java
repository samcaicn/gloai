package com.bytedance.android.livesdk.chatroom;

import android.os.Bundle;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BackRoomUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getBackSource", "", "Landroid/os/Bundle;", "livesdk_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a {
    public static final String a(Bundle bundle) {
        l.d(bundle, "$this$getBackSource");
        String string = bundle.getString("extra_live_new_room_back_source");
        String string2 = bundle.getString("enter_from_merge");
        String str = null;
        if (string2 == null) {
            Bundle bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
            string2 = bundle2 != null ? bundle2.getString("enter_from_merge") : null;
        }
        String string3 = bundle.getString("enter_method");
        if (string3 != null) {
            str = string3;
        } else {
            Bundle a = h.a(bundle);
            if (a != null) {
                str = a.getString("enter_method");
            }
        }
        if (string != null) {
            return string;
        }
        return string2 + '-' + str;
    }
}
