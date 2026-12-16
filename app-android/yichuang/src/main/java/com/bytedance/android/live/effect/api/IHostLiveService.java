package com.bytedance.android.live.effect.api;

import androidx.core.app.NotificationCompat;
import com.ss.android.ugc.effectmanager.a;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: IHostLiveService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\fH&J<\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\f2\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0015H\u0016J4\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J \u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\fH&J\b\u0010\u001c\u001a\u00020\u001dH&¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/effect/api/IHostLiveService;", "", "changeStickerTipMsg", "", NotificationCompat.CATEGORY_MESSAGE, "", "composerHandler", "Lcom/bytedance/android/live/effect/api/ComposerHandler;", "effectModelDownloaderConfig", "Lcom/ss/android/ugc/effectmanager/DownloadableModelConfig;", "effectStatusChange", "force", "", "filterHandler", "Lcom/bytedance/android/live/effect/api/FilterHandler;", "isXTMediaBroadcast", "sendLog", "eventName", "async", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "stickerReport", "Lcom/bytedance/android/live/effect/api/IStickerStatusReportUtil;", "toolBarRedDotCommand", "isFolded", "name", "redDot", "touchHandler", "Lcom/bytedance/android/live/effect/api/TouchHandler;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IHostLiveService {
    void a(String str);

    void a(String str, HashMap<String, String> hashMap);

    void a(boolean z);

    boolean a();

    a b();

    FilterHandler c();

    TouchHandler d();

    b e();
}
