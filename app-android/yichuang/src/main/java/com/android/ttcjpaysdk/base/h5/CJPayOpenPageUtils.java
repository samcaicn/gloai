package com.android.ttcjpaysdk.base.h5;

import android.content.Context;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayOpenPageUtils {
    public static void openPage(Context context, String str, String str2, CJPayHostInfo cJPayHostInfo) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        str.hashCode();
        if (str.equals("0")) {
            ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
            if (iCJPayH5Service != null) {
                iCJPayH5Service.startH5(new H5ParamBuilder().setContext(context2).setUrl(str2).setTitle("").setShowTitle(true).setIsTransTitleBar("0").setStatusBarColor("#ffffff").setHostInfo(CJPayHostInfo.toJson(cJPayHostInfo)));
                return;
            }
            return;
        }
        if (str.equals("1")) {
            JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(cJPayHostInfo != null ? cJPayHostInfo.merchantId : "", cJPayHostInfo != null ? cJPayHostInfo.appId : "");
            try {
                commonLogParams.put("url", str2);
                if (CJPayCallBackCenter.getInstance().getOpenSchemeWithContextInterface() != null) {
                    CJPayCallBackCenter.getInstance().getOpenSchemeWithContextInterface().openScheme(context2, str2);
                    commonLogParams.put("is_register", 0);
                } else if (CJPayCallBackCenter.getInstance().getOpenSchemeInterface() != null) {
                    commonLogParams.put("is_register", 0);
                    CJPayCallBackCenter.getInstance().getOpenSchemeInterface().openScheme(str2);
                } else {
                    commonLogParams.put("is_register", 1);
                }
            } catch (Exception unused) {
            }
            CJPayCallBackCenter.getInstance().onEvent("wallet_rd_open_scheme", commonLogParams);
            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_open_scheme", commonLogParams);
        }
    }
}
