package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioArrearageCfgInfo implements Parcelable {
    public static final Parcelable.Creator<RadioArrearageCfgInfo> CREATOR = new Parcelable.Creator<RadioArrearageCfgInfo>() { // from class: com.oplus.telephony.RadioArrearageCfgInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioArrearageCfgInfo createFromParcel(Parcel in) {
            return new RadioArrearageCfgInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioArrearageCfgInfo[] newArray(int size) {
            return new RadioArrearageCfgInfo[size];
        }
    };
    private boolean enable;
    private int enter_judge_inactive_mode;
    private int enter_judge_screen;
    private int exit_judge_inactive_mode;
    private int exit_judge_screen;
    private int long_limit_timer;
    private int ls_duration_level;
    private int ls_limit_timer_1;
    private int ls_limit_timer_2;
    private int ls_limit_timer_3;
    private int ls_repeat_unit;
    private int ls_watch_timer;
    private int oos_duration_level_1;
    private int oos_duration_level_2;
    private int oos_duration_level_3;
    private int oos_duration_level_4;
    private int oos_duration_level_5;
    private int option;
    private int repeat_unit;
    private int short_limit_timer_1;
    private int short_limit_timer_2;
    private int short_limit_timer_3;
    private int watch_timer;

    public RadioArrearageCfgInfo(int option) {
        this.option = option;
    }

    public boolean getSbpEnable() {
        return this.enable;
    }

    public int getOption() {
        return this.option;
    }

    public void setOption(int option) {
        this.option = option;
    }

    public void setSbpEnable(boolean enable) {
        this.enable = enable;
    }

    public void setArrearageCfg(int oos_duration_level_1, int oos_duration_level_2, int oos_duration_level_3, int oos_duration_level_4, int oos_duration_level_5, int short_limit_timer_1, int short_limit_timer_2, int short_limit_timer_3, int watch_timer, int repeat_unit, int long_limit_timer, int enter_judge_screen, int exit_judge_screen, int enter_judge_inactive_mode, int exit_judge_inactive_mode) {
        this.oos_duration_level_1 = oos_duration_level_1;
        this.oos_duration_level_2 = oos_duration_level_2;
        this.oos_duration_level_3 = oos_duration_level_3;
        this.oos_duration_level_4 = oos_duration_level_4;
        this.oos_duration_level_5 = oos_duration_level_5;
        this.short_limit_timer_1 = short_limit_timer_1;
        this.short_limit_timer_2 = short_limit_timer_2;
        this.short_limit_timer_3 = short_limit_timer_3;
        this.watch_timer = watch_timer;
        this.repeat_unit = repeat_unit;
        this.long_limit_timer = long_limit_timer;
        this.enter_judge_screen = enter_judge_screen;
        this.exit_judge_screen = exit_judge_screen;
        this.enter_judge_inactive_mode = enter_judge_inactive_mode;
        this.exit_judge_inactive_mode = exit_judge_inactive_mode;
    }

    public void setLimitedServiceCfg(int ls_limit_timer_1, int ls_limit_timer_2, int ls_limit_timer_3, int ls_watch_timer, int ls_repeat_unit, int ls_duration_level) {
        this.ls_limit_timer_1 = ls_limit_timer_1;
        this.ls_limit_timer_2 = ls_limit_timer_2;
        this.ls_limit_timer_3 = ls_limit_timer_3;
        this.ls_watch_timer = ls_watch_timer;
        this.ls_repeat_unit = ls_repeat_unit;
        this.ls_duration_level = ls_duration_level;
    }

    public int getOosLv1() {
        return this.oos_duration_level_1;
    }

    public int getOosLv2() {
        return this.oos_duration_level_2;
    }

    public int getOosLv3() {
        return this.oos_duration_level_3;
    }

    public int getOosLv4() {
        return this.oos_duration_level_4;
    }

    public int getOosLv5() {
        return this.oos_duration_level_5;
    }

    public int getShortTimerLv1() {
        return this.short_limit_timer_1;
    }

    public int getShortTimerLv2() {
        return this.short_limit_timer_2;
    }

    public int getShortTimerLv3() {
        return this.short_limit_timer_3;
    }

    public int getWatchTimer() {
        return this.watch_timer;
    }

    public int getRepeatUnit() {
        return this.repeat_unit;
    }

    public int getLongTimer() {
        return this.long_limit_timer;
    }

    public int getEnterScreen() {
        return this.enter_judge_screen;
    }

    public int getExitScreen() {
        return this.exit_judge_screen;
    }

    public int getEnterInactiveMode() {
        return this.enter_judge_inactive_mode;
    }

    public int getExitInactiveMode() {
        return this.exit_judge_inactive_mode;
    }

    public int getLsTimerLv1() {
        return this.ls_limit_timer_1;
    }

    public int getLsTimerLv2() {
        return this.ls_limit_timer_2;
    }

    public int getLsTimerLv3() {
        return this.ls_limit_timer_3;
    }

    public int getLsWacthTimer() {
        return this.ls_watch_timer;
    }

    public int getLsRepeatUnit() {
        return this.ls_repeat_unit;
    }

    public int getLsDurLv() {
        return this.ls_duration_level;
    }

    public RadioArrearageCfgInfo(Parcel in) {
        this.option = in.readInt();
        this.enable = in.readBoolean();
        this.oos_duration_level_1 = in.readInt();
        this.oos_duration_level_2 = in.readInt();
        this.oos_duration_level_3 = in.readInt();
        this.oos_duration_level_4 = in.readInt();
        this.oos_duration_level_5 = in.readInt();
        this.short_limit_timer_1 = in.readInt();
        this.short_limit_timer_2 = in.readInt();
        this.short_limit_timer_3 = in.readInt();
        this.watch_timer = in.readInt();
        this.repeat_unit = in.readInt();
        this.long_limit_timer = in.readInt();
        this.enter_judge_screen = in.readInt();
        this.exit_judge_screen = in.readInt();
        this.enter_judge_inactive_mode = in.readInt();
        this.exit_judge_inactive_mode = in.readInt();
        this.ls_limit_timer_1 = in.readInt();
        this.ls_limit_timer_2 = in.readInt();
        this.ls_limit_timer_3 = in.readInt();
        this.ls_watch_timer = in.readInt();
        this.ls_repeat_unit = in.readInt();
        this.ls_duration_level = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.option);
        parcel.writeBoolean(this.enable);
        parcel.writeInt(this.oos_duration_level_1);
        parcel.writeInt(this.oos_duration_level_2);
        parcel.writeInt(this.oos_duration_level_3);
        parcel.writeInt(this.oos_duration_level_4);
        parcel.writeInt(this.oos_duration_level_5);
        parcel.writeInt(this.short_limit_timer_1);
        parcel.writeInt(this.short_limit_timer_2);
        parcel.writeInt(this.short_limit_timer_3);
        parcel.writeInt(this.watch_timer);
        parcel.writeInt(this.repeat_unit);
        parcel.writeInt(this.long_limit_timer);
        parcel.writeInt(this.enter_judge_screen);
        parcel.writeInt(this.exit_judge_screen);
        parcel.writeInt(this.enter_judge_inactive_mode);
        parcel.writeInt(this.exit_judge_inactive_mode);
        parcel.writeInt(this.ls_limit_timer_1);
        parcel.writeInt(this.ls_limit_timer_2);
        parcel.writeInt(this.ls_limit_timer_3);
        parcel.writeInt(this.ls_watch_timer);
        parcel.writeInt(this.ls_repeat_unit);
        parcel.writeInt(this.ls_duration_level);
    }

    public String toString() {
        return "option = " + this.option + "enable = " + this.enable + "oos_duration_level_1 = " + this.oos_duration_level_1 + "oos_duration_level_2 = " + this.oos_duration_level_2 + "oos_duration_level_3 = " + this.oos_duration_level_3 + "oos_duration_level_4 = " + this.oos_duration_level_4 + "oos_duration_level_5 = " + this.oos_duration_level_5 + "short_limit_timer_1 = " + this.short_limit_timer_1 + "short_limit_timer_2 = " + this.short_limit_timer_2 + "short_limit_timer_3 = " + this.short_limit_timer_3 + "watch_timer = " + this.watch_timer + "repeat_unit = " + this.repeat_unit + "long_limit_timer = " + this.long_limit_timer + "enter_judge_screen = " + this.enter_judge_screen + "exit_judge_screen = " + this.exit_judge_screen + "enter_judge_inactive_mode = " + this.enter_judge_inactive_mode + "exit_judge_inactive_mode = " + this.exit_judge_inactive_mode + "ls_limit_timer_1 = " + this.ls_limit_timer_1 + "ls_limit_timer_2 = " + this.ls_limit_timer_2 + "ls_limit_timer_3 = " + this.ls_limit_timer_3 + "ls_watch_timer = " + this.ls_watch_timer + "ls_repeat_unit = " + this.ls_repeat_unit + "ls_duration_level = " + this.ls_duration_level;
    }
}
