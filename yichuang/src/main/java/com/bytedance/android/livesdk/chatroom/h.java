package com.bytedance.android.livesdk.chatroom;

import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RoomBundleUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0001\u001a\u0012\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u0001\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0001\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u0001\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001\u001a\u0018\u0010\u000b\u001a\u00020\t*\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u001a\u0012\u0010\r\u001a\u00020\t*\u00020\u00012\u0006\u0010\f\u001a\u00020\u0005\u001a\u0012\u0010\u000e\u001a\u00020\t*\u00020\u00012\u0006\u0010\f\u001a\u00020\u0007¨\u0006\u000f"}, d2 = {"getEnterLiveExtra", "Landroid/os/Bundle;", "getMoreBundle", "Landroid/util/SparseArray;", "getPullOriginStreamUrl", "Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "getPullStreamData", "", "putEnterLiveExtra", "", "bundle", "putMoreBundle", "data", "putPullOriginStreamUrl", "putPullStreamData", "liveroom-api_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class h {
    public static final Bundle a(Bundle bundle) {
        l.d(bundle, "$this$getEnterLiveExtra");
        return com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.b(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
    }

    public static final void a(Bundle bundle, Bundle bundle2) {
        l.d(bundle, "$this$putEnterLiveExtra");
        l.d(bundle2, "bundle");
        com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.a(bundle, "live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
    }

    public static final String b(Bundle bundle) {
        l.d(bundle, "$this$getPullStreamData");
        return com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.a(bundle, "live.intent.extra.PULL_STREAM_DATA");
    }

    public static final StreamUrl c(Bundle bundle) {
        l.d(bundle, "$this$getPullOriginStreamUrl");
        Serializable c = com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.c(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL");
        if (!ZeusTransformUtils.instanceOf(c, StreamUrl.class)) {
            c = null;
        }
        return (StreamUrl) ZeusTransformUtils.preCheckCast(c, StreamUrl.class, "com.byted.broadcast.lite");
    }

    public static final SparseArray<Bundle> d(Bundle bundle) {
        l.d(bundle, "$this$getMoreBundle");
        return com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils.d(bundle, "live.intent.extra.MORE_BUNDLE");
    }
}
