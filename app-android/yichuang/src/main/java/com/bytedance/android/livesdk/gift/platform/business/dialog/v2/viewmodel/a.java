package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import androidx.lifecycle.ViewModel;
import io.reactivex.disposables.CompositeDisposable;

/* compiled from: AbsGiftViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends ViewModel {
    r a;
    e b;
    final CompositeDisposable c = new CompositeDisposable();

    public abstract boolean b(d dVar);

    public final boolean a(d dVar) {
        r rVar = this.a;
        if (rVar != null) {
            return rVar.a(dVar);
        }
        return false;
    }

    public void onCleared() {
        this.c.dispose();
        this.a = null;
        this.b = null;
        super.onCleared();
    }

    public void a(r rVar) {
        this.a = rVar;
        this.b = rVar.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        r rVar = this.a;
        if (rVar != null) {
            rVar.t();
        }
    }
}
