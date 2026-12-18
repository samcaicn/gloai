package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a;

import com.bytedance.android.live.wallet.IWalletService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: AirdropGiftTabViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends a {
    public h() {
        this.c.add(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.event.i.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$h$lA-4lB2oQZbcfP1JkqaWMc49au4
            public final void accept(Object obj) {
                h.a((com.bytedance.android.livesdk.event.i) obj);
            }
        }));
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            this.c.add(iWalletService.walletCenter().a().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$h$HYrShy9Judv_hUAIkqU1dFeX7mY
                public final void accept(Object obj) {
                    h.this.a((Long) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$h$k2_tDK8BjK9DI5XGu1CUGqn3mvs
                public final void accept(Object obj) {
                    com.bytedance.android.live.core.b_.a.b("GiftViewModelManager", (Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.livesdk.event.i iVar) throws Exception {
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        a();
    }

    private void b() {
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.walletCenter().c();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.a
    public boolean b(b bVar) {
        if (bVar == null) {
            return false;
        }
        bVar.b();
        int a = bVar.a();
        if (a == 5) {
            this.b.a((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) null);
        } else {
            if (a != 9) {
                return false;
            }
            b();
        }
        return true;
    }
}
