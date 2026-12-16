package com.oplus.wrapper.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AssistUtils {
    public static final String INVOCATION_TYPE_KEY = getInvocationTypeKey();
    public static final int INVOCATION_TYPE_GESTURE = getInvocationTypeGesture();
    public static final int INVOCATION_TYPE_HOME_BUTTON_LONG_PRESS = getInvocationTypeHomeButtonLongPress();

    private AssistUtils() {
    }

    private static String getInvocationTypeKey() {
        return "invocation_type";
    }

    private static int getInvocationTypeGesture() {
        return 1;
    }

    private static int getInvocationTypeHomeButtonLongPress() {
        return 5;
    }
}
