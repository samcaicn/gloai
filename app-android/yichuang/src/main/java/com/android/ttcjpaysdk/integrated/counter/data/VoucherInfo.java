package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class VoucherInfo implements CJPayObject {
    public String vouchers_label = "";
    public long order_sub_fixed_voucher_amount = 0;
    public ArrayList<Voucher> vouchers = new ArrayList<>();
    public int vouchers_amount = 0;
    public int vouchers_max_amount = 0;
    public int vouchers_used_amount = 0;
    public int vouchers_channel_num = 0;
    public int vouchers_plat_num = 0;
    public int vouchers_random_num = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Voucher implements CJPayObject {
        public int reduce_amount;
        public String voucher_no = "";
        public String batch_no = "";
        public String promotion_product_code = "";
        public String voucher_type = "";
        public String voucher_name = "";
        public int random_max_reduct_amount = 0;
        public int reached_amount = 0;
        public int used_amount = 0;
        public String label = "";
    }
}
