package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.g;
import com.bytedance.android.livesdk.chatroom.model.interact.n;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PKRivalsPanelBaseWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020$H\u0002J\u001f\u0010%\u001a\u00020$2\u0010\u0010&\u001a\f\u0012\u0006\b\u0001\u0012\u00020(\u0018\u00010'H\u0016¢\u0006\u0002\u0010)J\u001f\u0010*\u001a\u00020$2\u0010\u0010&\u001a\f\u0012\u0006\b\u0001\u0012\u00020(\u0018\u00010'H\u0016¢\u0006\u0002\u0010)J\b\u0010+\u001a\u00020$H\u0016J\u0010\u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020\tH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006."}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelBaseWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "mPresenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKSearchPresenter;", "mDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "mTopView", "Landroid/view/View;", "mInHourlyRank", "", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKSearchPresenter;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;Landroid/view/View;Z)V", "mContentLayout", "Landroid/view/ViewGroup;", "getMDialog", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "setMDialog", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;)V", "mEmptyHintPhase1Tv", "Landroid/widget/TextView;", "mEmptyHintPhase2Tv", "mEmptyLayout", "getMInHourlyRank", "()Z", "setMInHourlyRank", "(Z)V", "mListLayout", "mLoadingView", "mPreloadLayout", "mSearchLayout", "getMTopView", "()Landroid/view/View;", "setMTopView", "(Landroid/view/View;)V", "getLayoutId", "", "loadChildWidget", "", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "toggleEmpty", "showEmpty", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRivalsPanelBaseWidget extends LiveRecyclableWidget {

    /* renamed from: a, reason: collision with root package name */
    private ViewGroup f5270a;

    /* renamed from: b, reason: collision with root package name */
    private ViewGroup f5271b;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f5272c;
    private ViewGroup d;
    private ViewGroup e;
    private TextView f;
    private TextView g;
    private View h;
    private final g i;
    private m.b j;
    private View k;
    private boolean l;

    /* compiled from: PKRivalsPanelBaseWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "searchedList", "", "Lcom/bytedance/android/livesdk/chatroom/model/interact/RivalsSearchAnchorInfo;", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Observer<List<n>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(List<n> list) {
            a((List) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<? extends n> list) {
            PKRivalsPanelBaseWidget.this.a(af.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: PKRivalsPanelBaseWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(Boolean bool) {
            a((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (bool == null) {
                l.a();
            }
            l.b(bool, "it!!");
            if (bool.booleanValue()) {
                PKRivalsPanelBaseWidget.a(PKRivalsPanelBaseWidget.this).setVisibility(0);
                PKRivalsPanelBaseWidget.b(PKRivalsPanelBaseWidget.this).setVisibility(0);
                PKRivalsPanelBaseWidget.c(PKRivalsPanelBaseWidget.this).setVisibility(8);
            } else {
                PKRivalsPanelBaseWidget.a(PKRivalsPanelBaseWidget.this).setVisibility(8);
                PKRivalsPanelBaseWidget.b(PKRivalsPanelBaseWidget.this).setVisibility(8);
            }
        }
    }

    public static final /* synthetic */ ViewGroup a(PKRivalsPanelBaseWidget pKRivalsPanelBaseWidget) {
        ViewGroup viewGroup = pKRivalsPanelBaseWidget.f5270a;
        if (viewGroup == null) {
            l.c("mPreloadLayout");
        }
        return viewGroup;
    }

    public static final /* synthetic */ View b(PKRivalsPanelBaseWidget pKRivalsPanelBaseWidget) {
        View view = pKRivalsPanelBaseWidget.h;
        if (view == null) {
            l.c("mLoadingView");
        }
        return view;
    }

    public static final /* synthetic */ ViewGroup c(PKRivalsPanelBaseWidget pKRivalsPanelBaseWidget) {
        ViewGroup viewGroup = pKRivalsPanelBaseWidget.d;
        if (viewGroup == null) {
            l.c("mListLayout");
        }
        return viewGroup;
    }

    public PKRivalsPanelBaseWidget(g gVar, m.b bVar, View view, boolean z) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        l.d(gVar, "mPresenter");
        l.d(bVar2, "mDialog");
        l.d(view, "mTopView");
        this.i = gVar;
        this.j = bVar2;
        this.k = view;
        this.l = z;
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.preload, "id", "preload"));
        l.b(findViewById, "findViewById(R.id.preload)");
        this.f5270a = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content"));
        l.b(findViewById2, "findViewById(R.id.content)");
        this.f5271b = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById2, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.search_widget, "id", "search_widget"));
        l.b(findViewById3, "findViewById(R.id.search_widget)");
        this.f5272c = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById3, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.list_widget, "id", "list_widget"));
        l.b(findViewById4, "findViewById(R.id.list_widget)");
        this.d = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById4, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.selected_empty, "id", "selected_empty"));
        l.b(findViewById5, "findViewById(R.id.selected_empty)");
        this.e = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById5, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById6 = findViewById(ZeusTransformUtils.mapRes(R.id.empty_hint_phase1, "id", "empty_hint_phase1"));
        l.b(findViewById6, "findViewById(R.id.empty_hint_phase1)");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById6, TextView.class, "com.byted.broadcast.lite");
        View findViewById7 = findViewById(ZeusTransformUtils.mapRes(R.id.empty_hint_phase2, "id", "empty_hint_phase2"));
        l.b(findViewById7, "findViewById(R.id.empty_hint_phase2)");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById7, TextView.class, "com.byted.broadcast.lite");
        View findViewById8 = findViewById(ZeusTransformUtils.mapRes(R.id.double_loading_view, "id", "double_loading_view"));
        l.b(findViewById8, "findViewById(R.id.double_loading_view)");
        this.h = findViewById8;
        ViewGroup viewGroup = this.f5272c;
        if (viewGroup == null) {
            l.c("mSearchLayout");
        }
        viewGroup.bringToFront();
    }

    public void b(Object[] objArr) {
        this.i.f5060b.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new a(), Observer.class, "com.byted.broadcast.lite"));
        this.i.e.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"));
        b();
    }

    private final void b() {
        enableSubWidgetManager();
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.search_widget, "id", "search_widget"), (Widget) ZeusTransformUtils.preCheckCast(new PKRivalsPanelSearchWidget(this.i, this.j, this.k, this.l), Widget.class, "com.byted.broadcast.lite"));
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.list_widget, "id", "list_widget"), (Widget) ZeusTransformUtils.preCheckCast(new PKRivalsPanelListWidget(this.i), Widget.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_pk_rivals_panel_base, "layout", "ttlive_layout_pk_rivals_panel_base");
    }

    public void a_() {
        this.i.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.d;
            if (viewGroup == null) {
                l.c("mListLayout");
            }
            viewGroup.setVisibility(8);
            ViewGroup viewGroup2 = this.f5272c;
            if (viewGroup2 == null) {
                l.c("mSearchLayout");
            }
            viewGroup2.setVisibility(0);
            ViewGroup viewGroup3 = this.e;
            if (viewGroup3 == null) {
                l.c("mEmptyLayout");
            }
            viewGroup3.setVisibility(0);
            TextView textView = this.f;
            if (textView == null) {
                l.c("mEmptyHintPhase1Tv");
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_rivals_search_empty_hint_phase1, "string", "ttlive_pk_rivals_search_empty_hint_phase1")), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView2 = this.g;
            if (textView2 == null) {
                l.c("mEmptyHintPhase2Tv");
            }
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_rivals_search_empty_hint_phase2, "string", "ttlive_pk_rivals_search_empty_hint_phase2")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            ViewGroup viewGroup4 = this.e;
            if (viewGroup4 == null) {
                l.c("mEmptyLayout");
            }
            viewGroup4.setVisibility(8);
            ViewGroup viewGroup5 = this.f5272c;
            if (viewGroup5 == null) {
                l.c("mSearchLayout");
            }
            viewGroup5.setVisibility(0);
            ViewGroup viewGroup6 = this.d;
            if (viewGroup6 == null) {
                l.c("mListLayout");
            }
            viewGroup6.setVisibility(0);
        }
        ViewGroup viewGroup7 = this.f5270a;
        if (viewGroup7 == null) {
            l.c("mPreloadLayout");
        }
        viewGroup7.setVisibility(8);
        View view = this.h;
        if (view == null) {
            l.c("mLoadingView");
        }
        view.setVisibility(8);
    }
}
