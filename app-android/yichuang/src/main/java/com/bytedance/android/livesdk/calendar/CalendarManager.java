package com.bytedance.android.livesdk.calendar;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.core.content.ContextCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.Closeable;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: CalendarManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 +2\u00020\u0001:\u0001+B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020 H\u0002J\u0010\u0010#\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010$\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0016J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150'2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)H\u0016J\f\u0010*\u001a\u00020\r*\u00020\u0017H\u0002R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/calendar/CalendarManager;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "contentResolver", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "getContentResolver", "()Landroid/content/ContentResolver;", "getContext", "()Landroid/content/Context;", "hasFullPermission", "", "getHasFullPermission", "()Z", "hasReadPermission", "getHasReadPermission", "hasWritePermission", "getHasWritePermission", "add", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "event", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventParams;", "get", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventRecord;", "eventId", "", "getAlarmMinutes", "", "eventRowId", "", "(J)Ljava/lang/Integer;", "getCalendarId", "isEventExists", "remove", "anchorId", "requestPermissionAndAdd", "Lio/reactivex/Single;", "handler", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$IPermissionHandler;", "isValid", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.k.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CalendarManager implements ICalendarManager {
    public static final a a = new a(null);
    private static final String[] c = {"LOCAL", "com.android.huawei.phone"};
    private final Context b;

    public CalendarManager(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }

    /* compiled from: CalendarManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u000b\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/calendar/CalendarManager$Companion;", "", "()V", "EVENT_ID_COLUMN", "", "LOCAL_ACCOUNT_TYPES", "", "getLOCAL_ACCOUNT_TYPES", "()[Ljava/lang/String;", "[Ljava/lang/String;", "TAG", "asSyncAdapter", "Landroid/net/Uri;", "account", "accountType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.k.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Uri a(Uri uri, String str, String str2) {
            Uri build = uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", str).appendQueryParameter("account_type", str2).build();
            l.b(build, "buildUpon()\n            …YPE, accountType).build()");
            return build;
        }
    }

    private final ContentResolver a() {
        return this.b.getContentResolver();
    }

    public ICalendarManager.ErrorCode add(ICalendarManager.EventParams event) {
        l.d(event, "event");
        try {
            String eventId = event.getEventId();
            if (eventId == null) {
                return ICalendarManager.ErrorCode.ArgumentError;
            }
            if (!a(event)) {
                com.bytedance.android.live.core.b_.a.e("CalendarManager", "invalid event params: " + event);
                return ICalendarManager.ErrorCode.ArgumentError;
            }
            if (!getHasFullPermission()) {
                com.bytedance.android.live.core.b_.a.e("CalendarManager", "no calendar permission: read=" + getHasReadPermission() + " write=" + getHasWritePermission());
                return ICalendarManager.ErrorCode.NoPermission;
            }
            if (a(eventId)) {
                com.bytedance.android.live.core.b_.a.c("CalendarManager", "eventId already exists: " + event);
                return ICalendarManager.ErrorCode.AlreadyExists;
            }
            long b2 = b();
            if (b2 == 0) {
                com.bytedance.android.live.core.b_.a.e("CalendarManager", "no available local calendar: " + event);
                return ICalendarManager.ErrorCode.NoAccount;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("calendar_id", Long.valueOf(b2));
            TimeZone timeZone = TimeZone.getDefault();
            l.b(timeZone, "TimeZone.getDefault()");
            contentValues.put("eventTimezone", timeZone.getID());
            long j = 1000;
            contentValues.put("dtstart", Long.valueOf(event.getStartTime() * j));
            contentValues.put("dtend", Long.valueOf(event.getEndTime() * j));
            contentValues.put(IHostAction.BUNDLE_TITLE, event.getTitle());
            contentValues.put("description", event.getDescription());
            contentValues.put("sync_data1", event.getEventId());
            ContentResolver a2 = a();
            a aVar = a;
            Uri uri = CalendarContract.Events.CONTENT_URI;
            l.b(uri, "CalendarContract.Events.CONTENT_URI");
            Uri insert = ZeusProviderTransform.insert(a2, aVar.a(uri, "ByteDance Live Calendar", "LOCAL"), contentValues, "com.byted.broadcast.lite");
            Integer alarmMinutes = event.getAlarmMinutes();
            if (insert != null && alarmMinutes != null) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(alarmMinutes, Number.class, "com.byted.broadcast.lite")).intValue();
                String lastPathSegment = insert.getLastPathSegment();
                Long valueOf = lastPathSegment != null ? Long.valueOf(Long.parseLong(lastPathSegment)) : null;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("minutes", Integer.valueOf(intValue));
                contentValues2.put("event_id", valueOf);
                contentValues2.put("method", (Integer) 1);
                ZeusProviderTransform.insert(a(), CalendarContract.Reminders.CONTENT_URI, contentValues2, "com.byted.broadcast.lite");
            }
            h.a().a("livesdk_system_calendar_build", ak.a(new n[]{t.a("event_id", event.getEventId()), t.a("anchor_id", event.getAnchorId())}), new Object[0]);
            return ICalendarManager.ErrorCode.Success;
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.a(5, "CalendarManager", "failed to add calendar event", th);
            return ICalendarManager.ErrorCode.Unknown;
        }
    }

    public ICalendarManager.ErrorCode remove(String eventId, String anchorId) {
        l.d(eventId, "eventId");
        l.d(anchorId, "anchorId");
        try {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(eventId, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                return ICalendarManager.ErrorCode.ArgumentError;
            }
            if (!getHasWritePermission()) {
                return ICalendarManager.ErrorCode.NoPermission;
            }
            boolean z = ZeusProviderTransform.delete(a(), CalendarContract.Events.CONTENT_URI, "sync_data1=?", new String[]{eventId}, "com.byted.broadcast.lite") > 0;
            if (z) {
                h.a().a("livesdk_system_calendar_cancel", ak.a(new n[]{t.a("event_id", eventId), t.a("anchor_id", anchorId)}), new Object[0]);
            }
            return z ? ICalendarManager.ErrorCode.Success : ICalendarManager.ErrorCode.NotFound;
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.a(5, "CalendarManager", "failed to add calendar event", th);
            return ICalendarManager.ErrorCode.Unknown;
        }
    }

    public n<ICalendarManager.ErrorCode, ICalendarManager.EventRecord> get(String str) {
        n<ICalendarManager.ErrorCode, ICalendarManager.EventRecord> a2;
        l.d(str, "eventId");
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            return t.a(ICalendarManager.ErrorCode.ArgumentError, (Object) null);
        }
        if (!getHasReadPermission()) {
            return t.a(ICalendarManager.ErrorCode.NoPermission, (Object) null);
        }
        Uri uri = CalendarContract.Events.CONTENT_URI;
        l.b(uri, "CalendarContract.Events.CONTENT_URI");
        Cursor query = ZeusProviderTransform.query(a(), uri, new String[]{"sync_data1", "dtstart", "dtend", IHostAction.BUNDLE_TITLE, "description", "_id"}, "sync_data1=?", new String[]{str}, (String) null, "com.byted.broadcast.lite");
        if (query != null) {
            try {
                Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(query, Closeable.class, "com.byted.broadcast.lite");
                Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                try {
                    Cursor cursor = (Cursor) ZeusTransformUtils.preCheckCast(closeable, Cursor.class, "com.byted.broadcast.lite");
                    try {
                        if (cursor.moveToNext()) {
                            ICalendarManager.ErrorCode errorCode = ICalendarManager.ErrorCode.Success;
                            ICalendarManager.EventRecord eventRecord = new ICalendarManager.EventRecord();
                            eventRecord.setEventId(cursor.getString(0));
                            long j = 1000;
                            eventRecord.setStartTime(cursor.getLong(1) / j);
                            eventRecord.setEndTime(cursor.getLong(2) / j);
                            eventRecord.setTitle(cursor.getString(3));
                            eventRecord.setDescription(cursor.getString(4));
                            eventRecord.setAlarmMinutes(a(cursor.getLong(5)));
                            a2 = t.a(errorCode, eventRecord);
                        } else {
                            a2 = t.a(ICalendarManager.ErrorCode.NotFound, (Object) null);
                        }
                        kotlin.io.c.a(closeable, th2);
                        return a2;
                    } catch (Throwable th3) {
                        th = th3;
                        Throwable th4 = th;
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            kotlin.io.c.a(closeable, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                com.bytedance.android.live.core.b_.a.a(5, "CalendarManager", "failed to get calendar event, eventId=" + str, th);
                return t.a(ICalendarManager.ErrorCode.Unknown, (Object) null);
            }
        } else {
            return t.a(ICalendarManager.ErrorCode.Unknown, (Object) null);
        }
    }

    public boolean getHasReadPermission() {
        return ContextCompat.checkSelfPermission(this.b, "android.permission.READ_CALENDAR") == 0;
    }

    public boolean getHasWritePermission() {
        return ContextCompat.checkSelfPermission(this.b, "android.permission.WRITE_CALENDAR") == 0;
    }

    public boolean getHasFullPermission() {
        return getHasReadPermission() && getHasWritePermission();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CalendarManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lio/reactivex/Single;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.k.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends m implements Function0<Single<ICalendarManager.ErrorCode>> {
        final /* synthetic */ ICalendarManager.EventParams b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ICalendarManager.EventParams eventParams) {
            super(0);
            this.b = eventParams;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Single<ICalendarManager.ErrorCode> invoke() {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.eg;
            l.b(cVar, "LivePluginProperties.CALENDAR_PERMISSION_DENIED");
            cVar.setValue(false);
            return Single.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new Callable<T>() { // from class: com.bytedance.android.livesdk.k.a.c.1
                @Override // java.util.concurrent.Callable
                public final ICalendarManager.ErrorCode call() {
                    return CalendarManager.this.add(c.this.b);
                }
            }, Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io());
        }
    }

    public Single<ICalendarManager.ErrorCode> requestPermissionAndAdd(ICalendarManager.EventParams event, ICalendarManager.IPermissionHandler handler) {
        Single<ICalendarManager.ErrorCode> flatMap;
        ICalendarManager.IPermissionHandler iPermissionHandler = (ICalendarManager.IPermissionHandler) ZeusTransformUtils.wrapperContextForParams(handler, ICalendarManager.IPermissionHandler.class, "com.byted.broadcast.lite");
        l.d(event, "event");
        l.d(iPermissionHandler, "handler");
        Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(new c(event), Function0.class, "com.byted.broadcast.lite");
        if (getHasFullPermission()) {
            Object invoke = function0.invoke();
            l.b(invoke, "proceed()");
            return (Single) ZeusTransformUtils.preCheckCast(invoke, Single.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.eg;
        l.b(cVar, "LivePluginProperties.CALENDAR_PERMISSION_DENIED");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.CAL…R_PERMISSION_DENIED.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            flatMap = Single.error((Throwable) ZeusTransformUtils.preCheckCast(new Exception("user had denied calendar permission before"), Throwable.class, "com.byted.broadcast.lite"));
        } else {
            flatMap = iPermissionHandler.requestCalendarPermission().onErrorReturnItem(new int[]{-1}).observeOn(AndroidSchedulers.mainThread()).flatMap((Function) ZeusTransformUtils.preCheckCast(new b(function0), Function.class, "com.byted.broadcast.lite"));
        }
        l.b(flatMap, "if (LivePluginProperties…          }\n            }");
        return flatMap;
    }

    private final boolean a(ICalendarManager.EventParams eventParams) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(eventParams.getEventId(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(eventParams.getTitle(), CharSequence.class, "com.byted.broadcast.lite");
        return !(charSequence2 == null || charSequence2.length() == 0) && eventParams.getStartTime() > 0 && eventParams.getEndTime() > 0 && eventParams.getStartTime() <= eventParams.getEndTime();
    }

    private final long b() {
        Uri uri = CalendarContract.Calendars.CONTENT_URI;
        l.b(uri, "CalendarContract.Calendars.CONTENT_URI");
        Cursor query = ZeusProviderTransform.query(a(), uri, new String[]{"_id", "account_type"}, (String) null, (String[]) null, (String) null, "com.byted.broadcast.lite");
        if (query == null) {
            return 0L;
        }
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(query, Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        try {
            Cursor cursor = (Cursor) ZeusTransformUtils.preCheckCast(closeable, Cursor.class, "com.byted.broadcast.lite");
            while (cursor.moveToNext()) {
                long j = cursor.getLong(0);
                if (j.a(c, cursor.getString(1))) {
                    kotlin.io.c.a(closeable, th);
                    return j;
                }
            }
            ab abVar = ab.a;
            kotlin.io.c.a(closeable, th);
            return 0L;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                kotlin.io.c.a(closeable, th2);
                throw th3;
            }
        }
    }

    private final boolean a(String str) {
        Cursor query = ZeusProviderTransform.query(a(), CalendarContract.Events.CONTENT_URI, new String[0], "sync_data1=?", new String[]{str}, (String) null, "com.byted.broadcast.lite");
        if (query == null) {
            return false;
        }
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(query, Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        try {
            boolean z = ((Cursor) ZeusTransformUtils.preCheckCast(closeable, Cursor.class, "com.byted.broadcast.lite")).getCount() > 0;
            kotlin.io.c.a(closeable, th);
            return z;
        } finally {
        }
    }

    private final Integer a(long j) {
        Uri uri = CalendarContract.Reminders.CONTENT_URI;
        l.b(uri, "CalendarContract.Reminders.CONTENT_URI");
        Cursor query = ZeusProviderTransform.query(a(), uri, new String[]{"minutes"}, "event_id=?", new String[]{String.valueOf(j)}, (String) null, "com.byted.broadcast.lite");
        if (query != null) {
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(query, Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
            try {
                Cursor cursor = (Cursor) ZeusTransformUtils.preCheckCast(closeable, Cursor.class, "com.byted.broadcast.lite");
                if (cursor.moveToNext()) {
                    Integer valueOf = Integer.valueOf(cursor.getInt(0));
                    kotlin.io.c.a(closeable, th);
                    return valueOf;
                }
                ab abVar = ab.a;
                kotlin.io.c.a(closeable, th);
            } finally {
            }
        }
        return null;
    }

    /* compiled from: CalendarManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lio/reactivex/Single;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "kotlin.jvm.PlatformType", "result", "", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.k.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T, R> implements Function<T, SingleSource<? extends R>> {
        final /* synthetic */ Function0 a;

        b(Function0 function0) {
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Single<ICalendarManager.ErrorCode> apply(int[] iArr) {
            l.d(iArr, "result");
            int length = iArr.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                }
                if (!(iArr[i] == 0)) {
                    break;
                }
                i++;
            }
            if (z) {
                return (Single) ZeusTransformUtils.preCheckCast(this.a.invoke(), Single.class, "com.byted.broadcast.lite");
            }
            com.bytedance.android.live.core.b_.a.c("CalendarManager", "no permission to add calendar event");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_calendar_no_permission, "string", "ttlive_calendar_no_permission"));
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.eg;
            l.b(cVar, "LivePluginProperties.CALENDAR_PERMISSION_DENIED");
            cVar.setValue(true);
            return Single.error((Throwable) ZeusTransformUtils.preCheckCast(new Exception("user denied calendar permission"), Throwable.class, "com.byted.broadcast.lite"));
        }
    }
}
