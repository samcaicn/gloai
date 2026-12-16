package com.bytedance.android.livesdk.gift.platform.business;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.n;

/* compiled from: IGiftPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"'\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"panelType2PluginTypeMap", "", "", "Lcom/bytedance/android/livesdk/gift/platform/business/GiftPluginType;", "getPanelType2PluginTypeMap", "()Ljava/util/Map;", "panelType2PluginTypeMap$delegate", "Lkotlin/Lazy;", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class h {
    private static final kotlin.g a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));

    public static final Map<Integer, GiftPluginType> a() {
        return (Map) ZeusTransformUtils.preCheckCast(a.a(), Map.class, "com.byted.broadcast.lite");
    }

    /* compiled from: IGiftPlugin.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/bytedance/android/livesdk/gift/platform/business/GiftPluginType;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<Map<Integer, ? extends GiftPluginType>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, GiftPluginType> invoke() {
            return ak.a(new n[]{new n(3, GiftPluginType.TYPE_BANNER), new n(5, GiftPluginType.TYPE_RED_PACKET), new n(8, GiftPluginType.TYPE_GIFT_RELAY), new n(9, GiftPluginType.TYPE_PROP_POPULAR_CARD), new n(10, GiftPluginType.TYPE_GIFT_DOODLE), new n(11, GiftPluginType.TYPE_GAME_GIFT), new n(12, GiftPluginType.TYPE_PORTAL_GIFT), new n(13, GiftPluginType.TYPE_BLIND_BOX)});
        }
    }
}
