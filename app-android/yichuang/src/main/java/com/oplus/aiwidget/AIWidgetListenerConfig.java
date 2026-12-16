package com.oplus.aiwidget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class AIWidgetListenerConfig implements Parcelable {
    public static final Parcelable.Creator<AIWidgetListenerConfig> CREATOR = new Parcelable.Creator<AIWidgetListenerConfig>() { // from class: com.oplus.aiwidget.AIWidgetListenerConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIWidgetListenerConfig createFromParcel(Parcel in) {
            return new AIWidgetListenerConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIWidgetListenerConfig[] newArray(int size) {
            return new AIWidgetListenerConfig[size];
        }
    };
    public static final int MONITOR_TYPE_ACTIVITY = 2;
    public static final int MONITOR_TYPE_APP = 1;
    public static final int MONITOR_TYPE_APP_AND_ACTIVITY = 3;
    public static final int STARTUP_TYPE_BIND_SERVICE = 2;
    public static final int STARTUP_TYPE_START_ACTIVITY = 3;
    public static final int STARTUP_TYPE_START_SERVICE = 1;
    public static final int WIDGET_TYPE_APP_MONITOR = 100;
    public static final int WIDGET_TYPE_VIEW_TOUCHEVENT = 200;
    public static final int WIDGET_TYPE_WINDOW_SHARE = 300;
    public List<String> actions;
    public String componentName;
    public List<MonitorConfig> configs;
    public int monitorType;
    public String pkgName;
    public int startupType;
    public int widgetType;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class MonitorConfig implements Parcelable {
        public static final Parcelable.Creator<MonitorConfig> CREATOR = new Parcelable.Creator<MonitorConfig>() { // from class: com.oplus.aiwidget.AIWidgetListenerConfig.MonitorConfig.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MonitorConfig createFromParcel(Parcel in) {
                return new MonitorConfig(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MonitorConfig[] newArray(int size) {
                return new MonitorConfig[size];
            }
        };
        public String keyWord;
        public List<String> monitorActivities;
        public String monitorPkgName;

        public MonitorConfig(String monitorPkgName, List<String> monitorActivities, String keyWord) {
            this.monitorPkgName = monitorPkgName;
            this.monitorActivities = monitorActivities;
            this.keyWord = keyWord;
        }

        protected MonitorConfig(Parcel in) {
            this.monitorPkgName = in.readString();
            this.monitorActivities = new ArrayList();
            in.readList(this.monitorActivities, String.class.getClassLoader(), String.class);
            this.keyWord = in.readString();
        }

        public void addMonitorActivity(String activity) {
            if (this.monitorActivities == null) {
                this.monitorActivities = new ArrayList();
            }
            this.monitorActivities.add(activity);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.monitorPkgName);
            dest.writeList(this.monitorActivities);
            dest.writeString(this.keyWord);
        }
    }

    public AIWidgetListenerConfig() {
    }

    protected AIWidgetListenerConfig(Parcel in) {
        this.pkgName = in.readString();
        this.componentName = in.readString();
        this.widgetType = in.readInt();
        this.startupType = in.readInt();
        this.monitorType = in.readInt();
        in.readList(this.actions, String.class.getClassLoader(), String.class);
        in.readList(this.configs, MonitorConfig.class.getClassLoader(), MonitorConfig.class);
    }

    public void setPkgName(String pkgName) {
        this.pkgName = pkgName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public void setWidgetType(int widgetType) {
        this.widgetType = widgetType;
    }

    public void setStartupType(int startupType) {
        this.startupType = startupType;
    }

    public void setMonitorType(int monitorType) {
        this.monitorType = monitorType;
    }

    public void setActions(List<String> actions) {
        this.actions = actions;
    }

    public void addMonitorConfig(MonitorConfig config) {
        if (this.configs == null) {
            this.configs = new ArrayList();
        }
        this.configs.add(config);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.pkgName);
        dest.writeString(this.componentName);
        dest.writeInt(this.widgetType);
        dest.writeInt(this.startupType);
        dest.writeInt(this.monitorType);
        dest.writeList(this.actions);
        dest.writeList(this.configs);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
