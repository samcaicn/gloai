package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CardSignBizContentParams implements CJPayObject {
    public String bank_card_id;
    public String method = "cashdesk.sdk.user.cardsign";
    public ProcessInfo process_info;
    public RiskInfo risk_info;
}
