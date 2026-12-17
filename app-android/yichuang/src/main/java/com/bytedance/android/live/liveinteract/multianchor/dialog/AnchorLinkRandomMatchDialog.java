package com.bytedance.android.live.liveinteract.multianchor.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.ui.RandomAnchorLinkViewPager;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: AnchorLinkRandomMatchDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002J\u0012\u0010'\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002J\b\u0010(\u001a\u00020)H\u0002J\u0012\u0010*\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010-\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010.\u001a\u00020/2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J&\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u00106\u001a\u00020)H\u0016J\u001a\u00107\u001a\u00020)2\u0006\u00108\u001a\u0002012\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u000e\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e¨\u0006<"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/dialog/AnchorLinkRandomMatchDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "autoMatchModel", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkAutoMatchModel;", "getAutoMatchModel", "()Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkAutoMatchModel;", "setAutoMatchModel", "(Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkAutoMatchModel;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "disposables", "Lio/reactivex/disposables/CompositeDisposable;", "getDisposables", "()Lio/reactivex/disposables/CompositeDisposable;", "setDisposables", "(Lio/reactivex/disposables/CompositeDisposable;)V", "mQuitMatchDialog", "Lcom/bytedance/android/livesdk/widget/LiveDialog;", "getMQuitMatchDialog", "()Lcom/bytedance/android/livesdk/widget/LiveDialog;", "setMQuitMatchDialog", "(Lcom/bytedance/android/livesdk/widget/LiveDialog;)V", "waitingTime", "getWaitingTime", "setWaitingTime", "getPixBanner", "", "extra", "getPixText", "hideKeyBoard", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDetach", "onViewCreated", "view", "updateWaitTime", "count", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorLinkRandomMatchDialog extends h {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5543a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.android.live.liveinteract.multianchor.g.a f5544b;

    /* renamed from: c, reason: collision with root package name */
    private int f5545c;
    private CompositeDisposable d = new CompositeDisposable();
    private int e = 2;
    private com.bytedance.ies.sdk.widgets.a f;
    private j g;
    private HashMap h;

    /* compiled from: AnchorLinkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements g.c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f5547a = new c();

        c() {
        }

        public /* synthetic */ boolean a(int i) {
            return g.c.-CC.$default$a(this, i);
        }

        public final boolean disableDragDown() {
            return false;
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: AnchorLinkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Long> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            AnchorLinkRandomMatchDialog anchorLinkRandomMatchDialog = AnchorLinkRandomMatchDialog.this;
            anchorLinkRandomMatchDialog.b(anchorLinkRandomMatchDialog.getE() + 1);
            RandomAnchorLinkViewPager randomAnchorLinkViewPager = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(AnchorLinkRandomMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            if (randomAnchorLinkViewPager != null) {
                randomAnchorLinkViewPager.setCurrentItem(AnchorLinkRandomMatchDialog.this.getE());
            }
        }
    }

    public final void a(com.bytedance.android.live.liveinteract.multianchor.g.a aVar) {
        this.f5544b = aVar;
    }

    /* renamed from: a, reason: from getter */
    public final int getF5545c() {
        return this.f5545c;
    }

    public final void a(int i) {
        this.f5545c = i;
    }

    /* renamed from: b, reason: from getter */
    public final int getE() {
        return this.e;
    }

    public final void b(int i) {
        this.e = i;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f = aVar;
    }

    /* renamed from: c, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getF() {
        return this.f;
    }

    public final void a(j jVar) {
        this.g = jVar;
    }

    /* renamed from: d, reason: from getter */
    public final j getG() {
        return this.g;
    }

    /* compiled from: AnchorLinkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/dialog/AnchorLinkRandomMatchDialog$Companion;", "", "()V", "MINUTE", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    /* compiled from: AnchorLinkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            AnchorLinkRandomMatchDialog.this.e();
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        onCreateDialog.setCanceledOnTouchOutside(true);
        setBottomSheetSlideProcessor((g.c) ZeusTransformUtils.preCheckCast(c.f5547a, g.c.class, "com.byted.broadcast.lite"));
        return onCreateDialog;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setGravity(80);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_anchor_link_random_match, "layout", "ttlive_dialog_anchor_link_random_match"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "view.context");
        LayoutInflater from = LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        l.b(from, "LayoutInflater.from(context)");
        com.bytedance.android.live.liveinteract.multianchor.ui.c cVar = new com.bytedance.android.live.liveinteract.multianchor.ui.c(context, from);
        RandomAnchorLinkViewPager randomAnchorLinkViewPager = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
        l.b(randomAnchorLinkViewPager, "vp");
        randomAnchorLinkViewPager.setVisibility(0);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.fate_image, "id", "fate_image")), HSImageView.class, "com.byted.broadcast.lite");
        l.b(hSImageView, "fate_image");
        hSImageView.setVisibility(8);
        com.bytedance.android.live.liveinteract.multianchor.g.a aVar = this.f5544b;
        if (aVar != null) {
            cVar.a(aVar != null ? aVar.f5651c : null);
            RandomAnchorLinkViewPager randomAnchorLinkViewPager2 = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            l.b(randomAnchorLinkViewPager2, "vp");
            randomAnchorLinkViewPager2.setClickable(false);
            RandomAnchorLinkViewPager randomAnchorLinkViewPager3 = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            l.b(randomAnchorLinkViewPager3, "vp");
            randomAnchorLinkViewPager3.setPageMargin(-((int) (an.b() / 1.25f)));
            RandomAnchorLinkViewPager randomAnchorLinkViewPager4 = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            l.b(randomAnchorLinkViewPager4, "vp");
            randomAnchorLinkViewPager4.setOffscreenPageLimit(2);
            RandomAnchorLinkViewPager randomAnchorLinkViewPager5 = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            RandomAnchorLinkViewPager randomAnchorLinkViewPager6 = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            l.b(randomAnchorLinkViewPager6, "vp");
            randomAnchorLinkViewPager5.setPageTransformer(false, (ViewPager.PageTransformer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.multianchor.ui.b((ViewPager) ZeusTransformUtils.preCheckCast(randomAnchorLinkViewPager6, ViewPager.class, "com.byted.broadcast.lite")), ViewPager.PageTransformer.class, "com.byted.broadcast.lite"));
            RandomAnchorLinkViewPager randomAnchorLinkViewPager7 = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            l.b(randomAnchorLinkViewPager7, "vp");
            randomAnchorLinkViewPager7.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(cVar, PagerAdapter.class, "com.byted.broadcast.lite"));
            RandomAnchorLinkViewPager randomAnchorLinkViewPager8 = (RandomAnchorLinkViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp")), RandomAnchorLinkViewPager.class, "com.byted.broadcast.lite");
            l.b(randomAnchorLinkViewPager8, "vp");
            randomAnchorLinkViewPager8.setCurrentItem(this.e);
        }
        Disposable subscribe = com.bytedance.android.livesdk.utils.c.b.a(2300L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
        if (subscribe != null) {
            this.d.add(subscribe);
        }
        c(this.f5545c);
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.quit, "id", "quit")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnchorLinkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            final w.d dVar = new w.d();
            dVar.a = "connection_panel";
            i.b.a(AnchorLinkRandomMatchDialog.this.getF(), 0L);
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", (String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "quit");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_random_connection_matching_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
            AnchorLinkRandomMatchDialog anchorLinkRandomMatchDialog = AnchorLinkRandomMatchDialog.this;
            anchorLinkRandomMatchDialog.a(new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(anchorLinkRandomMatchDialog.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(4).b(false).b((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_message, "string", "ttlive_interact_anchor_link_cancel_random_match_message"), Integer.valueOf(AnchorLinkRandomMatchDialog.this.getF5545c())), CharSequence.class, "com.byted.broadcast.lite")).a(0, (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_wait, "string", "ttlive_interact_anchor_link_cancel_random_match_wait")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b.e.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    HashMap hashMap2 = new HashMap();
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("enter_from", (String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("user_id", ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("action_type", "continue");
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_random_connection_matching_quit_pop_click", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                    dialogInterface2.dismiss();
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_quit, "string", "ttlive_interact_anchor_link_cancel_random_match_quit")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorServiceContext.b.e.2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    HashMap hashMap2 = new HashMap();
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("enter_from", (String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("user_id", ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("action_type", "quit");
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_random_connection_matching_quit_pop_click", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                    com.bytedance.android.live.liveinteract.multianchor.manager.a.a().b();
                    if (com.bytedance.android.live.linkpk.c.h().ai) {
                        com.bytedance.android.live.linkpk.c.h().ai = false;
                        af afVar = new af();
                        afVar.c = 2;
                        afVar.h = false;
                        com.bytedance.ies.sdk.widgets.a f = AnchorLinkRandomMatchDialog.this.getF();
                        if (f != null) {
                            f.a("cmd_multi_state_change", afVar);
                        }
                    }
                    dialogInterface2.dismiss();
                    AnchorLinkRandomMatchDialog.this.dismiss();
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a());
            j g = AnchorLinkRandomMatchDialog.this.getG();
            if (g == null || g.isShowing()) {
                return;
            }
            g.show();
        }
    }

    public void onDetach() {
        super.onDetach();
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final void c(int i) {
        this.f5545c = i;
        com.bytedance.android.live.liveinteract.multianchor.g.a aVar = this.f5544b;
        if (aVar != null) {
            if (aVar.d > this.f5545c) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.sub_title, "id", "sub_title")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "sub_title");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_random_match_dialog_sub_title_waiting, "string", "ttlive_interact_anchor_link_random_match_dialog_sub_title_waiting"), Long.valueOf(aVar.d - this.f5545c)), CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.sub_title, "id", "sub_title")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView2, "sub_title");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_random_match_dialog_sub_title_waited, "string", "ttlive_interact_anchor_link_random_match_dialog_sub_title_waited"), Integer.valueOf(this.f5545c)), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        j jVar = this.g;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        jVar.a((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_cancel_random_match_message, "string", "ttlive_interact_anchor_link_cancel_random_match_message"), Integer.valueOf(this.f5545c)), CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null) {
            return;
        }
        Dialog dialog2 = getDialog();
        l.b(dialog2, "getDialog()");
        View currentFocus = dialog2.getCurrentFocus();
        if (currentFocus == null || (inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }
}
