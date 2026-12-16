package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.utils.ImmersedStatusBarUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class _Gift_ProtoDecoder implements com.bytedance.android.tools.pbadapter.a.b<c> {
    public static c decodeStatic(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        c cVar = new c();
        cVar.r = new HashMap();
        cVar.Y = new ArrayList();
        cVar.N = new ArrayList();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b != -1) {
                switch (b) {
                    case 1:
                        cVar.b = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 2:
                        cVar.c = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 3:
                    case 17:
                    case 19:
                    case 21:
                    case NormalGiftView.INVALIDATE_DELAYED_TIME /* 25 */:
                    case 34:
                    case 38:
                    case 42:
                    case 45:
                    case 46:
                    case 48:
                    case 53:
                    default:
                        com.bytedance.android.tools.pbadapter.a.h.f(gVar);
                        break;
                    case 4:
                        cVar.j = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 5:
                        cVar.d = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 6:
                        cVar.z = _GiftStructFansClubInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 7:
                        cVar.k = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 8:
                        cVar.i = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                        cVar.y = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                        cVar.g = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 11:
                        cVar.e = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        cVar.f = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 13:
                        cVar.q = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 14:
                        cVar.s = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 15:
                        cVar.p = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                        cVar.a = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                        cVar.t = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                        long a2 = gVar.a();
                        String str = null;
                        Long l = null;
                        while (true) {
                            int b2 = gVar.b();
                            if (b2 == -1) {
                                gVar.a(a2);
                                if (str == null) {
                                    throw new IllegalStateException("Map key must not be null!");
                                }
                                if (l == null) {
                                    throw new IllegalStateException("Map value must not be null!");
                                }
                                cVar.r.put(str, l);
                                break;
                            } else if (b2 == 1) {
                                str = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                            } else if (b2 == 2) {
                                l = Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar));
                            }
                        }
                    case 22:
                        cVar.n = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 23:
                        cVar.o = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 24:
                        cVar.v = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 26:
                        cVar.w = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 27:
                        cVar.x = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 28:
                        cVar.B = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                    case 29:
                        cVar.C = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 30:
                        cVar.D = _GiftOperation_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_NO_PASS /* 31 */:
                        cVar.E = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_PASS_BY_MACHINE /* 32 */:
                        cVar.A = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case DecorationTextAuditResult.AUDIT_STATUS_LIVE_DECO_TEXT_PASS_BY_HUMAN /* 33 */:
                        cVar.u = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 35:
                        cVar.F = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 36:
                        cVar.G = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 37:
                        cVar.H = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 39:
                        cVar.I = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 40:
                        cVar.J = com.bytedance.android.tools.pbadapter.a.h.a(gVar);
                        break;
                    case 41:
                        cVar.K = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 43:
                        cVar.L = _GiftBanner_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 44:
                        cVar.N.add(com.bytedance.android.tools.pbadapter.a.h.d(gVar));
                        break;
                    case 47:
                        cVar.V = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 49:
                        cVar.Q = com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 50:
                        cVar.Z = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case ImmersedStatusBarUtils.STATUS_BAR_ALPHA_20 /* 51 */:
                        cVar.W = com.bytedance.android.live.base.model.m.a(gVar);
                        break;
                    case 52:
                        cVar.M = com.bytedance.android.tools.pbadapter.a.h.d(gVar);
                        break;
                    case 54:
                        cVar.O = (int) com.bytedance.android.tools.pbadapter.a.h.c(gVar);
                        break;
                    case 55:
                        cVar.Y.add(Long.valueOf(com.bytedance.android.tools.pbadapter.a.h.c(gVar)));
                        break;
                    case 56:
                        cVar.U = _GiftPreviewInfo_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 57:
                        cVar.P = _GiftTip_ProtoDecoder.decodeStatic(gVar);
                        break;
                    case 58:
                        cVar.S = com.bytedance.android.tools.pbadapter.a.h.b(gVar);
                        break;
                }
            } else {
                gVar.a(a);
                return cVar;
            }
        }
    }

    /* renamed from: decode, reason: merged with bridge method [inline-methods] */
    public final c m328decode(com.bytedance.android.tools.pbadapter.a.g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
