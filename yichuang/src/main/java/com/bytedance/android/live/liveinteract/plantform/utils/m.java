package com.bytedance.android.live.liveinteract.plantform.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.g;
import com.bytedance.android.livesdk.utils.e;
import com.facebook.drawee.backends.pipeline.c;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: WebPResourceUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class m {
    public static void a(final SimpleDraweeView simpleDraweeView, long j) {
        f assetsManager;
        g gVar = new g() { // from class: com.bytedance.android.live.liveinteract.plantform.utils.m.1
            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
            public void a(Throwable th) {
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
            public void a(long j2, String str) {
                e.b a = e.a(str);
                String a2 = a != null ? a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : null;
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                simpleDraweeView.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(c.a().a(new Uri.Builder().scheme("file").path(a2).build()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
            }
        };
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null || (assetsManager = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getAssetsManager()) == null) {
            return;
        }
        AssetsModel c = assetsManager.c(j);
        if (c == null) {
            com.bytedance.android.livesdk.u.e.a("资源列表中找不到这个PK特效", String.valueOf(j));
        } else if (c.getResourceType() != 6) {
            com.bytedance.android.livesdk.u.e.a("获取到的特效资源不是PK特效", String.valueOf(j));
        } else {
            assetsManager.a(j, gVar, 4);
        }
    }

    public static void a(SimpleDraweeView simpleDraweeView, String str) {
        simpleDraweeView.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(c.a().a(Uri.parse(str)).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
    }
}
