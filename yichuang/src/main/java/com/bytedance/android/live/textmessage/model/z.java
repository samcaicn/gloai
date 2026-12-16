package com.bytedance.android.live.textmessage.model;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.profit.lottery.LotteryConfig;
import com.bytedance.android.live.profit.privilege.model.ScreenChatTabResponse;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.ui.ah;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.LotteryEventMessage;
import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdk.message.model.ae;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.an;
import com.bytedance.android.livesdk.message.model.ar;
import com.bytedance.android.livesdk.message.model.as;
import com.bytedance.android.livesdk.message.model.az;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.message.model.c;
import com.bytedance.android.livesdk.message.model.cm;
import com.bytedance.android.livesdk.message.model.cp;
import com.bytedance.android.livesdk.message.model.d;
import com.bytedance.android.livesdk.message.model.db;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.message.model.dx;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.ei;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.message.model.ey;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdk.message.model.u;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextMessageHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class z {

    /* compiled from: TextMessageHelper.java */
    /* renamed from: com.bytedance.android.live.textmessage.h.z$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            a = iArr;
            try {
                iArr[MessageType.CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MessageType.AUDIO_CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MessageType.GIFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MessageType.FREE_CELL_GIFT_MESSAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MessageType.GAME_GIFT_MESSAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[MessageType.DOODLE_GIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[MessageType.GIFT_GROUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[MessageType.DIGG.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[MessageType.LIKE_MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[MessageType.MEMBER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[MessageType.ENTER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[MessageType.ROOM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[MessageType.SOCIAL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[MessageType.CONTROL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[MessageType.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[MessageType.ROOM_RICH_CHAT_MESSAGE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[MessageType.LUCKY_BOX.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[MessageType.LOTTERY_V2_EVENT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[MessageType.COMMENT_IMAGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[MessageType.FANS_CLUB.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[MessageType.GOODS_ORDER.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[MessageType.ASSET_MESSAGE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[MessageType.PORTAL_MESSAGE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[MessageType.ROOM_INTRO_MESSAGE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[MessageType.PRIVILEGE_BARRAGE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[MessageType.NOBLE_UPGRADE_MESSAGE.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public static b a(i iVar, MessageSceneType messageSceneType) {
        b bVar = null;
        switch (AnonymousClass1.a[iVar.getMessageType().ordinal()]) {
            case 1:
                return new d((s) ZeusTransformUtils.preCheckCast(iVar, s.class, "com.byted.broadcast.lite"), messageSceneType).a(31000L);
            case 2:
                return new AudioChatTextMessage((d) ZeusTransformUtils.preCheckCast(iVar, d.class, "com.byted.broadcast.lite"), messageSceneType).a(31000L);
            case 3:
                return new m((bb) ZeusTransformUtils.preCheckCast(iVar, bb.class, "com.byted.broadcast.lite"), messageSceneType).a(21000L);
            case 4:
                return new m(ar.a((ar) ZeusTransformUtils.preCheckCast(iVar, ar.class, "com.byted.broadcast.lite"), true), messageSceneType);
            case 5:
                return new m(as.a((as) ZeusTransformUtils.preCheckCast(iVar, as.class, "com.byted.broadcast.lite")), messageSceneType);
            case 6:
                return new i((af) ZeusTransformUtils.preCheckCast(iVar, af.class, "com.byted.broadcast.lite"), messageSceneType).a(22000L);
            case 7:
                return new l((az) ZeusTransformUtils.preCheckCast(iVar, az.class, "com.byted.broadcast.lite"), messageSceneType).a(21000L);
            case 8:
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                return new h((ae) ZeusTransformUtils.preCheckCast(iVar, ae.class, "com.byted.broadcast.lite"), messageSceneType).a(42000L);
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                return new r((cp) ZeusTransformUtils.preCheckCast(iVar, cp.class, "com.byted.broadcast.lite"), messageSceneType).a(42000L);
            case 11:
                return new j((ex) ZeusTransformUtils.preCheckCast(iVar, ex.class, "com.byted.broadcast.lite"), messageSceneType).a(42000L);
            case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                return new w((dy) ZeusTransformUtils.preCheckCast(iVar, dy.class, "com.byted.broadcast.lite"), messageSceneType).a(11000L);
            case 13:
                return new y((ei) ZeusTransformUtils.preCheckCast(iVar, ei.class, "com.byted.broadcast.lite"), messageSceneType).a(41000L);
            case 14:
                return new f((aa) ZeusTransformUtils.preCheckCast(iVar, aa.class, "com.byted.broadcast.lite")).a(11000L);
            case 15:
                return new x((eg) ZeusTransformUtils.preCheckCast(iVar, eg.class, "com.byted.broadcast.lite"), messageSceneType).a(11000L);
            case DailyRankMessage.TYPE_LOCATION_V2 /* 16 */:
                return new v((dr) ZeusTransformUtils.preCheckCast(iVar, dr.class, "com.byted.broadcast.lite"));
            case 17:
                if (ZeusTransformUtils.instanceOf(iVar, cm.class)) {
                    cm cmVar = (cm) ZeusTransformUtils.preCheckCast(iVar, cm.class, "com.byted.broadcast.lite");
                    if (cmVar.A) {
                        return null;
                    }
                    if (cmVar.v != null) {
                        bVar = new LuckyBoxTextMessage(cmVar);
                    } else {
                        bVar = new p(cmVar);
                    }
                }
                if (bVar != null) {
                    bVar.a(22000L);
                }
                return bVar;
            case IHostUser.FROM_LIVE_COMMENT_PROMOTION /* 18 */:
                if (LotteryConfig.a.a()) {
                    return new LotteryEventTextMessage((LotteryEventMessage) ZeusTransformUtils.preCheckCast(iVar, LotteryEventMessage.class, "com.byted.broadcast.lite")).a(22000L);
                }
                return null;
            case 19:
                return new e((u) ZeusTransformUtils.preCheckCast(iVar, u.class, "com.byted.broadcast.lite")).a(31000L);
            case ScreenChatTabResponse.TabItem.STYLE_SEPARATOR /* 20 */:
                return new k((an) ZeusTransformUtils.preCheckCast(iVar, an.class, "com.byted.broadcast.lite"), messageSceneType).a(31000L);
            case 21:
                return new aa((ey) ZeusTransformUtils.preCheckCast(iVar, ey.class, "com.byted.broadcast.lite")).a(11000L);
            case 22:
                return new a((c) ZeusTransformUtils.preCheckCast(iVar, c.class, "com.byted.broadcast.lite")).a(22000L);
            case 23:
                return new s((db) ZeusTransformUtils.preCheckCast(iVar, db.class, "com.byted.broadcast.lite")).a(22000L);
            case 24:
                return new LinkMicDynamicEmojiTextMessage((by) ZeusTransformUtils.preCheckCast(iVar, by.class, "com.byted.broadcast.lite"));
            case NormalGiftView.INVALIDATE_DELAYED_TIME /* 25 */:
                return new u((dx) ZeusTransformUtils.preCheckCast(iVar, dx.class, "com.byted.broadcast.lite"));
            case 26:
                return new t((dc) ZeusTransformUtils.preCheckCast(iVar, dc.class, "com.byted.broadcast.lite"), messageSceneType);
            default:
                return new g(iVar);
        }
    }

    public static Spannable a(User user, String str, String str2, int i, int i2, boolean z) {
        return a(user, str, str2, i, i2, z, null);
    }

    public static Spannable a(User user, String str, String str2, int i, int i2, boolean z, String str3) {
        if (user == null || TextUtils.isEmpty(j.a(user)) || TextUtils.isEmpty(str2)) {
            return e.a;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = j.a(user);
        }
        if (TextUtils.isEmpty(str3)) {
            return e.a;
        }
        ah ahVar = new ah(user, i, z);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i2);
        SpannableString spannableString = new SpannableString(str3 + str + str2);
        spannableString.setSpan(ahVar, 0, str3.length(), 33);
        spannableString.setSpan(foregroundColorSpan, str3.length(), spannableString.length(), 18);
        return spannableString;
    }

    public static Spannable a(User user, String str, int i, boolean z, String str2) {
        if (user == null || TextUtils.isEmpty(j.a(user))) {
            return e.a;
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str2)) {
            str2 = j.a(user);
        }
        sb.append(str2);
        sb.append(str);
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            return e.a;
        }
        ah ahVar = new ah(user, i, z);
        SpannableString spannableString = new SpannableString(sb2);
        spannableString.setSpan(ahVar, 0, sb2.length(), 33);
        return spannableString;
    }

    public static Spannable b(User user, String str, String str2, int i, int i2, boolean z) {
        return b(user, str, str2, i, i2, z, null);
    }

    public static Spannable b(User user, String str, String str2, int i, int i2, boolean z, String str3) {
        if (user == null || TextUtils.isEmpty(str2)) {
            return e.a;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = j.a(user);
        }
        if (TextUtils.isEmpty(str3)) {
            return e.a;
        }
        ah ahVar = new ah(user, i, z);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i2);
        SpannableString spannableString = new SpannableString(str3 + str + str2);
        spannableString.setSpan(ahVar, 0, str3.length() + 1, 33);
        spannableString.setSpan(foregroundColorSpan, str3.length() + 1, spannableString.length(), 18);
        return spannableString;
    }

    public static Spannable a(String str, int i) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i), 0, spannableString.length(), 18);
        return spannableString;
    }

    public static int a(int i) {
        return ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(i);
    }
}
