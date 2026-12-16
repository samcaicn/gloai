package com.bytedance.android.livesdkapi.depend.model;

import com.bytedance.android.livesdkapi.host.PayChannel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OrderInfo {
    private String channelId;

    @SerializedName("form_html")
    private String formHtml;
    private String mAlipayRequestString;

    @SerializedName("order_id")
    private String mId;
    private PayChannel mPayChannel;
    private boolean mSuccess;
    private String mWXAppId;
    private String mWXNonceString;
    private String mWXPartnerId;
    private String mWXPrePayId;
    private String mWXSign;
    private String mWXTimeStamp;
    private String productId;
    private int realCount;

    public String getProductId() {
        return this.productId;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public int getRealCount() {
        return this.realCount;
    }

    public void setRealCount(int i) {
        this.realCount = i;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public void setChannelId(String str) {
        this.channelId = str;
    }

    public String getFormHtml() {
        return this.formHtml;
    }

    public void setFormHtml(String str) {
        this.formHtml = str;
    }

    public String getId() {
        return this.mId;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public String getAlipayRequestString() {
        return this.mAlipayRequestString;
    }

    public void setAlipayRequestString(String str) {
        this.mAlipayRequestString = str;
    }

    public PayChannel getPayChannel() {
        return this.mPayChannel;
    }

    public void setPayChannel(PayChannel payChannel) {
        this.mPayChannel = payChannel;
    }

    public boolean isSuccess() {
        return this.mSuccess;
    }

    public void setSuccess(boolean z) {
        this.mSuccess = z;
    }

    public String getWXAppId() {
        return this.mWXAppId;
    }

    public void setWXAppId(String str) {
        this.mWXAppId = str;
    }

    public String getWXPartnerId() {
        return this.mWXPartnerId;
    }

    public void setWXPartnerId(String str) {
        this.mWXPartnerId = str;
    }

    public String getWXPrePayId() {
        return this.mWXPrePayId;
    }

    public void setWXPrePayId(String str) {
        this.mWXPrePayId = str;
    }

    public String getWXNonceString() {
        return this.mWXNonceString;
    }

    public void setWXNonceString(String str) {
        this.mWXNonceString = str;
    }

    public String getWXTimeStamp() {
        return this.mWXTimeStamp;
    }

    public void setWXTimeStamp(String str) {
        this.mWXTimeStamp = str;
    }

    public String getWXSign() {
        return this.mWXSign;
    }

    public void setWXSign(String str) {
        this.mWXSign = str;
    }
}
