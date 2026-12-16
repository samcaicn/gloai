package com.bytedance.android.livesdk.gift.banner;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.am;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;

/* compiled from: BannerGiftHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(Context context, BannerInRoom bannerInRoom, Map<String, Object> map) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int actionType = bannerInRoom.getActionType();
        if (actionType != 2) {
            if (actionType == 3) {
                ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage(context2, bannerInRoom.getSchemaUrl()).b(bannerInRoom.getTitle()).a();
                return;
            }
            UrlBuilder urlBuilder = new UrlBuilder(bannerInRoom.getSchemaUrl());
            urlBuilder.addParam(IHostAction.BUNDLE_TITLE, bannerInRoom.getTitle());
            ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(context2, Uri.parse(urlBuilder.build()));
            return;
        }
        UrlBuilder urlBuilder2 = new UrlBuilder(bannerInRoom.getSchemaUrl());
        if (map2 != null && map2.size() > 0) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                urlBuilder2.addParam((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue().toString());
            }
        }
        com.bytedance.android.livesdk.ak.a.a().a(new am(urlBuilder2.build(), "banner", 17, bannerInRoom.getWidth(), bannerInRoom.getHeight(), 2));
    }

    public static void a(Context context, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.c cVar) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (BannerInRoom) ZeusTransformUtils.preCheckCast(cVar.y(), BannerInRoom.class, "com.byted.broadcast.lite"), null);
    }
}
