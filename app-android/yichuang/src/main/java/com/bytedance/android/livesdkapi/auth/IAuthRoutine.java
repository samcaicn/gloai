package com.bytedance.android.livesdkapi.auth;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IAuthRoutine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH&J(\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdkapi/auth/IAuthRoutine;", "Lcom/bytedance/android/live/base/IService;", "report", "Lcom/bytedance/android/livesdkapi/auth/IAuthReport;", "showDefaultAuthDialog", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "encryptedPhoneNumber", "", "callback", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "needHint", "", "showDefaultPhoneNumberAuthDialog", "carrier", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IAuthRoutine extends IService {
    IAuthReport report();

    Dialog showDefaultAuthDialog(Context context, String encryptedPhoneNumber, IAuthDialogCallback callback, boolean needHint);

    Dialog showDefaultPhoneNumberAuthDialog(Context context, String encryptedPhoneNumber, String carrier, IAuthDialogCallback callback);

    /* compiled from: IAuthRoutine.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Dialog showDefaultAuthDialog$default(IAuthRoutine iAuthRoutine, Context context, String str, IAuthDialogCallback iAuthDialogCallback, boolean z, int i, Object obj) {
            IAuthRoutine iAuthRoutine2 = (IAuthRoutine) ZeusTransformUtils.wrapperContextForParams(iAuthRoutine, IAuthRoutine.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IAuthDialogCallback iAuthDialogCallback2 = (IAuthDialogCallback) ZeusTransformUtils.wrapperContextForParams(iAuthDialogCallback, IAuthDialogCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDefaultAuthDialog");
            }
            if ((i & 8) != 0) {
                z = false;
            }
            return iAuthRoutine2.showDefaultAuthDialog(context2, str, iAuthDialogCallback2, z);
        }
    }
}
