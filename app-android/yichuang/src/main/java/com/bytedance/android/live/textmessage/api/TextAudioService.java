package com.bytedance.android.live.textmessage.api;

import com.bytedance.android.live.textmessage.textaudio.BaseTextAudioManager;
import com.bytedance.android.live.textmessage.textaudio.TextAudioManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TextAudioService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/textmessage/api/TextAudioService;", "Lcom/bytedance/android/live/textmessage/api/ITextAudioService;", "()V", "getTextAudioManager", "Lcom/bytedance/android/live/textmessage/textaudio/BaseTextAudioManager;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.api.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TextAudioService implements ITextAudioService {
    @Override // com.bytedance.android.live.textmessage.api.ITextAudioService
    public BaseTextAudioManager getTextAudioManager(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        return (BaseTextAudioManager) ZeusTransformUtils.preCheckCast(new TextAudioManager(com.bytedance.android.live.core.utils.l.b(aVar, false, 1, (Object) null), com.bytedance.android.live.core.utils.l.f(aVar)), BaseTextAudioManager.class, "com.byted.broadcast.lite");
    }
}
