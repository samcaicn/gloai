package com.bytedance.android.live.livepullstream.api;

import kotlin.Metadata;

/* compiled from: ILiveStreamInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&J$\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/livepullstream/api/ILiveStreamInfo;", "", "getStreamUrlForResolution", "", "sdkKey", "streamFormat", "playLevel", "getStreamUrlForResolutionV2", "getVCodec", "resolutionKey", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILiveStreamInfo {
    String getStreamUrlForResolution(String sdkKey, String streamFormat, String playLevel);

    String getStreamUrlForResolutionV2(String sdkKey, String streamFormat, String playLevel);

    String getVCodec(String resolutionKey, String playLevel);
}
