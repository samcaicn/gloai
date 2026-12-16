package com.android.ttcjpaysdk.integrated.counter.data;

import com.android.ttcjpaysdk.base.json.CJPayObject;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PassParams implements CJPayObject, Serializable {
    public PassParamsExt ext = new PassParamsExt();
    public boolean is_need_union_pass;
    public String redirect_url;
}
