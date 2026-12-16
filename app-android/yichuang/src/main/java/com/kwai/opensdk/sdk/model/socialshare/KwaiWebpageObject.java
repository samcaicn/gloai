package com.kwai.opensdk.sdk.model.socialshare;

import android.os.Bundle;
import com.kwai.opensdk.sdk.constants.KwaiOpenSdkConstants;
import com.kwai.opensdk.sdk.model.socialshare.KwaiMediaMessage;
import com.kwai.opensdk.sdk.utils.BundleUtil;
import com.kwai.opensdk.sdk.utils.LogUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class KwaiWebpageObject implements KwaiMediaMessage.IMediaObject {
    private static final int LENGTH_LIMIT = 10240;
    public String webpageUrl;

    @Override // com.kwai.opensdk.sdk.model.socialshare.KwaiMediaMessage.IMediaObject
    public boolean checkArgs() {
        String str = this.webpageUrl;
        if (str != null && str.length() != 0 && this.webpageUrl.length() <= LENGTH_LIMIT) {
            return true;
        }
        LogUtil.e(KwaiOpenSdkConstants.TAG, "KwaiWebpageObject checkArgs fail, webpageUrl is invalid");
        return false;
    }

    @Override // com.kwai.opensdk.sdk.model.socialshare.KwaiMediaMessage.IMediaObject
    public void serialize(Bundle bundle) {
        bundle.putString(SocialShareConstants.BUNDLE_OBJECT_URL, this.webpageUrl);
    }

    @Override // com.kwai.opensdk.sdk.model.socialshare.KwaiMediaMessage.IMediaObject
    public int type() {
        return 1;
    }

    @Override // com.kwai.opensdk.sdk.model.socialshare.KwaiMediaMessage.IMediaObject
    public void unserialize(Bundle bundle) {
        this.webpageUrl = BundleUtil.getStringExtra(bundle, SocialShareConstants.BUNDLE_OBJECT_URL);
    }
}
