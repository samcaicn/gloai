package com.bytedance.sdk.open.b;

import android.os.Bundle;
import com.bytedance.sdk.open.aweme.base.MediaContent;
import com.bytedance.sdk.open.douyin.model.ContactHtmlObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {

    /* renamed from: com.bytedance.sdk.open.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0104a extends com.bytedance.sdk.open.aweme.a.b.a {
        public String b;
        public MediaContent c;
        public ContactHtmlObject d;
        public String e;

        public C0104a() {
        }

        public C0104a(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.bytedance.sdk.open.aweme.a.b.a
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.callerPackage = bundle.getString("_aweme_share_contact_caller_package");
            this.extras = bundle.getBundle("_aweme_share_contact_params_extra");
            this.callerLocalEntry = bundle.getString("_aweme_share_contact_caller_local_entry");
            this.b = bundle.getString("_aweme_open_sdk_share_contact_client_key");
            this.c = MediaContent.Builder.fromBundle(bundle);
            this.d = ContactHtmlObject.unserialize(bundle);
            this.e = bundle.getString("_aweme_open_sdk_share_contact_state_key", "");
        }

        @Override // com.bytedance.sdk.open.aweme.a.b.a
        public int getType() {
            return 5;
        }

        @Override // com.bytedance.sdk.open.aweme.a.b.a
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putInt("_aweme_share_contact_params_type", getType());
            bundle.putBundle("_aweme_share_contact_params_extra", this.extras);
            bundle.putString("_aweme_share_contact_caller_local_entry", this.callerLocalEntry);
            bundle.putString("_aweme_open_sdk_share_contact_state_key", this.e);
            bundle.putString("_aweme_open_sdk_share_contact_client_key", this.b);
            MediaContent mediaContent = this.c;
            if (mediaContent != null) {
                bundle.putAll(MediaContent.Builder.toBundle(mediaContent));
            }
            ContactHtmlObject contactHtmlObject = this.d;
            if (contactHtmlObject != null) {
                contactHtmlObject.serialize(bundle);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends com.bytedance.sdk.open.aweme.a.b.b {
        public String a;

        @Override // com.bytedance.sdk.open.aweme.a.b.b
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.errorCode = bundle.getInt("_aweme_share_contact_params_error_code");
            this.errorMsg = bundle.getString("_aweme_share_contact_params_error_msg");
            this.extras = bundle.getBundle("_aweme_share_contact_params_extra");
            this.a = bundle.getString("_aweme_open_sdk_share_contact_state_key");
        }

        @Override // com.bytedance.sdk.open.aweme.a.b.b
        public int getType() {
            return 6;
        }

        @Override // com.bytedance.sdk.open.aweme.a.b.b
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putInt("_aweme_share_contact_params_error_code", this.errorCode);
            bundle.putString("_aweme_share_contact_params_error_msg", this.errorMsg);
            bundle.putInt("_aweme_share_contact_params_type", getType());
            bundle.putBundle("_aweme_share_contact_params_extra", this.extras);
        }
    }
}
