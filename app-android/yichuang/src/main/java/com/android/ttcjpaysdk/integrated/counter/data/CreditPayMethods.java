package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CreditPayMethods implements CJPayObject {
    public boolean choose = false;
    public String status = "";
    public String msg = "";
    public String installment = "";
    public int fee = 0;
    public int pay_amount_per_installment = 0;
    public int total_amount_per_installment = 0;
    public ArrayList<String> voucher_msg = new ArrayList<>();
    public String pay_type_desc = "";
    public String fee_desc = "";
    public String icon_url = "";
    public VoucherInfo voucher_info = new VoucherInfo();
}
