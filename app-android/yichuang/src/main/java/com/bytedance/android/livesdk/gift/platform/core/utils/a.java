package com.bytedance.android.livesdk.gift.platform.core.utils;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DoodleGiftHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static String a(long j) {
        ImageModel b;
        c findGiftById = GiftManager.inst().findGiftById(j);
        return (findGiftById == null || (b = findGiftById.b()) == null || b.getUrls() == null || b.getUrls().size() <= 0) ? "" : ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).getImageFilePath((String) ZeusTransformUtils.preCheckCast(b.getUrls().get(0), String.class, "com.byted.broadcast.lite"));
    }

    public static void b(long j) {
        ImageModel b;
        c findGiftById = GiftManager.inst().findGiftById(j);
        if (findGiftById == null || (b = findGiftById.b()) == null || b.getUrls() == null || b.getUrls().size() <= 0) {
            return;
        }
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).tryDownloadImage((String) ZeusTransformUtils.preCheckCast(b.getUrls().get(0), String.class, "com.byted.broadcast.lite"));
    }

    public static void a(long j, IHostFrescoHelper.DownloadImageCallBack downloadImageCallBack) {
        IHostFrescoHelper.DownloadImageCallBack downloadImageCallBack2 = (IHostFrescoHelper.DownloadImageCallBack) ZeusTransformUtils.wrapperContextForParams(downloadImageCallBack, IHostFrescoHelper.DownloadImageCallBack.class, "com.byted.broadcast.lite");
        c findGiftById = GiftManager.inst().findGiftById(j);
        if (findGiftById == null || findGiftById.b() == null || findGiftById.b().getUrls() == null || findGiftById.b().getUrls().isEmpty()) {
            downloadImageCallBack2.onFailureImpl();
        } else {
            ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).tryDownloadImage((String) ZeusTransformUtils.preCheckCast(findGiftById.b().getUrls().get(0), String.class, "com.byted.broadcast.lite"), downloadImageCallBack2);
        }
    }
}
