package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: IHostAuthFunction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\u0005H&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0017J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005H&J\u0016\u0010\u0011\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H&J\"\u0010\u0013\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00140\u0005H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0010H&J\u0016\u0010\u0016\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u0017\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u0018\u001a\u00020\u0006H&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u001a\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001c\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH&J:\u0010 \u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\b\u0010!\u001a\u0004\u0018\u00010\"2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010$2\u0006\u0010%\u001a\u00020&H&J \u0010'\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010'\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0017J&\u0010(\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\u0005H&J&\u0010*\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\u0005H&J.\u0010+\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\u0005H&¨\u0006-"}, d2 = {"Lcom/bytedance/android/livehostapi/platform/IHostAuthFunction;", "", "bindDouyinAccountByPhoneNumber", "", "resultCallback", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "", "createDouyinAccountByPhoneNumber", "doDouyinAuth", "context", "Landroid/content/Context;", "doHostBindPhoneNumber", "doHostLoginAndAuth", "Lcom/bytedance/android/livehostapi/platform/UserSelection;", "doPhoneNumberAuth", "finishAuth", "Lcom/bytedance/android/livehostapi/platform/TokenInfoWrapper;", "getCurrentAccountPhoneNumber", "", "getLocalPhoneNumber", "Lkotlin/Pair;", "getTokenInfo", "isCurrentAccountWithDouyinAuth", "isCurrentAccountWithLegalPhoneNumber", "isHostLogin", "isLocalPhoneNumberLegal", "isPhoneNumberUsedInDouyin", "isUserAgreePhoneNumberUsageForDouyin", "onAuthRoutineEnd", "tokenInfo", "throwable", "", "onAuthRoutineStart", "activity", "Landroid/app/Activity;", "extra", "", "handler", "Lcom/bytedance/android/livehostapi/platform/IAuthRoutineHandler;", "resolveBindConflict", "showDouyinAccountAccessDialog", "phoneNumber", "showDouyinAccountCreateDialog", "showPhoneNumberAuthDialog", "carrier", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostAuthFunction {
    void bindDouyinAccountByPhoneNumber(ILiveCallback<Boolean> resultCallback);

    void createDouyinAccountByPhoneNumber(ILiveCallback<Boolean> resultCallback);

    void doDouyinAuth(Context context, ILiveCallback<Boolean> resultCallback);

    void doHostBindPhoneNumber(ILiveCallback<Boolean> resultCallback);

    void doHostLoginAndAuth(Context context, ILiveCallback<UserSelection> resultCallback);

    @Deprecated(message = "建议实现doHostBindPhoneNumber", replaceWith = @ReplaceWith(expression = "doHostBindPhoneNumber", imports = {}))
    void doPhoneNumberAuth(ILiveCallback<Boolean> resultCallback);

    void finishAuth(ILiveCallback<TokenInfoWrapper> resultCallback);

    void getCurrentAccountPhoneNumber(ILiveCallback<String> resultCallback);

    void getLocalPhoneNumber(ILiveCallback<n<String, String>> resultCallback);

    TokenInfoWrapper getTokenInfo();

    void isCurrentAccountWithDouyinAuth(ILiveCallback<Boolean> resultCallback);

    void isCurrentAccountWithLegalPhoneNumber(ILiveCallback<Boolean> resultCallback);

    boolean isHostLogin();

    void isLocalPhoneNumberLegal(ILiveCallback<Boolean> resultCallback);

    void isPhoneNumberUsedInDouyin(ILiveCallback<Boolean> resultCallback);

    void isUserAgreePhoneNumberUsageForDouyin(ILiveCallback<Boolean> resultCallback);

    void onAuthRoutineEnd(TokenInfoWrapper tokenInfo, Throwable throwable);

    void onAuthRoutineStart(TokenInfoWrapper tokenInfo, Activity activity, Map<String, String> extra, IAuthRoutineHandler handler);

    void resolveBindConflict(Context context, ILiveCallback<Boolean> resultCallback);

    @Deprecated(message = "建议实现带context的resolveBindConflict", replaceWith = @ReplaceWith(expression = "resolveBindConflict(context, callback)", imports = {}))
    void resolveBindConflict(ILiveCallback<Boolean> resultCallback);

    void showDouyinAccountAccessDialog(Context context, String phoneNumber, ILiveCallback<UserSelection> resultCallback);

    void showDouyinAccountCreateDialog(Context context, String phoneNumber, ILiveCallback<UserSelection> resultCallback);

    void showPhoneNumberAuthDialog(Context context, String phoneNumber, String carrier, ILiveCallback<UserSelection> resultCallback);

    /* compiled from: IHostAuthFunction.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class DefaultImpls {
        @Deprecated(message = "建议实现doHostBindPhoneNumber", replaceWith = @ReplaceWith(expression = "doHostBindPhoneNumber", imports = {}))
        public static void doPhoneNumberAuth(IHostAuthFunction iHostAuthFunction, ILiveCallback<Boolean> iLiveCallback) {
            ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
            l.d(iLiveCallback2, "resultCallback");
            iLiveCallback2.onSuccess(true);
        }

        public static void doHostBindPhoneNumber(IHostAuthFunction iHostAuthFunction, ILiveCallback<Boolean> iLiveCallback) {
            ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
            l.d(iLiveCallback2, "resultCallback");
            iLiveCallback2.onSuccess(true);
        }

        @Deprecated(message = "建议实现带context的resolveBindConflict", replaceWith = @ReplaceWith(expression = "resolveBindConflict(context, callback)", imports = {}))
        public static void resolveBindConflict(IHostAuthFunction iHostAuthFunction, ILiveCallback<Boolean> iLiveCallback) {
            ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
            l.d(iLiveCallback2, "resultCallback");
            iLiveCallback2.onSuccess(true);
        }

        public static void resolveBindConflict(IHostAuthFunction iHostAuthFunction, Context context, ILiveCallback<Boolean> iLiveCallback) {
            ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
            l.d(iLiveCallback2, "resultCallback");
            iLiveCallback2.onSuccess(true);
        }
    }
}
