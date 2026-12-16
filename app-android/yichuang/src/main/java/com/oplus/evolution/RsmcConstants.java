package com.oplus.evolution;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface RsmcConstants {
    public static final int NOTALLOW_JSERVICE_NOT_AVAILALBE = 200;
    public static final int NOTALLOW_NSERVICE_NOT_AVAILALBE = 201;
    public static final int NOTALLOW_PROTECT_TTIME = 202;
    public static final int NOTALLOW_RSMC_DISABLE = 204;
    public static final int NOTALLOW_RSMC_KEY_NOEXIT = 205;
    public static final int NOTALLOW_SYSTEM_STATE = 203;
    public static final int RECEIVE_SMS_FAILED = 1;
    public static final int RECEIVE_SMS_SUCCESS = 0;
    public static final int REQ_FAILED = -1;
    public static final int REQ_SUCCESS = 0;
    public static final int RSMC_ALLOW = 0;
    public static final int RSMC_ENCRYPT_SUCCESS = 1000;
    public static final int RSMC_KEY_AUTH_NO_ACTIVE = 2000;
    public static final int RSMC_KEY_AUTH_OK = 1000;
    public static final int RSMC_KEY_AVAILABLE = 2;
    public static final int RSMC_KEY_EXPIRE = 1;
    public static final int RSMC_KEY_NO_EXIST = 0;
    public static final int RSMC_MAX_SEND_RECEIVER = 4;
    public static final int RSMC_NOT_ALLOW = 1;
    public static final int RSMC_OPERATE_CANCEL_RECV = 3;
    public static final int RSMC_OPERATE_CANCEL_SEND = 2;
    public static final int RSMC_OPERATE_START_SEARCH_SATELLITE = 1;
    public static final int RSMC_OPERATOR_CMCC = 0;
    public static final int RSMC_OPERATOR_OPLUS = 1;
    public static final String RSM_SETTINGS_ENABLE = "rsmc_enable";
    public static final int SEND_SMS_ERROR_INPUT_INVALID = 1;
    public static final int SEND_SMS_ERROR_NUMBER_INVALID = 2;
    public static final int SEND_SMS_ERROR_SEND_FAILED = 5;
    public static final int SEND_SMS_ERROR_SEND_NOT_ALLOW = 7;
    public static final int SEND_SMS_ERROR_SYS_DISABLE_FAILED = 4;
    public static final int SEND_SMS_ERROR_SYS_NOT_READY = 3;
    public static final int SEND_SMS_ERROR_USER_DISABLE = 6;
    public static final int SEND_STATUS_FAIL = 64;
    public static final int SEND_STATUS_SENDING = 32;
    public static final int SEND_STATUS_SENT = 128;
    public static final int SEND_STATUS_SUCC = 0;
    public static final int SERVICE_SEARCH_TIMEOUT = 1;
    public static final boolean SERVICE_STATE_AVAILABLE = true;
    public static final boolean SERVICE_STATE_UNAVAILABLE = false;
    public static final int SMC_MSG_TYPE_COMMUNICATION = 2;
    public static final int SMC_MSG_TYPE_LOCATION = 1;
    public static final int SMC_MSG_TYPE_MAIL_EMPTY = 6;
    public static final int SMC_MSG_TYPE_MAIL_FAIL = 5;
    public static final int SMC_MSG_TYPE_MAIL_QUERY = 3;
    public static final int SMC_MSG_TYPE_MAIL_SUCC = 4;
    public static final int SYS_STATUS_DISABLE = 2;
    public static final int SYS_STATUS_ENABLE = 1;
    public static final int SYS_STATUS_INVALID = -1;
    public static final int SYS_STATUS_RESERVED = 6;
    public static final int SYS_STATUS_RESOURCE_PREPARE = 7;
    public static final int SYS_STATUS_SEARCHING_SATELLITE = 4;
    public static final int SYS_STATUS_SENDING = 5;
    public static final int SYS_STATUS_WAIT_ACK = 8;
    public static final int SYS_STATUS_WAIT_MSG_RECEIVE = 9;
    public static final int SYS_STATUS_WAIT_SEARCH_SATELLITE = 3;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface BDMsgType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface BDSatelliteStatus {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface BDSendSmsStatus {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RSMCAllowCause {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RSMCAllowCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RSMCSmsErrorCause {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RSMCUserOperate {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RsmcKeyAndAuthState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RsmcKeyAvailable {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RsmcReceiveSmsResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface RsmcSatelliteOperator {
    }
}
