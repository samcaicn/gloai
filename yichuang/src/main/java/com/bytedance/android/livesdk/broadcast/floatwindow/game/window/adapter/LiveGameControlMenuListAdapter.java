package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveGameControlMenuListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0002J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0015J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0016J\u0014\u0010 \u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013J\u000e\u0010!\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/LiveGameControlMenuListAdapter;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$Adapter;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuViewHolder;", "menuBtnClickListener", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/OnMenuBtnListener;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/OnMenuBtnListener;)V", "menuItemList", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/FloatWindowMenuItem;", "getMenuItemList", "()Ljava/util/List;", "menuItemList$delegate", "Lkotlin/Lazy;", "getItemCount", "", "getMenuListSize", "handleMenuList", "", "menuList", "", "insertOrRefreshMenuItem", "", "menuType", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuItemType;", "checked", "onBindViewHolder", "viewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refreshAllMenuList", "removeMenuItem", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGameControlMenuListAdapter extends LiveOuterRecyclerView.a<MenuViewHolder> {
    public static final a a = new a(null);
    private final g b;
    private final OnMenuBtnListener c;

    private final List<FloatWindowMenuItem> e() {
        return (List) ZeusTransformUtils.preCheckCast(this.b.a(), List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(t, FloatWindowMenuItem.class, "com.byted.broadcast.lite")).getA().getB()), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Integer.valueOf(((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(t2, FloatWindowMenuItem.class, "com.byted.broadcast.lite")).getA().getB()), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ void a(LiveOuterRecyclerView.v vVar, int i) {
        a((MenuViewHolder) ZeusTransformUtils.preCheckCast(vVar, MenuViewHolder.class, "com.byted.broadcast.lite"), i);
    }

    public /* synthetic */ LiveOuterRecyclerView.v b(ViewGroup viewGroup, int i) {
        return (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(a(viewGroup, i), LiveOuterRecyclerView.v.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/LiveGameControlMenuListAdapter$Companion;", "", "()V", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public LiveGameControlMenuListAdapter(OnMenuBtnListener onMenuBtnListener) {
        OnMenuBtnListener onMenuBtnListener2 = (OnMenuBtnListener) ZeusTransformUtils.wrapperContextForParams(onMenuBtnListener, OnMenuBtnListener.class, "com.byted.broadcast.lite");
        l.d(onMenuBtnListener2, "menuBtnClickListener");
        this.c = onMenuBtnListener2;
        this.b = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGameControlMenuListAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/FloatWindowMenuItem;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<List<FloatWindowMenuItem>> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<FloatWindowMenuItem> invoke() {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
    }

    public final void a(List<FloatWindowMenuItem> list) {
        List<FloatWindowMenuItem> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "menuList");
        b(list2);
        this.c.a();
        d();
    }

    private final void b(List<FloatWindowMenuItem> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (hashSet.add(((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(obj, FloatWindowMenuItem.class, "com.byted.broadcast.lite")).getA())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = (ArrayList) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"), ArrayList.class, "com.byted.broadcast.lite");
        List list3 = (List) ZeusTransformUtils.preCheckCast(arrayList2, List.class, "com.byted.broadcast.lite");
        if (list3.size() > 1) {
            s.a(list3, (Comparator) ZeusTransformUtils.preCheckCast(new b(), Comparator.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.core.b_.a.c("LiveGameControlMenuListAdapter", "refreshAllMenuList menuListSize=" + list2.size() + ", handledListSize=" + arrayList2.size());
        e().clear();
        e().addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList2, Collection.class, "com.byted.broadcast.lite"));
    }

    public final boolean a(MenuItemType menuItemType, boolean z) {
        l.d(menuItemType, "menuType");
        Iterator<FloatWindowMenuItem> it = e().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (l.a(((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(it.next(), FloatWindowMenuItem.class, "com.byted.broadcast.lite")).getA(), menuItemType)) {
                break;
            }
            i++;
        }
        com.bytedance.android.live.core.b_.a.c("LiveGameControlMenuListAdapter", "appendOrRefreshMenuItem findIndex=" + i + ", menuTyp=" + menuItemType + ", checkedStatus=" + z);
        if (i < 0) {
            e().add(new FloatWindowMenuItem(menuItemType, z));
            b(e());
            this.c.a(menuItemType, true);
            d();
        } else if (((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(e().get(i), FloatWindowMenuItem.class, "com.byted.broadcast.lite")).getB() != z) {
            ((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(e().get(i), FloatWindowMenuItem.class, "com.byted.broadcast.lite")).a(z);
            c(i);
        }
        return i < 0;
    }

    public final boolean a(MenuItemType menuItemType) {
        l.d(menuItemType, "menuType");
        Iterator<FloatWindowMenuItem> it = e().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (l.a(((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(it.next(), FloatWindowMenuItem.class, "com.byted.broadcast.lite")).getA(), menuItemType)) {
                break;
            }
            i++;
        }
        com.bytedance.android.live.core.b_.a.c("LiveGameControlMenuListAdapter", "removeMenuItem findIndex=" + i + ", menuTyp=" + menuItemType);
        if (i > 0) {
            e().remove(i);
            this.c.a(menuItemType, false);
            d(i);
        }
        return i > 0;
    }

    public final int a() {
        return e().size();
    }

    public MenuViewHolder a(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "parent");
        com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a aVar = new com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        int b2 = ay.b(56);
        aVar.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new LiveOuterRecyclerView.h(b2, b2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        return new MenuViewHolder(aVar);
    }

    public void a(MenuViewHolder menuViewHolder, int i) {
        l.d(menuViewHolder, "viewHolder");
        menuViewHolder.a((FloatWindowMenuItem) ZeusTransformUtils.preCheckCast(e().get(i), FloatWindowMenuItem.class, "com.byted.broadcast.lite"), this.c);
    }

    public int b() {
        return e().size();
    }
}
