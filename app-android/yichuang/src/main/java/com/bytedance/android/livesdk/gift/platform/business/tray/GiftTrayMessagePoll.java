package com.bytedance.android.livesdk.gift.platform.business.tray;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.bb;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftTrayMessagePoll.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u0006\u0010\u0014\u001a\u00020\u0012J \u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u0016H\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u000e\u0010#\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\b\u0010$\u001a\u00020\u0012H\u0002J\u000e\u0010%\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u0010\u0010&\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\u0006J\b\u0010(\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/tray/GiftTrayMessagePoll;", "", "()V", "mGiftTrayAdapter", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/adapter/NormalGiftAdapter;", "mListener", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/listener/NormalGiftEventListener;", "mMessageQueueMaxSize", "", "kotlin.jvm.PlatformType", "Ljava/lang/Integer;", "mNormalGiftMessageMap", "", "", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/model/NormalGiftMessage;", "mNormalGiftMessageQueue", "", "addMessage", "", "msg", "clearMessage", "convertNormalMessage", "Lcom/bytedance/android/livesdk/message/model/GiftMessage;", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "anchor", "Lcom/bytedance/android/live/base/model/user/User;", "convertPriorityMessage", "Lcom/bytedance/android/livesdk/message/IPriorityMessage;", "getGift", "getGiftById", "giftId", "", "needForceInsert", "", "receiveOneNormalMessage", "removeHeadEndIfNeed", "removeOneNormalMessage", "setListener", "l", "tryConsumeOneNormalMessage", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.tray.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftTrayMessagePoll {
    public static final GiftTrayMessagePoll a = new GiftTrayMessagePoll();
    private static final com.bytedance.android.livesdk.gift.platform.business.normal.a.a b = new com.bytedance.android.livesdk.gift.platform.business.normal.a.a();
    private static final List<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> c = (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite");
    private static final Map<String, com.bytedance.android.livesdk.gift.platform.business.normal.e.b> d = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    private static final Integer e;
    private static com.bytedance.android.livesdk.gift.platform.business.normal.listener.d f;

    static {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_MESSAGE_QUEUE_MAX_LENGTH;
        l.b(settingKey, "LiveSettingKeys.LIVE_MESSAGE_QUEUE_MAX_LENGTH");
        e = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
    }

    private GiftTrayMessagePoll() {
    }

    public final void a(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        l.d(bVar, "msg");
        Map<String, com.bytedance.android.livesdk.gift.platform.business.normal.e.b> map = d;
        if (map.containsKey(bVar.s())) {
            com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar2 = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(map.get(bVar.s()), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
            if (bVar2 != null && !bVar2.f()) {
                if (bVar.f()) {
                    bVar2.b(true);
                    bVar2.b(bVar.g());
                    bVar2.a(bVar.q());
                    return;
                }
                bVar2.b(bVar);
                return;
            }
            if (bVar2 != null) {
                map.remove(bVar2.s());
                com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar = f;
                if (dVar != null) {
                    dVar.a(bVar2.k(), bVar2.g(), bVar2.i(), bVar2.q(), bVar2.c());
                }
            }
            if (bVar.f()) {
                return;
            }
            long b2 = bVar.b();
            if (bVar2 == null || b2 != bVar2.b()) {
                d(bVar);
                return;
            }
            return;
        }
        if (!bVar.f()) {
            d(bVar);
            return;
        }
        com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar2 = f;
        if (dVar2 != null) {
            dVar2.a(bVar.k(), bVar.g(), bVar.i(), bVar.q(), bVar.c());
        }
    }

    public final com.bytedance.android.livesdk.gift.platform.business.normal.e.b a() {
        List<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> list = c;
        if (list.size() > 0) {
            return (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(list.get(0), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public final void b(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        l.d(bVar, "msg");
        c.remove(bVar);
        d.remove(bVar.s());
    }

    public final void a(com.bytedance.android.livesdk.gift.platform.business.normal.listener.d dVar) {
        f = (com.bytedance.android.livesdk.gift.platform.business.normal.listener.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.gift.platform.business.normal.listener.d.class, "com.byted.broadcast.lite");
    }

    public final com.bytedance.android.livesdk.gift.platform.business.normal.e.b a(bb bbVar, com.bytedance.android.livesdk.gift.model.c cVar, User user) {
        l.d(bbVar, "msg");
        l.d(cVar, "gift");
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b a2 = b.a(bbVar, cVar, user, true);
        l.b(a2, "mGiftTrayAdapter.convert…(msg, gift, anchor, true)");
        return a2;
    }

    public final com.bytedance.android.livesdk.gift.platform.business.normal.e.b a(com.bytedance.android.livesdk.message.d dVar, User user) {
        com.bytedance.android.livesdk.message.d dVar2 = (com.bytedance.android.livesdk.message.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.message.d.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(dVar2, bb.class)) {
            com.bytedance.android.livesdk.gift.model.c a2 = a((bb) ZeusTransformUtils.preCheckCast(dVar2, bb.class, "com.byted.broadcast.lite"));
            if (a2 != null) {
                ((bb) ZeusTransformUtils.preCheckCast(dVar2, bb.class, "com.byted.broadcast.lite")).a(a2);
                ((bb) ZeusTransformUtils.preCheckCast(dVar2, bb.class, "com.byted.broadcast.lite")).d(1);
                return b.a((bb) ZeusTransformUtils.preCheckCast(dVar2, bb.class, "com.byted.broadcast.lite"), a2, user, false);
            }
        } else if (ZeusTransformUtils.instanceOf(dVar2, com.bytedance.android.livesdk.message.model.c.class)) {
            if (((com.bytedance.android.livesdk.message.model.c) ZeusTransformUtils.preCheckCast(dVar2, com.bytedance.android.livesdk.message.model.c.class, "com.byted.broadcast.lite")).h()) {
                return b.a((com.bytedance.android.livesdk.message.model.c) ZeusTransformUtils.preCheckCast(dVar2, com.bytedance.android.livesdk.message.model.c.class, "com.byted.broadcast.lite"), user);
            }
        } else {
            if (ZeusTransformUtils.instanceOf(dVar2, af.class)) {
                return b.a((af) ZeusTransformUtils.preCheckCast(dVar2, af.class, "com.byted.broadcast.lite"), user);
            }
            return null;
        }
        return null;
    }

    private final boolean c(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        User k = bVar.k();
        return l.a(k != null ? k.getId() : null, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    private final void d(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar) {
        if (c(bVar)) {
            c.add(0, bVar);
        } else {
            c.add(bVar);
        }
        Map<String, com.bytedance.android.livesdk.gift.platform.business.normal.e.b> map = d;
        String s = bVar.s();
        l.b(s, "msg.uniqueKey");
        map.put(s, bVar);
        c();
    }

    private final void c() {
        com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
        List<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> list = c;
        int size = list.size();
        Integer num = e;
        l.b(num, "mMessageQueueMaxSize");
        if (l.a(size, num.intValue()) > 0) {
            bVar = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(list.get(0), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
            Iterator<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar2 = (com.bytedance.android.livesdk.gift.platform.business.normal.e.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.normal.e.b.class, "com.byted.broadcast.lite");
                User k = bVar2.k();
                if (!l.a(k != null ? k.getId() : null, ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                    bVar = bVar2;
                    break;
                }
            }
        }
        if (bVar != null) {
            List<com.bytedance.android.livesdk.gift.platform.business.normal.e.b> list2 = c;
            if (list2.contains(bVar)) {
                d.remove(bVar.s());
                list2.remove(bVar);
            }
        }
    }

    private final com.bytedance.android.livesdk.gift.model.c a(bb bbVar) {
        if (bbVar.s() != null) {
            return bbVar.s();
        }
        return a(bbVar.g());
    }

    private final com.bytedance.android.livesdk.gift.model.c a(long j) {
        return GiftManager.inst().findGiftById(j);
    }

    public final void b() {
        c.clear();
        d.clear();
        i.a().a = false;
    }
}
