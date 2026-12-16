package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.applog.server.Api;
import kotlin.Metadata;

/* compiled from: ILivePlayerSharedDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0001H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSharedDataManager;", "", "getSharedData", Api.KEY_ENCRYPT_RESP_KEY, "", "putSharedData", "", "value", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerSharedDataManager {
    Object getSharedData(String key);

    void putSharedData(String key, Object value);
}
