package com.android.ims;

import android.content.Context;
import android.os.PersistableBundle;
import android.os.SystemProperties;
import android.telephony.CarrierConfigManager;
import android.telephony.SubscriptionManager;
import com.android.telephony.Rlog;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ImsManagerExtImpl implements IImsManagerExt {
    private static final String CONFIG_SUPPORT_VIWIFI_BOOL = "config_oplus_support_viwifi_bool";
    private static final boolean DBG;
    private static final boolean SDEBUG;
    private static final String TAG = "ImsManagerExtImpl";
    private CarrierConfigManager mConfigManager;
    private Context mContext;
    public Executor mExecutor;
    private ImsManager mImsManager;
    private int mPhoneId;
    private OplusSesImsManagerExt mSesImsManagerExt;
    private static final boolean SWITCH_LOG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final boolean SECURE_DBG = SystemProperties.getBoolean("persist.radio.securitylog.debug", false);

    static {
        boolean z = false;
        if (SWITCH_LOG && SECURE_DBG) {
            z = true;
        }
        SDEBUG = z;
        DBG = SDEBUG;
    }

    public ImsManagerExtImpl(Object base) {
        this(((ImsManager) base).getWrapper().getContext(), ((ImsManager) base).getWrapper().getPhoneId(), (ImsManager) base, ((ImsManager) base).getWrapper().getCarrierConfigManager(), ((ImsManager) base).getWrapper().getExecutor());
    }

    public ImsManagerExtImpl(Context context, int phoneId, ImsManager imsManager, CarrierConfigManager carrierConfigManager, Executor executor) {
        this.mSesImsManagerExt = null;
        this.mContext = context;
        this.mPhoneId = phoneId;
        this.mImsManager = imsManager;
        if (this.mImsManager == null) {
            this.mImsManager = ImsManager.getInstance(this.mContext, phoneId);
        }
        this.mConfigManager = carrierConfigManager;
        if (this.mConfigManager == null) {
            this.mConfigManager = (CarrierConfigManager) context.getSystemService("carrier_config");
        }
        this.mExecutor = executor;
        this.mSesImsManagerExt = new OplusSesImsManagerExt(this.mContext);
        log("OplusImsManagerExt init!!");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateImsUserAgent() {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ims.ImsManagerExtImpl.updateImsUserAgent():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateImsUserAgent$0(String imsUserAgentFinal) {
        try {
            this.mImsManager.getConfigInterface().setProvisionedStringValue(12, imsUserAgentFinal);
        } catch (Exception e) {
            loge(e.toString());
        } catch (ImsException e2) {
            loge(e2.toString());
        }
    }

    public boolean getBooleanCarrierConfigForSlot(String key, boolean defValue) {
        int subId = getSubId(this.mPhoneId);
        PersistableBundle b = null;
        if (this.mConfigManager != null) {
            b = this.mConfigManager.getConfigForSubId(subId);
        }
        if (b != null) {
            return b.getBoolean(key, defValue);
        }
        return defValue;
    }

    public boolean isViwifEnabledByPlatform() {
        return getBooleanCarrierConfigForSlot(CONFIG_SUPPORT_VIWIFI_BOOL, false);
    }

    public boolean isFeatureEnabledByPlatformExt(int feature) {
        if (this.mContext == null) {
            loge("Invalid: context=" + this.mContext + ", return true");
            return true;
        }
        if (this.mSesImsManagerExt == null) {
            loge("mSesImsManagerExt == null, return true");
            return true;
        }
        boolean isEnabled = this.mSesImsManagerExt.isFeatureEnabledByPlatform(this.mContext, feature, this.mPhoneId);
        return isEnabled;
    }

    public void setShowConfListWithoutCep(ImsManager mgr, ImsCall imsCall) {
        log("setShowConfListWithoutCep: imsCall = " + imsCall);
        boolean withoutCep = mgr.getWrapper().getBooleanCarrierConfig("carrier_show_ims_conference_list_without_cep_config");
        imsCall.getWrapper().setShowConfListWithoutCep(withoutCep);
    }

    public static int getSubId(int phoneId) {
        int[] subIds = SubscriptionManager.getSubId(phoneId);
        if (subIds == null || subIds.length < 1) {
            return -1;
        }
        int subId = subIds[0];
        return subId;
    }

    private void log(String s) {
        Rlog.d("ImsManagerExtImpl [" + this.mPhoneId + "]", s);
    }

    private void loge(String s) {
        Rlog.e("ImsManagerExtImpl [" + this.mPhoneId + "]", s);
    }
}
