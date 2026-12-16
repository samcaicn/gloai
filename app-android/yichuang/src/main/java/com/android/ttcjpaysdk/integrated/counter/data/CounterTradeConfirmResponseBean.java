package com.android.ttcjpaysdk.integrated.counter.data;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CounterTradeConfirmResponseBean implements CJPayObject {
    public String code = "";
    public CounterTradeErrorBean error = new CounterTradeErrorBean();
    public String typecnt = "";
    public String process = "";
    public ChannelResult data = new ChannelResult();

    public boolean isResponseOk() {
        return !TextUtils.isEmpty(this.code) && CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_SUCCEED.equals(this.code);
    }
}
