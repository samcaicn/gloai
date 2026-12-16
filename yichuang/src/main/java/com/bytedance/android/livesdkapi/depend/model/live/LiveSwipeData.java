package com.bytedance.android.livesdkapi.depend.model.live;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveSwipeData {
    String logPb;
    Room room;

    public LiveSwipeData(Room room, String str) {
        this.room = room;
        this.logPb = str;
    }

    public Room getRoom() {
        return this.room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public String getLogPb() {
        return this.logPb;
    }

    public void setLogPb(String str) {
        this.logPb = str;
    }
}
