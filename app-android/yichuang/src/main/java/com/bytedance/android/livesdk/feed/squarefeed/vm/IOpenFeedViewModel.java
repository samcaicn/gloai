package com.bytedance.android.livesdk.feed.squarefeed.vm;

import com.bytedance.android.livesdk.feed.k_.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: OpenFeedViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J8\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\fH&R\u001e\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/vm/IOpenFeedViewModel;", "T", "", "feedCache", "Lcom/bytedance/android/live/core/cache/ListCache;", "Lcom/bytedance/android/livesdk/feed/model/FeedDataKey;", "getFeedCache", "()Lcom/bytedance/android/live/core/cache/ListCache;", "deleteItem", "", "feedDataKey", "roomId", "", "fetch", "enterSource", "params", "", "reqFrom", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IOpenFeedViewModel<T> {
    void a(c cVar, String str, Map<String, Object> map, String str2);

    /* compiled from: OpenFeedViewModel.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static /* synthetic */ void a(IOpenFeedViewModel iOpenFeedViewModel, c cVar, String str, Map map, String str2, int i, Object obj) {
            IOpenFeedViewModel iOpenFeedViewModel2 = (IOpenFeedViewModel) ZeusTransformUtils.wrapperContextForParams(iOpenFeedViewModel, IOpenFeedViewModel.class, "com.byted.broadcast.lite");
            Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetch");
            }
            if ((i & 8) != 0) {
                str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            }
            iOpenFeedViewModel2.a(cVar, str, map2, str2);
        }
    }
}
