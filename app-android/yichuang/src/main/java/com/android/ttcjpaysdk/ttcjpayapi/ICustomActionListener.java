package com.android.ttcjpaysdk.ttcjpayapi;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ICustomActionListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\n"}, d2 = {"Lcom/android/ttcjpaysdk/ttcjpayapi/ICustomActionListener;", "", "onAction", "", "action", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICustomActionListener$ActionType;", "params", "", "", "ActionType", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICustomActionListener {

    /* compiled from: ICustomActionListener.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/android/ttcjpaysdk/ttcjpayapi/ICustomActionListener$ActionType;", "", "(Ljava/lang/String;I)V", "CASHIER_IMP", "CASHIER_CONFIRM_CLICK", "base-context_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum ActionType {
        CASHIER_IMP,
        CASHIER_CONFIRM_CLICK;

        public static ActionType valueOf(String str) {
            return (ActionType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ActionType.class, str), ActionType.class, "com.byted.broadcast.lite");
        }
    }

    void onAction(ActionType action, Map<String, String> params);
}
