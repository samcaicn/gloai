package com.android.internal.telephony.domainselection;

import androidx.annotation.NonNull;
import android.telephony.DomainSelectionService;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.domainselection.DomainSelectionConnection;
import java.util.concurrent.CompletableFuture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SmsDomainSelectionConnection extends DomainSelectionConnection {
    private DomainSelectionConnection.DomainSelectionConnectionCallback mCallback;

    public SmsDomainSelectionConnection(Phone phone, DomainSelectionController domainSelectionController) {
        this(phone, domainSelectionController, false);
        this.mTag = "DomainSelectionConnection-SMS";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SmsDomainSelectionConnection(Phone phone, DomainSelectionController domainSelectionController, boolean z) {
        super(phone, 2, z, domainSelectionController);
    }

    @Override // com.android.internal.telephony.domainselection.DomainSelectionConnection
    public void onWlanSelected() {
        super.onDomainSelected(2);
    }

    @Override // com.android.internal.telephony.domainselection.DomainSelectionConnection
    public void onSelectionTerminated(int i) {
        DomainSelectionConnection.DomainSelectionConnectionCallback domainSelectionConnectionCallback = this.mCallback;
        if (domainSelectionConnectionCallback != null) {
            domainSelectionConnectionCallback.onSelectionTerminated(i);
        }
    }

    @NonNull
    public CompletableFuture<Integer> requestDomainSelection(@NonNull DomainSelectionService.SelectionAttributes selectionAttributes, @NonNull DomainSelectionConnection.DomainSelectionConnectionCallback domainSelectionConnectionCallback) {
        this.mCallback = domainSelectionConnectionCallback;
        selectDomain(selectionAttributes);
        return getCompletableFuture();
    }
}
