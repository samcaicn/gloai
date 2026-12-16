package android.view.inputmethod;

import android.os.CancellationSignal;
import android.os.CancellationSignalBeamer;
import android.os.IBinder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class CancellableHandwritingGesture extends HandwritingGesture {
    CancellationSignal mCancellationSignal;
    IBinder mCancellationSignalToken;

    public void setCancellationSignal(CancellationSignal cancellationSignal) {
        this.mCancellationSignal = cancellationSignal;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CancellationSignal getCancellationSignal() {
        return this.mCancellationSignal;
    }

    public void unbeamCancellationSignal(CancellationSignalBeamer.Receiver receiver) {
        if (this.mCancellationSignalToken != null) {
            this.mCancellationSignal = receiver.unbeam(this.mCancellationSignalToken);
            this.mCancellationSignalToken = null;
        }
    }
}
