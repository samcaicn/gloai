package com.iflytek.sparkchain.media.speech;

import com.iflytek.sparkchain.utils.constants.ErrorCode;
import h.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class SpeechError extends Exception {
    public static final int TIP_ENGINE_NOT_INSTALLED = 29;
    public static final int TIP_ERROR_ALREADY_EXIST = 66;
    public static final int TIP_ERROR_AUDIO_RECORD = 9;
    public static final int TIP_ERROR_AUTHID_NOT_AVAILABLE = 71;
    public static final int TIP_ERROR_BROWSER_NOT_INSTALLED = 26;
    public static final int TIP_ERROR_CLIENT = 8;
    public static final int TIP_ERROR_EMPTY_UTTERANCE = 13;
    public static final int TIP_ERROR_ENGINE_INIT_FAIL = 28;
    public static final int TIP_ERROR_EXIST_UNLISTED_WORD = 42;
    public static final int TIP_ERROR_FACE_IMAGE_FULL_LEFT = 44;
    public static final int TIP_ERROR_FACE_IMAGE_FULL_RIGHT = 45;
    public static final int TIP_ERROR_FACE_INVALID_MODEL = 51;
    public static final int TIP_ERROR_FACE_OCCULTATION = 50;
    public static final int TIP_ERROR_FILE_ACCESS = 14;
    public static final int TIP_ERROR_FUSION_ENOUGH_DATA = 54;
    public static final int TIP_ERROR_FUSION_INVALID_INPUT_TYPE = 52;
    public static final int TIP_ERROR_FUSION_NO_ENOUGH_DATA = 53;
    public static final int TIP_ERROR_GROUP_EMPTY = 68;
    public static final int TIP_ERROR_ILLUMINATION = 49;
    public static final int TIP_ERROR_IMAGE_CLOCKWISE_WHIRL = 46;
    public static final int TIP_ERROR_IMAGE_COUNTET_CLOCKWISE_WHIRL = 47;
    public static final int TIP_ERROR_INSUFFICIENT_PERMISSIONS = 4;
    public static final int TIP_ERROR_INTERRUPT = 27;
    public static final int TIP_ERROR_INVALID_DATA = 20;
    public static final int TIP_ERROR_INVALID_ENCODING = 12;
    public static final int TIP_ERROR_INVALID_GRAMMAR = 21;
    public static final int TIP_ERROR_INVALID_LOCAL_RESOURCE = 22;
    public static final int TIP_ERROR_INVALID_PARAM = 7;
    public static final int TIP_ERROR_INVALID_RESULT = 5;
    public static final int TIP_ERROR_IN_USE = 19;
    public static final int TIP_ERROR_IVP_EXTRA_RGN_SOPPORT = 56;
    public static final int TIP_ERROR_IVP_GENERAL = 55;
    public static final int TIP_ERROR_IVP_MUCH_NOISE = 58;
    public static final int TIP_ERROR_IVP_NO_ENOUGH_AUDIO = 63;
    public static final int TIP_ERROR_IVP_TEXT_NOT_MATCH = 62;
    public static final int TIP_ERROR_IVP_TOO_LOW = 59;
    public static final int TIP_ERROR_IVP_TRUNCATED = 57;
    public static final int TIP_ERROR_IVP_UTTER_TOO_SHORT = 61;
    public static final int TIP_ERROR_IVP_ZERO_AUDIO = 60;
    public static final int TIP_ERROR_LOGIN = 18;
    public static final int TIP_ERROR_LOGIN_INVALID_PWD = 24;
    public static final int TIP_ERROR_LOGIN_INVALID_USER = 23;
    public static final int TIP_ERROR_MEMORY_WRANING = 16;
    public static final int TIP_ERROR_MODEL_IS_CREATING = 65;
    public static final int TIP_ERROR_MODEL_NOT_FOUND = 64;
    public static final int TIP_ERROR_NET_EXPECTION = 3;
    public static final int TIP_ERROR_NOISY_OR_SHORT_AUDIO = 36;
    public static final int TIP_ERROR_NOT_FACE_IMAGE = 43;
    public static final int TIP_ERROR_NOT_PAPER_DATA = 37;
    public static final int TIP_ERROR_NO_CONTENT = 34;
    public static final int TIP_ERROR_NO_GROUP = 67;
    public static final int TIP_ERROR_NO_MATCH = 10;
    public static final int TIP_ERROR_NO_PICTURE = 33;
    public static final int TIP_ERROR_NO_USER = 69;
    public static final int TIP_ERROR_OTHER_DATA_EXCEPTION = 40;
    public static final int TIP_ERROR_OVERFLOW_IN_GROUP = 70;
    public static final int TIP_ERROR_PERMISSION_DENIED = 25;
    public static final int TIP_ERROR_PLAY_MEDIA = 15;
    public static final int TIP_ERROR_SERVER_CONNECT = 6;
    public static final int TIP_ERROR_SILENT_OR_LOW_VOLUME = 35;
    public static final int TIP_ERROR_SPEECH_TIMEOUT = 11;
    public static final int TIP_ERROR_TEXT_OVERFLOW = 17;
    public static final int TIP_ERROR_VALID_IMAGE_SIZE = 48;
    public static final int TIP_ERROR_WRONG_AUDIO_FORMAT = 39;
    public static final int TIP_ERROR_WRONG_PAPER_CONTENT = 38;
    public static final int TIP_ERROR_WRONG_PAPER_FORMAT = 41;
    public static final int TIP_INVALID_AUTHORIZATION = 32;
    public static final int TIP_LOCAL_ENGINE_ERROR = 30;
    public static final int TIP_NO_NETWORK = 1;
    public static final int TIP_RESULT_TIMEOUT = 2;
    public static final int TIP_SCRIPT_ERROR = 31;
    private static final long serialVersionUID = 4434424251478985596L;
    private String mDescription;
    private int mErrorCode;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0119, code lost:
    
        if (r7 == 11503) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SpeechError(int r7) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iflytek.sparkchain.media.speech.SpeechError.<init>(int):void");
    }

    public SpeechError(int i, String str) {
        this(i);
    }

    public SpeechError(Exception exc) {
        this.mDescription = "";
        this.mErrorCode = ErrorCode.ERROR_UNKNOWN;
        this.mDescription = exc.toString();
    }

    public SpeechError(Throwable th, int i) {
        this(i);
        initCause(th);
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorDescription() {
        return this.mDescription;
    }

    public String getHtmlDescription(boolean z) {
        String str = this.mDescription + "...";
        if (!z) {
            return str;
        }
        return ((str + "<br>(") + a.b(0) + ":") + this.mErrorCode + ")";
    }

    public String getPlainDescription(boolean z) {
        String str = this.mDescription;
        if (!z) {
            return str;
        }
        return ((str + ".") + "(" + a.b(0) + ":") + this.mErrorCode + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getPlainDescription(true);
    }
}
