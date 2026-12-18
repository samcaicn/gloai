package com.bytedance.android.live.recharge;

import android.os.SystemClock;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.recharge.api.CashExchangeApi;
import com.bytedance.android.live.recharge.api.RechargeApi;
import com.bytedance.android.live.recharge.api.c;
import com.bytedance.android.live.recharge.exchange.model.IncomeExchangeOrder;
import com.bytedance.android.live.recharge.exchange.model.IncomeInfo;
import com.bytedance.android.live.recharge.exchange.monitor.LiveCashExchangeMonitor;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdkapi.depend.model.wallet.WalletInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RechargeCenter implements c {
    private static volatile RechargeCenter sInstance;
    private ExchangeInfo mExchangeInfo = new ExchangeInfo(-1, -1, false, null, 0, 0, 0);
    private WalletInfo walletInfo = new WalletInfo();
    private Subject<Long> walletSubject = PublishSubject.create();
    private Subject<ExchangeInfo> mExchangeInfoSubject = PublishSubject.create();
    private boolean syncWalletInfoSuccess = false;

    private RechargeCenter() {
    }

    public static c getInstance() {
        if (sInstance == null) {
            synchronized (RechargeCenter.class) {
                if (sInstance == null) {
                    sInstance = new RechargeCenter();
                }
            }
        }
        return sInstance;
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public Observable<ExchangeInfo> observeExchangeInfo() {
        return this.mExchangeInfoSubject.observeOn(AndroidSchedulers.mainThread());
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public void syncExchangeInfo() {
        ((CashExchangeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(CashExchangeApi.class), CashExchangeApi.class, "com.byted.broadcast.lite")).getIncomeInfo().compose(j.a()).subscribe(new Consumer<IncomeInfo>() { // from class: com.bytedance.android.live.recharge.RechargeCenter.1
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((IncomeInfo) ZeusTransformUtils.preCheckCast(obj, IncomeInfo.class, "com.byted.broadcast.lite"));
            }

            public void a(IncomeInfo incomeInfo) throws Exception {
                if (incomeInfo == null || incomeInfo.getData() == null) {
                    return;
                }
                if (incomeInfo.getData().getD() != null && incomeInfo.getData().getD().getA() != null) {
                    RechargeCenter.this.mExchangeInfo = new ExchangeInfo(incomeInfo.getData().getA(), (int) (incomeInfo.getData().getA() / 10.0f), RechargeCenter.this.parseFirstCashExchange(incomeInfo), incomeInfo.getData().getC(), incomeInfo.getData().getD().getA().intValue(), incomeInfo.getData().getD().getB().intValue(), incomeInfo.getData().getD().getC().intValue());
                } else {
                    RechargeCenter.this.mExchangeInfo = new ExchangeInfo(incomeInfo.getData().getA(), (int) (incomeInfo.getData().getA() / 10.0f), RechargeCenter.this.parseFirstCashExchange(incomeInfo), incomeInfo.getData().getC(), 0, 0, 0);
                }
                LiveCashExchangeMonitor.a.a(Integer.valueOf(incomeInfo.getData().getA()));
                RechargeCenter.this.mExchangeInfoSubject.onNext(RechargeCenter.this.mExchangeInfo);
            }
        }, new Consumer<Throwable>() { // from class: com.bytedance.android.live.recharge.RechargeCenter.2
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public void a(Throwable th) throws Exception {
                LiveCashExchangeMonitor.a.a(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean parseFirstCashExchange(IncomeInfo incomeInfo) {
        if (incomeInfo == null || incomeInfo.getExtra() == null) {
            return false;
        }
        return incomeInfo.getExtra().getA();
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public ExchangeInfo getExchangeInfo() {
        return this.mExchangeInfo;
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public void createCashExchangeOrder(HashMap<String, Long> hashMap, Consumer<? super Object> consumer, Consumer<? super Throwable> consumer2) {
        ((CashExchangeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(CashExchangeApi.class), CashExchangeApi.class, "com.byted.broadcast.lite")).createIncomeOrder(hashMap).compose(j.a()).subscribe(new Consumer<d<IncomeExchangeOrder>>(this, (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.live.recharge.RechargeCenter.3
            final /* synthetic */ Consumer a;
            final /* synthetic */ RechargeCenter b;

            {
                Consumer consumer3 = (Consumer) ZeusTransformUtils.wrapperContextForParams(r4, Consumer.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = consumer3;
            }

            public /* synthetic */ void accept(Object obj) throws Exception {
                a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
            }

            public void a(d<IncomeExchangeOrder> dVar) throws Exception {
                if (dVar != null) {
                    this.a.accept(dVar);
                    LiveCashExchangeMonitor.a.a((IncomeExchangeOrder) ZeusTransformUtils.preCheckCast(dVar.data, IncomeExchangeOrder.class, "com.byted.broadcast.lite"));
                }
            }
        }, new Consumer<Throwable>(this, (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.live.recharge.RechargeCenter.4
            final /* synthetic */ Consumer a;
            final /* synthetic */ RechargeCenter b;

            {
                Consumer consumer3 = (Consumer) ZeusTransformUtils.wrapperContextForParams(r4, Consumer.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = consumer3;
            }

            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public void a(Throwable th) throws Exception {
                this.a.accept(th);
                LiveCashExchangeMonitor.a.c(th);
            }
        });
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public void sync() {
        if (userLogin()) {
            final long uptimeMillis = SystemClock.uptimeMillis();
            ((RechargeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RechargeApi.class), RechargeApi.class, "com.byted.broadcast.lite")).getWalletInfo(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getSecUid()).compose(j.a()).subscribe(new Consumer<d<WalletInfo>>() { // from class: com.bytedance.android.live.recharge.RechargeCenter.5
                public /* synthetic */ void accept(Object obj) throws Exception {
                    a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
                }

                public void a(d<WalletInfo> dVar) throws Exception {
                    WalletInfo walletInfo = (WalletInfo) ZeusTransformUtils.preCheckCast(dVar.data, WalletInfo.class, "com.byted.broadcast.lite");
                    if (walletInfo != null) {
                        RechargeCenter.this.walletInfo = walletInfo;
                    }
                    RechargeCenter.this.walletSubject.onNext(Long.valueOf(RechargeCenter.this.getAvailableDiamonds()));
                    RechargeCenter.this.syncWalletInfoSuccess = true;
                    com.bytedance.android.livesdk.at.a.a.a(0, SystemClock.uptimeMillis() - uptimeMillis, null);
                }
            }, new Consumer<Throwable>() { // from class: com.bytedance.android.live.recharge.RechargeCenter.6
                public /* synthetic */ void accept(Object obj) throws Exception {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }

                public void a(Throwable th) throws Exception {
                    HashMap hashMap = new HashMap();
                    hashMap.put("error_msg", th.getMessage());
                    hashMap.put("error_code", Integer.valueOf(ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.a.class) ? ((com.bytedance.android.live.base.c_.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.a.class, "com.byted.broadcast.lite")).b() : -16));
                    com.bytedance.android.livesdk.at.a.a.b(1, SystemClock.uptimeMillis() - uptimeMillis, hashMap);
                    com.bytedance.android.livesdk.at.a.a.a(1, SystemClock.uptimeMillis() - uptimeMillis, hashMap);
                }
            });
        }
    }

    private boolean userLogin() {
        return ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public Observable<Long> observeWallet() {
        return this.walletSubject.observeOn(AndroidSchedulers.mainThread());
    }

    public void setAvailableDiamonds(long j) {
        if (userLogin()) {
            this.walletInfo.setDiamond(j);
            this.walletSubject.onNext(Long.valueOf(getAvailableDiamonds()));
        }
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public long getAvailableDiamonds() {
        if (userLogin()) {
            return this.walletInfo.getDiamond();
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.recharge.api.c
    public boolean isDiamondAvailable(long j) {
        return userLogin() && this.walletInfo.getDiamond() >= j;
    }

    public boolean isSyncWalletInfoSuccess() {
        return this.syncWalletInfoSuccess;
    }
}
