package com.bytedance.android.livesdk.debug;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.k;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BannerDebugUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010#\u001a\u00020\nJ\u0006\u0010$\u001a\u00020\nJ\u0006\u0010%\u001a\u00020\nJ\u0006\u0010&\u001a\u00020\nJ\u0006\u0010'\u001a\u00020\nJ\u0006\u0010(\u001a\u00020\nJ\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\u0017J\u0006\u0010,\u001a\u00020\u0017J\u0016\u0010-\u001a\u00020*2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\nJ\u0016\u0010/\u001a\u00020*2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\b¨\u00060"}, d2 = {"Lcom/bytedance/android/livesdk/debug/BannerDebugUtil;", "", "()V", "bannerListSize", "", "getBannerListSize", "()I", "setBannerListSize", "(I)V", "containerLoadWebErrorMsg", "", "containerUrl", "getContainerUrl", "()Ljava/lang/String;", "setContainerUrl", "(Ljava/lang/String;)V", "dataActivityBannerNumber", "getDataActivityBannerNumber", "setDataActivityBannerNumber", "enableBanner", "getEnableBanner", "setEnableBanner", "isContainerLoadWeb", "", "isInbanner", "isLoadedContainer", "loadContainerFailedErrorMsg", "predictorBannerCanShow", "getPredictorBannerCanShow", "()Z", "setPredictorBannerCanShow", "(Z)V", "urlType", "getUrlType", "setUrlType", "getConditionAResult", "getConditionBResult", "getConditionCResult", "getConditionDResult", "getContainerLoadWebResult", "getLoadContainerResult", "initLoadContainerParams", "", "isBannerShown", "isShowBannerDebugTool", "setContainerLoadWeb", "errorMsg", "setLoadContainerParams", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.n.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BannerDebugUtil {
    private static boolean e;
    public static final BannerDebugUtil a = new BannerDebugUtil();
    private static boolean b = true;
    private static boolean c = true;
    private static String d = "";
    private static String f = "";

    private BannerDebugUtil() {
    }

    public final void a(boolean z, String str) {
        l.d(str, "errorMsg");
        if (k.a()) {
            c = z;
            d = str;
        }
    }

    public final void b(boolean z, String str) {
        l.d(str, "errorMsg");
        if (k.a()) {
            e = z;
            f = str;
        }
    }
}
