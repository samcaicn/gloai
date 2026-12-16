package com.bytedance.android.livesdk.gift.util;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.e;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.d;
import com.bytedance.android.livesdk.gift.platform.core.LiveGiftMonitorKt;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.j;
import com.bytedance.c.a.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: GiftOfflineUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/gift/util/GiftOfflineUtils;", "", "()V", "NORMAL_SHOW", "", "PROP_ASSET_NOT_DOWNLOADED", "PROP_ASSET_NOT_IN_LIST", "PROP_GIFT_NOT_IN_LIST", "SENDING", "checkAssetOffline", "", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "checkPropOffline", "prop", "Lcom/bytedance/android/livesdk/gift/model/Prop;", "getErrCode", "logPropIsOffline", "", "source", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftOfflineUtils {
    public static final GiftOfflineUtils a = new GiftOfflineUtils();

    private GiftOfflineUtils() {
    }

    private final boolean b(Prop prop) {
        c cVar = prop.gift;
        l.b(cVar, "gift");
        return GiftManager.inst().findGiftById(cVar.d()) == null;
    }

    private final boolean a(c cVar) {
        return e.a(cVar) && d.a("effects").c(cVar.q()) == null;
    }

    @JvmStatic
    public static final void a(Prop prop, int i) {
        w<Room> a2;
        l.d(prop, "prop");
        c cVar = prop.gift;
        l.b(cVar, "gift");
        long d = cVar.d();
        long j = prop.id;
        long q = cVar.q();
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class, RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && (a2 = roomContext.a()) != null) {
        }
        LiveGiftMonitorKt.a.a(a(prop), j, d, q, false, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @JvmStatic
    public static final int a(Prop prop) {
        l.d(prop, "prop");
        c cVar = prop.gift;
        l.b(cVar, "gift");
        long q = cVar.q();
        GiftOfflineUtils giftOfflineUtils = a;
        ?? r4 = giftOfflineUtils.b(prop);
        if (giftOfflineUtils.a(cVar)) {
            r4 = 2;
        }
        if (e.a(q)) {
            return r4;
        }
        return 3;
    }
}
