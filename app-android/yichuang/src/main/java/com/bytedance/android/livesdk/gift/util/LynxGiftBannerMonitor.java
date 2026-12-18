package com.bytedance.android.livesdk.gift.util;

import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.n;
import kotlin.t;

/* compiled from: LynxGiftBannerMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/util/LynxGiftBannerMonitor;", "", "()V", "ALOG_TAG", "", "logLynxBannerClick", "", "uriString", "giftId", "", "(Ljava/lang/String;Ljava/lang/Long;)V", "logLynxBannerShow", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxGiftBannerMonitor {
    public static final LynxGiftBannerMonitor a = new LynxGiftBannerMonitor();

    private LynxGiftBannerMonitor() {
    }

    public final void a(String str, Long l) {
        Map a2 = ak.a(new n[]{t.a("uri", String.valueOf(str)), t.a("gift_id", String.valueOf(l))});
        glide.a("ttlive_lynx_gift_banner_click", 0, a2);
        a.b("ttlive_gift_lynx_banner", "ttlive_lynx_gift_banner_click " + a2);
        h.a().a("livesdk_lynx_gift_banner_click", new Object[]{Room.class, s.class});
    }
}
