package com.bytedance.android.live.liveinteract.multianchor.widgt;

import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.g.e;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkDataContext;
import com.bytedance.android.live.liveinteract.multianchor.pk.j;
import com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindowManger;
import com.bytedance.android.live.liveinteract.plantform.base.b;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: MultiPKLastResultWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016H\u0002J\u001e\u0010\u0017\u001a\u00020\u00132\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/widgt/MultiPKLastResultWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "multiPkDataContext", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "anchorLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "windowManager", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;", "(Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;)V", "anchorList", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "callback", "com/bytedance/android/live/liveinteract/multianchor/widgt/MultiPKLastResultWidget$callback$1", "Lcom/bytedance/android/live/liveinteract/multianchor/widgt/MultiPKLastResultWidget$callback$1;", "pkStateObserver", "Landroidx/lifecycle/Observer;", "", "showResultObserver", "", "isOnlineListChangedAfterPK", "currentList", "", "needShowLastBattleResult", "battleResult", "", "", "onCreate", "", "onDestroy", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiPKLastResultWidget extends RoomWidget {
    private List<e> a;
    private final Observer<Integer> b;
    private final a c;
    private final Observer<Boolean> d;
    private final MultiAnchorPkDataContext e;
    private final com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter f;
    private final MultiAnchorWindowManger g;

    /* compiled from: MultiPKLastResultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<Integer> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            List a;
            int a2 = j.a();
            if (num != null && num.intValue() == a2) {
                MultiPKLastResultWidget multiPKLastResultWidget = MultiPKLastResultWidget.this;
                if (MultiPKLastResultWidget.a(multiPKLastResultWidget, (Map) ZeusTransformUtils.preCheckCast(multiPKLastResultWidget.e.e().getValue(), Map.class, "com.byted.broadcast.lite"))) {
                    MultiPKLastResultWidget.this.e.g().a(true);
                    com.bytedance.android.live.core.b_.a.e(MultiAnchorPkDataContext.b.a(), "show last result from pkStateObserver");
                    MultiPKLastResultWidget.this.g.b(true);
                    MultiPKLastResultWidget.this.a.clear();
                    List list = MultiPKLastResultWidget.this.a;
                    com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = MultiPKLastResultWidget.this.f;
                    if (bVar == null || (a = bVar.f()) == null) {
                        a = s.a();
                    }
                    list.addAll((Collection) ZeusTransformUtils.preCheckCast(a, Collection.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
            com.bytedance.android.live.core.b_.a.e(MultiAnchorPkDataContext.b.a(), "hide last result from pkStateObserver");
            MultiPKLastResultWidget.this.e.g().a(false);
            MultiPKLastResultWidget.this.g.b(false);
        }
    }

    /* compiled from: MultiPKLastResultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<Boolean> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            List a;
            if (l.a(bool, true) && MultiPKLastResultWidget.this.e.a() == j.a()) {
                com.bytedance.android.live.core.b_.a.e(MultiAnchorPkDataContext.b.a(), "show last result from showResultObserver");
                MultiPKLastResultWidget.this.e.g().a(true);
                MultiPKLastResultWidget.this.g.b(true);
                MultiPKLastResultWidget.this.a.clear();
                List list = MultiPKLastResultWidget.this.a;
                com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = MultiPKLastResultWidget.this.f;
                if (bVar == null || (a = bVar.f()) == null) {
                    a = s.a();
                }
                list.addAll((Collection) ZeusTransformUtils.preCheckCast(a, Collection.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public static final /* synthetic */ boolean a(MultiPKLastResultWidget multiPKLastResultWidget, List list) {
        return multiPKLastResultWidget.a((List<? extends e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ boolean a(MultiPKLastResultWidget multiPKLastResultWidget, Map map) {
        return multiPKLastResultWidget.a((Map<String, Integer>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public MultiPKLastResultWidget(MultiAnchorPkDataContext multiAnchorPkDataContext, com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar, MultiAnchorWindowManger multiAnchorWindowManger) {
        l.d(multiAnchorPkDataContext, "multiPkDataContext");
        l.d(multiAnchorWindowManger, "windowManager");
        this.e = multiAnchorPkDataContext;
        this.f = bVar;
        this.g = multiAnchorWindowManger;
        this.a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.b = (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite");
        this.c = new a();
        this.d = (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite");
    }

    /* compiled from: MultiPKLastResultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/widgt/MultiPKLastResultWidget$callback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "onOnlineListChanged", "", "list", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends b.a {
        a() {
        }

        @Override // com.bytedance.android.live.liveinteract.plantform.a.b.a, com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
        public void a(List<e> list) {
            List<e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.a(list2);
            if (MultiPKLastResultWidget.a(MultiPKLastResultWidget.this, list2)) {
                com.bytedance.android.live.core.b_.a.e(MultiAnchorPkDataContext.b.a(), "hide last result from onlineListChanged");
                MultiPKLastResultWidget.this.e.g().a(false);
                MultiPKLastResultWidget.this.g.b(false);
            }
        }
    }

    public void onCreate() {
        q<Boolean> h;
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar;
        com.bytedance.ies.sdk.widgets.e b2;
        super.onCreate();
        com.bytedance.ies.sdk.widgets.e<Integer> b3 = this.e.b();
        if (b3 != null) {
            b3.observeForever(this.b);
        }
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.a((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this.c, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
        RoomContext roomContext = getDataContext();
        if (roomContext == null || (h = roomContext.h()) == null || ((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (bVar = this.f) == null || (b2 = bVar.b()) == null) {
            return;
        }
        b2.observeForever(this.d);
    }

    public void onDestroy() {
        com.bytedance.ies.sdk.widgets.e b2;
        super.onDestroy();
        com.bytedance.ies.sdk.widgets.e<Integer> b3 = this.e.b();
        if (b3 != null) {
            b3.removeObserver(this.b);
        }
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = this.f;
        if (bVar != null) {
            bVar.b((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this.c, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar2 = this.f;
        if (bVar2 == null || (b2 = bVar2.b()) == null) {
            return;
        }
        b2.removeObserver(this.d);
    }

    private final boolean a(Map<String, Integer> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        BattleSetting k = this.e.getK();
        return k != null && k.needShowLastResult() && map2 != null && (map2.isEmpty() ^ true);
    }

    private final boolean a(List<? extends e> list) {
        boolean z;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<e> list3 = this.a;
        if (list2 == null || list3.size() != list2.size()) {
            return true;
        }
        Iterator<e> it = list3.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, "com.byted.broadcast.lite");
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    User a2 = ((e) ZeusTransformUtils.preCheckCast(it2.next(), e.class, "com.byted.broadcast.lite")).a();
                    String id = a2 != null ? a2.getId() : null;
                    User a3 = eVar.a();
                    if (l.a(id, a3 != null ? a3.getId() : null)) {
                        break;
                    }
                }
            }
            z = true;
        } while (!z);
        return true;
    }
}
