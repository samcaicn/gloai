package com.bytedance.android.livesdkapi.commerce.view;

import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdkapi.commerce.ILiveShoppingMessage;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPromotionCardView {
    void cancelPromotionCardWhenReceiveMsg(int i, long j);

    void createPromotionCardWhenReceiveMsg(String str);

    void onPromotionCardRestored();

    void onPromotionsChangedWhenReceiveMsg(boolean z);

    void onRequestPromotionsSuccessWhenEnterRoom(boolean z);

    void onWidgetLoad(long j, WeakReference<ViewGroup> weakReference, ViewModel viewModel);

    void onWidgetUnload();

    void updatePromotion(ILiveShoppingMessage iLiveShoppingMessage);
}
