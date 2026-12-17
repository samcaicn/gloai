package com.bytedance.android.livesdk.gift.platform.business.jsbridge;

import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.DismissGiftPanelMethod;
import com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.SaveGiftExtraDataToNativeMethod;
import com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.SendPropsMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: GiftJsBridgeMethodFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J$\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n0\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/jsbridge/GiftJsBridgeMethodFactory;", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "()V", "provideStatefulMethods", "", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "provideStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftJsBridgeMethodFactory extends com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory {
    public static final GiftJsBridgeMethodFactory a = new GiftJsBridgeMethodFactory();

    /* compiled from: GiftJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/gift/platform/business/jsbridge/methods/SendPropsMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements e.b {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ e provideMethod() {
            return (e) ZeusTransformUtils.preCheckCast(a(), e.class, "com.byted.broadcast.lite");
        }

        public final SendPropsMethod a() {
            return new SendPropsMethod();
        }
    }

    /* compiled from: GiftJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/gift/platform/business/jsbridge/methods/SendGiftMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements e.b {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ e provideMethod() {
            return (e) ZeusTransformUtils.preCheckCast(a(), e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.c();
        }
    }

    /* compiled from: GiftJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/gift/platform/business/jsbridge/methods/SaveGiftExtraDataToNativeMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements e.b {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ e provideMethod() {
            return (e) ZeusTransformUtils.preCheckCast(a(), e.class, "com.byted.broadcast.lite");
        }

        public final SaveGiftExtraDataToNativeMethod a() {
            return new SaveGiftExtraDataToNativeMethod();
        }
    }

    private GiftJsBridgeMethodFactory() {
    }

    public Map<String, e.b> c(d dVar) {
        l.d((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), "manager");
        return ak.a(new n[]{t.a("sendProps", a.a), t.a("sendGift", b.a), t.a("saveGiftExtraDataToNative", c.a)});
    }

    public Map<String, f<?, ?>> b(d dVar) {
        l.d((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), "manager");
        return ak.a(t.a("dismissGiftPanel", DismissGiftPanelMethod.a));
    }
}
