package com.bytedance.android.livehostapi.business.depend.livead;

import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveAdCardWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0015J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J.\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007H&¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdCardWindow;", "", "dismiss", "", "getContainer", "Landroid/view/View;", "getShowDelayMilliSeconds", "", "getShowDurationMilliSeconds", "isShowing", "removeAdCardShowPendingTask", "", "setListener", "listener", "Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdCardWindow$Listener;", "show", "anchorView", "gravity", "", "delay", "duration", "Listener", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ILiveAdCardWindow {

    /* compiled from: ILiveAdCardWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/livead/ILiveAdCardWindow$Listener;", "", "onDismiss", "", "onShow", "onShowFail", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface Listener {
        void onDismiss();

        void onShow();

        void onShowFail();
    }

    boolean dismiss();

    View getContainer();

    long getShowDelayMilliSeconds();

    long getShowDurationMilliSeconds();

    boolean isShowing();

    void removeAdCardShowPendingTask();

    void setListener(Listener listener);

    boolean show(View anchorView, int gravity, long delay, long duration);

    /* compiled from: ILiveAdCardWindow.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class DefaultImpls {
        public static long getShowDelayMilliSeconds(ILiveAdCardWindow iLiveAdCardWindow) {
            return 0L;
        }

        public static long getShowDurationMilliSeconds(ILiveAdCardWindow iLiveAdCardWindow) {
            return 0L;
        }

        public static /* synthetic */ boolean show$default(ILiveAdCardWindow iLiveAdCardWindow, View view, int i, long j, long j2, int i2, Object obj) {
            ILiveAdCardWindow iLiveAdCardWindow2 = (ILiveAdCardWindow) ZeusTransformUtils.wrapperContextForParams(iLiveAdCardWindow, ILiveAdCardWindow.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
            }
            int i3 = (i2 & 2) != 0 ? 48 : i;
            if ((i2 & 4) != 0) {
                j = iLiveAdCardWindow2.getShowDelayMilliSeconds();
            }
            long j3 = j;
            if ((i2 & 8) != 0) {
                j2 = iLiveAdCardWindow2.getShowDurationMilliSeconds();
            }
            return iLiveAdCardWindow2.show(view, i3, j3, j2);
        }
    }
}
