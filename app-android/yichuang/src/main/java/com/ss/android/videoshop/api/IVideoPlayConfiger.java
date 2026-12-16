package com.ss.android.videoshop.api;

import com.bytedance.common.utility.NetworkUtils;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface IVideoPlayConfiger {
    boolean interceptPlay(NetworkUtils.NetworkType networkType);

    boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef);

    VideoInfo selectVideoInfoToPlay(VideoModel videoModel);

    VideoInfo selectVideoInfoToPlay(VideoRef videoRef);
}
