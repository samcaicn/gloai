package com.bytedance.sdk.open.aweme.b;

import android.os.Bundle;
import com.bytedance.applog.throttle.CongestionController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {

    /* renamed from: com.bytedance.sdk.open.aweme.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0097a extends com.bytedance.sdk.open.aweme.a_.b.a {
        public String a;
        public int b;
        public String c;
        public int d = 1;

        public C0097a() {
        }

        public C0097a(Bundle bundle) {
            fromBundle(bundle);
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public boolean checkArgs() {
            if (this.b <= 0) {
                return false;
            }
            return super.checkArgs();
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.a = bundle.getString("_aweme_open_sdk_params_ability_state");
            this.b = bundle.getInt("__aweme_open_sdk_params_ability_type");
            this.c = bundle.getString("__aweme_open_sdk_params_ability_data");
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public int getType() {
            return 9;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.a
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putString("_bytedance_params_type_caller_package", this.callerPackage);
            bundle.putString("_aweme_open_sdk_params_ability_state", this.a);
            bundle.putInt("__aweme_open_sdk_params_ability_type", this.b);
            bundle.putString("__aweme_open_sdk_params_ability_data", this.c);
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
            this.a = bundle.getString("_aweme_open_sdk_params_ability_state");
            this.b = bundle.getInt("__aweme_open_sdk_params_ability_type");
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public int getType() {
            return 10;
        }

        @Override // com.bytedance.sdk.open.aweme.a_.b.b
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putString("_aweme_open_sdk_params_ability_state", this.a);
            bundle.putInt("__aweme_open_sdk_params_ability_type", this.b);
        }
    }

    public static int a(int i) {
        if (i == 1 || i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i != 4) {
            return CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        }
        return 4;
    }
}
