package com.ss.android.videoshop.utils;

import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoClarityUtils {
    public static SparseArray<VideoInfo> getSupportVideoInfos(VideoRef videoRef) {
        VideoRef videoRef2 = (VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite");
        SparseArray<VideoInfo> sparseArray = new SparseArray<>();
        if (videoRef2 != null && videoRef2.getVideoInfoList() != null) {
            Iterator it = videoRef2.getVideoInfoList().iterator();
            while (it.hasNext()) {
                VideoInfo videoInfo = (VideoInfo) ZeusTransformUtils.preCheckCast(it.next(), VideoInfo.class, "com.byted.broadcast.lite");
                int resolution = getResolution(videoInfo);
                if (resolution >= 0) {
                    sparseArray.put(resolution, videoInfo);
                }
            }
        }
        return sparseArray;
    }

    private static int getResolution(VideoInfo videoInfo) {
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        if (videoInfo2 == null) {
            return Resolution.Undefine.getIndex();
        }
        String valueStr = videoInfo2.getValueStr(7);
        for (Resolution resolution : Resolution.getAllResolutions()) {
            if (resolution.toString(VideoRef.TYPE_VIDEO).equals(valueStr)) {
                return resolution.getIndex();
            }
        }
        return Resolution.Undefine.getIndex();
    }

    public static VideoInfo getVideoInfo(VideoRef videoRef, int i) {
        return (VideoInfo) ZeusTransformUtils.preCheckCast(getSupportVideoInfos((VideoRef) ZeusTransformUtils.wrapperContextForParams(videoRef, VideoRef.class, "com.byted.broadcast.lite")).get(i), VideoInfo.class, "com.byted.broadcast.lite");
    }

    public static Resolution DefinitionToResolution(String str) {
        for (Resolution resolution : Resolution.values()) {
            if (TextUtils.equals(str, resolution.toString(VideoRef.TYPE_VIDEO))) {
                return resolution;
            }
        }
        return Resolution.Standard;
    }

    public static int DefinitionToIntResolution(String str) {
        for (Resolution resolution : Resolution.values()) {
            if (TextUtils.equals(str, resolution.toString(VideoRef.TYPE_VIDEO))) {
                return resolution.getIndex();
            }
        }
        return Resolution.Undefine.getIndex();
    }

    public static String IntResolutionToDefinition(int i) {
        for (Resolution resolution : Resolution.values()) {
            if (i == resolution.getIndex()) {
                return resolution.toString(VideoRef.TYPE_VIDEO);
            }
        }
        return Resolution.Standard.toString(VideoRef.TYPE_VIDEO);
    }
}
