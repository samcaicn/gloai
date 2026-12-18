package com.bytedance.sdk.open.aweme.authorize.model;

import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.a_.b.a;
import com.bytedance.sdk.open.aweme.a_.b.b;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Authorization {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Request extends a {
        public static final int AUTH_TYPE_MOBILE_AUTO = 1;
        public static final int AUTH_TYPE_MOBILE_VERIFICATION = 2;
        public static final int AUTH_TYPE_NORMAL = 0;
        public String authTicket;
        public String clientKey;
        public String commentId;
        public String maskPhoneNumber;
        public String optionalScope0;
        public String optionalScope1;
        public String redirectUri;
        public String scope;
        public String state;
        public String thirdAuthScene;
        public VerifyObject verifyObject;
        public boolean isSupportLite = true;
        public boolean isThridAuthDialog = false;
        public boolean isSkipUIInThirdAuth = false;
        public boolean isOtherAccountAuth = false;
        public String webAuthType = null;
        public int authType = 0;

        public Request() {
        }

        public Request(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.state = bundle.getString("_bytedance_params_state");
            this.clientKey = bundle.getString("_bytedance_params_client_key");
            this.redirectUri = bundle.getString("_bytedance_params_redirect_uri");
            this.scope = bundle.getString("_bytedance_params_scope");
            this.optionalScope0 = bundle.getString("_bytedance_params_optional_scope0");
            this.optionalScope1 = bundle.getString("_bytedance_params_optional_scope1");
            this.authTicket = bundle.getString("_bytedance_params_auth_ticket");
            this.maskPhoneNumber = bundle.getString("_bytedance_params_auth_mask_phone");
            this.commentId = bundle.getString("_bytedance_params_auth_comment_id");
            String string = bundle.getString("_aweme_params_verify_scope");
            if (string != null) {
                this.verifyObject = (VerifyObject) ZeusTransformUtils.preCheckCast(new Gson().fromJson(string, VerifyObject.class), VerifyObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            this.isSkipUIInThirdAuth = bundle.getBoolean("_bytedance_params_is_skip_ui_in_third_auth");
            this.thirdAuthScene = bundle.getString("_bytedance_params_third_auth_scene");
            this.isOtherAccountAuth = bundle.getBoolean("is_other_account_auth");
            this.webAuthType = bundle.getString("_bytedance_params_web_auth_type");
            this.authType = bundle.getInt("_bytedance_params_auth_type");
        }

        public String getClientKey() {
            return this.clientKey;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public int getType() {
            return 1;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putString("_bytedance_params_state", this.state);
            bundle.putString("_bytedance_params_client_key", this.clientKey);
            bundle.putString("_bytedance_params_redirect_uri", this.redirectUri);
            bundle.putString("_bytedance_params_scope", this.scope);
            bundle.putString("_bytedance_params_optional_scope0", this.optionalScope0);
            bundle.putString("_bytedance_params_optional_scope1", this.optionalScope1);
            bundle.putString("_bytedance_params_auth_ticket", this.authTicket);
            bundle.putString("_bytedance_params_auth_mask_phone", this.maskPhoneNumber);
            bundle.putString("_bytedance_params_auth_comment_id", this.commentId);
            if (this.verifyObject != null) {
                bundle.putString("_aweme_params_verify_scope", new Gson().toJson(this.verifyObject));
            }
            bundle.putBoolean("_bytedance_params_is_skip_ui_in_third_auth", this.isSkipUIInThirdAuth);
            bundle.putString("_bytedance_params_third_auth_scene", this.thirdAuthScene);
            bundle.putBoolean("is_other_account_auth", this.isOtherAccountAuth);
            bundle.putString("_bytedance_params_web_auth_type", this.webAuthType);
            bundle.putInt("_bytedance_params_auth_type", this.authType);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Response extends b {
        public String authCode;
        public String grantedPermissions;
        public String state;

        public Response() {
        }

        public Response(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.authCode = bundle.getString("_bytedance_params_authcode");
            this.state = bundle.getString("_bytedance_params_state");
            this.grantedPermissions = bundle.getString("_bytedance_params_granted_permission");
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public int getType() {
            return 2;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putString("_bytedance_params_authcode", this.authCode);
            bundle.putString("_bytedance_params_state", this.state);
            bundle.putString("_bytedance_params_granted_permission", this.grantedPermissions);
        }
    }
}
