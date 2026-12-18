package com.bytedance.android.live.recharge;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.recharge.api.ICashExchangeDelegate;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.api.c;
import com.bytedance.android.live.recharge.exchange.CashExchangeFragment;
import com.bytedance.android.live.recharge.exchange.dialog.CashExchangeDialog;
import com.bytedance.android.live.recharge.exchange.dialog.CashExchangeDialogNew;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.period.PeriodPackageFragment;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.recharge.widget.CashExchangeDelegate;
import com.bytedance.android.live.recharge.widget.CashExchangeWidget;
import com.bytedance.android.live.recharge.widget.DiamondExchangeWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.ab;
import kotlin.jvm.functions.Function1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RechargeService implements IRechargeService {
    private CashExchangeDialog mExchangeDialog;
    private CashExchangeDialogNew mExchangeDialogNew;

    public RechargeService() {
        e.a((Class<RechargeService>) IRechargeService.class, this);
        listenTOLogin();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public DialogFragment getFirstChargeDealFragment(Context context, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.recharge.a_.b bVar = (com.bytedance.android.live.recharge.a_.b) ZeusTransformUtils.preCheckCast(a.a(com.bytedance.android.live.recharge.a_.b.class), com.bytedance.android.live.recharge.a_.b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            return bVar.a(context2, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public DialogFragment getPeriodPackageFragment(Context context, Bundle bundle) {
        return PeriodPackageFragment.b.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bundle);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public ICashExchangeWidget getCashExchangeWidget() {
        return new CashExchangeWidget();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public IDiamondExchangeWidget getDiamondExchangeWidget() {
        return new DiamondExchangeWidget();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public DialogFragment getCashExchangeFragment(Context context, Bundle bundle) {
        return CashExchangeFragment.a.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bundle);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public c rechargeCenter() {
        return RechargeCenter.getInstance();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public void showExchangeDialogWithCallBack(Context context, ExchangeType exchangeType, ImageModel imageModel, long j, IExchangeResultListener iExchangeResultListener) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IExchangeResultListener iExchangeResultListener2 = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
        if (j <= 0 || !LiveRechargeUtils.a.c()) {
            if (iExchangeResultListener2 != null) {
                iExchangeResultListener2.b();
                return;
            }
            return;
        }
        if (LiveRechargeUtils.a.d()) {
            CashExchangeDialogNew cashExchangeDialogNew = this.mExchangeDialogNew;
            if (cashExchangeDialogNew != null && cashExchangeDialogNew.isShowing()) {
                this.mExchangeDialogNew.dismiss();
            }
            if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.df.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() > 2 && LiveRechargeUtils.a.g()) {
                CashExchangeDialogNew cashExchangeDialogNew2 = new CashExchangeDialogNew(context2);
                this.mExchangeDialogNew = cashExchangeDialogNew2;
                cashExchangeDialogNew2.a(j, iExchangeResultListener2);
                return;
            }
            CashExchangeDialogNew cashExchangeDialogNew3 = new CashExchangeDialogNew(context2);
            this.mExchangeDialogNew = cashExchangeDialogNew3;
            cashExchangeDialogNew3.setCancelable(false);
            this.mExchangeDialogNew.setCanceledOnTouchOutside(false);
            this.mExchangeDialogNew.a(exchangeType, imageModel, j, iExchangeResultListener2);
            this.mExchangeDialogNew.show();
            this.mExchangeDialogNew.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.live.recharge.-$$Lambda$RechargeService$AGFttUfl4YvoNdUk16zvmmkW2N8
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    RechargeService.this.lambda$showExchangeDialogWithCallBack$0$RechargeService(dialogInterface);
                }
            });
            return;
        }
        CashExchangeDialog cashExchangeDialog = this.mExchangeDialog;
        if (cashExchangeDialog != null && cashExchangeDialog.isShowing()) {
            this.mExchangeDialog.dismiss();
        }
        CashExchangeDialog cashExchangeDialog2 = new CashExchangeDialog(context2);
        this.mExchangeDialog = cashExchangeDialog2;
        cashExchangeDialog2.setCancelable(false);
        this.mExchangeDialog.setCanceledOnTouchOutside(false);
        this.mExchangeDialog.a(exchangeType, imageModel, j, iExchangeResultListener2);
        this.mExchangeDialog.show();
        this.mExchangeDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.live.recharge.-$$Lambda$RechargeService$wsD61zFsBVufkq5h5hNj1RL-Lto
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                RechargeService.this.lambda$showExchangeDialogWithCallBack$1$RechargeService(dialogInterface);
            }
        });
    }

    public /* synthetic */ void lambda$showExchangeDialogWithCallBack$0$RechargeService(DialogInterface dialogInterface) {
        this.mExchangeDialogNew = null;
    }

    public /* synthetic */ void lambda$showExchangeDialogWithCallBack$1$RechargeService(DialogInterface dialogInterface) {
        this.mExchangeDialog = null;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public ICashExchangeDelegate getCashExchangeDelegate(View view, List<View> list, TextView textView, Function1<Integer, ab> function1) {
        return new CashExchangeDelegate(view, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), textView, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    private void listenTOLogin() {
        com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.chatroom.event.ab.class).subscribe(new Consumer() { // from class: com.bytedance.android.live.recharge.-$$Lambda$RechargeService$6lskmkaIQKagzdAeX9YZyO5s4g0
            public final void accept(Object obj) {
                com.bytedance.android.livesdk.ao.b.di.setValue(false);
            }
        });
    }
}
