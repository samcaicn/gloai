package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.g.a.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: PKRivalsSearchRankTabColumn.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000eJ\u001c\u0010\u0019\u001a\u00020\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0014\u0010\u001b\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u001dJ\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankTabColumn;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mCurrentSelected", "Lcom/bytedance/android/livesdk/chatroom/interact/model/GroupRivals$GroupType;", "mOnPageSelectListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankTabColumn$OnPageSelectListener;", "mTabs", "", "Lkotlin/Pair;", "Landroid/widget/TextView;", "init", "", "selectPage", "type", "setOnPageSelectListener", "listener", "setupOnClickListener", "pair", "setupTabs", "tabTypes", "", "updateTabTitle", "title", "", "OnPageSelectListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRivalsSearchRankTabColumn extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private final List<n<n.a, TextView>> f5311a;

    /* renamed from: b, reason: collision with root package name */
    private n.a f5312b;

    /* renamed from: c, reason: collision with root package name */
    private a f5313c;

    /* compiled from: PKRivalsSearchRankTabColumn.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankTabColumn$OnPageSelectListener;", "", "onPageSelected", "", "type", "Lcom/bytedance/android/livesdk/chatroom/interact/model/GroupRivals$GroupType;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(n.a aVar);
    }

    public PKRivalsSearchRankTabColumn(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.f5311a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        a();
    }

    private final void a() {
        setBackgroundResource(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white"));
    }

    public final void setupTabs(List<? extends n.a> tabTypes) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(tabTypes, List.class, "com.byted.broadcast.lite");
        l.d(list, "tabTypes");
        this.f5311a.clear();
        removeAllViews();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            n.a aVar = (n.a) ZeusTransformUtils.preCheckCast(it.next(), n.a.class, "com.byted.broadcast.lite");
            boolean z = true;
            int i = 0;
            boolean z2 = getChildCount() == 0;
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f5311a, Iterable.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    if (((n.a) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(it2.next(), kotlin.n.class, "com.byted.broadcast.lite")).a(), n.a.class, "com.byted.broadcast.lite")) == aVar) {
                        break;
                    }
                }
            }
            z = false;
            if (z) {
                return;
            }
            addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
            kotlin.n<n.a, TextView> a2 = t.a(aVar, textView);
            this.f5311a.add(a2);
            View view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
            if (!z2) {
                i = ay.b(16);
            }
            ae.d(view, i);
            setupOnClickListener(a2);
        }
    }

    public final void a(n.a aVar, String str) {
        l.d(aVar, "type");
        l.d(str, "title");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f5311a, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (aVar == ((n.a) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(next, kotlin.n.class, "com.byted.broadcast.lite")).a(), n.a.class, "com.byted.broadcast.lite"))) {
                collection.add(next);
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(s.d((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), 1), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((TextView) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(it2.next(), kotlin.n.class, "com.byted.broadcast.lite")).b(), TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PKRivalsSearchRankTabColumn.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.n f5315b;

        b(kotlin.n nVar) {
            this.f5315b = nVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKRivalsSearchRankTabColumn.this.a((n.a) ZeusTransformUtils.preCheckCast(this.f5315b.a(), n.a.class, "com.byted.broadcast.lite"));
        }
    }

    private final void setupOnClickListener(kotlin.n<? extends n.a, ? extends TextView> nVar) {
        ((TextView) ZeusTransformUtils.preCheckCast(nVar.b(), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(nVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    public final void a(n.a aVar) {
        boolean z;
        int i;
        String str;
        l.d(aVar, "type");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f5311a, Iterable.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((n.a) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(it.next(), kotlin.n.class, "com.byted.broadcast.lite")).a(), n.a.class, "com.byted.broadcast.lite")) == aVar) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z && this.f5312b != aVar) {
            this.f5312b = aVar;
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f5311a, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                kotlin.n nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(it2.next(), kotlin.n.class, "com.byted.broadcast.lite");
                boolean z2 = ((n.a) ZeusTransformUtils.preCheckCast(nVar.a(), n.a.class, "com.byted.broadcast.lite")) == aVar;
                Resources resources = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
                if (z2) {
                    i = R.color.ttlive_pk_recommend_list_tab_label_selected;
                    str = "ttlive_pk_recommend_list_tab_label_selected";
                } else {
                    i = R.color.ttlive_pk_recommend_list_tab_label_unselected;
                    str = "ttlive_pk_recommend_list_tab_label_unselected";
                }
                int color = resources.getColor(ZeusTransformUtils.mapRes(i, "color", str));
                ((TextView) ZeusTransformUtils.preCheckCast(nVar.b(), TextView.class, "com.byted.broadcast.lite")).setSelected(z2);
                ((TextView) ZeusTransformUtils.preCheckCast(nVar.b(), TextView.class, "com.byted.broadcast.lite")).setTextColor(color);
            }
            a aVar2 = this.f5313c;
            if (aVar2 != null) {
                aVar2.a(aVar);
            }
        }
    }

    public final void setOnPageSelectListener(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "listener");
        this.f5313c = aVar2;
    }
}
