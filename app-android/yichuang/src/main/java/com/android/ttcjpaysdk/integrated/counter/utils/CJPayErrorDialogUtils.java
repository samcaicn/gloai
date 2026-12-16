package com.android.ttcjpaysdk.integrated.counter.utils;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogUtil;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayErrorDialogUtils;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: CJPayErrorDialogUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\u000e"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayErrorDialogUtils;", "", "()V", "getErrorClickListener", "Landroid/view/View$OnClickListener;", "action", "", "dialog", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "activity", "Landroid/app/Activity;", "onErrorDialogBtnClick", "Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayErrorDialogUtils$OnErrorDialogBtnClick;", "OnErrorDialogBtnClick", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayErrorDialogUtils {
    public static final CJPayErrorDialogUtils INSTANCE = new CJPayErrorDialogUtils();

    /* compiled from: CJPayErrorDialogUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayErrorDialogUtils$OnErrorDialogBtnClick;", "", "onClickBtn", "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnErrorDialogBtnClick {
        void onClickBtn();
    }

    private CJPayErrorDialogUtils() {
    }

    @JvmStatic
    public static final View.OnClickListener getErrorClickListener(final int action, final CJPayCommonDialog dialog, Activity activity, OnErrorDialogBtnClick onErrorDialogBtnClick) {
        final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        final OnErrorDialogBtnClick onErrorDialogBtnClick2 = (OnErrorDialogBtnClick) ZeusTransformUtils.wrapperContextForParams(onErrorDialogBtnClick, OnErrorDialogBtnClick.class, "com.byted.broadcast.lite");
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(onErrorDialogBtnClick2, action, dialog, activity2) { // from class: com.android.ttcjpaysdk.integrated.counter.utils.CJPayErrorDialogUtils$getErrorClickListener$1
            final /* synthetic */ int $action;
            final /* synthetic */ Activity $activity;
            final /* synthetic */ CJPayCommonDialog $dialog;
            final /* synthetic */ CJPayErrorDialogUtils.OnErrorDialogBtnClick $onErrorDialogBtnClick;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                CJPayErrorDialogUtils.OnErrorDialogBtnClick onErrorDialogBtnClick3 = (CJPayErrorDialogUtils.OnErrorDialogBtnClick) ZeusTransformUtils.wrapperContextForParams(onErrorDialogBtnClick2, CJPayErrorDialogUtils.OnErrorDialogBtnClick.class, "com.byted.broadcast.lite");
                Activity activity3 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, "com.byted.broadcast.lite");
                this.$onErrorDialogBtnClick = onErrorDialogBtnClick3;
                this.$action = action;
                this.$dialog = dialog;
                this.$activity = ZeusTransformUtils.wrapperContext2Activity(activity3, "com.byted.broadcast.lite");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayCommonDialog cJPayCommonDialog;
                CJPayErrorDialogUtils.OnErrorDialogBtnClick onErrorDialogBtnClick3 = this.$onErrorDialogBtnClick;
                if (onErrorDialogBtnClick3 != null) {
                    onErrorDialogBtnClick3.onClickBtn();
                }
                if (ErrorDialogUtil.shouldDialogCloseOnClick(this.$action) && (cJPayCommonDialog = this.$dialog) != null) {
                    cJPayCommonDialog.dismiss();
                }
                Activity activity3 = this.$activity;
                if (activity3 != null) {
                    int i = this.$action;
                    if (i != 13) {
                        switch (i) {
                            case 1:
                                CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                                if (resultCode != null) {
                                    CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
                                    l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
                                    TTCJPayResult payResult = cJPayCallBackCenter.getPayResult();
                                    resultCode.setCallBackInfo(payResult != null ? payResult.getCallBackInfo() : null);
                                }
                                activity3.onBackPressed();
                                return;
                            case 2:
                                activity3.onBackPressed();
                                return;
                            case 3:
                                CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_INSUFFICIENT_BALANCE);
                                if (resultCode2 != null) {
                                    CJPayCallBackCenter cJPayCallBackCenter2 = CJPayCallBackCenter.getInstance();
                                    l.b(cJPayCallBackCenter2, "CJPayCallBackCenter.getInstance()");
                                    TTCJPayResult payResult2 = cJPayCallBackCenter2.getPayResult();
                                    resultCode2.setCallBackInfo(payResult2 != null ? payResult2.getCallBackInfo() : null);
                                }
                                activity3.onBackPressed();
                                return;
                            case 4:
                            case 6:
                                return;
                            case 5:
                                activity3.onBackPressed();
                                return;
                            default:
                                CJPayCallBackCenter resultCode3 = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                                if (resultCode3 != null) {
                                    CJPayCallBackCenter cJPayCallBackCenter3 = CJPayCallBackCenter.getInstance();
                                    l.b(cJPayCallBackCenter3, "CJPayCallBackCenter.getInstance()");
                                    TTCJPayResult payResult3 = cJPayCallBackCenter3.getPayResult();
                                    resultCode3.setCallBackInfo(payResult3 != null ? payResult3.getCallBackInfo() : null);
                                }
                                activity3.onBackPressed();
                                return;
                        }
                    }
                    ErrorDialogUtil.goCustomerService((Context) ZeusTransformUtils.preCheckCast(activity3, Context.class, "com.byted.broadcast.lite"), new CJPayHostInfo());
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite");
    }
}
