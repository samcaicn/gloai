package com.bytedance.android.livesdk.gift.platform.business.normal.utils;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.chatroom.event.GiftDanmakuEvent;
import com.bytedance.android.livesdk.gift.platform.business.normal.e.b;
import com.bytedance.android.livesdk.gift.platform.business.tray.BigGiftTrayMessage;
import com.bytedance.android.livesdk.gift.platform.core.strategy.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.user.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: GiftDanmakuUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/normal/utils/GiftDanmakuUtils;", "", "()V", "sendGiftDanmaku", "", "giftMessage", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/model/NormalGiftMessage;", "strategy", "Lcom/bytedance/android/livesdk/gift/platform/core/strategy/IGiftUIStrategy;", "sendOthersGiftDanmakuOnly", "sendSelfGiftDanmakuOnly", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftDanmakuUtils {
    public static final GiftDanmakuUtils a = new GiftDanmakuUtils();

    private GiftDanmakuUtils() {
    }

    @JvmStatic
    public static final void a(b bVar, c cVar) {
        f user;
        String b;
        bb q;
        com.bytedance.android.livesdk.gift.model.c s;
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "strategy");
        if (bVar != null) {
            int c = cVar2.c(bVar.o() * bVar.a());
            String j = bVar.j();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(j, CharSequence.class, "com.byted.broadcast.lite");
            if ((charSequence == null || n.a(charSequence)) && ((q = bVar.q()) == null || (s = q.s()) == null || (j = s.a()) == null)) {
                j = "";
            }
            int c2 = bVar.c() + bVar.d();
            int a2 = bVar.a();
            a a3 = a.a();
            String s2 = bVar.s();
            l.b(s2, "giftMessage.uniqueKey");
            User k = bVar.k();
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(k != null ? k.getIdStr() : null, CharSequence.class, "com.byted.broadcast.lite");
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            boolean equals = TextUtils.equals(charSequence2, (CharSequence) ZeusTransformUtils.preCheckCast((iUserService == null || (user = iUserService.user()) == null || (b = user.b()) == null) ? null : b.toString(), CharSequence.class, "com.byted.broadcast.lite"));
            ImageModel e = bVar.e();
            StringBuilder sb = new StringBuilder();
            User k2 = bVar.k();
            sb.append(k2 != null ? k2.getNickName() : null);
            sb.append(' ');
            sb.append(j);
            a3.a(new GiftDanmakuEvent(s2, equals, e, sb.toString(), c, a2, c2, ZeusTransformUtils.instanceOf(bVar, BigGiftTrayMessage.class)));
            StringBuilder sb2 = new StringBuilder();
            User k3 = bVar.k();
            sb2.append(k3 != null ? k3.getNickName() : null);
            sb2.append(' ');
            sb2.append(j);
            sb2.append(" x");
            sb2.append(c2);
            Log.d("Danmaku", sb2.toString());
        }
    }

    @JvmStatic
    public static final void b(b bVar, c cVar) {
        f user;
        String b;
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "strategy");
        if (bVar != null) {
            User k = bVar.k();
            String str = null;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(k != null ? k.getIdStr() : null, CharSequence.class, "com.byted.broadcast.lite");
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            if (iUserService != null && (user = iUserService.user()) != null && (b = user.b()) != null) {
                str = b.toString();
            }
            if (TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                a(bVar, cVar2);
            }
        }
    }

    @JvmStatic
    public static final void c(b bVar, c cVar) {
        f user;
        String b;
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        l.d(cVar2, "strategy");
        if (bVar != null) {
            User k = bVar.k();
            String str = null;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(k != null ? k.getIdStr() : null, CharSequence.class, "com.byted.broadcast.lite");
            IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
            if (iUserService != null && (user = iUserService.user()) != null && (b = user.b()) != null) {
                str = b.toString();
            }
            if (TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            a(bVar, cVar2);
        }
    }
}
