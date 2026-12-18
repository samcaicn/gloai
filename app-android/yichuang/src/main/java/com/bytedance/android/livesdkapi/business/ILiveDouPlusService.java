package com.bytedance.android.livesdkapi.business;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.c_.a;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveDouPlusService extends IService {
    void fetchDouLiveCouponToast(Observer<String> observer);

    JSONObject getClientDouPlusPopupSettings();

    void getDouLiveIndicatorStatus(String str, long j, boolean z, Observer<Object> observer);

    boolean isNeedDouPlusEntry();

    void logEvent(boolean z, String str, String str2, Map<String, String> map);

    void onLiveEnd();

    void showDouPlusDialog(Context context, Map<String, String> map, String str, OnLiveDouPlusDialogListener onLiveDouPlusDialogListener);

    void showDouPlusLiveEntry(String str, long j, String str2, Observer<a> observer);

    void showOrders(Context context, String str);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class DEFAULT implements ILiveDouPlusService {
        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public JSONObject getClientDouPlusPopupSettings() {
            return null;
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public void getDouLiveIndicatorStatus(String str, long j, boolean z, Observer<Object> observer) {
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public boolean isNeedDouPlusEntry() {
            return false;
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public void logEvent(boolean z, String str, String str2, Map<String, String> map) {
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public void onLiveEnd() {
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public void showDouPlusDialog(Context context, Map<String, String> map, String str, OnLiveDouPlusDialogListener onLiveDouPlusDialogListener) {
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public void showDouPlusLiveEntry(String str, long j, String str2, Observer<a> observer) {
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public void showOrders(Context context, String str) {
        }

        @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
        public void fetchDouLiveCouponToast(Observer<String> observer) {
            ((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onChanged("Stub!");
        }
    }
}
