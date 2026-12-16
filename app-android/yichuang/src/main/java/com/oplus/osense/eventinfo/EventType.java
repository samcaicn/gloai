package com.oplus.osense.eventinfo;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class EventType {
    public static final ArrayList<Integer> ALLOWEVENTTYPELIST = new ArrayList<Integer>() { // from class: com.oplus.osense.eventinfo.EventType.1
        {
            add(101);
            add(102);
            add(103);
            add(104);
            add(105);
            add(106);
            add(107);
            add(108);
            add(109);
            add(110);
            add(111);
            add(112);
            add(113);
        }
    };
    public static final int EVENT_RES_PRESSURE_CPU = 103;
    public static final int EVENT_RES_PRESSURE_CPU_ALL = 105;
    public static final int EVENT_RES_PRESSURE_INSTANT_CPU_LOAD = 113;
    public static final int EVENT_RES_PRESSURE_IO = 104;
    public static final int EVENT_RES_PRESSURE_IO_LEVEL = 112;
    public static final int EVENT_RES_PRESSURE_MEM = 102;
    public static final int EVENT_RES_PRESSURE_MEM_LEVEL = 111;
    public static final int EVENT_RES_PRESSURE_THERMAL = 108;
    public static final int EVENT_RES_PRESSURE_THERMAL_LEVEL = 110;
    public static final int EVENT_RES_TERMINATE = 106;
    public static final int EVENT_RES_TERMINATE_OBSERVER = 107;
    public static final int EVENT_SCENE_OFFSET = 100;
    public static final int EVENT_SCENE_STATE = 101;
    public static final int EVENT_TOP_APP_SCENE = 109;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class State {
        public static final int ENTER = 0;
        public static final int EXIT = 1;
        public static final int UPDATE = 2;

        public State() {
        }
    }
}
