package com.bytedance.android.livehostapi.business;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostDouyinIm extends IService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IDouyinImEventListener {
        void onGetUnreadCount(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IDouyinImLoadingListener {
        void onLoadFinish();

        void onLoading();
    }

    void bindDouyinImEventListener(IDouyinImEventListener iDouyinImEventListener);

    void cancelDouyinImHomePageToUser();

    long getUnreadCount();

    void openDouyinImHomePage(Context context, Map<String, String> map);

    void openDouyinImHomePageToUser(Context context, String str, Map<String, String> map, IDouyinImLoadingListener iDouyinImLoadingListener);
}
