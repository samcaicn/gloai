package com.bytedance.android.livesdk.chatroom.helper;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.at.a.a;
import com.bytedance.android.livesdk.chatroom.event.am;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.ss.android.common.util.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BannerHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static void a(Context context, BannerInRoom bannerInRoom) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int actionType = bannerInRoom.getActionType();
        if (actionType == 2) {
            UrlBuilder urlBuilder = new UrlBuilder(bannerInRoom.getSchemaUrl());
            urlBuilder.addParam("is_first_consume", String.valueOf(a.a(TTLiveSDKContext.getHostService().g().a())));
            com.bytedance.android.livesdk.ak.a.a().a(new am(urlBuilder.build(), "banner"));
        } else {
            if (actionType == 3) {
                ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage(context2, bannerInRoom.getSchemaUrl()).b(bannerInRoom.getTitle()).a();
                return;
            }
            UrlBuilder urlBuilder2 = new UrlBuilder(bannerInRoom.getSchemaUrl());
            urlBuilder2.addParam(IHostAction.BUNDLE_TITLE, bannerInRoom.getTitle());
            h.k().i().handle(context2, Uri.parse(urlBuilder2.build()));
        }
    }
}
