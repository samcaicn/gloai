package com.android.ttcjpaysdk.base.service;

import android.app.Activity;
import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ICJPayFaceCheckService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \"2\u00020\u0001:\u0001\"J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&Jm\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&J&\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\u001c\u0010\u001a\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&J&\u0010\u001a\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\"\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H&J\b\u0010 \u001a\u00020\u0003H&J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&¨\u0006#"}, d2 = {"Lcom/android/ttcjpaysdk/base/service/ICJPayFaceCheckService;", "Lcom/android/ttcjpaysdk/base/service/ICJPayService;", "dismissDialog", "", "getClientSource", "", "getFaceVerifyParams", "Lorg/json/JSONObject;", "orderId", "", "clientSource", "serverSource", "liveRoute", "hostInfo", "isShowDialog", "", "showStyle", "newStyleButtonDesc", "uid", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "gotoCheckFace", "activity", "Landroid/app/Activity;", "params", "callback", "Lcom/android/ttcjpaysdk/base/service/ICJPayFaceCheckCallback;", "gotoCheckFaceAgain", "logFaceResultEvent", "context", "Landroid/content/Context;", "type", "jsonObject", "release", "setCounterCommonParams", "Companion", "base-service_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayFaceCheckService extends ICJPayService {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String KEY_CLIENT_SOURCE = "clientSource";
    public static final String KEY_HOST_INFO = "hostInfo";
    public static final String KEY_IS_SHOW_DIALOG = "isShowDialog";
    public static final String KEY_LIVE_ROUTE = "liveRoute";
    public static final String KEY_ORDER_ID = "orderId";
    public static final String KEY_SERVER_SOURCE = "serverSource";
    public static final String KEY_SHOW_DIALOG_BUTTON_DESC = "buttonDesc";
    public static final String KEY_SHOW_DIALOG_STYLE = "showStyle";
    public static final String KEY_UID = "uid";
    public static final int SOURCE_BULLET = 1003;
    public static final String SOURCE_CARD_SIGN = "card_sign";
    public static final String SOURCE_CASHDESK_PAY = "cashdesk_pay";
    public static final int SOURCE_NORMAL_BIND_CARD = 1008;
    public static final String SOURCE_ONE_KEY_SIGN = "one_key_sign";
    public static final int SOURCE_PAY_BIND_CARD = 1001;
    public static final int SOURCE_PAY_PWD_WRONG_VERIFY = 1004;
    public static final int SOURCE_PAY_VERIFY = 1000;
    public static final int SOURCE_QUICK_BIND_CARD = 1002;
    public static final String SOURCE_RESET_PWD = "reset_pay_password";
    public static final int SOURCE_UNION_PAY_BIND_CARD = 1005;
    public static final int SOURCE_UNION_PAY_COUNTER = 1006;
    public static final int SOURCE_UNION_PAY_TWO_AUTH = 1007;

    void dismissDialog();

    int getClientSource();

    JSONObject getFaceVerifyParams(String orderId, Integer clientSource, String serverSource, String liveRoute, JSONObject hostInfo, Boolean isShowDialog, String showStyle, String newStyleButtonDesc, String uid);

    void gotoCheckFace(Activity activity, JSONObject params);

    void gotoCheckFace(Activity activity, JSONObject params, ICJPayFaceCheckCallback callback);

    void gotoCheckFaceAgain(Activity activity, JSONObject params);

    void gotoCheckFaceAgain(Activity activity, JSONObject params, ICJPayFaceCheckCallback callback);

    void logFaceResultEvent(Context context, String type, JSONObject jsonObject);

    void release();

    void setCounterCommonParams(JSONObject params);

    /* compiled from: ICJPayFaceCheckService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/android/ttcjpaysdk/base/service/ICJPayFaceCheckService$Companion;", "", "()V", "KEY_CLIENT_SOURCE", "", "KEY_HOST_INFO", "KEY_IS_SHOW_DIALOG", "KEY_LIVE_ROUTE", "KEY_ORDER_ID", "KEY_SERVER_SOURCE", "KEY_SHOW_DIALOG_BUTTON_DESC", "KEY_SHOW_DIALOG_STYLE", "KEY_UID", "SOURCE_BULLET", "", "SOURCE_CARD_SIGN", "SOURCE_CASHDESK_PAY", "SOURCE_NORMAL_BIND_CARD", "SOURCE_ONE_KEY_SIGN", "SOURCE_PAY_BIND_CARD", "SOURCE_PAY_PWD_WRONG_VERIFY", "SOURCE_PAY_VERIFY", "SOURCE_QUICK_BIND_CARD", "SOURCE_RESET_PWD", "SOURCE_UNION_PAY_BIND_CARD", "SOURCE_UNION_PAY_COUNTER", "SOURCE_UNION_PAY_TWO_AUTH", "base-service_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String KEY_CLIENT_SOURCE = "clientSource";
        public static final String KEY_HOST_INFO = "hostInfo";
        public static final String KEY_IS_SHOW_DIALOG = "isShowDialog";
        public static final String KEY_LIVE_ROUTE = "liveRoute";
        public static final String KEY_ORDER_ID = "orderId";
        public static final String KEY_SERVER_SOURCE = "serverSource";
        public static final String KEY_SHOW_DIALOG_BUTTON_DESC = "buttonDesc";
        public static final String KEY_SHOW_DIALOG_STYLE = "showStyle";
        public static final String KEY_UID = "uid";
        public static final int SOURCE_BULLET = 1003;
        public static final String SOURCE_CARD_SIGN = "card_sign";
        public static final String SOURCE_CASHDESK_PAY = "cashdesk_pay";
        public static final int SOURCE_NORMAL_BIND_CARD = 1008;
        public static final String SOURCE_ONE_KEY_SIGN = "one_key_sign";
        public static final int SOURCE_PAY_BIND_CARD = 1001;
        public static final int SOURCE_PAY_PWD_WRONG_VERIFY = 1004;
        public static final int SOURCE_PAY_VERIFY = 1000;
        public static final int SOURCE_QUICK_BIND_CARD = 1002;
        public static final String SOURCE_RESET_PWD = "reset_pay_password";
        public static final int SOURCE_UNION_PAY_BIND_CARD = 1005;
        public static final int SOURCE_UNION_PAY_COUNTER = 1006;
        public static final int SOURCE_UNION_PAY_TWO_AUTH = 1007;

        private Companion() {
        }
    }

    /* compiled from: ICJPayFaceCheckService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ JSONObject getFaceVerifyParams$default(ICJPayFaceCheckService iCJPayFaceCheckService, String str, Integer num, String str2, String str3, JSONObject jSONObject, Boolean bool, String str4, String str5, String str6, int i, Object obj) {
            ICJPayFaceCheckService iCJPayFaceCheckService2 = (ICJPayFaceCheckService) ZeusTransformUtils.wrapperContextForParams(iCJPayFaceCheckService, ICJPayFaceCheckService.class, "com.byted.broadcast.lite");
            if (obj == null) {
                return iCJPayFaceCheckService2.getFaceVerifyParams(str, num, str2, str3, jSONObject, bool, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? "" : str5, (i & 256) != 0 ? "" : str6);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFaceVerifyParams");
        }
    }
}
