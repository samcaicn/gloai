package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MultiPayTypeItems implements CJPayObject {
    public int show_num;
    public String default_ptcode = "";
    public ArrayList<TypeItems> paytype_items = new ArrayList<>();
    public ArrayList<String> sorted_ptcodes = new ArrayList<>();
    public CashDeskShowConf cashdesk_show_conf = new CashDeskShowConf();
    public TradeInfo trade_info = new TradeInfo();
    public MerchantInfo merchant_info = new MerchantInfo();
    public JSONObject fe_metrics = new JSONObject();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class CashDeskShowConf implements CJPayObject {
        public String confirm_btn_desc;
        public String half_screen_upper_msg;
        public long left_time_s;
        public int query_result_time_s;
        public long remain_time_s;
        public int result_page_show_style;
        public int show_style;
        public Theme theme = new Theme();
        public boolean whether_show_left_time = false;
        public PopUpInfo popup_info = new PopUpInfo();
        public HelpInfo help_info = new HelpInfo();
        public boolean is_show_discount_price = false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class HelpInfo implements CJPayObject {
        public String content;
        public String qq;
        public boolean show_help;
        public String tel;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Theme implements CJPayObject {
        public String amount_color;
        public String button_color;
        public String button_shape;
        public String font_color;
        public String pay_type_mark_color;
        public String pay_type_mark_shape;
        public String pay_type_mark_style;
        public String pay_type_msg_color;
        public String trade_name_color;
    }
}
