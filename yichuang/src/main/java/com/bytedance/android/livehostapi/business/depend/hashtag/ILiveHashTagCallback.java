package com.bytedance.android.livehostapi.business.depend.hashtag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILiveHashTagCallback {
    void onHashTagJoinFailed();

    void onHashTagJoinSuccess(LiveHashTag liveHashTag);

    void onHashTagPanelDismiss();

    void onHashTagPanelShow();
}
