package com.bytedance.android.livesdk.gift.util;

import android.util.LongSparseArray;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.e;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftComboViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftDialogViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftExtraViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftListViewModelNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftTabViewModelNew;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: StateMachineDataHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00010\u0001\u001a\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001\u001a\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u001a\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u001a\u0006\u0010\u0006\u001a\u00020\u0007\u001a\b\u0010\b\u001a\u0004\u0018\u00010\t\u001a\u0006\u0010\n\u001a\u00020\u0007\u001a\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u001a\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u001a\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002\u001a\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002\u001a\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0001\u001a\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0018\u001a\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002\u001a\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002\u001a\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0001\u001a\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002\u001a\u000e\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007\u001a\u0018\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u0006\u0010#\u001a\u00020\u0007\u001a\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070&0%\u001a\b\u0010'\u001a\u0004\u0018\u00010(\u001a\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,\u001a\u0014\u0010-\u001a\u00020*2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u0001¨\u0006/"}, d2 = {"getAllPages", "", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "getCurrentPage", "getCurrentPanel", "getCurrentSendPanel", "getCurrentTab", "", "getCurrentTabPage", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "getCurrentTabPosition", "getDialogStateType", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$DialogState;", "getExtrasMap", "", "", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "getGiftComboViewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftComboViewModelNew;", "getGiftDialogViewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftDialogViewModelNew;", "getGiftDisplayList", "getGiftExtraInfoById", "giftId", "", "getGiftExtraViewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftExtraViewModel;", "getGiftListViewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftListViewModelNew;", "getGiftPageList", "getGiftTabViewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftTabViewModelNew;", "getOrderRuleByType", "pageType", "getPageByType", "type", "getPositionMap", "", "Landroid/util/LongSparseArray;", "getToUser", "Lcom/bytedance/android/live/base/model/user/User;", "setSendGiftCallback", "", "sendGiftCallBack", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;", "syncGiftExtra", "giftIds", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class f {
    private static final GiftTabViewModelNew n() {
        q<Map<String, AbsGiftViewModelNew>> c;
        Map map;
        GiftContext a = a.a();
        AbsGiftViewModelNew absGiftViewModelNew = (a == null || (c = a.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c.c(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(map.get("GiftTabViewModel"), AbsGiftViewModelNew.class, "com.byted.broadcast.lite");
        return (GiftTabViewModelNew) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(absGiftViewModelNew, GiftTabViewModelNew.class) ? absGiftViewModelNew : null, GiftTabViewModelNew.class, "com.byted.broadcast.lite");
    }

    private static final GiftListViewModelNew o() {
        q<Map<String, AbsGiftViewModelNew>> c;
        Map map;
        GiftContext a = a.a();
        AbsGiftViewModelNew absGiftViewModelNew = (a == null || (c = a.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c.c(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(map.get("GiftListViewModel"), AbsGiftViewModelNew.class, "com.byted.broadcast.lite");
        return (GiftListViewModelNew) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(absGiftViewModelNew, GiftListViewModelNew.class) ? absGiftViewModelNew : null, GiftListViewModelNew.class, "com.byted.broadcast.lite");
    }

    private static final GiftDialogViewModelNew p() {
        q<Map<String, AbsGiftViewModelNew>> c;
        Map map;
        GiftContext a = a.a();
        AbsGiftViewModelNew absGiftViewModelNew = (a == null || (c = a.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c.c(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(map.get("GifDialogViewModel"), AbsGiftViewModelNew.class, "com.byted.broadcast.lite");
        return (GiftDialogViewModelNew) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(absGiftViewModelNew, GiftDialogViewModelNew.class) ? absGiftViewModelNew : null, GiftDialogViewModelNew.class, "com.byted.broadcast.lite");
    }

    private static final GiftComboViewModelNew q() {
        q<Map<String, AbsGiftViewModelNew>> c;
        Map map;
        GiftContext a = a.a();
        AbsGiftViewModelNew absGiftViewModelNew = (a == null || (c = a.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c.c(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(map.get("GiftComboViewModel"), AbsGiftViewModelNew.class, "com.byted.broadcast.lite");
        return (GiftComboViewModelNew) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(absGiftViewModelNew, GiftComboViewModelNew.class) ? absGiftViewModelNew : null, GiftComboViewModelNew.class, "com.byted.broadcast.lite");
    }

    private static final GiftExtraViewModel r() {
        q<Map<String, AbsGiftViewModelNew>> c;
        Map map;
        GiftContext a = a.a();
        AbsGiftViewModelNew absGiftViewModelNew = (a == null || (c = a.c()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(c.c(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (AbsGiftViewModelNew) ZeusTransformUtils.preCheckCast(map.get("GiftExtraViewModel"), AbsGiftViewModelNew.class, "com.byted.broadcast.lite");
        return (GiftExtraViewModel) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(absGiftViewModelNew, GiftExtraViewModel.class) ? absGiftViewModelNew : null, GiftExtraViewModel.class, "com.byted.broadcast.lite");
    }

    public static final Map<String, GiftExtraInfo> a() {
        GiftExtraViewModel r = r();
        if (r != null) {
            return r.e();
        }
        return null;
    }

    public static final void a(List<Long> list) {
        List<Long> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "giftIds");
        GiftExtraViewModel r = r();
        if (r != null) {
            r.a(list2);
        }
    }

    public static final void a(a.InterfaceC0117a interfaceC0117a) {
        a.InterfaceC0117a interfaceC0117a2 = (a.InterfaceC0117a) ZeusTransformUtils.wrapperContextForParams(interfaceC0117a, a.InterfaceC0117a.class, "com.byted.broadcast.lite");
        l.d(interfaceC0117a2, "sendGiftCallBack");
        GiftComboViewModelNew q = q();
        if (q != null) {
            q.a(interfaceC0117a2);
        }
    }

    public static final GiftStateMachineConfig.a b() {
        GiftDialogViewModelNew p = p();
        if (p != null) {
            return p.h();
        }
        return null;
    }

    public static final int c() {
        GiftTabViewModelNew n = n();
        if (n != null) {
            return n.e();
        }
        return 1;
    }

    public static final b<?> d() {
        GiftDialogViewModelNew p = p();
        if (p != null) {
            return p.f();
        }
        return null;
    }

    public static final List<b<?>> e() {
        GiftListViewModelNew o = o();
        if (o != null) {
            return o.a(c());
        }
        return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public static final User f() {
        GiftListViewModelNew o = o();
        if (o != null) {
            return o.getJ().f();
        }
        return null;
    }

    public static final List<GiftPage> g() {
        GiftListViewModelNew o = o();
        if (o != null) {
            return o.f();
        }
        return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public static final GiftPage h() {
        Iterator<GiftPage> it = g().iterator();
        while (it.hasNext()) {
            GiftPage giftPage = (GiftPage) ZeusTransformUtils.preCheckCast(it.next(), GiftPage.class, "com.byted.broadcast.lite");
            if (giftPage.pageType == c()) {
                return giftPage;
            }
        }
        return null;
    }

    public static final Map<GiftPage, LongSparseArray<Integer>> i() {
        GiftListViewModelNew o = o();
        if (o != null) {
            return o.d();
        }
        return (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
    }

    public static final GiftExtraInfo a(long j) {
        GiftExtraViewModel r = r();
        if (r != null) {
            return r.a(j);
        }
        return null;
    }

    public static final b<?> j() {
        GiftDialogViewModelNew p = p();
        if (p != null) {
            return p.i();
        }
        return null;
    }

    public static final List<b<?>> a(int i) {
        GiftListViewModelNew o = o();
        if (o != null) {
            return o.a(i);
        }
        return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public static final List<GiftPage> k() {
        GiftListViewModelNew o = o();
        if (o != null) {
            return o.g();
        }
        return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public static final List<List<b<?>>> l() {
        GiftStateMachineConfig.e h;
        List<g> b;
        GiftStateMachineConfig.e h2;
        List<List<b<?>>> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        GiftListViewModelNew o = o();
        if (o != null && (h2 = o.h()) != null) {
            List d = s.d((Collection) ZeusTransformUtils.preCheckCast(h2.e(), Collection.class, "com.byted.broadcast.lite"));
            if (d.size() > 0) {
                d.set(0, a(1));
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                List list2 = (List) ZeusTransformUtils.preCheckCast(it.next(), List.class, "com.byted.broadcast.lite");
                List<b<?>> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    list3.add((b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, "com.byted.broadcast.lite"));
                }
                if (list2.isEmpty()) {
                    list3.add(new e());
                }
                while (list3.size() % 8 != 0) {
                    list3.add(new e());
                }
                list.add(list3);
            }
        }
        GiftListViewModelNew o2 = o();
        if (o2 != null && (h = o2.h()) != null && (b = h.b()) != null) {
            List<b<?>> list4 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it3.hasNext()) {
                list4.add((g) ZeusTransformUtils.preCheckCast(it3.next(), g.class, "com.byted.broadcast.lite"));
            }
            list.add(list4);
        }
        return list;
    }

    public static final int b(int i) {
        GiftTabViewModelNew n = n();
        if (n != null) {
            return n.a(i);
        }
        return 0;
    }

    public static final int m() {
        List<GiftPage> k = k();
        int size = ((Collection) ZeusTransformUtils.preCheckCast(k, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            if (((GiftPage) ZeusTransformUtils.preCheckCast(k.get(i), GiftPage.class, "com.byted.broadcast.lite")).pageType == c()) {
                return i;
            }
        }
        return 0;
    }
}
