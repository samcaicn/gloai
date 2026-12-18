package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import android.util.Log;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.livesdk.d.mvvm.Property;
import com.bytedance.android.livesdk.d.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.en;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: NewToolbarDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0003ABCB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150 J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150 H\u0002J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150 J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150 H\u0002J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0002JB\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u00162\u0014\u0010(\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150 \u0018\u00010)2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010 H\u0002J,\u0010,\u001a\u00020\u00192\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u00162\u0006\u0010-\u001a\u00020.H\u0002J\u0018\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u00101\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u000204J \u00105\u001a\u00020\u00192\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016H\u0002J\u0018\u00107\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u00108\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u0015H\u0002J\u0010\u00109\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&J\u0016\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u00152\u0006\u0010<\u001a\u00020\u0015J \u0010=\u001a\u00020\u00192\u0016\u00106\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016H\u0002J\u0018\u0010>\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010?\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\u0010\u0010@\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0018\u0010\u0012\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\"\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager;", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "_actionEvent", "Lcom/bytedance/android/livesdk/arch/mvvm/PropertyOwner;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$AbsToolbarEvent;", "actionEvent", "Lcom/bytedance/android/livesdk/arch/mvvm/Property;", "getActionEvent", "()Lcom/bytedance/android/livesdk/arch/mvvm/Property;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isAnchor", "", "kotlin.jvm.PlatformType", "Ljava/lang/Boolean;", "isPortrait", "morePanelCommonSlotBtnList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/collections/ArrayList;", "toolbarDataList", "add2Toolbar", "", "toolbarButton", "addButtonOnce", "operate", "", "addToMorePanel", "getFoldButtons", "", "getMoreDataCopy", "getToolbarButtons", "getToolbarDataListCopy", "initList", "toolbarData", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveToolbarData;", "initToolbarData", "data", "Lcom/bytedance/live/datacontext/IConstantNullable;", "originData", "Lcom/bytedance/android/livesdkapi/depend/model/live/ToolbarComponentData;", "logDebugInfo", "s", "", "onButtonRemove", "model", "onButtonShouldAdded", "onMessage", "message", "Lcom/bytedance/android/livesdk/message/model/ToolBarControlMessage;", "onMorePanelDataInit", "dataList", "onPermissionGranted", "onPermissionRecycled", "onRoomEnter", "onSwitchSuccess", "from", "to", "onToolbarDataInit", "onUpdateComponent", "removeFromMorePanel", "removeFromToolbar", "AbsToolbarEvent", "ToolbarActionEvent", "ToolbarListActionEvent", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewToolbarDataManager {
    private Boolean a;
    private Boolean b;
    private ArrayList<NewToolbarModel> c;
    private ArrayList<NewToolbarModel> d;
    private final PropertyOwner<a> e;
    private final Property<a> f;
    private final com.bytedance.ies.sdk.widgets.a g;

    public NewToolbarDataManager(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        this.g = aVar;
        this.a = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        this.b = (Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite");
        this.d = new ArrayList<>();
        Integer num = null;
        PropertyOwner<a> propertyOwner = new PropertyOwner<>(new a(0, num, 2, num), null, 2, null);
        this.e = propertyOwner;
        this.f = propertyOwner.b();
    }

    public final Property<a> a() {
        return this.f;
    }

    public final void a(LiveToolbarData liveToolbarData) {
        if (liveToolbarData == null) {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "enter room toolbar null");
        } else {
            b(liveToolbarData);
        }
    }

    public final void a(en enVar) {
        l.d(enVar, "message");
        NewToolbarModel a2 = i.a(enVar);
        int i = enVar.b;
        if (i == 1) {
            d(a2, enVar.c);
            return;
        }
        if (i == 2) {
            c(a2, enVar.c);
            return;
        }
        if (i == 3) {
            b(a2, enVar.c);
        } else if (i == 4) {
            e(a2);
        } else {
            if (i != 5) {
                return;
            }
            a(a2, enVar.c);
        }
    }

    private final void b(LiveToolbarData liveToolbarData) {
        RoomContext a2 = RoomContext.a.a(RoomContext.b, this.g, 0L, 2, null);
        ArrayList<NewToolbarModel> a3 = a(a2 != null ? a2.F() : null, liveToolbarData.toolbarDataList);
        if (a3 != null) {
            a(a3);
        }
        RoomContext a4 = RoomContext.a.a(RoomContext.b, this.g, 0L, 2, null);
        ArrayList<NewToolbarModel> a5 = a(a4 != null ? a4.G() : null, liveToolbarData.morePanelDataList);
        if (a5 != null) {
            b(a5);
        }
    }

    private final void a(ArrayList<NewToolbarModel> arrayList) {
        this.c = arrayList;
        a(arrayList, "toolbar");
        this.e.a(new c(b(), 100, null, 4, null));
    }

    private final void b(ArrayList<NewToolbarModel> arrayList) {
        this.d = arrayList;
        a(arrayList, "more_panel");
        this.e.a(new c(c(), ComponentOperate.InitMorePanelData, null, 4, null));
    }

    private final void a(ArrayList<NewToolbarModel> arrayList, String str) {
        if (arrayList != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                NewToolbarModel newToolbarModel = (NewToolbarModel) ZeusTransformUtils.preCheckCast(it.next(), NewToolbarModel.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "Enter room data:" + str + ' ' + newToolbarModel + " - extra: " + newToolbarModel.getE());
            }
        }
    }

    private final ArrayList<NewToolbarModel> a(r<List<NewToolbarModel>> rVar, List<? extends ToolbarComponentData> list) {
        r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((rVar2 != null ? (List) ZeusTransformUtils.preCheckCast(rVar2.c(), List.class, "com.byted.broadcast.lite") : null) == null) {
            ArrayList<NewToolbarModel> arrayList = new ArrayList<>();
            if (rVar2 != null) {
                rVar2.a((Function0) ZeusTransformUtils.preCheckCast(new d(list2, arrayList), Function0.class, "com.byted.broadcast.lite"));
            }
            return arrayList;
        }
        List list3 = rVar2 != null ? (List) ZeusTransformUtils.preCheckCast(rVar2.c(), List.class, "com.byted.broadcast.lite") : null;
        return (ArrayList) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(list3, ArrayList.class) ? list3 : null, ArrayList.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewToolbarDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lkotlin/collections/ArrayList;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function0<ArrayList<NewToolbarModel>> {
        final /* synthetic */ List a;
        final /* synthetic */ ArrayList b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List list, ArrayList arrayList) {
            super(0);
            this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.b = arrayList;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<NewToolbarModel> invoke() {
            List list = this.a;
            if (list != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    collection.add(i.a((ToolbarComponentData) ZeusTransformUtils.preCheckCast(it.next(), ToolbarComponentData.class, "com.byted.broadcast.lite"), false));
                }
                this.b.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
            }
            return this.b;
        }
    }

    private final List<NewToolbarModel> b() {
        ArrayList<NewToolbarModel> arrayList = this.c;
        if (arrayList == null) {
            return s.a();
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            NewToolbarModel newToolbarModel = (NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite");
            Boolean bool = this.b;
            l.b(bool, "isPortrait");
            boolean z = true;
            if ((!bool.booleanValue() || (newToolbarModel.getH() != 3 && newToolbarModel.getH() != 1)) && (this.b.booleanValue() || (newToolbarModel.getH() != 3 && newToolbarModel.getH() != 2))) {
                z = false;
            }
            if (z) {
                collection.add(obj);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    private final List<NewToolbarModel> c() {
        ArrayList arrayList = new ArrayList();
        ArrayList<NewToolbarModel> arrayList2 = this.d;
        if (arrayList2 != null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                NewToolbarModel newToolbarModel = (NewToolbarModel) ZeusTransformUtils.preCheckCast(obj, NewToolbarModel.class, "com.byted.broadcast.lite");
                Boolean bool = this.b;
                l.b(bool, "isPortrait");
                boolean z = true;
                if ((!bool.booleanValue() || (newToolbarModel.getH() != 3 && newToolbarModel.getH() != 1)) && (this.b.booleanValue() || (newToolbarModel.getH() != 3 && newToolbarModel.getH() != 2))) {
                    z = false;
                }
                if (z) {
                    collection.add(obj);
                }
            }
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    public final void a(NewToolbarModel newToolbarModel) {
        l.d(newToolbarModel, "toolbarButton");
        ArrayList<NewToolbarModel> arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(newToolbarModel);
        }
        ArrayList<NewToolbarModel> arrayList2 = this.c;
        if (arrayList2 != null) {
            arrayList2.add(newToolbarModel);
        }
    }

    private final void b(NewToolbarModel newToolbarModel) {
        ArrayList<NewToolbarModel> arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(newToolbarModel);
        }
    }

    private final void c(NewToolbarModel newToolbarModel) {
        ArrayList<NewToolbarModel> arrayList = this.d;
        if (arrayList != null) {
            arrayList.remove(newToolbarModel);
        }
    }

    private final void d(NewToolbarModel newToolbarModel) {
        ArrayList<NewToolbarModel> arrayList = this.d;
        if (arrayList != null) {
            arrayList.remove(newToolbarModel);
        }
        ArrayList<NewToolbarModel> arrayList2 = this.d;
        if (arrayList2 != null) {
            arrayList2.add(newToolbarModel);
        }
        Log.i("Toolbar", "addToMorePanel:" + this.d);
    }

    private final void a(NewToolbarModel newToolbarModel, int i) {
        this.e.a(new b(newToolbarModel, 5, Integer.valueOf(i)));
    }

    private final void e(NewToolbarModel newToolbarModel) {
        ToolbarComponentCheckManager.a.a(newToolbarModel);
        b(newToolbarModel);
        c(newToolbarModel);
        this.e.a(new b(newToolbarModel, 4, null, 4, null));
    }

    private final void b(NewToolbarModel newToolbarModel, int i) {
        e(newToolbarModel, i);
    }

    private final void c(NewToolbarModel newToolbarModel, int i) {
        int i2;
        com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "onButtonRemove - " + newToolbarModel);
        ToolbarComponentCheckManager.a.a(newToolbarModel);
        if (1 == i) {
            b(newToolbarModel);
            d(newToolbarModel);
            i2 = 2;
        } else {
            b(newToolbarModel);
            i2 = 3;
        }
        this.e.a(new b(newToolbarModel, newToolbarModel, i2, null, 8, null));
    }

    private final void d(NewToolbarModel newToolbarModel, int i) {
        e(newToolbarModel, i);
    }

    private final void e(NewToolbarModel newToolbarModel, int i) {
        int i2;
        int i3;
        if (!ToolbarDynamicConfig.a()) {
            if (1 == i) {
                b(newToolbarModel);
                d(newToolbarModel);
                i2 = 2;
            } else {
                c(newToolbarModel);
                a(newToolbarModel);
                i2 = 1;
            }
            this.e.a(new b(newToolbarModel, i2, null, 4, null));
            return;
        }
        if (i == 0) {
            c(newToolbarModel);
            a(newToolbarModel);
            i3 = 1;
        } else if (i != 1) {
            i3 = 0;
        } else {
            b(newToolbarModel);
            d(newToolbarModel);
            i3 = 2;
        }
        if (i3 == 0) {
            com.bytedance.android.live.core.b_.a.c("NewToolbarLog", "add button op_type not support: " + i);
            return;
        }
        this.e.a(new b(newToolbarModel, i3, null, 4, null));
    }

    /* compiled from: NewToolbarDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$AbsToolbarEvent;", "", "action", "", "operate", "(ILjava/lang/Integer;)V", "getAction", "()I", "getOperate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private final int a;
        private final Integer b;

        public a(int i, Integer num) {
            this.a = i;
            this.b = num;
        }

        /* renamed from: a, reason: from getter */
        public final int getA() {
            return this.a;
        }

        public /* synthetic */ a(int i, Integer num, int i2, kotlin.jvm.internal.g gVar) {
            this(i, (i2 & 2) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num);
        }

        /* renamed from: b, reason: from getter */
        public final Integer getB() {
            return this.b;
        }
    }

    /* compiled from: NewToolbarDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007B+\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$ToolbarActionEvent;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$AbsToolbarEvent;", "data", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "action", "", "operate", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;ILjava/lang/Integer;)V", "from", "to", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;ILjava/lang/Integer;)V", "getFrom", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "getTo", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends a {
        private final NewToolbarModel a;
        private final NewToolbarModel b;

        /* renamed from: c, reason: from getter */
        public final NewToolbarModel getA() {
            return this.a;
        }

        /* renamed from: d, reason: from getter */
        public final NewToolbarModel getB() {
            return this.b;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(NewToolbarModel newToolbarModel, NewToolbarModel newToolbarModel2, int i, Integer num) {
            super(i, num);
            l.d(newToolbarModel2, "to");
            this.a = newToolbarModel;
            this.b = newToolbarModel2;
        }

        public /* synthetic */ b(NewToolbarModel newToolbarModel, NewToolbarModel newToolbarModel2, int i, Integer num, int i2, kotlin.jvm.internal.g gVar) {
            this(newToolbarModel, newToolbarModel2, i, (i2 & 8) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num);
        }

        public /* synthetic */ b(NewToolbarModel newToolbarModel, int i, Integer num, int i2, kotlin.jvm.internal.g gVar) {
            this(newToolbarModel, i, (i2 & 4) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(NewToolbarModel newToolbarModel, int i, Integer num) {
            this(null, newToolbarModel, i, num);
            l.d(newToolbarModel, "data");
        }
    }

    /* compiled from: NewToolbarDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$ToolbarListActionEvent;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarDataManager$AbsToolbarEvent;", "list", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "action", "", "operate", "(Ljava/util/List;ILjava/lang/Integer;)V", "getList", "()Ljava/util/List;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends a {
        private final List<NewToolbarModel> a;

        public final List<NewToolbarModel> c() {
            return this.a;
        }

        public /* synthetic */ c(List list, int i, Integer num, int i2, kotlin.jvm.internal.g gVar) {
            this((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), i, (i2 & 4) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<NewToolbarModel> list, int i, Integer num) {
            super(i, num);
            List<NewToolbarModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "list");
            this.a = list2;
        }
    }
}
