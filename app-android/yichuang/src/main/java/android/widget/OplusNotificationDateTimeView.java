package android.widget;

import android.R;
import android.app.ActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.RedDatabaseHelper;
import android.os.Handler;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.PluralsMessageFormatter;
import android.view.RemotableViewMethod;
import android.widget.RemoteViews;
import com.oplus.oms.split.common.SplitConstants;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.JulianFields;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RemoteViews.RemoteView
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusNotificationDateTimeView extends TextView {
    private static final ThreadLocal<ReceiverInfo> RECEIVER_INFO = new ThreadLocal<>();
    private static final String TAG = "OplusNotificationDateTimeView";
    private LocalDateTime mSettingLocalDateTime;
    private long mSettingTimeMillis;
    private long mUpdateTimeMillis;

    public OplusNotificationDateTimeView(Context context) {
        super(context);
        this.mUpdateTimeMillis = 0L;
    }

    public OplusNotificationDateTimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mUpdateTimeMillis = 0L;
    }

    public OplusNotificationDateTimeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mUpdateTimeMillis = 0L;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ReceiverInfo ri = RECEIVER_INFO.get();
        if (ri == null) {
            ri = new ReceiverInfo();
            RECEIVER_INFO.set(ri);
        }
        ri.addView(this);
        update();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RECEIVER_INFO.get().removeView(this);
    }

    @RemotableViewMethod
    public void setTime(long timeMillis) {
        long lastTime = this.mSettingTimeMillis;
        this.mSettingTimeMillis = timeMillis;
        this.mSettingLocalDateTime = toLocalDateTime(timeMillis, ZoneId.systemDefault()).withSecond(0);
        if (lastTime != timeMillis) {
            Log.d(TAG, "setTime mSettingTimeMillis " + this.mSettingTimeMillis + ", mSettingLocalDateTime " + this.mSettingLocalDateTime);
        }
        update();
    }

    @Override // android.view.View
    @RemotableViewMethod
    public void setVisibility(int visibility) {
        boolean gotVisible = visibility != 8 && getVisibility() == 8;
        super.setVisibility(visibility);
        if (gotVisible) {
            update();
        }
    }

    public void update() {
        String result;
        if (this.mSettingLocalDateTime == null || getVisibility() == 8) {
            return;
        }
        long nowTimeMillis = System.currentTimeMillis();
        long duration = Math.abs(nowTimeMillis - this.mSettingTimeMillis);
        boolean past = nowTimeMillis >= this.mSettingTimeMillis;
        if (past) {
            result = getTimeStringForPast(duration, nowTimeMillis);
        } else {
            result = getTimeStringForFuture(nowTimeMillis, duration);
        }
        if (!TextUtils.isEmpty(result)) {
            maybeSetText(result);
        }
    }

    private String getTimeStringForPast(long duration, long nowTimeMillis) {
        long settingTimeMillis = this.mSettingTimeMillis;
        LocalDateTime settingTime = this.mSettingLocalDateTime;
        LocalDateTime nowTime = toLocalDateTime(nowTimeMillis, ZoneId.systemDefault());
        LocalDateTime localStartOfDay = LocalDateTime.of(settingTime.toLocalDate(), LocalTime.MIDNIGHT);
        LocalDateTime localTomorrowStartOfDay = localStartOfDay.plusDays(1L);
        LocalDateTime localAfterTomorrowStartOfDay = localTomorrowStartOfDay.plusDays(1L);
        boolean inSameDay = nowTime.isBefore(localTomorrowStartOfDay) && nowTime.isAfter(localStartOfDay);
        if (inSameDay && duration < 60000) {
            updateTimeForMinute(duration, settingTimeMillis);
            String result = getContext().getString(201589338);
            return result;
        }
        if (inSameDay && duration < SplitConstants.ONE_HOUR) {
            updateTimeForMinute(duration, settingTimeMillis);
            Map<String, Object> arguments = new HashMap<>();
            int count = (int) (duration / 60000);
            arguments.put(RedDatabaseHelper.COLUMN_ID, Integer.valueOf(count));
            String result2 = PluralsMessageFormatter.format(getContext().getResources(), arguments, R.string.granularity_label_character);
            return result2;
        }
        if (inSameDay && nowTime.isBefore(localTomorrowStartOfDay)) {
            updateTimeForMinute(duration, settingTimeMillis);
            String result3 = DateUtils.formatDateTime(getContext(), settingTimeMillis, 1);
            return result3;
        }
        if (!inSameDay && nowTime.isBefore(localAfterTomorrowStartOfDay)) {
            updateTimeForHour(duration, settingTimeMillis);
            String result4 = getContext().getString(201589339);
            return result4;
        }
        updateTimeNever();
        String result5 = new SimpleDateFormat("yyyy/MM/dd").format(new Date(settingTimeMillis));
        return result5;
    }

    private String getTimeStringForFuture(long now, long duration) {
        String result;
        int count = 0;
        long millisIncrease = 60000;
        if (duration < 60000) {
            this.mUpdateTimeMillis = this.mSettingTimeMillis + 60000 + 1;
            result = getContext().getResources().getString(R.string.relationTypeFather);
        } else if (duration < SplitConstants.ONE_HOUR) {
            count = (int) (duration / 60000);
            result = getContext().getResources().getString(R.string.granularity_label_word, Integer.valueOf(count));
            millisIncrease = 60000;
        } else if (duration < 86400000) {
            count = (int) (duration / SplitConstants.ONE_HOUR);
            result = getContext().getResources().getString(R.string.grant_permissions_header_text, Integer.valueOf(count));
            millisIncrease = SplitConstants.ONE_HOUR;
        } else if (duration >= 31449600000L) {
            count = (int) (duration / 31449600000L);
            result = getContext().getResources().getString(R.string.harmful_app_warning_title, Integer.valueOf(count));
            millisIncrease = 31449600000L;
        } else {
            LocalDateTime localDateTime = this.mSettingLocalDateTime;
            ZoneId zoneId = ZoneId.systemDefault();
            LocalDateTime localNow = toLocalDateTime(now, zoneId);
            count = Math.max(Math.abs(dayDistance(localDateTime, localNow)), 1);
            result = getContext().getResources().getString(R.string.gpsVerifNo, Integer.valueOf(count));
            if (count != 1) {
                this.mUpdateTimeMillis = computeNextMidnight(localNow, zoneId);
                millisIncrease = -1;
            } else {
                millisIncrease = 86400000;
            }
        }
        if (millisIncrease != -1) {
            this.mUpdateTimeMillis = (this.mSettingTimeMillis - (count * millisIncrease)) + 1;
        }
        return result;
    }

    private void updateTimeForMinute(long duration, long settingTimeMillis) {
        long count = duration / 60000;
        this.mUpdateTimeMillis = (60000 * count) + settingTimeMillis + 1;
    }

    private void updateTimeForHour(long duration, long settingTimeMillis) {
        long count = duration / SplitConstants.ONE_HOUR;
        this.mUpdateTimeMillis = ((count + 1) * SplitConstants.ONE_HOUR) + settingTimeMillis + 1;
    }

    private void updateTimeNever() {
        this.mUpdateTimeMillis = Long.MAX_VALUE;
    }

    private void maybeSetText(String text) {
        if (TextUtils.equals(getText(), text)) {
            return;
        }
        setText(text);
    }

    private LocalDateTime toLocalDateTime(long timeMillis, ZoneId zoneId) {
        Instant instant = Instant.ofEpochMilli(timeMillis);
        return LocalDateTime.ofInstant(instant, zoneId);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        update();
    }

    private boolean isChinese(Context context) {
        String region = context.getResources().getConfiguration().locale.toString();
        return region != null && (region.contains("zh_CN") || region.contains("zh_TW") || region.contains("zh_HK"));
    }

    private static int dayDistance(LocalDateTime start, LocalDateTime end) {
        return (int) (end.getLong(JulianFields.JULIAN_DAY) - start.getLong(JulianFields.JULIAN_DAY));
    }

    private static long computeNextMidnight(LocalDateTime time, ZoneId zoneId) {
        LocalDate tomorrow = time.toLocalDate().plusDays(1L);
        LocalDateTime nextMidnight = LocalDateTime.of(tomorrow, LocalTime.MIDNIGHT);
        return toEpochMillis(nextMidnight, zoneId);
    }

    private static long toEpochMillis(LocalDateTime time, ZoneId zoneId) {
        Instant instant = time.toInstant(zoneId.getRules().getOffset(time));
        return instant.toEpochMilli();
    }

    public static void setReceiverHandler(Handler handler) {
        ReceiverInfo ri = RECEIVER_INFO.get();
        if (ri == null) {
            ri = new ReceiverInfo();
            RECEIVER_INFO.set(ri);
        }
        ri.setHandler(handler);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class ReceiverInfo {
        private final ArrayList<OplusNotificationDateTimeView> mAttachedViews;
        private Handler mHandler;
        private final BroadcastReceiver mReceiver;

        private ReceiverInfo() {
            this.mAttachedViews = new ArrayList<>();
            this.mReceiver = new BroadcastReceiver() { // from class: android.widget.OplusNotificationDateTimeView.ReceiverInfo.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    if ("android.intent.action.TIME_TICK".equals(action) && System.currentTimeMillis() < ReceiverInfo.this.getSoonestUpdateTime()) {
                        return;
                    }
                    ReceiverInfo.this.updateAll();
                }
            };
            this.mHandler = new Handler();
        }

        public void addView(OplusNotificationDateTimeView v) {
            synchronized (this.mAttachedViews) {
                boolean register = this.mAttachedViews.isEmpty();
                this.mAttachedViews.add(v);
                if (register) {
                    register(getApplicationContextIfAvailable(v.getContext()));
                }
            }
        }

        public void removeView(OplusNotificationDateTimeView v) {
            synchronized (this.mAttachedViews) {
                boolean removed = this.mAttachedViews.remove(v);
                if (removed && this.mAttachedViews.isEmpty()) {
                    unregister(getApplicationContextIfAvailable(v.getContext()));
                }
            }
        }

        void updateAll() {
            synchronized (this.mAttachedViews) {
                int count = this.mAttachedViews.size();
                for (int i = 0; i < count; i++) {
                    final OplusNotificationDateTimeView view = this.mAttachedViews.get(i);
                    view.post(new Runnable() { // from class: android.widget.OplusNotificationDateTimeView$ReceiverInfo$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            OplusNotificationDateTimeView.this.update();
                        }
                    });
                }
            }
        }

        long getSoonestUpdateTime() {
            long result = Long.MAX_VALUE;
            synchronized (this.mAttachedViews) {
                int count = this.mAttachedViews.size();
                for (int i = 0; i < count; i++) {
                    long time = this.mAttachedViews.get(i).mUpdateTimeMillis;
                    if (time < result) {
                        result = time;
                    }
                }
            }
            return result;
        }

        static final Context getApplicationContextIfAvailable(Context context) {
            Context ac = context.getApplicationContext();
            return ac != null ? ac : ActivityThread.currentApplication().getApplicationContext();
        }

        void register(Context context) {
            IntentFilter filter = new IntentFilter();
            filter.addAction("android.intent.action.TIME_TICK");
            filter.addAction("android.intent.action.TIME_SET");
            filter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            filter.addAction("android.intent.action.TIMEZONE_CHANGED");
            context.registerReceiver(this.mReceiver, filter, null, this.mHandler);
        }

        void unregister(Context context) {
            context.unregisterReceiver(this.mReceiver);
        }

        public void setHandler(Handler handler) {
            this.mHandler = handler;
            synchronized (this.mAttachedViews) {
                if (!this.mAttachedViews.isEmpty()) {
                    unregister(this.mAttachedViews.get(0).getContext());
                    register(this.mAttachedViews.get(0).getContext());
                }
            }
        }
    }
}
