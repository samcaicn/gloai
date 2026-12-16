package com.oplus.wrapper.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StatsLog {
    public static final byte ANNOTATION_ID_IS_UID = getAnnotationIdIsUid();
    public static final byte ANNOTATION_ID_TRUNCATE_TIMESTAMP = getAnnotationIdTruncateTimestamp();
    public static final byte ANNOTATION_ID_PRIMARY_FIELD = getAnnotationIdPrimaryField();
    public static final byte ANNOTATION_ID_EXCLUSIVE_STATE = getAnnotationIdExclusiveState();
    public static final byte ANNOTATION_ID_PRIMARY_FIELD_FIRST_UID = getAnnotationIdPrimaryFieldFirstUid();
    public static final byte ANNOTATION_ID_DEFAULT_STATE = getAnnotationIdDefaultState();
    public static final byte ANNOTATION_ID_TRIGGER_STATE_RESET = getAnnotationIdTriggerStateReset();
    public static final byte ANNOTATION_ID_STATE_NESTED = getAnnotationIdStateNested();

    private StatsLog() {
    }

    public static void write(StatsEvent statsEvent) {
        android.util.StatsLog.write(statsEvent.getStatsEvent());
    }

    private static byte getAnnotationIdIsUid() {
        return (byte) 1;
    }

    private static byte getAnnotationIdTruncateTimestamp() {
        return (byte) 2;
    }

    private static byte getAnnotationIdPrimaryField() {
        return (byte) 3;
    }

    private static byte getAnnotationIdPrimaryFieldFirstUid() {
        return (byte) 5;
    }

    private static byte getAnnotationIdTriggerStateReset() {
        return (byte) 7;
    }

    private static byte getAnnotationIdExclusiveState() {
        return (byte) 4;
    }

    private static byte getAnnotationIdDefaultState() {
        return (byte) 6;
    }

    private static byte getAnnotationIdStateNested() {
        return (byte) 8;
    }
}
