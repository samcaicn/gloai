package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import android.view.View;
import kotlin.Metadata;

/* compiled from: IExternalButton.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalButton;", "Lcom/bytedance/android/livesdkapi/room/handler/viewinterface/IExternalView;", "getButtonViewInMore", "Landroid/view/View;", "getTargetButtonName", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IExternalButton extends IExternalView {

    /* compiled from: IExternalButton.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static View getButtonViewInMore(IExternalButton iExternalButton) {
            return null;
        }
    }

    View getButtonViewInMore();

    String getTargetButtonName();
}
