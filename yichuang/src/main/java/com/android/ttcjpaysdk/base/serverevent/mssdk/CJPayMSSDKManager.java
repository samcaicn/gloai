package com.android.ttcjpaysdk.base.serverevent.mssdk;

import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: CJPayMSSDKManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/android/ttcjpaysdk/base/serverevent/mssdk/CJPayMSSDKManager;", "", "()V", "isMSSDKInstalled", "", "msManager", "Lcom/bytedance/mobsec/metasec/ml/MSManager;", "checkMSSDKInstalled", "report", "", "sceneName", "", "base-server-event_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayMSSDKManager {
    public static final CJPayMSSDKManager INSTANCE = new CJPayMSSDKManager();
    private static volatile int isMSSDKInstalled = -1;
    private static MSManager msManager;

    private CJPayMSSDKManager() {
    }

    @JvmStatic
    public static final void report(String sceneName) {
        boolean z;
        try {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(sceneName, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence != null && charSequence.length() != 0) {
                z = false;
                if (!z || isMSSDKInstalled == 0) {
                }
                CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(CJPayHostInfo.aid, CharSequence.class, "com.byted.broadcast.lite");
                if (charSequence2 == null || charSequence2.length() == 0) {
                    return;
                }
                if (isMSSDKInstalled == -1) {
                    isMSSDKInstalled = INSTANCE.checkMSSDKInstalled();
                    if (isMSSDKInstalled == 0) {
                        return;
                    }
                }
                if (msManager == null) {
                    msManager = MSManagerUtils.get(CJPayHostInfo.aid);
                }
                MSManager mSManager = msManager;
                if (mSManager != null) {
                    mSManager.report(sceneName);
                    return;
                }
                return;
            }
            z = true;
            if (z) {
            }
        } catch (Throwable unused) {
        }
    }

    private final int checkMSSDKInstalled() {
        try {
            ZeusTransformUtils.forName(CJPayMSSDKConstant.TT_CJ_PAY_MSSDK_INSTALL_FLAG, "com.byted.broadcast.lite");
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }
}
