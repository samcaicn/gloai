package org.chromium;

import com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend;
import com.ttnet.org.chromium.net.urlconnection.CronetHttpURLConnection;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CronetDependManager implements ICronetDepend {
    private static volatile CronetDependManager sCronetDependManager;
    private ICronetDepend mCronetDependAdapter;

    private CronetDependManager() {
    }

    public static CronetDependManager inst() {
        if (sCronetDependManager == null) {
            synchronized (CronetDependManager.class) {
                if (sCronetDependManager == null) {
                    sCronetDependManager = new CronetDependManager();
                }
            }
        }
        return sCronetDependManager;
    }

    public String getSsCookieKey() {
        ICronetDepend iCronetDepend = this.mCronetDependAdapter;
        return iCronetDepend != null ? iCronetDepend.getSsCookieKey() : CronetHttpURLConnection.SS_COOKIE;
    }

    public void loggerD(String str, String str2) {
        ICronetDepend iCronetDepend = this.mCronetDependAdapter;
        if (iCronetDepend != null) {
            iCronetDepend.loggerD(str, str2);
        }
    }

    public boolean loggerDebug() {
        ICronetDepend iCronetDepend = this.mCronetDependAdapter;
        if (iCronetDepend != null) {
            return iCronetDepend.loggerDebug();
        }
        return false;
    }

    public void setAdapter(ICronetDepend iCronetDepend) {
        this.mCronetDependAdapter = (ICronetDepend) ZeusTransformUtils.wrapperContextForParams(iCronetDepend, ICronetDepend.class, "com.byted.broadcast.lite");
    }
}
