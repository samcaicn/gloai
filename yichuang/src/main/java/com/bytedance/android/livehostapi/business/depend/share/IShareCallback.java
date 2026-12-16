package com.bytedance.android.livehostapi.business.depend.share;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IShareCallback {
    boolean interceptReportAction(ShareParams shareParams);

    void onFail(Throwable th);

    void onSuccess(String str, String str2);
}
