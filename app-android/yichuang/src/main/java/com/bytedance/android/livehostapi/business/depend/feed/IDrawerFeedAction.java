package com.bytedance.android.livehostapi.business.depend.feed;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IDrawerFeedAction {
    void closeDrawerDialog();

    void disableDrawerSlide();

    void enterSearch();

    void feedEnd();

    void setDrawerLockMode(int i);

    void setInterceptor(ILiveDrawerLayoutInterceptor iLiveDrawerLayoutInterceptor);
}
