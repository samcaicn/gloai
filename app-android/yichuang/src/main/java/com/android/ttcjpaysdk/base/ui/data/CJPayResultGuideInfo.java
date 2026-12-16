package com.android.ttcjpaysdk.base.ui.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayResultGuideInfo implements CJPayObject, Serializable {
    public transient JSONObject protocol_group_names;
    public String guide_type = "";
    public String header_desc = "";
    public String title = "";
    public String sub_title = "";
    public String confirm_btn_desc = "";
    public String cancel_btn_desc = "";
    public String cancel_btn_location = "";
    public ArrayList<CJPayCardProtocolBean> protocol_list = new ArrayList<>();
    public String guide_message = "";
    public String pic_url = "";
    public String bio_type = "";
    public String after_open_desc = "";
}
