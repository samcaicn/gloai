package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livehostapi.platform.IHostAuthFunction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.LiveSaaSInternalService;
import com.bytedance.android.livesdkapi.auth.IAuthDialogCallback;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.bytedance.android.livesdkapi.service.ISaaSInternalService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.l;

/* compiled from: LiveHostAuthFunction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J:\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J&\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J&\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J.\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livehostapi/platform/LiveHostAuthFunction;", "Lcom/bytedance/android/livehostapi/platform/IHostAuthFunction;", "()V", "onAuthRoutineEnd", "", "tokenInfo", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "throwable", "", "onAuthRoutineStart", "activity", "Landroid/app/Activity;", "extra", "", "", "handler", "Lcom/bytedance/android/livehostapi/platform/IAuthRoutineHandler;", "showDouyinAccountAccessDialog", "context", "Landroid/content/Context;", "phoneNumber", "resultCallback", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "showDouyinAccountCreateDialog", "showPhoneNumberAuthDialog", "carrier", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class LiveHostAuthFunction implements IHostAuthFunction {
    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    public void onAuthRoutineEnd(TokenInfoWrapper tokenInfo, Throwable throwable) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    public void onAuthRoutineStart(TokenInfoWrapper tokenInfo, Activity activity, Map<String, String> extra, IAuthRoutineHandler handler) {
        l.d((IAuthRoutineHandler) ZeusTransformUtils.wrapperContextForParams(handler, IAuthRoutineHandler.class, "com.byted.broadcast.lite"), "handler");
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    public void doHostBindPhoneNumber(ILiveCallback<Boolean> iLiveCallback) {
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        l.d(iLiveCallback2, "resultCallback");
        IHostAuthFunction.DefaultImpls.doHostBindPhoneNumber(this, iLiveCallback2);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    @Deprecated(message = "建议实现doHostBindPhoneNumber", replaceWith = @ReplaceWith(expression = "doHostBindPhoneNumber", imports = {}))
    public void doPhoneNumberAuth(ILiveCallback<Boolean> iLiveCallback) {
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        l.d(iLiveCallback2, "resultCallback");
        IHostAuthFunction.DefaultImpls.doPhoneNumberAuth(this, iLiveCallback2);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    public void resolveBindConflict(Context context, ILiveCallback<Boolean> iLiveCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        l.d(iLiveCallback2, "resultCallback");
        IHostAuthFunction.DefaultImpls.resolveBindConflict(this, context2, iLiveCallback2);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    @Deprecated(message = "建议实现带context的resolveBindConflict", replaceWith = @ReplaceWith(expression = "resolveBindConflict(context, callback)", imports = {}))
    public void resolveBindConflict(ILiveCallback<Boolean> iLiveCallback) {
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        l.d(iLiveCallback2, "resultCallback");
        IHostAuthFunction.DefaultImpls.resolveBindConflict(this, iLiveCallback2);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    public void showPhoneNumberAuthDialog(Context context, String phoneNumber, String carrier, ILiveCallback<UserSelection> resultCallback) {
        IAuthRoutine authRoutine;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(resultCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(phoneNumber, "phoneNumber");
        l.d(carrier, "carrier");
        l.d(iLiveCallback, "resultCallback");
        ISaaSInternalService saaSInternalService = LiveSaaSInternalService.getSaaSInternalService();
        if (saaSInternalService == null || (authRoutine = saaSInternalService.authRoutine()) == null) {
            return;
        }
        authRoutine.showDefaultPhoneNumberAuthDialog(context2, phoneNumber, carrier, (IAuthDialogCallback) ZeusTransformUtils.preCheckCast(new IAuthDialogCallback(iLiveCallback) { // from class: com.bytedance.android.livehostapi.platform.LiveHostAuthFunction$showPhoneNumberAuthDialog$1
            final /* synthetic */ ILiveCallback $resultCallback;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$resultCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
            }

            public void onConfirm() {
                this.$resultCallback.onSuccess(UserSelection.CONFIRM);
            }

            public void onCancel() {
                this.$resultCallback.onSuccess(UserSelection.CANCEL);
            }

            public void onExtraButtonClicked(String buttonTag) {
                l.d(buttonTag, "buttonTag");
                this.$resultCallback.onSuccess(UserSelection.USE_DOUYIN);
            }
        }, IAuthDialogCallback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    public void showDouyinAccountCreateDialog(Context context, String phoneNumber, ILiveCallback<UserSelection> resultCallback) {
        IAuthRoutine authRoutine;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(resultCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(phoneNumber, "phoneNumber");
        l.d(iLiveCallback, "resultCallback");
        ISaaSInternalService saaSInternalService = LiveSaaSInternalService.getSaaSInternalService();
        if (saaSInternalService == null || (authRoutine = saaSInternalService.authRoutine()) == null) {
            return;
        }
        IAuthRoutine.DefaultImpls.showDefaultAuthDialog$default(authRoutine, context2, phoneNumber, (IAuthDialogCallback) ZeusTransformUtils.preCheckCast(new IAuthDialogCallback(iLiveCallback) { // from class: com.bytedance.android.livehostapi.platform.LiveHostAuthFunction$showDouyinAccountCreateDialog$1
            final /* synthetic */ ILiveCallback $resultCallback;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$resultCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
            }

            public void onConfirm() {
                this.$resultCallback.onSuccess(UserSelection.CONFIRM);
            }

            public void onCancel() {
                this.$resultCallback.onSuccess(UserSelection.CANCEL);
            }

            public void onExtraButtonClicked(String buttonTag) {
                l.d(buttonTag, "buttonTag");
                this.$resultCallback.onSuccess(UserSelection.USE_DOUYIN);
            }
        }, IAuthDialogCallback.class, "com.byted.broadcast.lite"), false, 8, (Object) null);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAuthFunction
    public void showDouyinAccountAccessDialog(Context context, String phoneNumber, ILiveCallback<UserSelection> resultCallback) {
        IAuthRoutine authRoutine;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(resultCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(phoneNumber, "phoneNumber");
        l.d(iLiveCallback, "resultCallback");
        ISaaSInternalService saaSInternalService = LiveSaaSInternalService.getSaaSInternalService();
        if (saaSInternalService == null || (authRoutine = saaSInternalService.authRoutine()) == null) {
            return;
        }
        IAuthRoutine.DefaultImpls.showDefaultAuthDialog$default(authRoutine, context2, phoneNumber, (IAuthDialogCallback) ZeusTransformUtils.preCheckCast(new IAuthDialogCallback(iLiveCallback) { // from class: com.bytedance.android.livehostapi.platform.LiveHostAuthFunction$showDouyinAccountAccessDialog$1
            final /* synthetic */ ILiveCallback $resultCallback;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$resultCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
            }

            public void onConfirm() {
                this.$resultCallback.onSuccess(UserSelection.CONFIRM);
            }

            public void onCancel() {
                this.$resultCallback.onSuccess(UserSelection.CANCEL);
            }

            public void onExtraButtonClicked(String buttonTag) {
                l.d(buttonTag, "buttonTag");
                this.$resultCallback.onSuccess(UserSelection.USE_DOUYIN);
            }
        }, IAuthDialogCallback.class, "com.byted.broadcast.lite"), false, 8, (Object) null);
    }
}
