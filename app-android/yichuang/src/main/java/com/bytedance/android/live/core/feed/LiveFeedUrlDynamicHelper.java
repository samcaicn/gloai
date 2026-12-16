package com.bytedance.android.live.core.feed;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: LiveFeedUrlDynamicHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/core/feed/LiveFeedUrlDynamicHelper;", "", "()V", "getLiveFeedUrlFromDynamic", "", "enterFromMerge", "enterMethod", "type", "Lcom/bytedance/android/live/core/feed/LiveFeedType;", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.feed.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveFeedUrlDynamicHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveFeedUrlDynamicHelper f3368a = new LiveFeedUrlDynamicHelper();

    private LiveFeedUrlDynamicHelper() {
    }

    public final String a(String str, String str2, LiveFeedType liveFeedType) {
        l.d(liveFeedType, "type");
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_FEED_UNKNOWN_DRAW;
        l.b(settingKey, "LiveConfigSettingKeys.LIVE_FEED_UNKNOWN_DRAW");
        String str3 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        if (str3 == null) {
            str3 = "https://webcast-open.douyin.com/webcast/openapi/feed/?is_draw=1&channel_id=999999";
        }
        SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_FEED_URL_DYNAMIC;
        l.b(settingKey2, "LiveConfigSettingKeys.LIVE_FEED_URL_DYNAMIC");
        List list = (List) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), List.class, "com.byted.broadcast.lite");
        if (af.a(list)) {
            return str3;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return str3;
        }
        String str4 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.live.model.b bVar = (com.bytedance.android.livesdk.live.model.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.live.model.b.class, "com.byted.broadcast.lite");
            String a2 = bVar.a();
            if (a2 != null) {
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    String b2 = bVar.b();
                    return b2 != null ? b2 : str3;
                }
                String a3 = n.a(a2, "*", "", false, 4, (Object) null);
                if (n.b(a2, "*", false, 2, (Object) null) && n.c(str, a3, false, 2, (Object) null)) {
                    str4 = bVar.b();
                } else if (n.c(a2, "*", false, 2, (Object) null) && n.b(str, a3, false, 2, (Object) null)) {
                    str4 = bVar.b();
                } else if (n.b(a2, "*", false, 2, (Object) null) && n.c(a2, "*", false, 2, (Object) null) && n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(a3, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    str4 = bVar.b();
                }
            }
        }
        return str4 != null ? str4 : str3;
    }
}
