package com.bytedance.android.live.wallet.model;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class CheckOrderOriginalResult extends com.bytedance.android.live.network.response.b<a, b> {
    public static final int FAIL = 0;
    public static final int SUCCESS = 1;
    private Exception exception;
    private String orderId;
    private String payChannel;
    private int retry;

    public String getPayChannel() {
        return this.payChannel;
    }

    public void setPayChannel(String str) {
        this.payChannel = str;
    }

    public int getRetry() {
        return this.retry;
    }

    public CheckOrderOriginalResult setRetry(int i) {
        this.retry = i;
        return this;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public CheckOrderOriginalResult setOrderId(String str) {
        this.orderId = str;
        return this;
    }

    public Exception getException() {
        return this.exception;
    }

    public CheckOrderOriginalResult setException(Exception exc) {
        this.exception = exc;
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.android.live.wallet.model.CheckOrderOriginalResult$a] */
    public CheckOrderOriginalResult setStatus(int i) {
        if (this.data == 0) {
            this.data = new a();
        }
        ((a) ZeusTransformUtils.preCheckCast(this.data, a.class, "com.byted.broadcast.lite")).a = i;
        return this;
    }

    public int getStatus() {
        if (this.data == 0) {
            return 0;
        }
        return ((a) ZeusTransformUtils.preCheckCast(this.data, a.class, "com.byted.broadcast.lite")).a;
    }

    public a getData() {
        return (a) ZeusTransformUtils.preCheckCast(this.data, a.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setData(a aVar) {
        this.data = aVar;
    }

    public b getExtra() {
        return (b) ZeusTransformUtils.preCheckCast(this.extra, b.class, "com.byted.broadcast.lite");
    }

    public void setExtra(b bVar) {
        this.extra = bVar;
    }

    public String toString() {
        return "CheckOrderOriginalResult{data=" + this.data + ", extra=" + this.extra + ", retry=" + this.retry + ", orderId='" + this.orderId + "', exception=" + this.exception + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("status")
        public int a;

        public String toString() {
            return "CheckOrderData{status=" + this.a + '}';
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b extends Extra {

        @SerializedName("coupon")
        public String a;

        @SerializedName("coupon_description")
        public String b;

        @SerializedName("coupon_detail")
        private List<Object> c;

        public String toString() {
            return "CheckOrderExtra{coupon='" + this.a + "', couponDescription='" + this.b + "'}";
        }
    }
}
