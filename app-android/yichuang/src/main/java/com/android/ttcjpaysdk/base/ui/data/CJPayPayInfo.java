package com.android.ttcjpaysdk.base.ui.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayPayInfo implements CJPayObject {
    public String combine_type;
    public boolean is_credit_activate;
    public String primary_pay_type;
    public RetainInfo retain_info;
    public String business_scene = "";
    public String bank_card_id = "";
    public String credit_pay_installment = "";
    public String pay_amount_per_installment = "";
    public String origin_fee_per_installment = "";
    public String real_fee_per_installment = "";
    public ArrayList<String> voucher_no_list = new ArrayList<>();
    public String decision_id = "";
    public String real_trade_amount = "";
    public int real_trade_amount_raw = 0;
    public String origin_trade_amount = "";
    public String voucher_msg = "";
    public String credit_activate_url = "";
    public String voucher_type = "";
    public String pay_name = "";
    public String verify_type = "";
    public String verify_desc = "";
    public String trade_desc = "";
    public String currency = "";
    public String pay_icon = "";
    public boolean has_random_discount = false;
}
