package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.ThreadUtils;
import android.net.connectivity.org.chromium.base.supplier.SupplierUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class SupplierUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    private SupplierUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Barrier {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private Runnable mCallback;
        private final ThreadUtils.ThreadChecker mThreadChecker;
        private int mWaitingCount;

        private Barrier() {
            this.mThreadChecker = new ThreadUtils.ThreadChecker();
        }

        void waitForAll(Runnable callback, Supplier... suppliers) {
            this.mThreadChecker.assertOnValidThread();
            this.mCallback = callback;
            int waitingSupplierCount = 0;
            Callback<?> supplierCallback = new Callback() { // from class: android.net.connectivity.org.chromium.base.supplier.SupplierUtils$Barrier$$ExternalSyntheticLambda0
                @Override // android.net.connectivity.org.chromium.base.Callback
                /* renamed from: onResult */
                public final void lambda$bind$0(Object obj) {
                    SupplierUtils.Barrier.this.lambda$waitForAll$0(obj);
                }
            };
            for (Supplier supplier : suppliers) {
                if (!supplier.hasValue()) {
                    waitingSupplierCount++;
                    if (supplier instanceof ObservableSupplier) {
                        ObservableSupplier<?> observableSupplier = (ObservableSupplier) supplier;
                        new OneShotCallback(observableSupplier, supplierCallback);
                    } else if (supplier instanceof OneshotSupplier) {
                        ((OneshotSupplier) supplier).onAvailable(supplierCallback);
                    } else if (supplier instanceof SyncOneshotSupplier) {
                        ((SyncOneshotSupplier) supplier).onAvailable(supplierCallback);
                    }
                }
            }
            this.mWaitingCount = waitingSupplierCount;
            notifyCallbackIfAppropriate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$waitForAll$0(Object unused) {
            onSupplierAvailable();
        }

        private void onSupplierAvailable() {
            this.mThreadChecker.assertOnValidThread();
            this.mWaitingCount--;
            notifyCallbackIfAppropriate();
        }

        private void notifyCallbackIfAppropriate() {
            if (this.mWaitingCount == 0 && this.mCallback != null) {
                this.mCallback.run();
                this.mCallback = null;
            }
        }
    }

    public static void waitForAll(Runnable callback, Supplier... suppliers) {
        new Barrier().waitForAll(callback, suppliers);
    }
}
