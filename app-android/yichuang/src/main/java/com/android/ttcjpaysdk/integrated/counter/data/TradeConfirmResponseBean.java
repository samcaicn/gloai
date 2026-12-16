package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.ui.data.CJPayButtonInfo;
import com.android.ttcjpaysdk.base.ui.data.IconTips;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class TradeConfirmResponseBean implements CJPayObject {
    public String code = "";
    public String msg = "";
    public int pwd_left_retry_time = 0;
    public int pwd_left_lock_time = 0;
    public String pwd_left_lock_time_desc = "";
    public CJPayButtonInfo button_info = new CJPayButtonInfo();
    public ProcessInfo process_info = new ProcessInfo();
    public PayTypeInfo paytype_info = new PayTypeInfo();
    public String jump_url = "";
    public String pay_type = "";
    public String change_pay_type_desc = "";
    public String unavailable_pay_type_sub_title = "";
    public IconTips icon_tips = new IconTips();
    public String biz_fail_reason = "";
}
