package com.bytedance.android.livesdkapi.host;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import kotlin.Metadata;

/* compiled from: ILivePlayerNetwork.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/host/ILivePlayerNetwork;", "", "apiHost", "", "createLivePlayerAPI", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerApi;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerNetwork {
    String apiHost();

    ILivePlayerApi createLivePlayerAPI();
}
