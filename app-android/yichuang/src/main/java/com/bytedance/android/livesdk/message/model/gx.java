package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.open.utils.ImmersedStatusBarUtils;
import com.bytedance.android.livesdkapi.depend.model.live._BattleScorePair_ProtoDecoder;
import com.bytedance.android.livesdkapi.message._CommonMessageData_ProtoDecoder;
import java.util.ArrayList;

/* compiled from: _LinkMicMessage_ProtoDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class gx implements com.bytedance.android.tools.pbadapter.a.b<ca> {
    public static ca a(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        ca caVar = new ca();
        caVar.r = new ArrayList();
        caVar.Q = new ArrayList();
        caVar.W = new ArrayList();
        caVar.R = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        caVar.baseMessage = _CommonMessageData_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 2:
                        caVar.a = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 3:
                        caVar.b = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 4:
                        caVar.c = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        caVar.d = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 6:
                        caVar.e = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 7:
                        caVar.f = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 8:
                        caVar.g = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        caVar.h = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        caVar.i = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 11:
                        caVar.j = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        caVar.k = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 13:
                        caVar.l = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 14:
                        caVar.m = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 15:
                    case 22:
                    case 23:
                    case 36:
                    case 41:
                    case 43:
                    case 47:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        caVar.q = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 17:
                        caVar.r.add(_BattleScorePair_ProtoDecoder.decodeStatic(gVar));
                        break;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        caVar.s = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 19:
                        caVar.t = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                        caVar.u = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 21:
                        caVar.v = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 24:
                        caVar.x = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case NormalGiftView.INVALIDATE_DELAYED_TIME /* 25 */:
                        caVar.A = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 26:
                        caVar.p = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 27:
                        caVar.E = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 28:
                        caVar.z = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 29:
                        caVar.C = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 30:
                        caVar.D = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_NO_PASS /* 31 */:
                        caVar.G = com.bytedance.android.livesdk.chatroom.g.a.ae.a(gVar);
                        break;
                    case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_PASS_BY_MACHINE /* 32 */:
                        caVar.F = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_PASS_BY_HUMAN /* 33 */:
                        caVar.H = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 34:
                        caVar.I = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 35:
                        caVar.J = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 37:
                        caVar.K = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 38:
                        caVar.L = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 39:
                        caVar.M = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 40:
                        caVar.N = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 42:
                        caVar.O = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 44:
                        caVar.n = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 45:
                        caVar.o = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 46:
                        caVar.S = gw.a(gVar);
                        break;
                    case 48:
                        caVar.Q.add(Integer.valueOf(com.bytedance.android.tools.pbadapter.a.h.b(gVar)));
                        break;
                    case 49:
                        caVar.P = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 50:
                        caVar.R.add(com.bytedance.android.live.liveinteract.multianchor.g.n.a(gVar));
                        break;
                    case ImmersedStatusBarUtils.STATUS_BAR_ALPHA_20 /* 51 */:
                        caVar.T = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 52:
                        caVar.U = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 53:
                        caVar.V = com.bytedance.android.livesdk.message.linker.g.a(gVar);
                        break;
                    case 54:
                        caVar.W.add(com.bytedance.android.live.liveinteract.multianchor.g.o.a(gVar));
                        break;
                    case 55:
                        caVar.B = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return caVar;
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ca decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return a(gVar);
    }
}
