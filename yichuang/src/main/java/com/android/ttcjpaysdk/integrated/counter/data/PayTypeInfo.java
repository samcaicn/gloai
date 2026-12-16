package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PayTypeInfo implements CJPayObject {
    public QuickPay quick_pay = new QuickPay();
    public Balance balance = new Balance();
    public String default_pay_channel = "";
    public ArrayList<String> pay_channels = new ArrayList<>();
    public SubPayTypeSumInfo sub_pay_type_sum_info = new SubPayTypeSumInfo();
    public String home_page_picture_url = "";
}
