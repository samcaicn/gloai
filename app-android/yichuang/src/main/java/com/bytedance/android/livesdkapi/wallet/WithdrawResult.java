package com.bytedance.android.livesdkapi.wallet;

import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WithdrawResult {
    private long mAvailableMoney;
    private long mMoney;
    private ResultText mResultText;
    private boolean mSuccess;

    @SerializedName("order_count")
    private int orderCount = 1;

    @SerializedName("order_schema_url")
    private String orderSchemaUrl;

    @SerializedName("money")
    public long getMoney() {
        return this.mMoney;
    }

    @SerializedName("money")
    public void setMoney(long j) {
        this.mMoney = j;
    }

    @SerializedName("available_money")
    public long getAvailableMoney() {
        return this.mAvailableMoney;
    }

    @SerializedName("available_money")
    public void setAvailableMoney(long j) {
        this.mAvailableMoney = j;
    }

    @SerializedName("result")
    public boolean isSuccess() {
        return this.mSuccess;
    }

    @SerializedName("result")
    public void setSuccess(boolean z) {
        this.mSuccess = z;
    }

    @SerializedName(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    public ResultText getText() {
        return this.mResultText;
    }

    @SerializedName(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    public void setText(ResultText resultText) {
        this.mResultText = resultText;
    }

    public String getOrderSchemaUrl() {
        return this.orderSchemaUrl;
    }

    @SerializedName("order_schema_url")
    public void setOrderSchemaUrl(String str) {
        this.orderSchemaUrl = str;
    }

    public int getOrderCount() {
        return this.orderCount;
    }

    public void setOrderCount(int i) {
        this.orderCount = i;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ResultText {

        @SerializedName("alert")
        private String alert;

        @SerializedName("prompt")
        private String prompt;

        public String getPrompt() {
            return this.prompt;
        }

        public void setPrompt(String str) {
            this.prompt = str;
        }

        public String getAlert() {
            return this.alert;
        }

        public void setAlert(String str) {
            this.alert = str;
        }
    }
}
