package com.bytedance.android.live.base.model.feed;

import com.bytedance.android.live.base.model.b.f;
import com.bytedance.android.livesdkapi.depend.model.live._Room_ProtoDecoder;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import java.util.ArrayList;

/* compiled from: _FeedItem_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class e implements com.bytedance.android.tools.pbadapter.a.b<FeedItem> {
    public static FeedItem a(g gVar) throws Exception {
        FeedItem feedItem = new FeedItem();
        feedItem.tags = new ArrayList();
        long a2 = gVar.a();
        while (true) {
            int b2 = gVar.b();
            if (b2 != -1) {
                switch (b2) {
                    case 1:
                        feedItem.type = (int) h.c(gVar);
                        break;
                    case 2:
                        feedItem.resId = h.d(gVar);
                        break;
                    case 3:
                        feedItem.data = _Room_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 4:
                        feedItem.tags.add(h.d(gVar));
                        break;
                    case 5:
                        feedItem.adRawString = h.d(gVar);
                        break;
                    case 6:
                        feedItem.bannerContainer = com.bytedance.android.live.base.model.b.d.a(gVar);
                        break;
                    case 7:
                        feedItem.rankRoundBanner = f.a(gVar);
                        break;
                    case 8:
                        feedItem.isRecommendCard = h.a(gVar);
                        break;
                    case 9:
                    default:
                        h.f(gVar);
                        break;
                    case 10:
                        feedItem.isPseudoLiving = h.a(gVar);
                        break;
                    case 11:
                        feedItem.liveReason = h.d(gVar);
                        break;
                    case 12:
                        feedItem.placeHolder = com.bytedance.android.live.base.model.follow.a.a(gVar);
                        break;
                    case 13:
                        feedItem.scheduledLive = com.bytedance.android.live.base.model.follow.b.a(gVar);
                        break;
                }
            } else {
                gVar.a(a2);
                feedItem.init();
                return feedItem;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final FeedItem decode(g gVar) throws Exception {
        return a(gVar);
    }
}
