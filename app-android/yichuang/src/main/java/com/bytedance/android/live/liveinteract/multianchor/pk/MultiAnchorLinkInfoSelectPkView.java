package com.bytedance.android.live.liveinteract.multianchor.pk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorLinkInfoTopSelectSubView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorLinkInfoSelectPkView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001,B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u001bJ\u0006\u0010\u001c\u001a\u00020\tJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\u001eJ\u0006\u0010$\u001a\u00020\u001eJ\u0010\u0010%\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u0015J\u0006\u0010'\u001a\u00020\u001eJ \u0010(\u001a\u00020\u001e2\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u0013R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0017j\b\u0012\u0004\u0012\u00020\u0011`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0017j\b\u0012\u0004\u0012\u00020\u0011`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorLinkInfoSelectPkView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAnchorViews", "", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorLinkInfoTopSelectSubView;", "mAnchorsUserIdMap", "", "Landroid/view/View;", "", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mOnSelectedAnchorChangedListener", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorLinkInfoSelectPkView$OnSelectedAnchorChangedListener;", "mSelectedAnchorsUserId", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "mUnSelectedAnchorUserId", "getSelectedAnchorsId", "", "getShowingCount", "init", "", "onAnchorViewSelected", "view", "selected", "", "performSelectAll", "registerInnerViewListener", "setOnSelectedAnchorChangedListener", "listener", "unRegisterInnerViewListener", "update", "anchorLinkUserList", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "dataCenter", "OnSelectedAnchorChangedListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorLinkInfoSelectPkView extends FrameLayout {
    private final List<MultiAnchorLinkInfoTopSelectSubView> a;
    private final Map<View, String> b;
    private final HashSet<String> c;
    private final HashSet<String> d;
    private com.bytedance.ies.sdk.widgets.a e;
    private a f;
    private HashMap g;

    /* compiled from: MultiAnchorLinkInfoSelectPkView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorLinkInfoSelectPkView$OnSelectedAnchorChangedListener;", "", "onSelectedAnchorChanged", "", "anchorsUserId", "", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(List<String> list);
    }

    public View a(int i) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public MultiAnchorLinkInfoSelectPkView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.b = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        this.c = new HashSet<>();
        this.d = new HashSet<>();
        d();
    }

    private final void d() {
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_multi_anchor_link_info_select_pk, "layout", "ttlive_view_multi_anchor_link_info_select_pk"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        List<MultiAnchorLinkInfoTopSelectSubView> list = this.a;
        MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView = (MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.multi_anchor_1, "id", "multi_anchor_1")), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite");
        l.b(multiAnchorLinkInfoTopSelectSubView, "multi_anchor_1");
        list.add(multiAnchorLinkInfoTopSelectSubView);
        MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView2 = (MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.multi_anchor_2, "id", "multi_anchor_2")), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite");
        l.b(multiAnchorLinkInfoTopSelectSubView2, "multi_anchor_2");
        list.add(multiAnchorLinkInfoTopSelectSubView2);
        MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView3 = (MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.multi_anchor_3, "id", "multi_anchor_3")), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite");
        l.b(multiAnchorLinkInfoTopSelectSubView3, "multi_anchor_3");
        list.add(multiAnchorLinkInfoTopSelectSubView3);
        MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView4 = (MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.multi_anchor_4, "id", "multi_anchor_4")), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite");
        l.b(multiAnchorLinkInfoTopSelectSubView4, "multi_anchor_4");
        list.add(multiAnchorLinkInfoTopSelectSubView4);
        a();
    }

    public final void a() {
        Iterator<MultiAnchorLinkInfoTopSelectSubView> it = this.a.iterator();
        while (it.hasNext()) {
            ((MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite")).setOnSelectedListener((MultiAnchorLinkInfoTopSelectSubView.a) ZeusTransformUtils.preCheckCast(new b(), MultiAnchorLinkInfoTopSelectSubView.a.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorLinkInfoSelectPkView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "view", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorLinkInfoTopSelectSubView;", "kotlin.jvm.PlatformType", "selected", "", "onSelectedStatus"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements MultiAnchorLinkInfoTopSelectSubView.a {
        b() {
        }

        @Override // com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorLinkInfoTopSelectSubView.a
        public final void a(MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView, boolean z) {
            MultiAnchorLinkInfoSelectPkView multiAnchorLinkInfoSelectPkView = MultiAnchorLinkInfoSelectPkView.this;
            l.b(multiAnchorLinkInfoTopSelectSubView, "view");
            multiAnchorLinkInfoSelectPkView.a((View) ZeusTransformUtils.preCheckCast(multiAnchorLinkInfoTopSelectSubView, View.class, "com.byted.broadcast.lite"), z);
        }
    }

    public final void b() {
        Iterator<MultiAnchorLinkInfoTopSelectSubView> it = this.a.iterator();
        while (it.hasNext()) {
            ((MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite")).setOnSelectedListener(null);
        }
    }

    public final void setOnSelectedAnchorChangedListener(a aVar) {
        this.f = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public final void update(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list, com.bytedance.ies.sdk.widgets.a aVar) {
        User a2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "anchorLinkUserList");
        b();
        if (aVar == null) {
            l.a();
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        int size = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = 0;
                break;
            }
            Object obj = list2.get(i);
            if (obj == null) {
                l.a();
            }
            User a3 = ((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).a();
            l.b(a3, "anchorLinkUser.user");
            String id = a3.getId();
            l.b(room, "room");
            if (l.a(id, room.getOwnerUserId())) {
                break;
            } else {
                i++;
            }
        }
        if (!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Collections.swap(list2, 0, i);
        }
        this.e = aVar;
        this.b.clear();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj2 : iterable) {
            if (((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")) != null) {
                collection.add(obj2);
            }
        }
        List list3 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        int size2 = this.a.size();
        for (int i2 = 0; i2 < size2; i2++) {
            MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView = (MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(this.a.get(i2), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite");
            if (i2 >= list3.size()) {
                ay.a((View) ZeusTransformUtils.preCheckCast(multiAnchorLinkInfoTopSelectSubView, View.class, "com.byted.broadcast.lite"));
            } else {
                multiAnchorLinkInfoTopSelectSubView.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list3.get(i2), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), this.e);
                ay.c((View) ZeusTransformUtils.preCheckCast(multiAnchorLinkInfoTopSelectSubView, View.class, "com.byted.broadcast.lite"));
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list3.get(i2), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                if (eVar != null && (a2 = eVar.a()) != null) {
                    Map<View, String> map = this.b;
                    String id2 = a2.getId();
                    l.b(id2, "it.id");
                    map.put(multiAnchorLinkInfoTopSelectSubView, id2);
                    multiAnchorLinkInfoTopSelectSubView.setSelected(!this.d.contains(a2.getId()));
                    if (!this.d.contains(a2.getId()) && !this.c.contains(a2.getId())) {
                        this.c.add(a2.getId());
                    }
                }
            }
        }
        Iterator<String> it = this.c.iterator();
        l.b(it, "mSelectedAnchorsUserId.iterator()");
        while (it.hasNext()) {
            String next = it.next();
            l.b(next, "iterator.next()");
            if (!this.b.values().contains((String) ZeusTransformUtils.preCheckCast(next, String.class, "com.byted.broadcast.lite"))) {
                it.remove();
            }
        }
        a();
        a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a(s.l((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")));
        }
    }

    public final void c() {
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView = (MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(next, MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite");
            if (multiAnchorLinkInfoTopSelectSubView.getVisibility() == 0 && !multiAnchorLinkInfoTopSelectSubView.a()) {
                collection.add(next);
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(it2.next(), MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite")).setSelected(true);
        }
    }

    public final int getShowingCount() {
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (((MultiAnchorLinkInfoTopSelectSubView) ZeusTransformUtils.preCheckCast(obj, MultiAnchorLinkInfoTopSelectSubView.class, "com.byted.broadcast.lite")).getVisibility() == 0) {
                collection.add(obj);
            }
        }
        return ((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).size();
    }

    public final void a(View view, boolean z) {
        l.d(view, "view");
        if (this.b.containsKey(view)) {
            if (z) {
                String str = (String) ZeusTransformUtils.preCheckCast(this.b.get(view), String.class, "com.byted.broadcast.lite");
                if (str != null) {
                    this.c.add(str);
                    this.d.remove(str);
                }
            } else {
                String str2 = (String) ZeusTransformUtils.preCheckCast(this.b.get(view), String.class, "com.byted.broadcast.lite");
                if (str2 != null) {
                    this.c.remove(str2);
                    this.d.add(str2);
                }
            }
            a aVar = this.f;
            if (aVar != null) {
                aVar.a(s.l((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite")));
            }
        }
    }

    public final List<String> getSelectedAnchorsId() {
        return s.l((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite"));
    }
}
