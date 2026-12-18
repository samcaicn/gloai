package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.ak.a;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.event.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: GiftTabViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class p extends a {
    public p() {
        this.c.add(a.a().a(i.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$p$HOgfgwnCFT1vrc35GcVtFcnNOh8
            public final void accept(Object obj) {
                p.a((i) obj);
            }
        }));
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            this.c.add(iWalletService.walletCenter().a().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$p$k9NkOmHpipzA8W44exC2kcS_sP0
                public final void accept(Object obj) {
                    p.this.a((Long) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$p$Arg_yh6R5-VQnytUxXYkWxI7hyI
                public final void accept(Object obj) {
                    com.bytedance.android.live.core.b_.a.b("GiftViewModelManager", (Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(i iVar) throws Exception {
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        a();
    }

    private void b() {
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().c();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a
    public boolean b(d dVar) {
        if (dVar == null) {
            return false;
        }
        dVar.b();
        int a = dVar.a();
        if (a == 5) {
            this.b.a((b) null);
        } else {
            if (a != 9) {
                return false;
            }
            b();
        }
        return true;
    }
}
