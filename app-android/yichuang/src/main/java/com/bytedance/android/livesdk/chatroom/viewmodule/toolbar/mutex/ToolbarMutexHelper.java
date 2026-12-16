package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.mutex;

import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.utils.LiveRoomFollowMoveDownUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.mutex.ToolbarSlot;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ai;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.ranges.RangesKt;

/* compiled from: ToolbarMutexHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001aJ\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001a2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001dJ\b\u0010\u001e\u001a\u00020\u0016H\u0002J\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarMutexHelper;", "", "toolbarContainer", "Landroid/view/ViewGroup;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/view/ViewGroup;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "showingButtons", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot;", "getShowingButtons$liveroom_api_release", "()Ljava/util/Map;", "toolbarConstraints", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarConstraints;", "wouldLikeVisibleButtons", "getWouldLikeVisibleButtons$liveroom_api_release", "currentVisibleSlots", "", "dismiss", "", "hideId", "", "getMaxSlots", "getShowingsString", "getSortedShowingButtons", "Ljava/util/ArrayList;", "getSortedShowingButtonsV2", "viewMap", "", "getWouldShowString", "show", "showId", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarMutexHelper {
    private ToolbarConstraints a;
    private final Map<ExtendedToolbarButton, ToolbarSlot> b;
    private final Map<ExtendedToolbarButton, ToolbarSlot> c;
    private ViewGroup d;
    private com.bytedance.ies.sdk.widgets.a e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMutexHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "id", "", "invoke", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarMutexHelper$show$3$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function1<String, Boolean> {
        final /* synthetic */ ToolbarSlot.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ToolbarSlot.a aVar) {
            super(1);
            this.a = aVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(String str) {
            l.d(str, "id");
            return l.a(str, this.a.getD());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMutexHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "id", "", "invoke", "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarMutexHelper$show$slotCandidates$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function1<String, Boolean> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.a = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(String str) {
            l.d(str, "id");
            return l.a(str, this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMutexHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends m implements Function1<String, Boolean> {
        public static final d a = new d();

        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(String str) {
            l.d(str, "it");
            return al.a().a(ToolbarButton.fromName(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarMutexHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "id", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends m implements Function1<String, Boolean> {
        public static final e a = new e();

        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(String str) {
            l.d(str, "id");
            return al.a().a(ToolbarButton.fromName(str));
        }
    }

    public ToolbarMutexHelper(ViewGroup viewGroup, com.bytedance.ies.sdk.widgets.a aVar) {
        int i;
        String str;
        l.d(viewGroup, "toolbarContainer");
        l.d(aVar, "dataCenter");
        this.d = viewGroup;
        this.e = aVar;
        this.b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.c = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.core.utils.l.b(this.e, false, 1, (Object) null)) {
            i = R.raw.constaints_broadcast;
            str = "constaints_broadcast";
        } else {
            i = R.raw.constaints_audience;
            str = "constaints_audience";
        }
        this.a = ToolbarConstraints.a.a(ZeusTransformUtils.mapRes(i, "raw", str));
    }

    public final void a(String str) {
        Object obj;
        boolean z;
        Object next;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        l.d(str, "showId");
        ToolbarButton fromName = ToolbarButton.fromName(str);
        if (fromName == null || al.a().a(fromName)) {
            return;
        }
        List<ToolbarSlot> a2 = this.a.a();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ToolbarSlot.a a3 = ((ToolbarSlot) ZeusTransformUtils.preCheckCast(it.next(), ToolbarSlot.class, "com.byted.broadcast.lite")).a((Function1<? super String, Boolean>) ZeusTransformUtils.preCheckCast(new c(str), Function1.class, "com.byted.broadcast.lite"));
            if (a3 != null) {
                collection.add(a3);
            }
        }
        List list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (!((ToolbarSlot.a) ZeusTransformUtils.preCheckCast(obj, ToolbarSlot.a.class, "com.byted.broadcast.lite")).getA().getD()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        ToolbarSlot.a aVar = (ToolbarSlot.a) ZeusTransformUtils.preCheckCast(obj, ToolbarSlot.a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            aVar = (ToolbarSlot.a) ZeusTransformUtils.preCheckCast(s.h(list), ToolbarSlot.a.class, "com.byted.broadcast.lite");
        }
        if (aVar != null) {
            Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(iterable2, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable2, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                Iterator it3 = iterable2.iterator();
                while (it3.hasNext()) {
                    if (!((ToolbarSlot.a) ZeusTransformUtils.preCheckCast(it3.next(), ToolbarSlot.a.class, "com.byted.broadcast.lite")).getA().getD()) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                al.b().a(fromName.extended(), 0);
                return;
            }
            if ((a(this.e) > b()) && aVar.getA().a((Function1<? super String, Boolean>) ZeusTransformUtils.preCheckCast(d.a, Function1.class, "com.byted.broadcast.lite")) == null) {
                al.a().a(fromName.extended(), 0);
                return;
            }
            ToolbarSlot.a a4 = aVar.getA().a((Function1<? super String, Boolean>) ZeusTransformUtils.preCheckCast(e.a, Function1.class, "com.byted.broadcast.lite"));
            if ((a4 != null ? a4.getB() : Integer.MAX_VALUE) < aVar.getB()) {
                return;
            }
            if (a4 != null) {
                ToolbarButton fromName2 = ToolbarButton.fromName(a4.getD());
                if (fromName2 != null) {
                    l.b(fromName2, "ToolbarButton.fromName(old.id) ?: return@let");
                    al.a().a(fromName2.extended(), 8);
                    Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(this.a.a(), Iterable.class, "com.byted.broadcast.lite");
                    Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                    Iterator it4 = iterable3.iterator();
                    while (it4.hasNext()) {
                        ToolbarSlot toolbarSlot = (ToolbarSlot) ZeusTransformUtils.preCheckCast(it4.next(), ToolbarSlot.class, "com.byted.broadcast.lite");
                        ToolbarSlot.a a5 = !toolbarSlot.getD() ? null : toolbarSlot.a((Function1<? super String, Boolean>) ZeusTransformUtils.preCheckCast(new a(a4), Function1.class, "com.byted.broadcast.lite"));
                        if (a5 != null) {
                            collection2.add(a5);
                        }
                    }
                    List list2 = (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
                    if ((((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true ? list2 : null) != null) {
                        al.b().a(fromName2.extended(), 0);
                        ab abVar = ab.a;
                    }
                }
                ab abVar2 = ab.a;
            } else {
                ak a6 = al.a();
                l.b(a6, "ToolbarManagerProvider.unfolded()");
                Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                if (it5.hasNext()) {
                    next = it5.next();
                    if (it5.hasNext()) {
                        ToolbarSlot toolbarSlot2 = (ToolbarSlot) ZeusTransformUtils.preCheckCast(next, ToolbarSlot.class, "com.byted.broadcast.lite");
                        Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(toolbarSlot2.a(), Iterable.class, "com.byted.broadcast.lite");
                        if (!ZeusTransformUtils.instanceOf(iterable4, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable4, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                            Iterator it6 = iterable4.iterator();
                            while (it6.hasNext()) {
                                Iterable iterable5 = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(it6.next(), List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite");
                                if (!ZeusTransformUtils.instanceOf(iterable5, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable5, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                                    Iterator it7 = iterable5.iterator();
                                    while (it7.hasNext()) {
                                        if (a6.a(ToolbarButton.fromName((String) ZeusTransformUtils.preCheckCast(it7.next(), String.class, "com.byted.broadcast.lite")))) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                }
                                z2 = false;
                                if (z2) {
                                    z3 = true;
                                    break;
                                }
                            }
                        }
                        z3 = false;
                        int c2 = z3 ? toolbarSlot2.getC() : Integer.MAX_VALUE;
                        do {
                            Object next2 = it5.next();
                            ToolbarSlot toolbarSlot3 = (ToolbarSlot) ZeusTransformUtils.preCheckCast(next2, ToolbarSlot.class, "com.byted.broadcast.lite");
                            Iterable iterable6 = (Iterable) ZeusTransformUtils.preCheckCast(toolbarSlot3.a(), Iterable.class, "com.byted.broadcast.lite");
                            if (!ZeusTransformUtils.instanceOf(iterable6, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable6, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                                Iterator it8 = iterable6.iterator();
                                while (it8.hasNext()) {
                                    Iterable iterable7 = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(it8.next(), List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite");
                                    if (!ZeusTransformUtils.instanceOf(iterable7, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable7, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                                        Iterator it9 = iterable7.iterator();
                                        while (it9.hasNext()) {
                                            if (a6.a(ToolbarButton.fromName((String) ZeusTransformUtils.preCheckCast(it9.next(), String.class, "com.byted.broadcast.lite")))) {
                                                z4 = true;
                                                break;
                                            }
                                        }
                                    }
                                    z4 = false;
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            z5 = false;
                            int c3 = z5 ? toolbarSlot3.getC() : Integer.MAX_VALUE;
                            if (c2 > c3) {
                                c2 = c3;
                                next = next2;
                            }
                        } while (it5.hasNext());
                    }
                } else {
                    next = null;
                }
                ToolbarSlot toolbarSlot4 = (ToolbarSlot) ZeusTransformUtils.preCheckCast(next, ToolbarSlot.class, "com.byted.broadcast.lite");
                if (toolbarSlot4 != null) {
                    if (toolbarSlot4.getC() > aVar.getA().getC()) {
                        return;
                    }
                    int size = ((Collection) ZeusTransformUtils.preCheckCast(toolbarSlot4.a(), Collection.class, "com.byted.broadcast.lite")).size();
                    for (int i = 0; i < size; i++) {
                        Iterator it10 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(toolbarSlot4.a().get(i), List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it10.hasNext()) {
                            ToolbarButton fromName3 = ToolbarButton.fromName((String) ZeusTransformUtils.preCheckCast(it10.next(), String.class, "com.byted.broadcast.lite"));
                            a6.b(fromName3 != null ? fromName3.extended() : null);
                        }
                    }
                    ab abVar3 = ab.a;
                }
            }
            al.a().a((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(ExtendedToolbarButton.a.a(fromName), ExtendedToolbarButton.class, "com.byted.broadcast.lite"), 0);
        }
    }

    public final void b(String str) {
        l.d(str, "hideId");
        n e2 = al.e();
        ToolbarButton fromName = ToolbarButton.fromName(str);
        e2.a(fromName != null ? fromName.extended() : null, 8);
    }

    private final int b() {
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(RangesKt.until(0, this.d.getChildCount()), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(this.d.getChildAt(((ai) ZeusTransformUtils.preCheckCast(it, ai.class, "com.byted.broadcast.lite")).nextInt()));
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iterable2, Collection.class) && ((Collection) ZeusTransformUtils.preCheckCast(iterable2, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            return 0;
        }
        Iterator it2 = iterable2.iterator();
        int i = 0;
        while (it2.hasNext()) {
            View view = (View) ZeusTransformUtils.preCheckCast(it2.next(), View.class, "com.byted.broadcast.lite");
            if ((view != null && view.getVisibility() == 0) && (i = i + 1) < 0) {
                s.c();
            }
        }
        return i;
    }

    private final int a(com.bytedance.ies.sdk.widgets.a aVar) {
        int i = com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null) ? 5 : 7;
        if (LiveRoomFollowMoveDownUtils.a.a() && com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null)) {
            return 4;
        }
        return i;
    }

    /* compiled from: ToolbarMutexHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarMutexHelper$getSortedShowingButtonsV2$1", "Ljava/util/Comparator;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", "compare", "", "o1", "o2", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Comparator<ExtendedToolbarButton> {
        b() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(ExtendedToolbarButton extendedToolbarButton, ExtendedToolbarButton extendedToolbarButton2) {
            return a((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.class, "com.byted.broadcast.lite"), (ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(extendedToolbarButton2, ExtendedToolbarButton.class, "com.byted.broadcast.lite"));
        }

        public int a(ExtendedToolbarButton extendedToolbarButton, ExtendedToolbarButton extendedToolbarButton2) {
            if (extendedToolbarButton != null) {
                return extendedToolbarButton.getB() - (extendedToolbarButton2 != null ? extendedToolbarButton2.getB() : 0);
            }
            return 0;
        }
    }

    public final ArrayList<ExtendedToolbarButton> a(Set<ExtendedToolbarButton> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        ArrayList<ExtendedToolbarButton> arrayList = set2 != null ? new ArrayList<>((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite")) : null;
        Collections.sort((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new b(), Comparator.class, "com.byted.broadcast.lite"));
        return arrayList;
    }

    public final String a() {
        if (this.b.keySet().isEmpty()) {
            return "";
        }
        ak a2 = al.a();
        l.b(a2, "ToolbarManagerProvider.unfolded()");
        Map<ExtendedToolbarButton, View> c2 = a2.c();
        Set<ExtendedToolbarButton> keySet = c2 != null ? c2.keySet() : null;
        StringBuilder sb = new StringBuilder();
        ArrayList<ExtendedToolbarButton> a3 = a(keySet);
        if (a3 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                sb.append(((ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ExtendedToolbarButton.class, "com.byted.broadcast.lite")).a());
                sb.append(" ");
            }
        }
        String sb2 = sb.toString();
        l.b(sb2, "s.toString()");
        return sb2;
    }
}
