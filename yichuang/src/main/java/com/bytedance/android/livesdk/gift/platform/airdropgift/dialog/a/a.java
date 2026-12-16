package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a;

import androidx.lifecycle.ViewModel;
import io.reactivex.disposables.CompositeDisposable;

/* compiled from: AbsAirdropGiftViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends ViewModel {
    i a;
    c b;
    final CompositeDisposable c = new CompositeDisposable();

    public abstract boolean b(b bVar);

    public final boolean a(b bVar) {
        i iVar = this.a;
        if (iVar != null) {
            return iVar.a(bVar);
        }
        return false;
    }

    public void onCleared() {
        this.c.dispose();
        this.a = null;
        this.b = null;
        super.onCleared();
    }

    public void a(i iVar) {
        this.a = iVar;
        this.b = iVar.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        i iVar = this.a;
        if (iVar != null) {
            iVar.q();
        }
    }
}
