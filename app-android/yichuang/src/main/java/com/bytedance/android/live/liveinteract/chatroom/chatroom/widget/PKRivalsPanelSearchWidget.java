package com.bytedance.android.live.liveinteract.chatroom.chatroom.widget;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.aa;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.PKRivalsSearchHistoryAdapter;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchHistoryView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchRankTabColumn;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.chatroom.g.a.n;
import com.bytedance.android.livesdk.chatroom.g.a.w;
import com.bytedance.android.livesdk.chatroom.model.interact.o;
import com.bytedance.android.livesdk.chatroom.model.interact.p;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.KotlinExtsKt;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.n;
import kotlin.t;
import kotlin.u;

/* compiled from: PKRivalsPanelSearchWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 i2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001iB%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020EH\u0002J\b\u0010G\u001a\u00020EH\u0002J\b\u0010H\u001a\u00020EH\u0002J\b\u0010I\u001a\u00020EH\u0016J\b\u0010J\u001a\u00020EH\u0016J$\u0010K\u001a\u00020\u000b2\b\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010PH\u0002J\u001f\u0010Q\u001a\u00020E2\u0010\u0010R\u001a\f\u0012\u0006\b\u0001\u0012\u00020T\u0018\u00010SH\u0017¢\u0006\u0002\u0010UJ\u001f\u0010V\u001a\u00020E2\u0010\u0010R\u001a\f\u0012\u0006\b\u0001\u0012\u00020T\u0018\u00010SH\u0016¢\u0006\u0002\u0010UJ\u0010\u0010W\u001a\u00020E2\u0006\u0010X\u001a\u000203H\u0016J\u0010\u0010Y\u001a\u00020E2\u0006\u0010Z\u001a\u000203H\u0016J\b\u0010[\u001a\u00020EH\u0016J0\u0010\\\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u00010]0,2\b\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010`\u001a\u0002032\u0006\u0010a\u001a\u00020\u0013H\u0002J\u0010\u0010b\u001a\u00020E2\u0006\u0010a\u001a\u00020\u0013H\u0002J\b\u0010c\u001a\u00020EH\u0002J\b\u0010d\u001a\u00020EH\u0002J\b\u0010e\u001a\u00020EH\u0002J\b\u0010f\u001a\u00020EH\u0002J \u0010g\u001a\u00020E2\u0006\u0010a\u001a\u00020C2\u000e\u0010h\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010+H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b&\u0010'R\u0010\u0010)\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001f0,0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002030+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u001b\u00109\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u001d\u001a\u0004\b;\u0010<R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006j"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelSearchWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPKSearchContract$SearchListener;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchHistoryView$Callback;", "mPresenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKSearchPresenter;", "mDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "mTopView", "Landroid/view/View;", "mInHourlyRank", "", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPKSearchPresenter;Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;Landroid/view/View;Z)V", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "isAutoSetText", "mClearBt", "Landroid/widget/ImageView;", "mCurrentRivalsPageType", "Lcom/bytedance/android/livesdk/chatroom/interact/model/GroupRivals$GroupType;", "getMDialog", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "setMDialog", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;)V", "mHistoryAdapter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/adapter/PKRivalsSearchHistoryAdapter;", "getMHistoryAdapter", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/adapter/PKRivalsSearchHistoryAdapter;", "mHistoryAdapter$delegate", "Lkotlin/Lazy;", "mHourlyRankListView", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankListView;", "getMInHourlyRank", "()Z", "setMInHourlyRank", "(Z)V", "mOnEtTouchListener", "Landroid/view/View$OnTouchListener;", "getMOnEtTouchListener", "()Landroid/view/View$OnTouchListener;", "mOnEtTouchListener$delegate", "mPopularityRankListView", "mRivalsRankListPages", "", "Lkotlin/Pair;", "mRivalsRankListViewsAdapter", "Landroidx/viewpager/widget/PagerAdapter;", "mSearchBaseView", "mSearchEt", "Landroid/widget/EditText;", "mSearchHintList", "", "mSearchHistoryList", "Landroidx/recyclerview/widget/RecyclerView;", "mSearchHistoryView", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchHistoryView;", "mSearchIv", "mTextChangeListener", "Landroid/text/TextWatcher;", "getMTextChangeListener", "()Landroid/text/TextWatcher;", "mTextChangeListener$delegate", "getMTopView", "()Landroid/view/View;", "setMTopView", "(Landroid/view/View;)V", "getLayoutId", "", "hideInputMethod", "", "hideSearchBaseView", "hideSearchHistory", "hideSearchHistoryView", "onClearHistoryClick", "onDestroy", "onEditorAction", "v", "Landroid/widget/TextView;", "actionId", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onSearch", "queryWord", "onSearchHistoryClick", "words", "onUnload", "parseRecommendRivals", "Lcom/bytedance/android/livesdk/chatroom/interact/model/GroupRivals;", "rankRecommendRivals", "Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalRankRecommendResponse;", "defaultTitle", "type", "selectRivalsListPage", "showSearchBaseView", "showSearchHistory", "showSearchHistoryView", "trySearch", "updateHistoryList", "dataList", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKRivalsPanelSearchWidget extends LiveRecyclableWidget implements f.d, PKRivalsSearchHistoryView.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5282a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f5283b;

    /* renamed from: c, reason: collision with root package name */
    private final CompositeDisposable f5284c;
    private ImageView d;
    private EditText e;
    private ImageView f;
    private RecyclerView g;
    private PKRivalsSearchHistoryView h;
    private View i;
    private final List<n<n.a, PKRivalsSearchRankListView>> j;
    private n.a k;
    private final PagerAdapter l;
    private PKRivalsSearchRankListView m;
    private PKRivalsSearchRankListView n;
    private final kotlin.g o;
    private final List<String> p;
    private final kotlin.g q;
    private final kotlin.g r;
    private final com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.g s;
    private m.b t;
    private View u;
    private boolean v;

    private final PKRivalsSearchHistoryAdapter d() {
        return (PKRivalsSearchHistoryAdapter) ZeusTransformUtils.preCheckCast(this.o.a(), PKRivalsSearchHistoryAdapter.class, "com.byted.broadcast.lite");
    }

    private final TextWatcher e() {
        return (TextWatcher) ZeusTransformUtils.preCheckCast(this.q.a(), TextWatcher.class, "com.byted.broadcast.lite");
    }

    private final View.OnTouchListener f() {
        return (View.OnTouchListener) ZeusTransformUtils.preCheckCast(this.r.a(), View.OnTouchListener.class, "com.byted.broadcast.lite");
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "dataList", "", "", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l<T> implements Observer<List<String>> {
        l() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(List<String> list) {
            a((List) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<String> list) {
            PKRivalsPanelSearchWidget.a(PKRivalsPanelSearchWidget.this, 1, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "rankRecommendRivals", "Lcom/bytedance/android/livesdk/chatroom/interact/model/RivalRankRecommendResponse;", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class m<T> implements Observer<w> {
        m() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(w wVar) {
            a((w) ZeusTransformUtils.preCheckCast(wVar, w.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        
            if (r4 < r11.f5300a.j.size()) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.bytedance.android.livesdk.chatroom.g.a.w r12) {
            /*
                Method dump skipped, instructions count: 421
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsPanelSearchWidget.m.a(com.bytedance.android.livesdk.chatroom.g.a.w):void");
        }
    }

    public static final /* synthetic */ void a(PKRivalsPanelSearchWidget pKRivalsPanelSearchWidget, int i2, List list) {
        pKRivalsPanelSearchWidget.a(i2, (List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ EditText d(PKRivalsPanelSearchWidget pKRivalsPanelSearchWidget) {
        EditText editText = pKRivalsPanelSearchWidget.e;
        if (editText == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        return editText;
    }

    public static final /* synthetic */ ImageView h(PKRivalsPanelSearchWidget pKRivalsPanelSearchWidget) {
        ImageView imageView = pKRivalsPanelSearchWidget.f;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mClearBt");
        }
        return imageView;
    }

    /* renamed from: c, reason: from getter */
    public final m.b getT() {
        return this.t;
    }

    public PKRivalsPanelSearchWidget(com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.g gVar, m.b bVar, View view, boolean z) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(gVar, "mPresenter");
        kotlin.jvm.internal.l.d(bVar2, "mDialog");
        kotlin.jvm.internal.l.d(view, "mTopView");
        this.s = gVar;
        this.t = bVar2;
        this.u = view;
        this.v = z;
        this.f5284c = new CompositeDisposable();
        this.j = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.l = (PagerAdapter) ZeusTransformUtils.preCheckCast(new d(), PagerAdapter.class, "com.byted.broadcast.lite");
        this.o = KotlinExtsKt.mainThreadLazy((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
        this.p = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.q = KotlinExtsKt.mainThreadLazy((Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));
        this.r = KotlinExtsKt.mainThreadLazy((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.f.d
    public void a(String str) {
        kotlin.jvm.internal.l.d(str, "queryWord");
        k();
        m();
        o();
        q();
        EditText editText = this.e;
        if (editText == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        editText.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        this.f5283b = true;
        EditText editText2 = this.e;
        if (editText2 == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        editText2.setCursorVisible(false);
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelSearchWidget$Companion;", "", "()V", "PER_PAGE_COUNT", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelSearchWidget$mRivalsRankListViewsAdapter$1", "Landroidx/viewpager/widget/PagerAdapter;", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "any", "", "getCount", "instantiateItem", "isViewFromObject", "", "view", "Landroid/view/View;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends PagerAdapter {
        d() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return PKRivalsPanelSearchWidget.this.j.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object any) {
            kotlin.jvm.internal.l.d(view, "view");
            kotlin.jvm.internal.l.d(any, "any");
            return kotlin.jvm.internal.l.a(view, any);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            kotlin.jvm.internal.l.d(container, "container");
            container.addView((View) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(PKRivalsPanelSearchWidget.this.j.get(position), kotlin.n.class, "com.byted.broadcast.lite")).b(), View.class, "com.byted.broadcast.lite"));
            return ((kotlin.n) ZeusTransformUtils.preCheckCast(PKRivalsPanelSearchWidget.this.j.get(position), kotlin.n.class, "com.byted.broadcast.lite")).b();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object any) {
            kotlin.jvm.internal.l.d(container, "container");
            kotlin.jvm.internal.l.d(any, "any");
            container.removeView((View) ZeusTransformUtils.preCheckCast(any, View.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/adapter/PKRivalsSearchHistoryAdapter;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<PKRivalsSearchHistoryAdapter> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PKRivalsSearchHistoryAdapter invoke() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PKRivalsPanelSearchWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "getContext()");
            return new PKRivalsSearchHistoryAdapter(context, PKRivalsPanelSearchWidget.this.s, (f.d) ZeusTransformUtils.preCheckCast(PKRivalsPanelSearchWidget.this, f.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelSearchWidget$mTextChangeListener$2$1", "invoke", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelSearchWidget$mTextChangeListener$2$1;"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function0<AnonymousClass1> {
        e() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsPanelSearchWidget$e$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new TextWatcher() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsPanelSearchWidget.e.1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                /* compiled from: PKRivalsPanelSearchWidget.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012~\u0010\u0002\u001az\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\b0\b \u0006*<\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u0004\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\b0\b\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/livesdk/chatroom/model/interact/SearchHintResponse;", "", "Lcom/bytedance/android/livesdk/chatroom/model/interact/ListSearchHintData;", "kotlin.jvm.PlatformType", "", "Lcom/bytedance/android/live/base/model/Extra;", "accept"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsPanelSearchWidget$e$1$a */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class a<T> implements Consumer<o<List<com.bytedance.android.livesdk.chatroom.model.interact.j>, Extra>> {
                    a() {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        a((o) ZeusTransformUtils.preCheckCast(obj, o.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(o<List<com.bytedance.android.livesdk.chatroom.model.interact.j>, Extra> oVar) {
                        PKRivalsPanelSearchWidget.this.p.clear();
                        if (((List) ZeusTransformUtils.preCheckCast(oVar.b, List.class, "com.byted.broadcast.lite")).size() > 0) {
                            Object obj = ((List) ZeusTransformUtils.preCheckCast(oVar.b, List.class, "com.byted.broadcast.lite")).get(0);
                            kotlin.jvm.internal.l.b(obj, "response.data[0]");
                            Iterator it = ((com.bytedance.android.livesdk.chatroom.model.interact.j) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.chatroom.model.interact.j.class, "com.byted.broadcast.lite")).a().iterator();
                            while (it.hasNext()) {
                                p pVar = (p) ZeusTransformUtils.preCheckCast(it.next(), p.class, "com.byted.broadcast.lite");
                                List list = PKRivalsPanelSearchWidget.this.p;
                                if (list != null) {
                                    kotlin.jvm.internal.l.b(pVar, "words");
                                    String a2 = pVar.a();
                                    kotlin.jvm.internal.l.b(a2, "words.word");
                                    list.add(a2);
                                }
                            }
                            if (!PKRivalsPanelSearchWidget.this.f5283b) {
                                PKRivalsPanelSearchWidget.a(PKRivalsPanelSearchWidget.this, 2, PKRivalsPanelSearchWidget.this.p);
                            }
                            PKRivalsPanelSearchWidget.this.f5283b = false;
                        }
                    }
                }

                /* compiled from: PKRivalsPanelSearchWidget.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsPanelSearchWidget$e$1$b */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class b<T> implements Consumer<Throwable> {

                    /* renamed from: a, reason: collision with root package name */
                    public static final b f5292a = new b();

                    b() {
                    }

                    public /* synthetic */ void accept(Object obj) {
                        a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(Throwable th) {
                        th.printStackTrace();
                    }
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Editable editable = (Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, "com.byted.broadcast.lite");
                    Editable text = PKRivalsPanelSearchWidget.d(PKRivalsPanelSearchWidget.this).getText();
                    kotlin.jvm.internal.l.b(text, "mSearchEt.text");
                    if (((CharSequence) ZeusTransformUtils.preCheckCast(text, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                        PKRivalsPanelSearchWidget.h(PKRivalsPanelSearchWidget.this).setVisibility(0);
                        PKRivalsPanelSearchWidget.this.m();
                        PKRivalsPanelSearchWidget.this.o();
                        Disposable subscribe = ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).searchRivalsHint("live_pk", 30010L, String.valueOf(editable)).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.f5292a, Consumer.class, "com.byted.broadcast.lite"));
                        if (subscribe != null) {
                            com.bytedance.android.live.core.rxutils.k.a(subscribe, PKRivalsPanelSearchWidget.this.f5284c);
                            return;
                        }
                        return;
                    }
                    PKRivalsPanelSearchWidget.h(PKRivalsPanelSearchWidget.this).setVisibility(8);
                    PKRivalsPanelSearchWidget.this.k();
                    PKRivalsPanelSearchWidget.this.s.b();
                }
            };
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View$OnTouchListener;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<View.OnTouchListener> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View.OnTouchListener invoke() {
            return (View.OnTouchListener) ZeusTransformUtils.preCheckCast(new View.OnTouchListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsPanelSearchWidget.c.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent == null || motionEvent.getAction() != 1) {
                        return false;
                    }
                    PKRivalsPanelSearchWidget.this.k();
                    PKRivalsPanelSearchWidget.this.s.b();
                    PKRivalsPanelSearchWidget.d(PKRivalsPanelSearchWidget.this).setCursorVisible(true);
                    return false;
                }
            }, View.OnTouchListener.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKRivalsPanelSearchWidget.this.p();
        }
    }

    public void a(Object[] objArr) {
        View findViewById = this.u.findViewById(ZeusTransformUtils.mapRes(R.id.search_bt, "id", "search_bt"));
        kotlin.jvm.internal.l.b(findViewById, "mTopView.findViewById(R.id.search_bt)");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
        this.d = imageView;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mSearchIv");
        }
        imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View findViewById2 = this.u.findViewById(ZeusTransformUtils.mapRes(R.id.clear_bt, "id", "clear_bt"));
        kotlin.jvm.internal.l.b(findViewById2, "mTopView.findViewById(R.id.clear_bt)");
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
        this.f = imageView2;
        if (imageView2 == null) {
            kotlin.jvm.internal.l.c("mClearBt");
        }
        imageView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View findViewById3 = this.u.findViewById(ZeusTransformUtils.mapRes(R.id.search_edit, "id", "search_edit"));
        kotlin.jvm.internal.l.b(findViewById3, "mTopView.findViewById(R.id.search_edit)");
        EditText editText = (EditText) ZeusTransformUtils.preCheckCast(findViewById3, EditText.class, "com.byted.broadcast.lite");
        this.e = editText;
        if (!this.v) {
            if (editText == null) {
                kotlin.jvm.internal.l.c("mSearchEt");
            }
            aa.b(editText);
        }
        EditText editText2 = this.e;
        if (editText2 == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        editText2.setOnTouchListener(f());
        EditText editText3 = this.e;
        if (editText3 == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        editText3.addTextChangedListener(e());
        EditText editText4 = this.e;
        if (editText4 == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        editText4.setOnEditorActionListener((TextView.OnEditorActionListener) ZeusTransformUtils.preCheckCast(new h(), TextView.OnEditorActionListener.class, "com.byted.broadcast.lite"));
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.search_history, "id", "search_history"));
        kotlin.jvm.internal.l.b(findViewById4, "findViewById(R.id.search_history)");
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById4, RecyclerView.class, "com.byted.broadcast.lite");
        this.g = recyclerView;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryList");
        }
        recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(d(), RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryList");
        }
        recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new SSLinearLayoutManager(this.context, 1, false), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView3 = this.g;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryList");
        }
        recyclerView3.setItemViewCacheSize(16);
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.search_history_chunk, "id", "search_history_chunk"));
        kotlin.jvm.internal.l.b(findViewById5, "findViewById(R.id.search_history_chunk)");
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = (PKRivalsSearchHistoryView) ZeusTransformUtils.preCheckCast(findViewById5, PKRivalsSearchHistoryView.class, "com.byted.broadcast.lite");
        this.h = pKRivalsSearchHistoryView;
        if (pKRivalsSearchHistoryView == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryView");
        }
        pKRivalsSearchHistoryView.setCallBack((PKRivalsSearchHistoryView.a) ZeusTransformUtils.preCheckCast(this, PKRivalsSearchHistoryView.a.class, "com.byted.broadcast.lite"));
        View findViewById6 = findViewById(ZeusTransformUtils.mapRes(R.id.search_base, "id", "search_base"));
        kotlin.jvm.internal.l.b(findViewById6, "findViewById(R.id.search_base)");
        this.i = findViewById6;
        EditText editText5 = this.e;
        if (editText5 == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        Editable text = editText5.getText();
        kotlin.jvm.internal.l.b(text, "mSearchEt.text");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(text, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            this.s.b();
        }
        View findViewById7 = this.u.findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel"));
        if (findViewById7 != null) {
            findViewById7.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_pk_rivals_list, "layout", "ttlive_layout_pk_rivals_list"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchRankListView");
        }
        this.m = (PKRivalsSearchRankListView) ZeusTransformUtils.preCheckCast(inflate, PKRivalsSearchRankListView.class, "com.byted.broadcast.lite");
        View inflate2 = ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_pk_rivals_list, "layout", "ttlive_layout_pk_rivals_list"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (inflate2 == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchRankListView");
        }
        this.n = (PKRivalsSearchRankListView) ZeusTransformUtils.preCheckCast(inflate2, PKRivalsSearchRankListView.class, "com.byted.broadcast.lite");
        PKRivalsSearchRankListView pKRivalsSearchRankListView = this.m;
        if (pKRivalsSearchRankListView != null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            pKRivalsSearchRankListView.a(aVar, n.a.f, this.s);
        }
        PKRivalsSearchRankListView pKRivalsSearchRankListView2 = this.n;
        if (pKRivalsSearchRankListView2 != null) {
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar2, "dataCenter");
            pKRivalsSearchRankListView2.a(aVar2, n.a.d, this.s);
        }
        PKRivalsSearchRankListView pKRivalsSearchRankListView3 = this.m;
        if (pKRivalsSearchRankListView3 != null) {
            this.j.add(t.a(n.a.f, pKRivalsSearchRankListView3));
        }
        PKRivalsSearchRankListView pKRivalsSearchRankListView4 = this.n;
        if (pKRivalsSearchRankListView4 != null) {
            this.j.add(t.a(n.a.d, pKRivalsSearchRankListView4));
        }
        List<? extends n.a> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.j, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            list.add(((kotlin.n) ZeusTransformUtils.preCheckCast(it.next(), kotlin.n.class, "com.byted.broadcast.lite")).a());
        }
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        ((PKRivalsSearchRankTabColumn) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.search_rank_column, "id", "search_rank_column")), PKRivalsSearchRankTabColumn.class, "com.byted.broadcast.lite")).setupTabs(list);
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        ViewPager viewPager = (ViewPager) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.search_rank_list_view_pager, "id", "search_rank_list_view_pager")), ViewPager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(viewPager, "contentView.search_rank_list_view_pager");
        viewPager.setAdapter(this.l);
        View view3 = this.contentView;
        kotlin.jvm.internal.l.b(view3, "contentView");
        ((ViewPager) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.search_rank_list_view_pager, "id", "search_rank_list_view_pager")), ViewPager.class, "com.byted.broadcast.lite")).addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new j(), ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
        View view4 = this.contentView;
        kotlin.jvm.internal.l.b(view4, "contentView");
        ((PKRivalsSearchRankTabColumn) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.search_rank_column, "id", "search_rank_column")), PKRivalsSearchRankTabColumn.class, "com.byted.broadcast.lite")).setOnPageSelectListener((PKRivalsSearchRankTabColumn.a) ZeusTransformUtils.preCheckCast(new k(), PKRivalsSearchRankTabColumn.a.class, "com.byted.broadcast.lite"));
        this.l.notifyDataSetChanged();
        ImageView imageView3 = this.d;
        if (imageView3 == null) {
            kotlin.jvm.internal.l.c("mSearchIv");
        }
        com.bytedance.android.livesdk.f.a((View) ZeusTransformUtils.preCheckCast(imageView3, View.class, "com.byted.broadcast.lite"), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_pk_search, "string", "ttlive_live_pk_search")), true);
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PKRivalsPanelSearchWidget.this.k();
            PKRivalsPanelSearchWidget.this.s.b();
            PKRivalsPanelSearchWidget.d(PKRivalsPanelSearchWidget.this).setText((CharSequence) ZeusTransformUtils.preCheckCast((Object) null, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "v", "Landroid/widget/TextView;", "actionId", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onEditorAction"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            return PKRivalsPanelSearchWidget.this.a(textView, i, keyEvent);
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.b t = PKRivalsPanelSearchWidget.this.getT();
            if (t != null) {
                t.a();
            }
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelSearchWidget$onInit$8", "Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;", "onPageSelected", "", "position", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j extends ViewPager.SimpleOnPageChangeListener {
        j() {
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (position < 0 || position >= PKRivalsPanelSearchWidget.this.j.size()) {
                return;
            }
            PKRivalsPanelSearchWidget pKRivalsPanelSearchWidget = PKRivalsPanelSearchWidget.this;
            pKRivalsPanelSearchWidget.a((n.a) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(pKRivalsPanelSearchWidget.j.get(position), kotlin.n.class, "com.byted.broadcast.lite")).a(), n.a.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PKRivalsPanelSearchWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsPanelSearchWidget$onInit$9", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PKRivalsSearchRankTabColumn$OnPageSelectListener;", "onPageSelected", "", "type", "Lcom/bytedance/android/livesdk/chatroom/interact/model/GroupRivals$GroupType;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k implements PKRivalsSearchRankTabColumn.a {
        k() {
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchRankTabColumn.a
        public void a(n.a aVar) {
            kotlin.jvm.internal.l.d(aVar, "type");
            PKRivalsPanelSearchWidget.this.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(n.a aVar) {
        boolean z;
        if (aVar != this.k) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.j, Iterable.class, "com.byted.broadcast.lite");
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
            if (z) {
                this.k = aVar;
                View view = this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                ((PKRivalsSearchRankTabColumn) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.search_rank_column, "id", "search_rank_column")), PKRivalsSearchRankTabColumn.class, "com.byted.broadcast.lite")).a(aVar);
                View view2 = this.contentView;
                kotlin.jvm.internal.l.b(view2, "contentView");
                ViewPager viewPager = (ViewPager) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.search_rank_list_view_pager, "id", "search_rank_list_view_pager")), ViewPager.class, "com.byted.broadcast.lite");
                Iterator<kotlin.n<n.a, PKRivalsSearchRankListView>> it2 = this.j.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                        break;
                    } else {
                        if (((n.a) ZeusTransformUtils.preCheckCast(((kotlin.n) ZeusTransformUtils.preCheckCast(it2.next(), kotlin.n.class, "com.byted.broadcast.lite")).a(), n.a.class, "com.byted.broadcast.lite")) == aVar) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                viewPager.setCurrentItem(i2, true);
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.j, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    kotlin.n nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(it3.next(), kotlin.n.class, "com.byted.broadcast.lite");
                    ((PKRivalsSearchRankListView) ZeusTransformUtils.preCheckCast(nVar.b(), PKRivalsSearchRankListView.class, "com.byted.broadcast.lite")).a(((n.a) ZeusTransformUtils.preCheckCast(nVar.a(), n.a.class, "com.byted.broadcast.lite")) == aVar);
                }
            }
        }
    }

    public void b(Object[] objArr) {
        this.s.f5059a.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new l(), Observer.class, "com.byted.broadcast.lite"));
        this.s.d.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new m(), Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlin.n<String, com.bytedance.android.livesdk.chatroom.g.a.n> a(w wVar, String str, n.a aVar) {
        com.bytedance.android.livesdk.chatroom.g.a.m mVar;
        Map map;
        com.bytedance.android.livesdk.chatroom.g.a.n nVar;
        com.bytedance.android.livesdk.chatroom.g.a.n nVar2 = (com.bytedance.android.livesdk.chatroom.g.a.n) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.chatroom.g.a.n.class, "com.byted.broadcast.lite");
        if (wVar != null && (mVar = wVar.b) != null && (map = mVar.c) != null && (nVar = (com.bytedance.android.livesdk.chatroom.g.a.n) ZeusTransformUtils.preCheckCast(map.get(Integer.valueOf(aVar.ordinal())), com.bytedance.android.livesdk.chatroom.g.a.n.class, "com.byted.broadcast.lite")) != null) {
            String str2 = nVar.d;
            if (str2 != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                str = str2;
            }
            nVar2 = nVar;
        }
        return t.a(str, nVar2);
    }

    public void a_() {
        this.s.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_pk_rivals_panel_search, "layout", "ttlive_layout_pk_rivals_panel_search");
    }

    private final void j() {
        RecyclerView recyclerView = this.g;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryList");
        }
        recyclerView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        RecyclerView recyclerView = this.g;
        if (recyclerView == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryList");
        }
        recyclerView.setVisibility(8);
    }

    private final void l() {
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = this.h;
        if (pKRivalsSearchHistoryView == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryView");
        }
        pKRivalsSearchHistoryView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = this.h;
        if (pKRivalsSearchHistoryView == null) {
            kotlin.jvm.internal.l.c("mSearchHistoryView");
        }
        pKRivalsSearchHistoryView.setVisibility(8);
    }

    private final void n() {
        View view = this.i;
        if (view == null) {
            kotlin.jvm.internal.l.c("mSearchBaseView");
        }
        view.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        View view = this.i;
        if (view == null) {
            kotlin.jvm.internal.l.c("mSearchBaseView");
        }
        view.setVisibility(8);
    }

    private final void a(int i2, List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            if (i2 == 2) {
                PKRivalsSearchHistoryAdapter d2 = d();
                EditText editText = this.e;
                if (editText == null) {
                    kotlin.jvm.internal.l.c("mSearchEt");
                }
                d2.a(i2, list2, editText.getText().length());
                d().notifyDataSetChanged();
                j();
                return;
            }
            if (i2 == 1) {
                PKRivalsSearchHistoryView pKRivalsSearchHistoryView = this.h;
                if (pKRivalsSearchHistoryView == null) {
                    kotlin.jvm.internal.l.c("mSearchHistoryView");
                }
                pKRivalsSearchHistoryView.setData(list2);
                n();
                if (!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                    l();
                } else {
                    m();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 3) {
            return false;
        }
        p();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        EditText editText = this.e;
        if (editText == null) {
            kotlin.jvm.internal.l.c("mSearchEt");
        }
        Editable text = editText.getText();
        kotlin.jvm.internal.l.b(text, "mSearchEt.text");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(text, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            q();
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.g gVar = this.s;
            EditText editText2 = this.e;
            if (editText2 == null) {
                kotlin.jvm.internal.l.c("mSearchEt");
            }
            gVar.a(editText2.getText().toString(), 0, 20, "", true);
            k();
            m();
            o();
            EditText editText3 = this.e;
            if (editText3 == null) {
                kotlin.jvm.internal.l.c("mSearchEt");
            }
            editText3.setCursorVisible(false);
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pksearch_type", "0");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_pksearch_launch", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_rivals_search_toast_type_sth, "string", "ttlive_pk_rivals_search_toast_type_sth"));
    }

    private final void q() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(activity != null ? activity.getSystemService("input_method") : null, InputMethodManager.class)) {
            Activity activity2 = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            Object systemService = activity2 != null ? activity2.getSystemService("input_method") : null;
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, "com.byted.broadcast.lite");
            EditText editText = this.e;
            if (editText == null) {
                kotlin.jvm.internal.l.c("mSearchEt");
            }
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchHistoryView.a
    public void b(String str) {
        kotlin.jvm.internal.l.d(str, "words");
        this.s.a(str, 0, 20, "", true);
        a(str);
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pksearch_type", "1");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_pksearch_launch", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PKRivalsSearchHistoryView.a
    public void b() {
        this.s.c();
    }

    public void onDestroy() {
        super.onDestroy();
        this.f5284c.dispose();
    }
}
