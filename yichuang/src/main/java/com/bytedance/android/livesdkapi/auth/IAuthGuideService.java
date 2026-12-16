package com.bytedance.android.livesdkapi.auth;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import kotlin.Metadata;

/* compiled from: IAuthGuideService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdkapi/auth/IAuthGuideService;", "Lcom/bytedance/android/live/base/IService;", "showAuthGuideDialog", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "encryptedPhoneNumber", "", "callback", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "needHint", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IAuthGuideService extends IService {
    Dialog showAuthGuideDialog(Context context, String encryptedPhoneNumber, IAuthDialogCallback callback, boolean needHint);
}
