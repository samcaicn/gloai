package com.kwai.opensdk.sdk.model.base;

import android.os.Bundle;
import com.kwai.opensdk.sdk.constants.KwaiOpenSdkCmdEnum;
import com.kwai.opensdk.sdk.constants.KwaiOpenSdkConstants;
import com.kwai.opensdk.sdk.constants.KwaiPlatform;
import com.kwai.opensdk.sdk.utils.BundleUtil;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class BaseReq {

    @KwaiPlatform.Platform
    private String[] platformArray;
    public String sessionId;
    public String thirdExtraInfo;
    public String transaction;

    public abstract boolean checkArgs();

    public void fromBundle(Bundle bundle) {
        this.transaction = BundleUtil.getStringExtra(bundle, KwaiOpenSdkConstants.BUNDLE_TRANSACTION);
        this.sessionId = BundleUtil.getStringExtra(bundle, KwaiOpenSdkConstants.BUNDLE_SESSION_ID);
        this.thirdExtraInfo = BundleUtil.getStringExtra(bundle, KwaiOpenSdkConstants.BUNDLE_THIRD_EXTRA_INFO);
    }

    public abstract String getBundleKey();

    public abstract KwaiOpenSdkCmdEnum getCommand();

    @KwaiPlatform.Platform
    public String[] getPlatformArray() {
        String[] strArr = this.platformArray;
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList(2);
            for (String str : this.platformArray) {
                if ("kwai_app".equals(str) || "nebula_app".equals(str)) {
                    arrayList.add(str);
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                this.platformArray = (String[]) arrayList.toArray(new String[size]);
            } else {
                this.platformArray = new String[]{"kwai_app"};
            }
        } else {
            this.platformArray = new String[]{"kwai_app"};
        }
        return this.platformArray;
    }

    public void setPlatformArray(@KwaiPlatform.Platform String[] strArr) {
        this.platformArray = strArr;
    }

    public void toBundle(Bundle bundle) {
        bundle.putString(KwaiOpenSdkConstants.BUNDLE_COMMAND, getCommand().getCmdString());
        bundle.putString(KwaiOpenSdkConstants.BUNDLE_TRANSACTION, this.transaction);
        bundle.putString(KwaiOpenSdkConstants.BUNDLE_SESSION_ID, this.sessionId);
        bundle.putString(KwaiOpenSdkConstants.BUNDLE_THIRD_EXTRA_INFO, this.thirdExtraInfo);
    }
}
