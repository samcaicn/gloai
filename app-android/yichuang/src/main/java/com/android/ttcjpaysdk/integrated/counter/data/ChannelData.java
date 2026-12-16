package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.ui.data.CJPayNoPwdPayInfo;
import com.android.ttcjpaysdk.base.ui.data.CJPayPayInfo;
import com.android.ttcjpaysdk.base.ui.data.CJPayProtocolGroupContentsBean;
import com.android.ttcjpaysdk.base.ui.data.CJPayTopRightBtnInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ChannelData implements CJPayObject {
    public int pwd_check_way = 0;
    public boolean need_resign_card = false;
    public String merchant_id = "";
    public String app_id = "";
    public String partner_id = "";
    public String prepay_id = "";
    public String nonce_str = "";
    public String timestamp = "";
    public String order_info = "";
    public String sign = "";
    public String sign_type = "";
    public String mweb_url = "";
    public CashDeskShowConf cashdesk_show_conf = new CashDeskShowConf();
    public CJPayResultPageShowConf result_page_show_conf = new CJPayResultPageShowConf();
    public MerchantInfo merchant_info = new MerchantInfo();
    public CJPayNoPwdPayInfo secondary_confirm_info = new CJPayNoPwdPayInfo();
    public PayTypeInfo paytype_info = new PayTypeInfo();
    public ProcessInfo process_info = new ProcessInfo();
    public TradeInfo trade_info = new TradeInfo();
    public UserInfo user_info = new UserInfo();
    public CJPayPayInfo pay_info = new CJPayPayInfo();
    public CJPayProtocolGroupContentsBean nopwd_guide_info = new CJPayProtocolGroupContentsBean();
    public int show_no_pwd_button = 0;
    public String show_no_pwd_confirm_page = "0";
    public CJPayTopRightBtnInfo top_right_btn_info = new CJPayTopRightBtnInfo();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class CJPayResultPageShowConf implements CJPayObject {
        public int remain_time = 0;
        public int third_remain_time = 0;
        public String success_desc = "";
        public String success_url = "";
        public String success_btn_desc = "";
        public int query_result_times = 0;
        public int show_style = 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class CashDeskShowConf implements CJPayObject {
        public String confirm_btn_desc = "";
        public UserAgreement user_agreement = new UserAgreement();
        public boolean whether_show_left_time = false;
        public long left_time = 0;
        public int show_style = 0;
        public BioOpenGuide bio_open_guide = new BioOpenGuide();
    }
}
