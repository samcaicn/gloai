package com.android.ttcjpaysdk.integrated.counter.wrapper;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelInfo;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelResult;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayTradeQueryLiveHeart;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CompleteDialogNormalWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u000eH\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016J\b\u0010#\u001a\u00020\u000eH\u0016J\b\u0010$\u001a\u00020\u000eH\u0016J\b\u0010%\u001a\u00020\u000eH\u0016J\u0010\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u0005H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/CompleteDialogNormalWrapper;", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper;", "contentView", "Landroid/view/View;", "resId", "", "(Landroid/view/View;I)V", "mLoadingDialogRootView", "Landroid/widget/LinearLayout;", "mRootView", "mWxH5PayTipDialog", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "resultCode", "adjustWxH5PayTipDialogForLandscape", "", "minimumSize", "window", "Landroid/view/Window;", "adjustWxH5PayTipDialogForPortrait", "adjustWxH5PayTipDialogShowParams", "newConfig", "Landroid/content/res/Configuration;", "bindData", "bindViews", "getContentViewLayoutId", "initActions", "initConfirmWxH5PayCompletedDialog", "onStart", "onStop", "processErrorStatus", "errorCode", "", "processFailStatus", "processNetworkTimeoutStatus", "processProcessingStatus", "processSuccessStatus", "processTimeoutStatus", "releaseQuery", "setLoadingViewAndStatusBar", "isShow", "", "showConfirmWxH5PayCompletedDialog", "resCode", "updateDialogView", "code", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CompleteDialogNormalWrapper extends BaseCompleteWrapper {
    private LinearLayout mLoadingDialogRootView;
    private LinearLayout mRootView;
    private CJPayCommonDialog mWxH5PayTipDialog;
    private final int resId;
    private int resultCode;

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void bindData() {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void initActions() {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void onStart() {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void onStop() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompleteDialogNormalWrapper(View view, int i) {
        super(view, i);
        l.d(view, "contentView");
        this.resId = i;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_complete_root_view, "id", "cj_pay_payment_complete_root_view"));
        l.b(findViewById, "contentView.findViewById…yment_complete_root_view)");
        this.mRootView = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_view_payment_complete_dialog_root_view, "id", "cj_pay_view_payment_complete_dialog_root_view"));
        l.b(findViewById2, "contentView.findViewById…omplete_dialog_root_view)");
        this.mLoadingDialogRootView = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById2, LinearLayout.class, "com.byted.broadcast.lite");
        this.resultCode = TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    /* renamed from: getContentViewLayoutId, reason: from getter */
    public int getResId() {
        return this.resId;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void bindViews() {
        initConfirmWxH5PayCompletedDialog();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void setLoadingViewAndStatusBar(boolean isShow) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            if (isShow) {
                this.mRootView.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper$setLoadingViewAndStatusBar$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout linearLayout;
                        linearLayout = CompleteDialogNormalWrapper.this.mLoadingDialogRootView;
                        linearLayout.setVisibility(0);
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
                return;
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            CJPayBasicUtils.initStatusBar((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
            this.mLoadingDialogRootView.setVisibility(0);
        }
    }

    private final void initConfirmWxH5PayCompletedDialog() {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && this.mWxH5PayTipDialog == null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            CJPayDialogBuilder defaultBuilder = CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context2, "context");
            CJPayDialogBuilder title = defaultBuilder.setTitle(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_is_return, "string", "cj_pay_is_return")));
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context3, "context");
            CJPayDialogBuilder leftBtnStr = title.setLeftBtnStr(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_retry, "string", "cj_pay_retry")));
            Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context4, "context");
            CJPayDialogBuilder height = leftBtnStr.setRightBtnStr(ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_return, "string", "cj_pay_return"))).setLeftBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper$initConfirmWxH5PayCompletedDialog$builder$1
                /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
                
                    r3 = r2.this$0.mWxH5PayTipDialog;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClick(android.view.View r3) {
                    /*
                        r2 = this;
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.access$getMWxH5PayTipDialog$p(r3)
                        if (r3 == 0) goto L13
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.access$getMWxH5PayTipDialog$p(r3)
                        if (r3 == 0) goto L13
                        r3.dismiss()
                    L13:
                        com.android.ttcjpaysdk.base.CJPayCallBackCenter r3 = com.android.ttcjpaysdk.base.CJPayCallBackCenter.getInstance()
                        r0 = 104(0x68, float:1.46E-43)
                        com.android.ttcjpaysdk.base.CJPayCallBackCenter r3 = r3.setResultCode(r0)
                        if (r3 == 0) goto L2e
                        com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion r0 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.INSTANCE
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r1 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        java.lang.String r1 = r1.getPaymentType()
                        java.util.Map r0 = r0.getFinalCallBackInfo(r1)
                        r3.setCallBackInfo(r0)
                    L2e:
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment$ActionListener r3 = r3.getActionListener()
                        if (r3 == 0) goto L39
                        r3.backToConfirmFragment()
                    L39:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper$initConfirmWxH5PayCompletedDialog$builder$1.onClick(android.view.View):void");
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite")).setRightBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper$initConfirmWxH5PayCompletedDialog$builder$2
                /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
                
                    r3 = r2.this$0.mWxH5PayTipDialog;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClick(android.view.View r3) {
                    /*
                        r2 = this;
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.access$getMWxH5PayTipDialog$p(r3)
                        if (r3 == 0) goto L13
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.access$getMWxH5PayTipDialog$p(r3)
                        if (r3 == 0) goto L13
                        r3.dismiss()
                    L13:
                        com.android.ttcjpaysdk.base.CJPayCallBackCenter r3 = com.android.ttcjpaysdk.base.CJPayCallBackCenter.getInstance()
                        r0 = 101(0x65, float:1.42E-43)
                        com.android.ttcjpaysdk.base.CJPayCallBackCenter r3 = r3.setResultCode(r0)
                        if (r3 == 0) goto L2e
                        com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion r0 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.INSTANCE
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r1 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        java.lang.String r1 = r1.getPaymentType()
                        java.util.Map r0 = r0.getFinalCallBackInfo(r1)
                        r3.setCallBackInfo(r0)
                    L2e:
                        com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper r3 = com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper.this
                        android.content.Context r3 = r3.getContext()
                        java.lang.String r0 = "com.byted.broadcast.lite"
                        android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r0)
                        java.lang.Class<android.content.Context> r1 = android.content.Context.class
                        java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r1, r0)
                        android.content.Context r3 = (android.content.Context) r3
                        if (r3 == 0) goto L52
                        java.lang.Class<android.app.Activity> r1 = android.app.Activity.class
                        java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r1, r0)
                        android.app.Activity r3 = (android.app.Activity) r3
                        if (r3 == 0) goto L51
                        r3.onBackPressed()
                    L51:
                        return
                    L52:
                        kotlin.u r3 = new kotlin.u
                        java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
                        r3.<init>(r0)
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper$initConfirmWxH5PayCompletedDialog$builder$2.onClick(android.view.View):void");
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite")).setWidth(270).setHeight(-2);
            adjustWxH5PayTipDialogShowParams(null);
            CJPayCommonDialog initDialog = CJPayDialogUtils.initDialog(height);
            this.mWxH5PayTipDialog = initDialog;
            if (initDialog != null) {
                initDialog.setCanceledOnTouchOutside(false);
            }
            CJPayCommonDialog cJPayCommonDialog = this.mWxH5PayTipDialog;
            if (cJPayCommonDialog != null) {
                cJPayCommonDialog.setOnKeyListener((DialogInterface.OnKeyListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnKeyListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper$initConfirmWxH5PayCompletedDialog$1
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        if (i == 4) {
                            l.b(keyEvent, "keyEvent");
                            if (keyEvent.getRepeatCount() == 0) {
                                return true;
                            }
                        }
                        return false;
                    }
                }, DialogInterface.OnKeyListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void adjustWxH5PayTipDialogShowParams(Configuration newConfig) {
        int screenWidth;
        if (this.mWxH5PayTipDialog == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        CJPayCommonDialog cJPayCommonDialog = this.mWxH5PayTipDialog;
        Window window = cJPayCommonDialog != null ? cJPayCommonDialog.getWindow() : null;
        if (window == null) {
            throw new u("null cannot be cast to non-null type android.view.Window");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            Window window2 = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            l.b(window2, "activityWindow");
            window2.setNavigationBarColor(0);
        }
        if (CJPayBasicUtils.getScreenMinimumSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) > 0) {
            screenWidth = CJPayBasicUtils.getScreenMinimumSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } else {
            screenWidth = CJPayBasicUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) <= CJPayBasicUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? CJPayBasicUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : CJPayBasicUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        if (CJPayCommonParamsBuildUtils.INSTANCE.isLandscape(newConfig, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            adjustWxH5PayTipDialogForLandscape(screenWidth, window);
        } else {
            adjustWxH5PayTipDialogForPortrait(window);
        }
    }

    private final void adjustWxH5PayTipDialogForLandscape(int minimumSize, Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = (minimumSize - CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 107.0f)) / 2;
        window.setAttributes(attributes);
        window.setGravity(81);
    }

    private final void adjustWxH5PayTipDialogForPortrait(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        window.setAttributes(attributes);
        window.setGravity(17);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processErrorStatus(String errorCode) {
        l.d(errorCode, "errorCode");
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart == null) {
                l.a();
            }
            if (mTradeQueryLiveHeart.isLastRequest()) {
                updateDialogView(TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING);
                return;
            }
        }
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart2 == null) {
                l.a();
            }
            mTradeQueryLiveHeart2.goOnQuerying();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processFailStatus() {
        updateDialogView(TTCJPayResult.TT_CJ_PAY_RESULT_FAILED);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processNetworkTimeoutStatus() {
        updateDialogView(TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processProcessingStatus() {
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart == null) {
                l.a();
            }
            if (mTradeQueryLiveHeart.isLastRequest()) {
                updateDialogView(TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING);
                return;
            }
        }
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart2 == null) {
                l.a();
            }
            mTradeQueryLiveHeart2.goOnQuerying();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processSuccessStatus() {
        CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(0);
        if (resultCode != null) {
            resultCode.setCallBackInfo(CJPayCommonParamsBuildUtils.INSTANCE.getFinalCallBackInfo(getPaymentType()));
        }
        BaseCompleteWrapper.OnQueryConnectingListener onQueryConnectingListener = getOnQueryConnectingListener();
        if (onQueryConnectingListener != null) {
            onQueryConnectingListener.setQueryConnecting(false);
        }
        CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = getMTradeQueryLiveHeart();
        if (mTradeQueryLiveHeart != null && mTradeQueryLiveHeart.getMCurrentRequestCount() == 1) {
            this.mRootView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper$processSuccessStatus$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteDialogNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteDialogNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                        if (context == null) {
                            throw new u("null cannot be cast to non-null type android.app.Activity");
                        }
                        if (((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
                            return;
                        }
                        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteDialogNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                        if (context2 == null) {
                            throw new u("null cannot be cast to non-null type android.app.Activity");
                        }
                        ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).onBackPressed();
                    }
                }
            }, Runnable.class, "com.byted.broadcast.lite"), 200L);
        } else if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            ((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).onBackPressed();
        }
        CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = getMTradeQueryLiveHeart();
        if (mTradeQueryLiveHeart2 != null) {
            mTradeQueryLiveHeart2.stop();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processTimeoutStatus() {
        updateDialogView(TTCJPayResult.TT_CJ_PAY_RESULT_TIMEOUT);
    }

    private final void showConfirmWxH5PayCompletedDialog(int resCode) {
        CJPayCommonDialog cJPayCommonDialog;
        CJPayCommonDialog cJPayCommonDialog2;
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (cJPayCommonDialog = this.mWxH5PayTipDialog) == null) {
            return;
        }
        this.resultCode = resCode;
        if (cJPayCommonDialog == null) {
            l.a();
        }
        if (cJPayCommonDialog.isShowing()) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        if (((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).isFinishing() || (cJPayCommonDialog2 = this.mWxH5PayTipDialog) == null) {
            return;
        }
        cJPayCommonDialog2.show();
    }

    private final void updateDialogView(int code) {
        ChannelResult channelResult;
        ChannelInfo channelInfo;
        TradeQueryBean.CJPayTradeQueryData cJPayTradeQueryData;
        TradeInfo tradeInfo;
        this.mLoadingDialogRootView.setVisibility(8);
        CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = getMTradeQueryLiveHeart();
        if (mTradeQueryLiveHeart != null) {
            mTradeQueryLiveHeart.stop();
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            TradeQueryBean queryResponseBean = getQueryResponseBean();
            String str = null;
            if (l.a((queryResponseBean == null || (cJPayTradeQueryData = queryResponseBean.data) == null || (tradeInfo = cJPayTradeQueryData.trade_info) == null) ? null : tradeInfo.ptcode, "wx")) {
                CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
                if (counterTradeConfirmResponseBean != null && (channelResult = counterTradeConfirmResponseBean.data) != null && (channelInfo = channelResult.pay_params) != null) {
                    str = channelInfo.trade_type;
                }
                if (l.a(str, CJPayConstant.TT_CJ_PAY_KEY_FOR_CHANNEL_MWEB)) {
                    showConfirmWxH5PayCompletedDialog(code);
                    return;
                }
            }
        }
        BaseCompleteWrapper.OnQueryConnectingListener onQueryConnectingListener = getOnQueryConnectingListener();
        if (onQueryConnectingListener != null) {
            onQueryConnectingListener.setQueryConnecting(false);
        }
        CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(code);
        if (resultCode != null) {
            resultCode.setCallBackInfo(CJPayCommonParamsBuildUtils.INSTANCE.getFinalCallBackInfo(getPaymentType()));
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            ((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).onBackPressed();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void releaseQuery() {
        CJPayCommonDialog cJPayCommonDialog = this.mWxH5PayTipDialog;
        if (cJPayCommonDialog != null && cJPayCommonDialog != null) {
            cJPayCommonDialog.dismiss();
        }
        super.releaseQuery();
    }
}
