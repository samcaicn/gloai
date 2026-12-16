package com.bytedance.android.livesdk.player;

import com.bytedance.android.live.livepullstream.api.ILiveFirstShowPlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import kotlin.Metadata;

/* compiled from: LiveFirstShowPlayerClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J@\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/player/LiveFirstShowPlayerClient;", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "Lcom/bytedance/android/live/livepullstream/api/ILiveFirstShowPlayerClient;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "(Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;)V", "onHeadPoseUpdate", "", "quatX", "", "quatY", "quatZ", "quatW", "posX", "posY", "posZ", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveFirstShowPlayerClient extends LivePlayerClient implements ILiveFirstShowPlayerClient {
    @Override // com.bytedance.android.livesdk.player.LivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void onHeadPoseUpdate(float quatX, float quatY, float quatZ, float quatW, float posX, float posY, float posZ) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFirstShowPlayerClient(LivePlayerConfig livePlayerConfig) {
        super(livePlayerConfig);
        kotlin.jvm.internal.l.e(livePlayerConfig, MetadataParser.ParserState.START_CONFIG);
    }
}
