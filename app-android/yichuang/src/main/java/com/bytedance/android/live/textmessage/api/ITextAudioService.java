package com.bytedance.android.live.textmessage.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.textmessage.textaudio.BaseTextAudioManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: ITextAudioService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/textmessage/api/ITextAudioService;", "Lcom/bytedance/android/live/base/IService;", "getTextAudioManager", "Lcom/bytedance/android/live/textmessage/textaudio/BaseTextAudioManager;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livetextmessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ITextAudioService extends IService {
    BaseTextAudioManager getTextAudioManager(com.bytedance.ies.sdk.widgets.a aVar);
}
