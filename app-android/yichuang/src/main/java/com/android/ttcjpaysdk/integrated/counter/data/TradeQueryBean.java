package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class TradeQueryBean implements CJPayObject {
    public String code = "";
    public String err_type = "";
    public String err_msg = "";
    public String err_type_cnt = "";
    public String process = "";
    public CJPayTradeQueryData data = new CJPayTradeQueryData();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class BytePayResultInfo implements CJPayObject, Serializable {
        public BioOpenGuide bio_open_guide = new BioOpenGuide();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class CJPayTradeQueryData implements CJPayObject, Serializable {
        public TradeInfo trade_info = new TradeInfo();
        public ArrayList<PayInfo> payment_desc_infos = new ArrayList<>();
        public BytePayResultInfo byte_pay_result_info = new BytePayResultInfo();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class PayInfo implements CJPayObject, Serializable {
        public String color_type;
        public String desc;
        public String name;
        public String type_mark;
    }
}
