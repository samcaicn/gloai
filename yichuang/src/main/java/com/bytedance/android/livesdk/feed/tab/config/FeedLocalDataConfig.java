package com.bytedance.android.livesdk.feed.tab.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: FeedLocalDataConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/feed/tab/config/FeedLocalDataConfig;", "Lcom/bytedance/android/livesdk/feed/tab/config/ILocalDataConfig;", "()V", "getKeyExtra", "", "getKeyTabs", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.tab.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FeedLocalDataConfig implements b {
    @Override // com.bytedance.android.livesdk.feed.tab.config.b
    public String a() {
        return "tabs";
    }

    @Override // com.bytedance.android.livesdk.feed.tab.config.b
    public String b() {
        return "extra";
    }
}
