package com.bytedance.android.live.textmessage.util;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveGameFloatMsgPanelConfig;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ae;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.ei;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: FloatMessageBufferQueue.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u001b\u001a\u00020\u001c2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0013\u001a\u00020\u0003J\u001c\u0010\u001e\u001a\u00020\u00032\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u001c\u0010 \u001a\u00020\u00032\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\tH\u0002J\u0006\u0010#\u001a\u00020\u0003J\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007J\u001a\u0010%\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0018\u00010&2\u0006\u0010'\u001a\u00020\tJ\u0006\u0010(\u001a\u00020\tR\u0018\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/textmessage/util/FloatMessageBufferQueue;", "", "enablePriorityOpt", "", "(Z)V", "chatMessageSet", "Ljava/util/LinkedList;", "Lcom/bytedance/android/livesdk/chatroom/textmessage/AbsTextMessage;", "checkDuplicatedChatMsgSetSize", "", "countLimitFreqMap", "", "", "duplicatedCheckCount", "duplicatedCheckPeriod", "duplicatedLimitFreqMap", "Lkotlin/Pair;", "freqLimitHotRoom", "freqLimitUnHotRoom", "isHotRoomStrategy", "maxSize", "messageQueue", "Ljava/util/ArrayDeque;", "messageSet", "Lcom/bytedance/android/live/textmessage/manager/priority/FixedSizePriorityQueue;", "processMsgTypeSet", "", "add", "", "absTextMessage", "interceptDuplicatedLimit", "isHotRoom", "interceptMessage", "isDuplicatedMsg", "limitType", "isEmpty", "poll", "pollBatch", "", "batchSize", "size", "Companion", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.textmessage.k.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FloatMessageBufferQueue {
    public static final a a = new a(null);
    private ArrayDeque<b<?>> c;
    private com.bytedance.android.live.textmessage.g.a_.a<b<?>> d;
    private final Map<Integer, Long> h;
    private final Map<Integer, n<Long, Integer>> i;
    private final int j;
    private final int k;
    private final long l;
    private final int m;
    private boolean n;
    private final boolean o;
    private final int b = 100;
    private LinkedList<b<?>> e = new LinkedList<>();
    private final int f = 100;
    private final Set<Integer> g = SetsKt.mutableSetOf(new Integer[]{Integer.valueOf(MessageType.GIFT.getIntType()), Integer.valueOf(MessageType.GIFT_GROUP.getIntType()), Integer.valueOf(MessageType.DOODLE_GIFT.getIntType()), Integer.valueOf(MessageType.CHAT.getIntType()), Integer.valueOf(MessageType.MEMBER.getIntType()), Integer.valueOf(MessageType.SCREEN.getIntType()), Integer.valueOf(MessageType.DIGG.getIntType()), Integer.valueOf(MessageType.LIKE_MESSAGE.getIntType()), Integer.valueOf(MessageType.SOCIAL.getIntType()), Integer.valueOf(MessageType.ROOM.getIntType()), Integer.valueOf(MessageType.ENTER.getIntType()), Integer.valueOf(MessageType.FANS_CLUB.getIntType()), Integer.valueOf(MessageType.CONTROL.getIntType())});

    /* compiled from: FloatMessageBufferQueue.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/textmessage/util/FloatMessageBufferQueue$Companion;", "", "()V", "BUFFER_MAX_SIZE", "", "LIMIT_TYPE_CHAT", "LIMIT_TYPE_DIANZAN", "LIMIT_TYPE_ENTER", "LIMIT_TYPE_FOLLOW", "LIMIT_TYPE_SHARE", "TAG", "", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.textmessage.k.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public FloatMessageBufferQueue(boolean z) {
        this.o = z;
        Map<Integer, Long> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.h = map;
        this.i = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (z) {
            this.d = new com.bytedance.android.live.textmessage.g.a_.a<>(100, (Comparator) ZeusTransformUtils.preCheckCast(new e(), Comparator.class, "com.byted.broadcast.lite"), false);
        } else {
            this.c = new ArrayDeque<>(100);
        }
        SettingKey<LiveGameFloatMsgPanelConfig> settingKey = LiveConfigSettingKeys.LIVE_GAME_FLOAT_MSG_PANEL_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.LI…ME_FLOAT_MSG_PANEL_CONFIG");
        LiveGameFloatMsgPanelConfig liveGameFloatMsgPanelConfig = (LiveGameFloatMsgPanelConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveGameFloatMsgPanelConfig.class, "com.byted.broadcast.lite");
        this.j = liveGameFloatMsgPanelConfig.getB();
        this.k = liveGameFloatMsgPanelConfig.getC();
        this.l = liveGameFloatMsgPanelConfig.getD();
        this.m = liveGameFloatMsgPanelConfig.getE();
        map.put(1, 0L);
        map.put(2, 0L);
    }

    private final boolean b(int i) {
        long uptimeMillis = SystemClock.uptimeMillis();
        n nVar = (n) ZeusTransformUtils.preCheckCast(this.i.get(Integer.valueOf(i)), n.class, "com.byted.broadcast.lite");
        if (nVar == null || uptimeMillis - ((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).longValue() > this.l) {
            this.i.put(Integer.valueOf(i), new n<>(Long.valueOf(uptimeMillis), 1));
            return false;
        }
        if (((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue() >= this.m) {
            return true;
        }
        this.i.put(Integer.valueOf(i), new n<>(Long.valueOf(uptimeMillis), Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue() + 1)));
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bytedance.android.livesdk.message.model.i] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.livesdk.message.model.i, java.lang.Object] */
    private final boolean b(b<?> bVar, boolean z) {
        int intType = bVar.t().getIntType();
        var t = bVar.t();
        if (intType == MessageType.ENTER.getIntType()) {
            if (ZeusTransformUtils.instanceOf((Object) t, ex.class) && b(2)) {
                return true;
            }
        } else if (intType == MessageType.SOCIAL.getIntType()) {
            if (ZeusTransformUtils.instanceOf((Object) t, ei.class)) {
                int a2 = (int) ((ei) ZeusTransformUtils.preCheckCast((Object) t, ei.class, "com.byted.broadcast.lite")).a();
                if (a2 == 1) {
                    return b(4);
                }
                if (a2 == 3) {
                    return b(5);
                }
            }
        } else if (intType == MessageType.DIGG.getIntType() || intType == MessageType.LIKE_MESSAGE.getIntType()) {
            if (ZeusTransformUtils.instanceOf((Object) t, ae.class) && b(1)) {
                return true;
            }
        } else {
            if (intType != MessageType.CHAT.getIntType() || !ZeusTransformUtils.instanceOf((Object) t, s.class)) {
                return false;
            }
            long j = ((i) t).localTimestamp;
            long uptimeMillis = SystemClock.uptimeMillis();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
            int i = 0;
            while (it.hasNext()) {
                b bVar2 = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(bVar2.t(), s.class)) {
                    i t2 = bVar2.t();
                    if (t2 == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.ChatMessage");
                    }
                    s sVar = (s) ZeusTransformUtils.preCheckCast(t2, s.class, "com.byted.broadcast.lite");
                    if (j - sVar.localTimestamp > this.l) {
                        break;
                    }
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(sVar.a(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(((s) ZeusTransformUtils.preCheckCast((Object) t, s.class, "com.byted.broadcast.lite")).a(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        i++;
                    }
                    if (i >= this.m) {
                        break;
                    }
                }
            }
            Logger.d("FloatMessageBufferQueue", "calcute duplicate ,cost=" + (SystemClock.uptimeMillis() - uptimeMillis));
            this.e.addFirst(bVar);
            if (this.e.size() > this.f) {
                this.e.pollFirst();
            }
            return i >= this.m;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.bytedance.android.livesdk.message.model.i] */
    public final void a(b<?> bVar, boolean z) {
        c findGiftById;
        l.d(bVar, "absTextMessage");
        this.n = z;
        int intType = bVar.t().getIntType();
        if (this.g.contains(Integer.valueOf(intType))) {
            Object t = bVar.t();
            if (intType == MessageType.GIFT.getIntType() && ZeusTransformUtils.instanceOf(t, bb.class)) {
                if (e.a(IGiftService.class) == null) {
                    return;
                }
                if (((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).s() != null) {
                    findGiftById = ((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).s();
                } else {
                    findGiftById = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).g());
                }
                if (findGiftById != null && findGiftById.f() && ((bb) ZeusTransformUtils.preCheckCast(t, bb.class, "com.byted.broadcast.lite")).m) {
                    return;
                }
            }
            if (this.o) {
                com.bytedance.android.live.textmessage.g.a_.a<b<?>> aVar = this.d;
                if (aVar == null) {
                    l.c("messageSet");
                }
                aVar.add(bVar);
                return;
            }
            ArrayDeque<b<?>> arrayDeque = this.c;
            if (arrayDeque == null) {
                l.c("messageQueue");
            }
            if (arrayDeque.size() < this.b) {
                arrayDeque.add(bVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdk.message.model.i] */
    private final boolean c(b<?> bVar, boolean z) {
        long longValue;
        int intType = bVar.t().getIntType();
        Object t = bVar.t();
        if (intType == MessageType.DIGG.getIntType() || intType == MessageType.LIKE_MESSAGE.getIntType()) {
            long uptimeMillis = SystemClock.uptimeMillis();
            Long l = (Long) ZeusTransformUtils.preCheckCast(this.h.get(1), Long.class, "com.byted.broadcast.lite");
            longValue = l != null ? l.longValue() : 0L;
            this.h.put(1, Long.valueOf(uptimeMillis));
            if (uptimeMillis - longValue < (z ? this.j : this.k)) {
                return true;
            }
        } else if (intType == MessageType.ENTER.getIntType() && ZeusTransformUtils.instanceOf(t, ex.class)) {
            long uptimeMillis2 = SystemClock.uptimeMillis();
            Long l2 = (Long) ZeusTransformUtils.preCheckCast(this.h.get(2), Long.class, "com.byted.broadcast.lite");
            longValue = l2 != null ? l2.longValue() : 0L;
            this.h.put(2, Long.valueOf(uptimeMillis2));
            if (uptimeMillis2 - longValue < (z ? this.j : this.k)) {
                return true;
            }
        }
        return b(bVar, z);
    }

    public final int a() {
        if (this.o) {
            com.bytedance.android.live.textmessage.g.a_.a<b<?>> aVar = this.d;
            if (aVar == null) {
                l.c("messageSet");
            }
            return aVar.size();
        }
        ArrayDeque<b<?>> arrayDeque = this.c;
        if (arrayDeque == null) {
            l.c("messageQueue");
        }
        return arrayDeque.size();
    }

    public final b<?> b() {
        b<?> pollFirst;
        if (this.o) {
            com.bytedance.android.live.textmessage.g.a_.a<b<?>> aVar = this.d;
            if (aVar == null) {
                l.c("messageSet");
            }
            pollFirst = aVar.pollFirst();
        } else {
            ArrayDeque<b<?>> arrayDeque = this.c;
            if (arrayDeque == null) {
                l.c("messageQueue");
            }
            pollFirst = arrayDeque.pollFirst();
        }
        return (b) ZeusTransformUtils.preCheckCast(pollFirst, b.class, "com.byted.broadcast.lite");
    }

    public final List<b<?>> a(int i) {
        List<b<?>> d;
        if (i > 0) {
            List<b<?>> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            for (int coerceAtMost = RangesKt.coerceAtMost(i, a()); coerceAtMost > 0; coerceAtMost--) {
                b<?> b = b();
                if (b == null) {
                    break;
                }
                if (!c(b, this.n)) {
                    list.add(b);
                }
                if (b == null) {
                    break;
                }
            }
            return list;
        }
        if (this.o) {
            com.bytedance.android.live.textmessage.g.a_.a<b<?>> aVar = this.d;
            if (aVar == null) {
                l.c("messageSet");
            }
            d = kotlin.collections.s.d((Collection) ZeusTransformUtils.preCheckCast(aVar, Collection.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.textmessage.g.a_.a<b<?>> aVar2 = this.d;
            if (aVar2 == null) {
                l.c("messageSet");
            }
            aVar2.clear();
        } else {
            ArrayDeque<b<?>> arrayDeque = this.c;
            if (arrayDeque == null) {
                l.c("messageQueue");
            }
            d = kotlin.collections.s.d((Collection) ZeusTransformUtils.preCheckCast(arrayDeque, Collection.class, "com.byted.broadcast.lite"));
            ArrayDeque<b<?>> arrayDeque2 = this.c;
            if (arrayDeque2 == null) {
                l.c("messageQueue");
            }
            arrayDeque2.clear();
        }
        return d;
    }
}
