package com.android.ttcjpaysdk.integrated.counter.data;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.base.ui.data.RetainInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PaymentMethodInfo implements CJPayObject {
    public IconTips icon_tips;
    public boolean isShowLoading;
    public RetainInfo retainInfo;
    public boolean show_combine_pay;
    public int index = -1;
    public String icon_url = "";
    public String status = "";
    public String title = "";
    public String sub_title = "";
    public String sub_title_color = "";
    public String sub_title_icon = "";
    public String mark = "";
    public ArrayList<String> mark_array = new ArrayList<>();
    public String card_no = "";
    public String bank_card_id = "";
    public String front_bank_code = "";
    public String front_bank_code_name = "";
    public String card_no_mask = "";
    public boolean isChecked = false;
    public boolean isLoading = false;
    public String paymentType = "";
    public String need_pwd = "";
    public String need_send_sms = "";
    public String mobile_mask = "";
    public int card_level = -1;
    public String tt_mark = "";
    public String tt_title = "";
    public String tt_sub_title = "";
    public String tt_sub_title_icon = "";
    public String tt_icon_url = "";
    public boolean is_hide_merge_guide_section = false;
    public Card card = new Card();
    public ArrayList<UserAgreement> user_agreement = new ArrayList<>();
    public String account = "";
    public String card_type_name = "";
    public boolean is_hide_cards = false;
    public MergedTypeDetailSectionStatus mergedTypeDetailSectionStatus = MergedTypeDetailSectionStatus.INIT_STATUS;
    public VoucherInfo voucher_info = new VoucherInfo();
    public ArrayList<String> voucher_msg_list = new ArrayList<>();
    public String identity_verify_way = "";
    public ArrayList<PaymentMethodInfo> subMethodInfo = new ArrayList<>();
    public String card_add_ext = "";
    public PayTypeData pay_type_data = new PayTypeData();
    public String split_Line_text = "";

    public boolean isCardInactive() {
        return this.card_level == 2;
    }

    public boolean isCardAvailable() {
        return "1".equals(this.status);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum MergedTypeDetailSectionStatus {
        INIT_STATUS,
        COLLAPSE_STATUS,
        EXPAND_STATUS;

        public static MergedTypeDetailSectionStatus valueOf(String str) {
            return (MergedTypeDetailSectionStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(MergedTypeDetailSectionStatus.class, str), MergedTypeDetailSectionStatus.class, "com.byted.broadcast.lite");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum IdentityVerifyType {
        NoPwd(UserInfo.PWD_NOT_CHECK_PWD, "免密支付");

        public String desc;
        public String value;

        public static IdentityVerifyType valueOf(String str) {
            return (IdentityVerifyType) ZeusTransformUtils.preCheckCast(Enum.valueOf(IdentityVerifyType.class, str), IdentityVerifyType.class, "com.byted.broadcast.lite");
        }

        IdentityVerifyType(String str, String str2) {
            this.value = str;
            this.desc = str2;
        }
    }

    public boolean isUnionPay() {
        return TextUtils.equals("UPYSFBANK", this.card_type_name);
    }

    public void disableUnionPayBindCard(String str) {
        this.status = "0";
        this.sub_title = str;
        this.voucher_msg_list.clear();
        this.voucher_info.vouchers_label = "";
    }
}
