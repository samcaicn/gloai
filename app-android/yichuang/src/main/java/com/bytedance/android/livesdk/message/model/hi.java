package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerBanContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerCancelContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerCloseContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerCreateContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerEnterContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerFollowStrongGuideContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerInviteContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerKickOutContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerLeaveContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerLinkedListChangeContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerReplyContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerSysKickOutContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerUpdateLinkTypeApplyContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerUpdateLinkTypeReplyContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerUpdateUserContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker._LinkerWaitingListChangeContent_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;

/* compiled from: _LinkerMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class hi implements com.bytedance.android.tools.pbadapter.a.b<ch> {
    public static ch a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ch chVar = new ch();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return chVar;
            }
            if (b == 19) {
                chVar.s = _LinkerUpdateLinkTypeApplyContent_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 20) {
                chVar.t = _LinkerUpdateLinkTypeReplyContent_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 23) {
                chVar.r = com.bytedance.android.livesdk.message.linker.i.a(gVar);
            } else if (b == 24) {
                chVar.v = com.bytedance.android.livesdk.message.linker.h.a(gVar);
            } else if (b == 26) {
                chVar.q = com.bytedance.android.livesdk.message.linker.j.a(gVar);
            } else if (b == 27) {
                chVar.u = _LinkerFollowStrongGuideContent_ProtoDecoder.decodeStatic(gVar);
            } else if (b == 31) {
                chVar.x = com.bytedance.android.livesdk.message.linker.k.a(gVar);
            } else if (b == 101) {
                chVar.p = _LinkerSysKickOutContent_ProtoDecoder.decodeStatic(gVar);
            } else if (b != 200) {
                switch (b) {
                    case 1:
                        chVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        chVar.a = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        chVar.b = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 4:
                        chVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        chVar.d = _LinkerInviteContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 6:
                        chVar.e = _LinkerReplyContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 7:
                        chVar.f = _LinkerCreateContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 8:
                        chVar.g = _LinkerCloseContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        chVar.h = _LinkerEnterContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        chVar.i = _LinkerLeaveContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 11:
                        chVar.k = _LinkerCancelContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        chVar.l = _LinkerKickOutContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 13:
                        chVar.m = _LinkerLinkedListChangeContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 14:
                        chVar.n = _LinkerUpdateUserContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 15:
                        chVar.o = _LinkerWaitingListChangeContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        chVar.j = _LinkerBanContent_ProtoDecoder.decodeStatic(gVar);
                        break;
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                }
            } else {
                chVar.w = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ch decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
