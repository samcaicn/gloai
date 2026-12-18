package com.bytedance.sdk.open.aweme.e;

import android.os.Bundle;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.base.AnchorObject;
import com.bytedance.sdk.open.aweme.base.MediaContent;
import com.bytedance.sdk.open.aweme.base.MicroAppInfo;
import com.bytedance.sdk.open.aweme.base.ShareParam;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {

    /* renamed from: com.bytedance.sdk.open.aweme.e.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0103a extends com.bytedance.sdk.open.aweme.a_.b.a {
        public ArrayList<String> b;
        public MediaContent c;
        public MicroAppInfo d;
        public AnchorObject e;
        public String f;
        public String g;
        public String h;
        public ShareParam i;
        public String m;
        private int n = 0;
        public boolean a = false;
        public boolean j = false;
        public int k = 0;
        public int l = 10003;

        public C0103a() {
        }

        public C0103a(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public boolean checkArgs() {
            MediaContent mediaContent = this.c;
            if (mediaContent != null) {
                return mediaContent.checkArgs();
            }
            Log.e("Aweme.OpenSDK.Share", "checkArgs fail ,mediaContent is null");
            return false;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.f = bundle.getString("_aweme_open_sdk_params_caller_package");
            this.callerLocalEntry = bundle.getString("_aweme_open_sdk_params_caller_local_entry");
            this.h = bundle.getString("_aweme_open_sdk_params_state");
            this.g = bundle.getString("_aweme_open_sdk_params_client_key");
            this.n = bundle.getInt("_aweme_open_sdk_params_target_landpage_scene", 0);
            this.b = bundle.getStringArrayList("_aweme_open_sdk_params_hashtag_list");
            this.c = MediaContent.Builder.fromBundle(bundle);
            this.d = MicroAppInfo.unserialize(bundle);
            this.e = AnchorObject.unserialize(bundle);
            this.j = bundle.getBoolean("_aweme_open_sdk_params_share_new_share", false);
            this.i = ShareParam.unserialize(bundle);
            this.k = bundle.getInt("_aweme_open_sdk_params_share_to_type");
            this.m = bundle.getString("_aweme_open_sdk_params_feature");
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public int getType() {
            return 3;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.callerLocalEntry);
            bundle.putString("_aweme_open_sdk_params_client_key", this.g);
            bundle.putString("_aweme_open_sdk_params_caller_package", this.f);
            if (this.a) {
                bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", 2);
            } else {
                bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", 0);
            }
            bundle.putString("_aweme_open_sdk_params_state", this.h);
            MediaContent mediaContent = this.c;
            if (mediaContent != null) {
                bundle.putAll(MediaContent.Builder.toBundle(mediaContent));
            }
            ArrayList<String> arrayList = this.b;
            if (arrayList != null && arrayList.size() > 0) {
                bundle.putString("_aweme_open_sdk_params_target_scene", (String) ZeusTransformUtils.preCheckCast(this.b.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                bundle.putStringArrayList("_aweme_open_sdk_params_hashtag_list", this.b);
            }
            MicroAppInfo microAppInfo = this.d;
            if (microAppInfo != null) {
                microAppInfo.serialize(bundle);
            }
            AnchorObject anchorObject = this.e;
            if (anchorObject != null) {
                anchorObject.serialize(bundle);
            }
            ShareParam shareParam = this.i;
            if (shareParam != null) {
                shareParam.serialize(bundle);
            }
            bundle.putBoolean("_aweme_open_sdk_params_share_new_share", this.j);
            bundle.putInt("_aweme_open_sdk_params_share_to_type", this.k);
            bundle.putString("_aweme_open_sdk_params_feature", this.m);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends com.bytedance.sdk.open.aweme.a_.b.b {
        public String a;
        public int b;

        public b() {
        }

        public b(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.errorCode = bundle.getInt("_aweme_open_sdk_params_error_code");
            this.errorMsg = bundle.getString("_aweme_open_sdk_params_error_msg");
            this.extras = bundle.getBundle("_bytedance_params_extra");
            this.a = bundle.getString("_aweme_open_sdk_params_state");
            this.b = bundle.getInt("_aweme_open_sdk_params_sub_error_code", -1000);
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public int getType() {
            return 4;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putInt("_aweme_open_sdk_params_error_code", this.errorCode);
            bundle.putString("_aweme_open_sdk_params_error_msg", this.errorMsg);
            bundle.putInt("_aweme_open_sdk_params_type", getType());
            bundle.putBundle("_bytedance_params_extra", this.extras);
            bundle.putString("_aweme_open_sdk_params_state", this.a);
            bundle.putInt("_aweme_open_sdk_params_sub_error_code", this.b);
        }
    }
}
