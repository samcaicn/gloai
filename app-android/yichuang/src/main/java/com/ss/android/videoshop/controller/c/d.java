package com.ss.android.videoshop.controller.c;

import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoModelUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private static int a(boolean z) {
        return z ? 2 : 4;
    }

    public static boolean a(VideoModel videoModel) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        return videoModel2.isDashSource() || b(videoModel2);
    }

    public static boolean b(VideoModel videoModel) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        if (videoModel2 == null) {
            return false;
        }
        if (videoModel2.isDashSource()) {
            return true;
        }
        if (videoModel2.isMp4Source()) {
            return ((a(false) >> 2) & 1) == 1 && videoModel2.isSupportBash();
        }
        return false;
    }

    public static String a(VideoInfo videoInfo) {
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        if (videoInfo2 == null) {
            return null;
        }
        return videoInfo2.getValueStr(8) + ", size:" + videoInfo2.getValueInt(1) + "*" + videoInfo2.getValueInt(2) + ", definition:" + videoInfo2.getValueStr(7);
    }

    public static String a(VideoModel videoModel, VideoInfo videoInfo) {
        VideoModel videoModel2 = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        VideoInfo videoInfo2 = (VideoInfo) ZeusTransformUtils.wrapperContextForParams(videoInfo, VideoInfo.class, "com.byted.broadcast.lite");
        if (videoInfo2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (a(videoModel2) && videoInfo2.getResolution() == Resolution.Auto) {
            sb.append("[res:Auto]");
        } else {
            sb.append("[");
            String valueStr = videoInfo2.getValueStr(7);
            String valueStr2 = videoInfo2.getValueStr(32);
            int valueInt = videoInfo2.getValueInt(3);
            sb.append("(res:");
            sb.append(valueStr);
            sb.append("),");
            sb.append("(quality:");
            sb.append(valueStr2);
            sb.append("),");
            sb.append("(br:");
            sb.append(valueInt);
            sb.append(")]");
        }
        return sb.toString();
    }
}
