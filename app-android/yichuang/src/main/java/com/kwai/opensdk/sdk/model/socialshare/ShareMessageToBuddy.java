package com.kwai.opensdk.sdk.model.socialshare;

import android.os.Bundle;
import android.text.TextUtils;
import com.kwai.opensdk.sdk.constants.KwaiOpenSdkCmdEnum;
import com.kwai.opensdk.sdk.constants.KwaiOpenSdkConstants;
import com.kwai.opensdk.sdk.model.base.BaseReq;
import com.kwai.opensdk.sdk.model.base.BaseResp;
import com.kwai.opensdk.sdk.model.socialshare.KwaiMediaMessage;
import com.kwai.opensdk.sdk.utils.BundleUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class ShareMessageToBuddy {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Req extends BaseReq {
        public KwaiMediaMessage message;
        public String openId;
        public String targetOpenId;

        public Req() {
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseReq
        public boolean checkArgs() {
            KwaiMediaMessage kwaiMediaMessage = this.message;
            return (kwaiMediaMessage == null || !kwaiMediaMessage.checkArgs() || TextUtils.isEmpty(this.targetOpenId) || this.targetOpenId.equals(this.openId)) ? false : true;
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseReq
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.message = KwaiMediaMessage.Builder.fromBundle(bundle);
            this.targetOpenId = BundleUtil.getStringExtra(bundle, SocialShareConstants.BUNDLE_TARGET_OPEN_ID);
            this.openId = BundleUtil.getStringExtra(bundle, KwaiOpenSdkConstants.BUNDLE_OPEN_ID);
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseReq
        public String getBundleKey() {
            return getCommand().getBundleKey();
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseReq
        public KwaiOpenSdkCmdEnum getCommand() {
            return KwaiOpenSdkCmdEnum.CMD_SHARE_MESSAGE_TO_BUDDY;
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseReq
        public void toBundle(Bundle bundle) {
            Bundle bundle2 = KwaiMediaMessage.Builder.toBundle(this.message);
            super.toBundle(bundle2);
            bundle.putAll(bundle2);
            bundle.putString(SocialShareConstants.BUNDLE_TARGET_OPEN_ID, this.targetOpenId);
            bundle.putString(KwaiOpenSdkConstants.BUNDLE_OPEN_ID, this.openId);
        }

        public Req(Bundle bundle) {
            fromBundle(bundle);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Resp extends BaseResp {
        public Resp() {
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseResp
        public boolean checkArgs() {
            return true;
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseResp
        public KwaiOpenSdkCmdEnum getCommand() {
            return KwaiOpenSdkCmdEnum.CMD_SHARE_MESSAGE_TO_BUDDY;
        }

        @Override // com.kwai.opensdk.sdk.model.base.BaseResp
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
        }

        public Resp(Bundle bundle) {
            fromBundle(bundle);
        }
    }
}
