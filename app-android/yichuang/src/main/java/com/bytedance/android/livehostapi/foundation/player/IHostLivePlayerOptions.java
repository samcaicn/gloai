package com.bytedance.android.livehostapi.foundation.player;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import kotlin.Metadata;

/* compiled from: IHostLivePlayerOptions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livehostapi/foundation/player/IHostLivePlayerOptions;", "Lcom/bytedance/android/live/base/IService;", "getPlayerResolution", "", "streamData", "streamUrl", "Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostLivePlayerOptions extends IService {
    String getPlayerResolution(String streamData, StreamUrl streamUrl);
}
