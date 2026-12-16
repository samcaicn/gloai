package com.bytedance.android.livesdk.user;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LoginParams {
    private String a;
    private String b;
    private int c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private boolean h;

    public static Builder a() {
        return new Builder();
    }

    private LoginParams(Builder builder) {
        this.a = builder.msg;
        this.b = builder.imageUrl;
        this.c = builder.fromType;
        this.d = builder.source;
        this.e = builder.enterFrom;
        this.f = builder.actionType;
        this.g = builder.hasCoupon;
        this.h = builder.hasCoin;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.h;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private String actionType;
        private String enterFrom;
        private int fromType;
        private boolean hasCoin;
        private boolean hasCoupon;
        private String imageUrl;
        private String msg;
        private String source;

        private Builder() {
            this.msg = "";
            this.imageUrl = "";
            this.source = "";
            this.enterFrom = "";
            this.actionType = "";
            this.hasCoupon = false;
            this.hasCoin = false;
        }

        public Builder setMsg(String str) {
            this.msg = str;
            return this;
        }

        public Builder setImageUrl(String str) {
            this.imageUrl = str;
            return this;
        }

        public Builder setFromType(int i) {
            this.fromType = i;
            return this;
        }

        public Builder setSource(String str) {
            this.source = str;
            return this;
        }

        public Builder setEnterFrom(String str) {
            this.enterFrom = str;
            return this;
        }

        public Builder setActionType(String str) {
            this.actionType = str;
            return this;
        }

        public Builder setCouponState(boolean z) {
            this.hasCoupon = z;
            return this;
        }

        public Builder setGoldCoinState(boolean z) {
            this.hasCoin = z;
            return this;
        }

        public LoginParams build() {
            return new LoginParams(this);
        }
    }
}
