package com.bytedance.android.livesdk.gift.platform.business.dialog.v2;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.o;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.merge.LiveBaseGiftPanelWidgetMerge;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.i;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.k;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.m;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.p;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.ab;

/* compiled from: GiftDialogFragmentV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends LiveDialogFragment {
    private Context a;
    private int b;
    private LocateGiftInfo c;
    private boolean d;
    private boolean e;
    private com.bytedance.ies.sdk.widgets.a f;
    private r g;
    private a.InterfaceC0117a h;
    private DialogInterface.OnDismissListener i;
    private Disposable j = null;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b() {
        return true;
    }

    public static a a(Context context, boolean z, boolean z2, int i, LocateGiftInfo locateGiftInfo, boolean z3, com.bytedance.ies.sdk.widgets.a aVar, a.InterfaceC0117a interfaceC0117a, r rVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a.InterfaceC0117a interfaceC0117a2 = (a.InterfaceC0117a) ZeusTransformUtils.wrapperContextForParams(interfaceC0117a, a.InterfaceC0117a.class, "com.byted.broadcast.lite");
        a aVar2 = new a();
        aVar2.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        aVar2.setVertical(z);
        aVar2.b = i;
        aVar2.c = locateGiftInfo;
        aVar2.d = z3;
        aVar2.e = z && (z3 || n.a(context2));
        aVar2.f = aVar;
        aVar2.h = interfaceC0117a2;
        aVar2.g = rVar;
        rVar.a(z2);
        return aVar2;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        String str = "ttlive_gift_dialog";
        if (getIsVertical()) {
            if (this.e) {
                i = R.style.ttlive_gift_dialog_with_status_bar;
                str = "ttlive_gift_dialog_with_status_bar";
            } else {
                i = R.style.ttlive_gift_dialog;
            }
            setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
            return;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog, "style", "ttlive_gift_dialog"));
        } else {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog_landscape, "style", "ttlive_gift_dialog_landscape"));
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_gift_dialog_fragment_v2, "layout", "ttlive_gift_dialog_fragment_v2"), viewGroup, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window != null) {
            if (((IGiftDialogStrategy) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().a(IGiftDialogStrategy.class), IGiftDialogStrategy.class, "com.byted.broadcast.lite")).a(getIsVertical(), this.d, n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")))) {
                window.addFlags(1024);
            } else {
                window.clearFlags(1024);
            }
            if (getIsVertical()) {
                window.setGravity(80);
            } else {
                window.setGravity(8388613);
            }
            window.setSoftInputMode(48);
            if (this.e) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = an.b();
                attributes.height = an.a() - an.c();
                window.setAttributes(attributes);
                if (getView() != null && ZeusTransformUtils.instanceOf(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    marginLayoutParams.height = an.a() - an.c();
                    getView().setLayoutParams(marginLayoutParams);
                }
            } else {
                window.setLayout(-1, -1);
                if (getView() != null && ZeusTransformUtils.instanceOf(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(getView().getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                    marginLayoutParams2.height = an.a();
                    getView().setLayoutParams(marginLayoutParams2);
                }
            }
        }
        setBottomSheetSlideProcessor(new g.c() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.-$$Lambda$a$nOq0O4orWke1B69uICGV0Jh3Rv8
            public /* synthetic */ boolean a(int i) {
                return g.c.-CC.$default$a(this, i);
            }

            public final boolean disableDragDown() {
                boolean b;
                b = a.b();
                return b;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.g == null) {
            dismissAllowingStateLoss();
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.a, FragmentActivity.class)) {
            k kVar = (k) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite")).get(k.class), k.class, "com.byted.broadcast.lite");
            kVar.a(this.h);
            this.g.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a) kVar);
            this.g.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite")).get(p.class), p.class, "com.byted.broadcast.lite"));
            this.g.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite")).get(m.class), m.class, "com.byted.broadcast.lite"));
            this.g.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a) ZeusTransformUtils.preCheckCast(ViewModelProviders.of((FragmentActivity) ZeusTransformUtils.preCheckCast(this.a, FragmentActivity.class, "com.byted.broadcast.lite")).get(i.class), i.class, "com.byted.broadcast.lite"));
            a((Widget) new LiveBaseGiftPanelWidgetMerge(this.g));
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.C0119b(this.b, this.c.getTargetPageType() == 0, false, false));
            LocateGiftInfo locateGiftInfo = this.c;
            if (locateGiftInfo != null) {
                com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.e(new GiftStateMachineConfig.b.f(locateGiftInfo), GiftStateMachineConfig.e.b.class));
            }
            a();
            return;
        }
        dismissAllowingStateLoss();
    }

    public void onResume() {
        super.onResume();
        r rVar = this.g;
        if (rVar != null) {
            rVar.a((LifecycleOwner) this, new Observer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.-$$Lambda$a$A8DZ0vVxyqXZXa07OtGqV2WO8tw
                public final void onChanged(Object obj) {
                    a.this.a((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e) obj);
                }
            });
        }
        if (com.bytedance.android.livesdk.gift.util.a.a() != null) {
            this.j = com.bytedance.android.livesdk.gift.util.a.a().h().c().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.-$$Lambda$a$0uFMFEyWiRbINvgv4czZJb1AeEc
                public final void accept(Object obj) {
                    a.this.a((ab) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ab abVar) throws Exception {
        dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        if (aVar != null) {
            aVar.a("cmd_gift_dialog_switch", new o((int) UIUtils.dip2Px(this.a, 0.0f), false));
        }
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.d());
        return super.onBackPressed();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void dismiss() {
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        if (aVar != null) {
            aVar.a("cmd_gift_dialog_switch", new o((int) UIUtils.dip2Px(this.a, 0.0f), false));
        }
        super.dismiss();
    }

    public void dismissAllowingStateLoss() {
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        if (aVar != null) {
            aVar.a("cmd_gift_dialog_switch", new o((int) UIUtils.dip2Px(this.a, 0.0f), false));
        }
        super.dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        r rVar = this.g;
        if (rVar != null) {
            rVar.x();
            this.g.a((LifecycleOwner) this);
        }
        Disposable disposable = this.j;
        if (disposable != null && !disposable.isDisposed()) {
            this.j.dispose();
        }
        this.i = null;
    }

    public void a(DialogInterface.OnDismissListener onDismissListener) {
        this.i = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        super.onDismiss(dialogInterface2);
        DialogInterface.OnDismissListener onDismissListener = this.i;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface2);
        }
    }

    private void a(Widget widget) {
        if (widget == null) {
            return;
        }
        h b = h.b(this, getView());
        b.a(this.f);
        b.a(ZeusTransformUtils.mapRes(R.id.gift_dialog_container, "id", "gift_dialog_container"), widget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.e eVar) {
        if (eVar != null && eVar.a() == 0) {
            dismissAllowingStateLoss();
        }
    }

    private void a() {
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.f(this.c));
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.e(new GiftStateMachineConfig.b.f(this.c.setLocateSecond()), GiftStateMachineConfig.e.b.class));
    }
}
