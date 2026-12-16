package com.bytedance.android.livesdk.gift.platform.airdropgift;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.o;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.e;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.f;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.h;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.AirdropGiftPanelWidget;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: AirdropGiftDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 M2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001MB\u0005¢\u0006\u0002\u0010\u0004J\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0016J\u0010\u00103\u001a\u0002012\b\u00104\u001a\u0004\u0018\u000105J\u0012\u00106\u001a\u0002012\b\u00107\u001a\u0004\u0018\u000108H\u0002J\u0012\u00109\u001a\u0002012\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020\u0012H\u0014J\u0012\u0010=\u001a\u0002012\b\u0010>\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010?\u001a\u0002012\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J&\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010F\u001a\u000201H\u0016J\u0012\u0010G\u001a\u0002012\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J\b\u0010J\u001a\u000201H\u0016J\u001a\u0010K\u001a\u0002012\u0006\u0010L\u001a\u00020A2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006N"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "getDismissListener", "()Landroid/content/DialogInterface$OnDismissListener;", "setDismissListener", "(Landroid/content/DialogInterface$OnDismissListener;)V", "isAnchor", "", "()Z", "setAnchor", "(Z)V", "isNeedShowStatusBar", "setNeedShowStatusBar", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mPanelHeight", "", "getMPanelHeight", "()I", "setMPanelHeight", "(I)V", "sendGiftCallback", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;", "getSendGiftCallback", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;", "setSendGiftCallback", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;)V", "viewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "getViewModelManager", "()Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "setViewModelManager", "(Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;)V", "dismiss", "", "dismissAllowingStateLoss", "handleStateChange", "state", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "loadWidget", "widget", "Lcom/bytedance/ies/sdk/widgets/Widget;", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "onChanged", "t", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onResume", "onViewCreated", "view", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AirdropGiftDialogFragment extends LiveDialogFragment implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;
    private i d;
    private Context e;
    private a.InterfaceC0117a f;
    private com.bytedance.ies.sdk.widgets.a g;
    private int h;
    private DialogInterface.OnDismissListener i;
    private HashMap j;

    /* compiled from: AirdropGiftDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements g.c {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ boolean a(int i) {
            return g.c.-CC.$default$a(this, i);
        }

        public final boolean disableDragDown() {
            return true;
        }
    }

    @JvmStatic
    public static final AirdropGiftDialogFragment a(Context context, boolean z, i iVar, boolean z2, a.InterfaceC0117a interfaceC0117a, com.bytedance.ies.sdk.widgets.a aVar, DialogInterface.OnDismissListener onDismissListener) {
        return a.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), z, iVar, z2, (a.InterfaceC0117a) ZeusTransformUtils.wrapperContextForParams(interfaceC0117a, a.InterfaceC0117a.class, "com.byted.broadcast.lite"), aVar, (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.j.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: AirdropGiftDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
            AirdropGiftDialogFragment.this.a(cVar);
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AirdropGiftDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftDialogFragment$Companion;", "", "()V", "PANEL_HEIGHT_HORIZONTAL_SCROLL", "", "PANEL_HEIGHT_VERTICAL_SCROLL", "TAG", "", "newInstance", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftDialogFragment;", "context", "Landroid/content/Context;", "isAnchor", "", "viewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "isVertical", "sendGiftCallBack", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/IGiftDialog$SendGiftCallBack;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final AirdropGiftDialogFragment a(Context context, boolean z, i iVar, boolean z2, a.InterfaceC0117a interfaceC0117a, com.bytedance.ies.sdk.widgets.a aVar, DialogInterface.OnDismissListener onDismissListener) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            a.InterfaceC0117a interfaceC0117a2 = (a.InterfaceC0117a) ZeusTransformUtils.wrapperContextForParams(interfaceC0117a, a.InterfaceC0117a.class, "com.byted.broadcast.lite");
            DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(iVar, "viewModelManager");
            l.d(interfaceC0117a2, "sendGiftCallBack");
            l.d(aVar, "dataCenter");
            l.d(onDismissListener2, "dismissListener");
            AirdropGiftDialogFragment airdropGiftDialogFragment = new AirdropGiftDialogFragment();
            airdropGiftDialogFragment.a(context2);
            airdropGiftDialogFragment.a(z);
            airdropGiftDialogFragment.setVertical(z2);
            airdropGiftDialogFragment.b(z2 && (z || n.a(context2)));
            airdropGiftDialogFragment.a(iVar);
            airdropGiftDialogFragment.a(interfaceC0117a2);
            airdropGiftDialogFragment.a(aVar);
            airdropGiftDialogFragment.a(onDismissListener2);
            return airdropGiftDialogFragment;
        }
    }

    public final void a(boolean z) {
        this.b = z;
    }

    public final void b(boolean z) {
        this.c = z;
    }

    public final void a(i iVar) {
        this.d = iVar;
    }

    public final void a(Context context) {
        this.e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public final void a(a.InterfaceC0117a interfaceC0117a) {
        this.f = (a.InterfaceC0117a) ZeusTransformUtils.wrapperContextForParams(interfaceC0117a, a.InterfaceC0117a.class, "com.byted.broadcast.lite");
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.g = aVar;
    }

    public final void a(DialogInterface.OnDismissListener onDismissListener) {
        this.i = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        int i;
        super.onCreate(savedInstanceState);
        String str = "ttlive_gift_dialog";
        if (getIsVertical()) {
            if (this.c) {
                i = R.style.ttlive_gift_dialog_with_status_bar;
                str = "ttlive_gift_dialog_with_status_bar";
            } else {
                i = R.style.ttlive_gift_dialog;
            }
            setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
        } else if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog, "style", "ttlive_gift_dialog"));
        } else {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog_landscape, "style", "ttlive_gift_dialog_landscape"));
        }
        this.h = 342;
        i iVar = this.d;
        if (iVar != null ? iVar.o() : false) {
            this.h += 32;
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (aVar != null) {
            aVar.b("data_airdrop_gift_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_gift_dialog_fragment_airdrop, "layout", "ttlive_gift_dialog_fragment_airdrop"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        ViewGroup.LayoutParams layoutParams;
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(savedInstanceState);
        Dialog dialog2 = getDialog();
        l.b(dialog2, "getDialog()");
        Window window = dialog2.getWindow();
        if (window != null) {
            if (!getIsVertical() || (!this.b && !n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")))) {
                window.addFlags(1024);
            } else {
                window.clearFlags(1024);
            }
            window.setGravity(getIsVertical() ? 80 : 8388613);
            window.setSoftInputMode(48);
            if (this.c) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = an.b();
                attributes.height = an.a() - an.c();
                window.setAttributes(attributes);
                View view = getView();
                if (ZeusTransformUtils.instanceOf(view != null ? view.getLayoutParams() : null, ViewGroup.MarginLayoutParams.class)) {
                    View view2 = getView();
                    layoutParams = view2 != null ? view2.getLayoutParams() : null;
                    if (layoutParams == null) {
                        throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    marginLayoutParams.height = an.a() - an.c();
                    View view3 = getView();
                    if (view3 != null) {
                        view3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                    }
                }
            } else {
                window.setLayout(-1, -1);
                View view4 = getView();
                if (ZeusTransformUtils.instanceOf(view4 != null ? view4.getLayoutParams() : null, ViewGroup.MarginLayoutParams.class)) {
                    View view5 = getView();
                    layoutParams = view5 != null ? view5.getLayoutParams() : null;
                    if (layoutParams == null) {
                        throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    marginLayoutParams2.height = an.a();
                    View view6 = getView();
                    if (view6 != null) {
                        view6.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                    }
                }
            }
        }
        setBottomSheetSlideProcessor((g.c) ZeusTransformUtils.preCheckCast(b.a, g.c.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.d == null) {
            dismissAllowingStateLoss();
            return;
        }
        Context context = this.e;
        if (context == null || !ZeusTransformUtils.instanceOf(context, FragmentActivity.class)) {
            dismissAllowingStateLoss();
            return;
        }
        i iVar = this.d;
        if (iVar != null) {
            ViewModel viewModel = ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).get(f.class);
            l.b(viewModel, "ViewModelProviders.of(co…istViewModel::class.java)");
            f fVar = (f) ZeusTransformUtils.preCheckCast(viewModel, f.class, "com.byted.broadcast.lite");
            fVar.a(this.f);
            iVar.a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a) ZeusTransformUtils.preCheckCast(fVar, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a.class, "com.byted.broadcast.lite"));
            ViewModel viewModel2 = ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).get(h.class);
            l.b(viewModel2, "ViewModelProviders.of(co…TabViewModel::class.java)");
            iVar.a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a) ZeusTransformUtils.preCheckCast((h) ZeusTransformUtils.preCheckCast(viewModel2, h.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a.class, "com.byted.broadcast.lite"));
            ViewModel viewModel3 = ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).get(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.g.class);
            l.b(viewModel3, "ViewModelProviders.of(co…ionViewModel::class.java)");
            iVar.a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.g) ZeusTransformUtils.preCheckCast(viewModel3, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.g.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a.class, "com.byted.broadcast.lite"));
            ViewModel viewModel4 = ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).get(e.class);
            l.b(viewModel4, "ViewModelProviders.of(co…rgeViewModel::class.java)");
            iVar.a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a) ZeusTransformUtils.preCheckCast((e) ZeusTransformUtils.preCheckCast(viewModel4, e.class, "com.byted.broadcast.lite"), com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a.class, "com.byted.broadcast.lite"));
            a((Widget) ZeusTransformUtils.preCheckCast(new AirdropGiftPanelWidget(iVar), Widget.class, "com.byted.broadcast.lite"));
            iVar.b(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(0, null));
            iVar.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(5, 100));
            com.bytedance.ies.sdk.widgets.a aVar = this.g;
            if (aVar != null) {
                aVar.a("cmd_gift_dialog_switch", new o((int) UIUtils.dip2Px(this.e, getIsVertical() ? this.h : 0), true));
            }
        }
    }

    public void onResume() {
        super.onResume();
        i iVar = this.d;
        if (iVar != null) {
            iVar.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c>) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (aVar != null) {
            aVar.a("cmd_gift_dialog_switch", new o((int) UIUtils.dip2Px(this.e, getIsVertical() ? this.h : 0), false));
        }
        i iVar = this.d;
        if (iVar != null) {
            iVar.b(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(1, null));
        }
        return super.onBackPressed();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void dismiss() {
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (aVar != null) {
            aVar.a("cmd_gift_dialog_switch", new o((int) UIUtils.dip2Px(this.e, getIsVertical() ? this.h : 0), false));
        }
        super.dismiss();
    }

    public void dismissAllowingStateLoss() {
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (aVar != null) {
            aVar.a("cmd_gift_dialog_switch", new o((int) UIUtils.dip2Px(this.e, getIsVertical() ? this.h : 0), false));
        }
        super.dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        i iVar = this.d;
        if (iVar != null) {
            iVar.u();
            iVar.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        this.i = (DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast((Object) null, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.i;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    private final void a(Widget widget) {
        if (widget == null) {
            return;
        }
        com.bytedance.ies.sdk.widgets.h b2 = com.bytedance.ies.sdk.widgets.h.b((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), getView());
        b2.a(this.g);
        b2.a(ZeusTransformUtils.mapRes(R.id.gift_dialog_container, "id", "gift_dialog_container"), widget);
    }

    public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
        if (cVar != null && cVar.a() == 0) {
            dismissAllowingStateLoss();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && a2.hashCode() == -1512835642 && a2.equals("data_airdrop_gift_status")) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                num = 1;
            }
            l.b(num, "t.getData<Int>() ?: AIRDROP_GIFT_STATUS_HIDE");
            if (num.intValue() != 3) {
                dismissAllowingStateLoss();
            }
        }
    }
}
