package com.bytedance.android.livesdk.feed.openui;

import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: OpenFeedUiUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/feed/openui/OpenFeedUiUtil;", "", "()V", "getFeedItemDecoration", "Lcom/bytedance/android/livesdk/feed/ui/OpenItemDecoration;", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "itemDecorationHorizontal", "", "itemDecorationVertical", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.openui.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenFeedUiUtil {
    public static final OpenFeedUiUtil a = new OpenFeedUiUtil();

    private OpenFeedUiUtil() {
    }

    @JvmStatic
    public static final com.bytedance.android.livesdk.feed.ui.e a(FeedStyle feedStyle, int i, int i2) {
        int i3;
        l.d(feedStyle, "feedStyle");
        int a2 = an.a(3.0f);
        int a3 = an.a(3.0f);
        if (feedStyle == FeedStyle.DOUBLE_LIST_D) {
            if (i == 0 && i2 == 0) {
                i3 = a3;
            } else {
                if (i <= 0) {
                    i = i2;
                }
                a2 = i;
                i3 = a2;
            }
            int i4 = a2 / 2;
            return new com.bytedance.android.livesdk.feed.ui.e(i4, 0, i4, i3, 0);
        }
        if (feedStyle == FeedStyle.DOUBLE_LIST_X) {
            if (i2 == 0) {
                i2 = a2;
            }
            if (i == 0) {
                i = an.a(12.0f);
            }
            int i5 = i2 / 2;
            new com.bytedance.android.livesdk.feed.ui.e(i5, 0, i5, i, 0);
        }
        return new com.bytedance.android.livesdk.feed.ui.e(0, 0, 0, 0, 0);
    }
}
