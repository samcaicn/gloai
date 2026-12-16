package android.net.wifi;

import android.net.wifi.IPreCacResultCb;
import com.oplus.direct.PreCacResultCb;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PreCacResultCbProxy extends IPreCacResultCb.Stub {
    private PreCacResultCb mCallBack;
    private Executor mExecutor;

    public PreCacResultCbProxy(Executor executor, PreCacResultCb callBack) {
        this.mExecutor = executor;
        this.mCallBack = callBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPreCacResultReport$0(int status) {
        this.mCallBack.onPreCacResultReport(status);
    }

    @Override // android.net.wifi.IPreCacResultCb
    public void onPreCacResultReport(final int status) {
        this.mExecutor.execute(new Runnable() { // from class: android.net.wifi.PreCacResultCbProxy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PreCacResultCbProxy.this.lambda$onPreCacResultReport$0(status);
            }
        });
    }
}
