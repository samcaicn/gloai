package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class QuickPay implements CJPayObject {
    public String discount_bind_card_msg;
    public String enable_bind_card_msg;
    public ArrayList<Card> cards = new ArrayList<>();
    public ArrayList<Card> discount_banks = new ArrayList<>();
    public String msg = "";
    public String status = "";
    public String mark = "";
    public String enable_bind_card = "";
    public String title = "";
    public String sub_title = "";
    public String icon_url = "";
    public boolean is_hide_cards = false;
    public PromotionInfo promotion_info = new PromotionInfo();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class PromotionInfo implements CJPayObject {
        public String channel_promotion_flag = "";
        public String card_banner_button_label = "";
        public String card_banner_button_flag = "";
        public String switch_bank_card_id = "";
        public String card_label = "";
        public String card_banner = "";
        public VoucherInfo voucher_info = new VoucherInfo();
        public VoucherInfo plat_voucher_info = new VoucherInfo();
    }
}
