package com.android.ttcjpaysdk.integrated.counter.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class UserInfo implements CJPayObject, Serializable {
    public static final String PWD_CHECK_FINGERPRINT = "1";
    public static final String PWD_CHECK_PWD = "0";
    public static final String PWD_NOT_CHECK_PWD = "3";
    public long balance_amount;
    public String auth_status = "";
    public String auth_url = "";
    public String certificate_num = "";
    public String certificate_type = "";
    public String m_name = "";
    public String mobile = "";
    public String mid = "";
    public String uid = "";
    public int uid_type = 0;
    public String find_pwd_url = "";
    public String pwd_status = "";
    public String bind_url = "";
    public String declive_url = "";
    public int pay_id_state = 0;
    public String pwd_check_way = "";
    public boolean is_new_user = false;
    public String pay_uid = "";
    public String jruid = "";

    public PwdCheckWay getPwdCheckWay() {
        String str = this.pwd_check_way;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                if (str.equals("1")) {
                    c2 = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 1;
                    break;
                }
                break;
            case CJPayImmersedStatusBarUtils.STATUS_BAR_ALPHA_20 /* 51 */:
                if (str.equals(PWD_NOT_CHECK_PWD)) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return PwdCheckWay.PWD_CHECK_FINGER;
            case 1:
                return PwdCheckWay.PWD_CHECK_FACE;
            case 2:
                return PwdCheckWay.PWD_NOT_CHECK_PWD;
            default:
                return PwdCheckWay.PWD_CHECK_PWD;
        }
    }

    public PayIdState getPayIdState() {
        int i = this.pay_id_state;
        if (i == 1) {
            return PayIdState.PAY_ID_STATE_ONE;
        }
        if (i == 2) {
            return PayIdState.PAY_ID_STATE_TWO;
        }
        if (i == 3) {
            return PayIdState.PAY_ID_STATE_THREE;
        }
        if (i == 4) {
            return PayIdState.PAY_ID_STATE_FOUR;
        }
        return PayIdState.PAY_ID_STATE_UNKNOWN;
    }

    public PwdStatus getPwdStatus() {
        String str = this.pwd_status;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                if (str.equals("0")) {
                    c2 = 0;
                    break;
                }
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                if (str.equals("1")) {
                    c2 = 1;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return PwdStatus.PWD_STATUS_NEGATIVE;
            case 1:
                return PwdStatus.PWD_STATUS_POSITIVE;
            case 2:
                return PwdStatus.PWD_STATUS_LOCKED;
            default:
                return PwdStatus.PWD_STATUS_UNKNOWN;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum PayIdState {
        PAY_ID_STATE_UNKNOWN,
        PAY_ID_STATE_ONE,
        PAY_ID_STATE_TWO,
        PAY_ID_STATE_THREE,
        PAY_ID_STATE_FOUR;

        public static PayIdState valueOf(String str) {
            return (PayIdState) ZeusTransformUtils.preCheckCast(Enum.valueOf(PayIdState.class, str), PayIdState.class, "com.byted.broadcast.lite");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum PwdStatus {
        PWD_STATUS_UNKNOWN,
        PWD_STATUS_NEGATIVE,
        PWD_STATUS_POSITIVE,
        PWD_STATUS_LOCKED;

        public static PwdStatus valueOf(String str) {
            return (PwdStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(PwdStatus.class, str), PwdStatus.class, "com.byted.broadcast.lite");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum PwdCheckWay {
        PWD_CHECK_PWD,
        PWD_CHECK_FINGER,
        PWD_CHECK_FACE,
        PWD_NOT_CHECK_PWD;

        public static PwdCheckWay valueOf(String str) {
            return (PwdCheckWay) ZeusTransformUtils.preCheckCast(Enum.valueOf(PwdCheckWay.class, str), PwdCheckWay.class, "com.byted.broadcast.lite");
        }
    }
}
