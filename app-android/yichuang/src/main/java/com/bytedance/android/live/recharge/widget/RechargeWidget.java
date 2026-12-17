package com.bytedance.android.live.recharge.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.behavior.ToolbarCashExchangeBehavior;
import com.bytedance.android.live.recharge.jsbridge.RechargeJsBridgeMethodFactory;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.live.wallet.c;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.event.au;
import com.bytedance.android.livesdk.chatroom.event.av;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.event.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.CustomChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RechargeWidget extends LiveWidget implements Observer<d> {
    private DialogFragment a;
    private Dialog b;
    private DialogFragment c;
    private ToolbarCashExchangeBehavior d;
    private Observer<d> e = new Observer() { // from class: com.bytedance.android.live.recharge.widget.-$$Lambda$RechargeWidget$beHl6NjK3Q2sLA2V-zj1q0dERG8
        public final void onChanged(Object obj) {
            RechargeWidget.this.b((d) obj);
        }
    };
    private CompositeDisposable f = new CompositeDisposable();

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("cmd_show_recharge_dialog")) {
            b((av) ZeusTransformUtils.preCheckCast(dVar.b(), av.class, "com.byted.broadcast.lite"));
        } else if (a.equals("cmd_show_pay_dialog")) {
            a((au) ZeusTransformUtils.preCheckCast(dVar.b(), au.class, "com.byted.broadcast.lite"));
        }
    }

    public void onCreate() {
        super.onCreate();
        this.dataCenter.b("cmd_show_recharge_dialog", this.e);
        this.dataCenter.b("cmd_show_pay_dialog", this.e);
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        ((y) ZeusTransformUtils.preCheckCast(((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).registerExternalMethodFactory(RechargeJsBridgeMethodFactory.a).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a();
        if (LiveRechargeUtils.a.a()) {
            ((IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().syncExchangeInfo();
            this.f.add(((IRechargeService) ZeusTransformUtils.preCheckCast(e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().observeExchangeInfo().compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.recharge.widget.-$$Lambda$RechargeWidget$eDwZ7QphNc0nqiMjnMz4DbfRvUw
                public final void accept(Object obj) {
                    RechargeWidget.this.a((ExchangeInfo) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.recharge.widget.-$$Lambda$RechargeWidget$7IzGjf8R_ecS1yBrknvDcmFNByI
                public final void accept(Object obj) {
                    j.b();
                }
            }));
        }
        a(av.class);
        a(i.class);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ExchangeInfo exchangeInfo) throws Exception {
        if (LiveRechargeUtils.a.h()) {
            a((Boolean) true);
        }
        b(Boolean.valueOf(LiveRechargeUtils.a.h()));
    }

    private <T> void a(Class<T> cls) {
        this.f.add(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).subscribe(new Consumer<T>() { // from class: com.bytedance.android.live.recharge.widget.RechargeWidget.1
            public void accept(T t) throws Exception {
                if (ZeusTransformUtils.instanceOf(t, av.class)) {
                    RechargeWidget.this.a((av) ZeusTransformUtils.preCheckCast(t, av.class, "com.byted.broadcast.lite"));
                } else if (ZeusTransformUtils.instanceOf(t, i.class)) {
                    RechargeWidget.this.a((i) ZeusTransformUtils.preCheckCast(t, i.class, "com.byted.broadcast.lite"));
                }
            }
        }));
    }

    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.dataCenter.a(this.e);
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null && dialogFragment.getDialog() != null && this.a.getDialog().isShowing()) {
            this.a.dismiss();
        }
        DialogFragment dialogFragment2 = this.c;
        if (dialogFragment2 != null && dialogFragment2.getDialog() != null && this.c.getDialog().isShowing()) {
            this.c.dismissAllowingStateLoss();
        }
        this.c = null;
    }

    private void a() {
        av avVar = (av) ZeusTransformUtils.preCheckCast(this.dataCenter.b("cmd_pending_show_recharge_dialog", (Object) null), av.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(avVar, av.class)) {
            b(avVar);
        }
        this.dataCenter.a("cmd_pending_show_recharge_dialog", (Object) null);
    }

    public void a(av avVar) {
        if (avVar.getType() == 1 || avVar.getType() == 0) {
            a(avVar.b(), avVar.c(), avVar.a(), 0);
        } else {
            a(avVar.b());
        }
    }

    public void a(i iVar) {
        Dialog dialog = this.b;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.b.dismiss();
    }

    private void b(av avVar) {
        int type = avVar.getType();
        if (type == 0) {
            if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                a(avVar.b(), avVar.c(), avVar.a(), avVar.d());
                return;
            } else {
                a(avVar.b());
                return;
            }
        }
        if (type == 1) {
            a(avVar.b(), avVar.c(), avVar.a(), avVar.d());
        } else {
            if (type != 2) {
                return;
            }
            a(avVar.b());
        }
    }

    private void a(String str, String str2, String str3, int i) {
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_bundle_is_anchor", booleanValue);
        bundle.putString("KEY_CHARGE_REASON", str3);
        bundle.putString(IWalletService.KEY_BUNDLE_CLICK_TYPE, str2);
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService == null) {
            com.bytedance.android.live.core.utils.au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pay_not_supported, "string", "ttlive_pay_not_supported"));
        } else {
            this.a = iWalletService.showRechargeDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), bundle, this.dataCenter, new c() { // from class: com.bytedance.android.live.recharge.widget.-$$Lambda$RechargeWidget$Rc31V5awpuQogspKAozvZwtAwP0
                public final void onDismiss(DialogInterface dialogInterface) {
                    RechargeWidget.this.a(dialogInterface);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        this.a = null;
    }

    private void a(String str) {
        ((IHostApp) ZeusTransformUtils.preCheckCast(e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).openWallet((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"));
    }

    private void a(au auVar) {
        String str;
        if (auVar == null) {
            return;
        }
        ChargeDeal a = auVar.a();
        String b = auVar.b();
        Dialog dialog = this.b;
        if (dialog != null && dialog.isShowing()) {
            this.b.dismiss();
        }
        Bundle bundle = new Bundle();
        bundle.putString("KEY_CHARGE_REASON", b);
        bundle.putString("KEY_REQUEST_PAGE", "live_detail");
        bundle.putInt("key_bundle_charge_type", auVar.c());
        Dialog payDialog = ((IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).getPayDialog(this.context, 1, bundle, a);
        this.b = payDialog;
        payDialog.setCanceledOnTouchOutside(true);
        this.b.show();
        HashMap hashMap = new HashMap();
        hashMap.put("money", String.valueOf(a.getDiamondCount() + a.getRewardDiamondCount()));
        hashMap.put("request_page", "live_detail");
        hashMap.put("charge_reason", b);
        if (auVar.c() == 1) {
            str = "first_recharge";
        } else {
            str = auVar.c() == 2 ? "small_heart" : "normal";
        }
        hashMap.put("panel_position", str);
        if (ZeusTransformUtils.instanceOf(a, CustomChargeDeal.class)) {
            hashMap.put("event_module", "customized");
            hashMap.put("money_paid", String.valueOf(((CustomChargeDeal) ZeusTransformUtils.preCheckCast(a, CustomChargeDeal.class, "com.byted.broadcast.lite")).getCustomPrice()));
        } else {
            hashMap.put("event_module", "official");
            hashMap.put("money_paid", String.valueOf(a.getPrice()));
        }
        h.a().a("livesdk_check_out_show", hashMap, new Object[]{s.class, Room.class});
    }

    public void a(d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("show_cash_exchange_icon")) {
            a((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(Boolean bool) {
        if (this.d == null) {
            this.d = new ToolbarCashExchangeBehavior();
            if (((Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")).isMediaRoom()) {
                return;
            }
            ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).toolbarManagerHelper().a().a(ToolbarButton.CASH_EXCHANGE, this.d);
        }
    }

    private void b(Boolean bool) {
        if (bool.booleanValue()) {
            al.a().a(ToolbarButton.CASH_EXCHANGE.extended());
            ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).toolbarManagerHelper().a().a(ToolbarButton.FAST_GIFT, 8);
        } else {
            al.a().b(ToolbarButton.CASH_EXCHANGE.extended());
        }
    }
}
