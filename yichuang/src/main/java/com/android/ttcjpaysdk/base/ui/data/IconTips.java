package com.android.ttcjpaysdk.base.ui.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class IconTips implements CJPayObject {
    public String title = "";
    public ArrayList<ContentInfo> content_list = new ArrayList<>();
    public String error_code = "";
    public String error_message = "";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class ContentInfo implements CJPayObject {
        public String sub_title = "";
        public String sub_content = "";
    }
}
