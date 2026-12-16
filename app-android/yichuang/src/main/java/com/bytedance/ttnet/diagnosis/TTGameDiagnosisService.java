package com.bytedance.ttnet.diagnosis;

import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.common.utility.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TTGameDiagnosisService {
    private static final String TAG = "TTGameDiagnosisService";
    private static volatile TTGameDiagnosisService sInstance;
    private IDiagnosisRequest mRequest = null;
    private volatile boolean mIsMonitoring = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class a implements IDiagnosisCallback {
        a(TTGameDiagnosisService tTGameDiagnosisService) {
        }

        @Override // com.bytedance.ttnet.diagnosis.IDiagnosisCallback
        public void onDiagnosisComplete(String str) {
            if (Logger.debug()) {
                Logger.d(TTGameDiagnosisService.TAG, "onDiagnosisComplete: " + str);
            }
        }
    }

    private TTGameDiagnosisService() {
    }

    public static TTGameDiagnosisService inst() {
        if (sInstance == null) {
            synchronized (TTGameDiagnosisService.class) {
                if (sInstance == null) {
                    sInstance = new TTGameDiagnosisService();
                }
            }
        }
        return sInstance;
    }

    public void doDiagnosisDuringGaming(String str) {
        synchronized (this) {
            if (this.mIsMonitoring) {
                this.mRequest.doExtraCommand("diagnosis", str);
            }
        }
    }

    public boolean isMonitoring() {
        return this.mIsMonitoring;
    }

    public void monitorBegin(String str, String str2) throws Exception {
        synchronized (this) {
            if (this.mIsMonitoring) {
                return;
            }
            IDiagnosisRequest createRequest = TTNetDiagnosisService.createRequest(4, str, 0, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
            this.mRequest = createRequest;
            createRequest.start(new a(this));
            this.mRequest.doExtraCommand("extra_info", str2);
            this.mIsMonitoring = true;
        }
    }

    public void monitorEnd() {
        synchronized (this) {
            if (this.mIsMonitoring) {
                this.mRequest.doExtraCommand("finish", "");
                this.mIsMonitoring = false;
            }
        }
    }
}
