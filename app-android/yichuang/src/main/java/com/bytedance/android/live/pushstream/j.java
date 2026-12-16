package com.bytedance.android.live.pushstream;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PushStreamService_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class j implements dagger.b<PushStreamService> {
    public static void a(PushStreamService pushStreamService, IStreamInHouseService iStreamInHouseService) {
        pushStreamService.setStreamInHouseService((IStreamInHouseService) ZeusTransformUtils.wrapperContextForParams(iStreamInHouseService, IStreamInHouseService.class, "com.byted.broadcast.lite"));
    }

    public static void a(PushStreamService pushStreamService, IStreamToBService iStreamToBService) {
        pushStreamService.setStreamToBService((IStreamToBService) ZeusTransformUtils.wrapperContextForParams(iStreamToBService, IStreamToBService.class, "com.byted.broadcast.lite"));
    }
}
