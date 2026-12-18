package com.bytedance.android.livesdk.gift.util;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.model.GiftTip;
import com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService;
import com.bytedance.android.livesdk.gift.platform.business.config.DefaultConfigFactory;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.GiftStructInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IEventMember;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftContextUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a2\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\u0014\u0010\u0017\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0019\u001a\u0016\u0010\u001a\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c\u001a\u000e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 \"\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006!"}, d2 = {"giftContext", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext;", "getGiftContext", "()Lcom/bytedance/android/livesdk/gift/platform/core/GiftContext;", "getGiftConfigStore", "Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigStore;", "getGiftIdMapInfo", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftStructInfo;", "giftId", "", "getGiftInternalService", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftInternalService;", "observeStateByTag", "", "tag", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "needSendCurrentState", "", "postGiftStructChangeEvent", "list", "", "putIntoGiftIdMapInfo", "giftTip", "Lcom/bytedance/android/livesdk/gift/model/GiftTip;", "removeObservers", "sendAction", "event", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$Event;", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a {
    public static final void a(String str, LifecycleOwner lifecycleOwner, Observer<GiftStateMachineConfig.g> observer) {
        a(str, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"), false, 8, null);
    }

    public static final void a(GiftStateMachineConfig.b bVar) {
        GiftContext a;
        t<GiftStateMachineConfig.b> b;
        l.d(bVar, "event");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_ENABLE_NEW_GIFT_STATE_MACHINE;
        l.b(settingKey, "LiveConfigSettingKeys.LI…LE_NEW_GIFT_STATE_MACHINE");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…_GIFT_STATE_MACHINE.value");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (a = a()) == null || (b = a.b()) == null) {
            return;
        }
        b.a(bVar);
    }

    public static /* synthetic */ void a(String str, LifecycleOwner lifecycleOwner, Observer observer, boolean z, int i, Object obj) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if ((i & 8) != 0) {
            z = true;
        }
        a(str, lifecycleOwner2, observer2, z);
    }

    public static final void a(String str, LifecycleOwner lifecycleOwner, Observer<GiftStateMachineConfig.g> observer, boolean z) {
        q<Map<String, AbsGiftViewModelNew>> c;
        Map map;
        AbsGiftViewModelNew absGiftViewModelNew;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        Observer<GiftStateMachineConfig.g> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        l.d(str, "tag");
        l.d(observer2, "observer");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_ENABLE_NEW_GIFT_STATE_MACHINE;
        l.b(settingKey, "LiveConfigSettingKeys.LI…LE_NEW_GIFT_STATE_MACHINE");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…_GIFT_STATE_MACHINE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            GiftContext a = a();
            GiftStateMachineConfig.g a2 = (a == null || (c = a.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c.c(), Map.class, "com.byted.broadcast.lite")) == null || (absGiftViewModelNew = (AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(map.get(str), AbsGiftViewModelNew.class, "com.byted.broadcast.lite")) == null) ? null : absGiftViewModelNew.a(lifecycleOwner2, observer2);
            if (z) {
                observer2.onChanged(a2);
            }
        }
    }

    public static final void a(LifecycleOwner lifecycleOwner) {
        q<Map<String, AbsGiftViewModelNew>> c;
        Map map;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(lifecycleOwner2, "owner");
        GiftContext a = a();
        if (a == null || (c = a.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c.c(), Map.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), AbsGiftViewModelNew.class, "com.byted.broadcast.lite")).a(lifecycleOwner2);
        }
    }

    public static final IGiftInternalService b() {
        q<IGiftInternalService> a;
        GiftContext a2 = a();
        if (a2 == null || (a = a2.a()) == null) {
            return null;
        }
        return (IGiftInternalService) ZeusTransformUtils.preCheckCast(a.c(), IGiftInternalService.class, "com.byted.broadcast.lite");
    }

    public static final GiftConfigStore c() {
        q<GiftConfigStore> f;
        GiftConfigStore giftConfigStore;
        GiftContext a = a();
        return (a == null || (f = a.f()) == null || (giftConfigStore = (GiftConfigStore) ZeusTransformUtils.preCheckCast(glide.c(), GiftConfigStore.class, "com.byted.broadcast.lite")) == null) ? new DefaultConfigFactory().a() : giftConfigStore;
    }

    public static final GiftStructInfo a(long j) {
        q<Map<Long, GiftStructInfo>> m;
        Map map;
        GiftStructInfo giftStructInfo;
        GiftContext a = a();
        return (a == null || (m = a.m()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(m.c(), Map.class, "com.byted.broadcast.lite")) == null || (giftStructInfo = (GiftStructInfo) ZeusTransformUtils.preCheckCast(map.get(Long.valueOf(j)), GiftStructInfo.class, "com.byted.broadcast.lite")) == null) ? new GiftStructInfo(null, 1, null) : giftStructInfo;
    }

    public static final void a(long j, GiftTip giftTip) {
        q<Map<Long, GiftStructInfo>> m;
        Map map;
        l.d(giftTip, "giftTip");
        GiftContext a = a();
        if (a == null || (m = a.m()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(m.c(), Map.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
    }

    public static final void a(List<Long> list) {
        t<List<Long>> n;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "list");
        GiftContext a = a();
        if (a == null || (n = a.n()) == null) {
            return;
        }
        n.a(list2);
    }

    public static final GiftContext a() {
        g a = j.a("IGiftInternalService");
        if (!ZeusTransformUtils.instanceOf(a, GiftContext.class)) {
            a = null;
        }
        return (GiftContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((GiftContext) ZeusTransformUtils.preCheckCast(a, GiftContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), GiftContext.class, "com.byted.broadcast.lite");
    }
}
