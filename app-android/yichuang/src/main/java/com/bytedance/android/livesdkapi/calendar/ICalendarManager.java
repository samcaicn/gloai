package com.bytedance.android.livesdkapi.calendar;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: ICalendarManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\u0019\u001a\u001b\u001cJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u001e\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H&J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager;", "", "hasFullPermission", "", "getHasFullPermission", "()Z", "hasReadPermission", "getHasReadPermission", "hasWritePermission", "getHasWritePermission", "add", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventParams;", "get", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventRecord;", "eventId", "", "remove", "anchorId", "requestPermissionAndAdd", "Lio/reactivex/Single;", "handler", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$IPermissionHandler;", "ErrorCode", "EventParams", "EventRecord", "IPermissionHandler", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ICalendarManager {

    /* compiled from: ICalendarManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$IPermissionHandler;", "", "requestCalendarPermission", "Lio/reactivex/Single;", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IPermissionHandler {
        Single<int[]> requestCalendarPermission();
    }

    ErrorCode add(EventParams event);

    n<ErrorCode, EventRecord> get(String str);

    boolean getHasFullPermission();

    boolean getHasReadPermission();

    boolean getHasWritePermission();

    ErrorCode remove(String eventId, String anchorId);

    Single<ErrorCode> requestPermissionAndAdd(EventParams event, IPermissionHandler handler);

    /* compiled from: ICalendarManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020\u000bH\u0016R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001e\u0010\u0019\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R \u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventRecord;", "", "()V", "alarmMinutes", "", "getAlarmMinutes", "()Ljava/lang/Integer;", "setAlarmMinutes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "description", "", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "endTime", "", "getEndTime", "()J", "setEndTime", "(J)V", "eventId", "getEventId", "setEventId", "startTime", "getStartTime", "setStartTime", AppConstants.BUNDLE_TITLE, "getTitle", "setTitle", "toString", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class EventRecord {

        @SerializedName("alarm_minutes")
        private Integer alarmMinutes;

        @SerializedName("description")
        private String description;

        @SerializedName("end_time")
        private long endTime;

        @SerializedName("event_id")
        private String eventId = "";

        @SerializedName("start_time")
        private long startTime;

        @SerializedName(AppConstants.BUNDLE_TITLE)
        private String title;

        public final long getStartTime() {
            return this.startTime;
        }

        public final void setStartTime(long j) {
            this.startTime = j;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final void setEndTime(long j) {
            this.endTime = j;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final String getDescription() {
            return this.description;
        }

        public final void setDescription(String str) {
            this.description = str;
        }

        public final Integer getAlarmMinutes() {
            return this.alarmMinutes;
        }

        public final void setAlarmMinutes(Integer num) {
            this.alarmMinutes = num;
        }

        public final String getEventId() {
            return this.eventId;
        }

        public final void setEventId(String str) {
            this.eventId = str;
        }

        public String toString() {
            Field[] declaredFields = EventRecord.class.getDeclaredFields();
            l.b(declaredFields, "EventRecord::class.java.declaredFields");
            return j.a(declaredFields, (CharSequence) null, (CharSequence) ZeusTransformUtils.preCheckCast("EventRecord(", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(")", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, (CharSequence) null, (Function1) ZeusTransformUtils.preCheckCast(new ICalendarManager$EventRecord$toString$1(this), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 25, (Object) null);
        }
    }

    /* compiled from: ICalendarManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventParams;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventRecord;", "()V", "anchorId", "", "getAnchorId", "()Ljava/lang/String;", "setAnchorId", "(Ljava/lang/String;)V", "secAnchorId", "getSecAnchorId", "setSecAnchorId", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class EventParams extends EventRecord {

        @SerializedName("anchor_id")
        private String anchorId = "";

        @SerializedName("sec_anchor_id")
        private String secAnchorId = "";

        public final String getAnchorId() {
            return this.anchorId;
        }

        public final void setAnchorId(String str) {
            this.anchorId = str;
        }

        public final String getSecAnchorId() {
            return this.secAnchorId;
        }

        public final void setSecAnchorId(String str) {
            this.secAnchorId = str;
        }
    }

    /* compiled from: ICalendarManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "Unknown", "Success", "NoPermission", "ArgumentError", "NoAccount", "NotFound", "AlreadyExists", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum ErrorCode {
        Unknown(-1),
        Success(1),
        NoPermission(10000),
        ArgumentError(10001),
        NoAccount(10002),
        NotFound(10003),
        AlreadyExists(10004);

        private final int value;

        public static ErrorCode valueOf(String str) {
            return (ErrorCode) ZeusTransformUtils.preCheckCast(Enum.valueOf(ErrorCode.class, str), ErrorCode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        ErrorCode(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }
}
