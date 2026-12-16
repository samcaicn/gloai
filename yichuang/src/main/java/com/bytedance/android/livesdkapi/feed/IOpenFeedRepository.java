package com.bytedance.android.livesdkapi.feed;

import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: OpenRepisotory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\fH&J\"\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/IOpenFeedRepository;", "", MetadataParser.ParserState.START_CONFIG, "", "enterParams", "Lcom/bytedance/android/livesdkapi/feed/EnterParams;", "feedType", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedType;", "channelName", "", "detach", "getLogger", "Lcom/bytedance/android/livesdkapi/feed/IOpenFeedLogger;", "requestFeed", "isRefresh", "", "count", "", "loadingCallback", "Lcom/bytedance/android/livesdkapi/feed/FeedLoadingCallback;", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IOpenFeedRepository {
    void config(EnterParams enterParams, FeedType feedType);

    void config(EnterParams enterParams, FeedType feedType, String channelName);

    void detach();

    IOpenFeedLogger getLogger();

    void requestFeed(boolean isRefresh, int count, FeedLoadingCallback loadingCallback);

    /* compiled from: OpenRepisotory.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void requestFeed$default(IOpenFeedRepository iOpenFeedRepository, boolean z, int i, FeedLoadingCallback feedLoadingCallback, int i2, Object obj) {
            IOpenFeedRepository iOpenFeedRepository2 = (IOpenFeedRepository) ZeusTransformUtils.wrapperContextForParams(iOpenFeedRepository, IOpenFeedRepository.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            FeedLoadingCallback feedLoadingCallback2 = (FeedLoadingCallback) ZeusTransformUtils.wrapperContextForParams(feedLoadingCallback, FeedLoadingCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestFeed");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            iOpenFeedRepository2.requestFeed(z, i, feedLoadingCallback2);
        }
    }
}
