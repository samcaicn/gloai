package com.bytedance.android.livesdk.wgamex.gameinvite;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.ae;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.wgamex.gameinvite.IAnchorState;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.n;

/* compiled from: AnchorInviteDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J&\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010 \u001a\u00020\u0014H\u0016J\u0012\u0010!\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010&\u001a\u00020\u0014H\u0002J\u001a\u0010'\u001a\u00020\u00142\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020)H\u0002J\f\u0010+\u001a\u00020\r*\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Landroid/view/View$OnClickListener;", "()V", "countDownDisposable", "Lio/reactivex/disposables/Disposable;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "gameId", "", "isNeedShowStatusBar", "", "isPortrait", "tasks", "Lio/reactivex/disposables/CompositeDisposable;", "viewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onClick", "v", "Landroid/view/View;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onViewCreated", "view", "setCommonText", "updateState", "old", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "state", "bindDialog", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AnchorInviteDialogFragment extends com.bytedance.android.livesdk.h implements View.OnClickListener {
    public static final a a = new a(null);
    private com.bytedance.ies.sdk.widgets.a b;
    private AnchorInviteViewModel c;
    private DialogInterface.OnDismissListener d;
    private long e;
    private Disposable f;
    private boolean h;
    private HashMap j;
    private boolean g = true;
    private final CompositeDisposable i = new CompositeDisposable();

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.j.get(Integer.valueOf(i)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: AnchorInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/IAnchorState;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<n<? extends IAnchorState, ? extends IAnchorState>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(n<? extends IAnchorState, ? extends IAnchorState> nVar) {
            AnchorInviteDialogFragment.this.a((IAnchorState) ZeusTransformUtils.preCheckCast(nVar.c(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IAnchorState) ZeusTransformUtils.preCheckCast(nVar.d(), IAnchorState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public static final /* synthetic */ void a(AnchorInviteDialogFragment anchorInviteDialogFragment, DialogInterface.OnDismissListener onDismissListener) {
        anchorInviteDialogFragment.d = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: AnchorInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteDialogFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteDialogFragment;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "viewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AnchorInviteViewModel;", "roomId", "", "gameId", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final AnchorInviteDialogFragment a(com.bytedance.ies.sdk.widgets.a aVar, AnchorInviteViewModel anchorInviteViewModel, long j, long j2, DialogInterface.OnDismissListener onDismissListener) {
            DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(aVar, "dataCenter");
            kotlin.jvm.internal.l.d(anchorInviteViewModel, "viewModel");
            kotlin.jvm.internal.l.d(onDismissListener2, "dismissListener");
            AnchorInviteDialogFragment anchorInviteDialogFragment = new AnchorInviteDialogFragment();
            anchorInviteDialogFragment.b = aVar;
            anchorInviteDialogFragment.c = anchorInviteViewModel;
            anchorInviteDialogFragment.e = j2;
            AnchorInviteDialogFragment.a(anchorInviteDialogFragment, onDismissListener2);
            Object b = aVar.b("data_is_portrait", (String) true);
            kotlin.jvm.internal.l.b(b, "dataCenter.get(WidgetCon…t.DATA_IS_PORTRAIT, true)");
            anchorInviteDialogFragment.g = ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
            anchorInviteDialogFragment.h = anchorInviteDialogFragment.g;
            return anchorInviteDialogFragment;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog_with_status_bar, "style", "ttlive_gift_dialog_with_status_bar"));
        AnchorInviteViewModel anchorInviteViewModel = this.c;
        if (anchorInviteViewModel == null) {
            kotlin.jvm.internal.l.c("viewModel");
        }
        Disposable subscribe = com.bytedance.android.live.core.rxutils.k.a(anchorInviteViewModel.e()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(subscribe, "viewModel.stateChanged()…om, to)\n                }");
        a(subscribe);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(savedInstanceState);
        Dialog dialog2 = getDialog();
        kotlin.jvm.internal.l.b(dialog2, "getDialog()");
        Window window = dialog2.getWindow();
        if (window != null) {
            if (!this.g || !com.bytedance.android.live.core.utils.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                window.addFlags(BytePatchException.ErrorCode.modifySameFile);
            } else {
                window.clearFlags(BytePatchException.ErrorCode.modifySameFile);
            }
            window.setGravity(this.g ? 80 : 8388613);
            window.setSoftInputMode(48);
            if (this.h) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = an.b();
                attributes.height = an.a() - an.c();
                window.setAttributes(attributes);
                return;
            }
            window.setLayout(-1, -1);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_wgame_invite_anchor_dialog, "layout", "ttlive_wgame_invite_anchor_dialog"), container, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG");
        com.bytedance.android.livesdk.chatroom.n.l.a(hSImageView, ((ae) ZeusTransformUtils.preCheckCast(settingKey.getValue(), ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), 0);
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ((FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.top_view_container, "id", "top_view_container")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void onDestroy() {
        this.i.clear();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer valueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int mapRes = ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite");
        if (valueOf != null && valueOf.intValue() == mapRes) {
            if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
                return;
            }
            AnchorInviteViewModel anchorInviteViewModel = this.c;
            if (anchorInviteViewModel == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            if (ZeusTransformUtils.instanceOf(anchorInviteViewModel.getF(), IAnchorState.InvitingState.class)) {
                AnchorInviteViewModel anchorInviteViewModel2 = this.c;
                if (anchorInviteViewModel2 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                anchorInviteViewModel2.h();
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView, "tv_invite");
                textView.setEnabled(false);
                return;
            }
            AnchorInviteViewModel anchorInviteViewModel3 = this.c;
            if (anchorInviteViewModel3 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            if (!ZeusTransformUtils.instanceOf(anchorInviteViewModel3.getF(), IAnchorState.b.class)) {
                AnchorInviteViewModel anchorInviteViewModel4 = this.c;
                if (anchorInviteViewModel4 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                if (!ZeusTransformUtils.instanceOf(anchorInviteViewModel4.getF(), IAnchorState.CreatingState.class)) {
                    return;
                }
            }
            AnchorInviteViewModel anchorInviteViewModel5 = this.c;
            if (anchorInviteViewModel5 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            anchorInviteViewModel5.i();
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView2, "tv_invite");
            textView2.setEnabled(false);
            return;
        }
        int mapRes2 = ZeusTransformUtils.mapRes(R.id.top_view_container, "id", "top_view_container");
        if (valueOf != null && valueOf.intValue() == mapRes2) {
            dismissAllowingStateLoss();
        }
    }

    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.d;
        if (onDismissListener == null) {
            kotlin.jvm.internal.l.c("dismissListener");
        }
        onDismissListener.onDismiss(dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IAnchorState iAnchorState, IAnchorState iAnchorState2) {
        Resources resources;
        Resources resources2;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        if (ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.c.class)) {
            dismissAllowingStateLoss();
            return;
        }
        Drawable drawable = null;
        if (ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.CreatingState.class) || ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.b.class)) {
            AnchorInviteViewModel anchorInviteViewModel = this.c;
            if (anchorInviteViewModel == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            k e = anchorInviteViewModel.getE();
            if (e != null) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView, "tv_invite");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_anchor_invite_btn_invite_all, "string", "ttlive_wgame_anchor_invite_btn_invite_all")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTextColor(Color.parseColor("#FFFFFF"));
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView2, "tv_invite");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (context != null && (resources = ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    drawable = resources.getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_vcd_auth_notify_btn_bg, "drawable", "ttlive_vcd_auth_notify_btn_bg"));
                }
                textView2.setBackground(drawable);
                x.a(e.a).a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_center_img, "id", "iv_center_img")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            a();
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView3, "tv_invite");
            textView3.setEnabled(true);
            return;
        }
        if (ZeusTransformUtils.instanceOf(iAnchorState2, IAnchorState.InvitingState.class)) {
            if (((IAnchorState.InvitingState) ZeusTransformUtils.preCheckCast(iAnchorState2, IAnchorState.InvitingState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA().e == 1) {
                AnchorInviteViewModel anchorInviteViewModel2 = this.c;
                if (anchorInviteViewModel2 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                k e2 = anchorInviteViewModel2.getE();
                if (e2 != null) {
                    TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    kotlin.jvm.internal.l.b(textView4, "tv_invite");
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_anchor_invite_btn_cancel, "string", "ttlive_wgame_anchor_invite_btn_cancel")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setTextColor(Color.parseColor("#E6FFFFFF"));
                    TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    kotlin.jvm.internal.l.b(textView5, "tv_invite");
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (context2 != null && (resources2 = ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                        drawable = resources2.getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_wgame_nagative_btn_bg, "drawable", "ttlive_wgame_nagative_btn_bg"));
                    }
                    textView5.setBackground(drawable);
                    x.a(e2.a).a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_center_img, "id", "iv_center_img")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                a();
                TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_invite, "id", "tv_invite")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView6, "tv_invite");
                textView6.setEnabled(true);
                return;
            }
            dismissAllowingStateLoss();
            return;
        }
        dismissAllowingStateLoss();
    }

    private final void a() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView, "tv_title");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_title, "string", "ttlive_wgame_invite_title")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_top_tip, "id", "tv_top_tip")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView2, "tv_top_tip");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_anchor_invite_top_tip, "string", "ttlive_wgame_anchor_invite_top_tip")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip, "id", "tv_bottom_tip")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView3, "tv_bottom_tip");
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_anchor_invite_bottom_tip, "string", "ttlive_wgame_anchor_invite_bottom_tip")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final boolean a(Disposable disposable) {
        return this.i.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
