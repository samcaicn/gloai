package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live._BannerInRoom_ProtoDecoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _Prop_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<Prop> {
    public static Prop decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        Prop prop = new Prop();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        prop.primaryEffectId = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 2:
                        prop.nextExpire = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        prop.description = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        prop.id = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        prop.manual = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        prop.diamond = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        prop.reddotTip = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 8:
                        prop.icon = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        prop.count = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        prop.name = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 11:
                        prop.gift = _Gift_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        prop.labelIcon = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 13:
                    case 14:
                    case 19:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 15:
                        prop.isAwemeFreeGift = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        prop.diamondLabel = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 17:
                        prop.banner = _BannerInRoom_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        prop.propType = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                        prop.schemeUrl = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return prop;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final Prop m329decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
