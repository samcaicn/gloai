package com.ss.android.videoshop.controller.a;

import android.content.Context;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.TTVideoEngine;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: EnginePoolsHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static b a;

    public static a a(Context context, int i, Map map, int i2, VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        b bVar = a;
        if (bVar != null) {
            return bVar.a(context2, i, map2, i2, videoStateInquirer2, playEntity);
        }
        return null;
    }

    public static boolean a(TTVideoEngine tTVideoEngine, int i, VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        b bVar;
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (tTVideoEngine2 == null || (bVar = a) == null) {
            return false;
        }
        return bVar.a(tTVideoEngine2, videoStateInquirer2, playEntity, z);
    }

    public static boolean a(TTVideoEngine tTVideoEngine, int i, VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        b bVar;
        TTVideoEngine tTVideoEngine2 = (TTVideoEngine) ZeusTransformUtils.wrapperContextForParams(tTVideoEngine, TTVideoEngine.class, "com.byted.broadcast.lite");
        VideoStateInquirer videoStateInquirer2 = (VideoStateInquirer) ZeusTransformUtils.wrapperContextForParams(videoStateInquirer, VideoStateInquirer.class, "com.byted.broadcast.lite");
        if (tTVideoEngine2 == null || (bVar = a) == null) {
            return false;
        }
        return bVar.a(tTVideoEngine2, videoStateInquirer2, playEntity);
    }
}
