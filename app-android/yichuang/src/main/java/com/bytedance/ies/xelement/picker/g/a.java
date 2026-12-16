package com.bytedance.ies.xelement.picker.g;

import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PickerViewAnimateUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static int a(int i, boolean z) {
        int i2;
        String str;
        if (i != 80) {
            return -1;
        }
        if (z) {
            i2 = R.anim.lynx_picker_slide_in_bottom;
            str = "lynx_picker_slide_in_bottom";
        } else {
            i2 = R.anim.lynx_picker_slide_out_bottom;
            str = "lynx_picker_slide_out_bottom";
        }
        return ZeusTransformUtils.mapRes(i2, "anim", str);
    }
}
