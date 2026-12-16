package com.bytedance.android.live.base.api;

import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IEventListenerWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.IEventListener";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class TypeEvent {
        public static final int TYPE_ACTIVITY_FINISH_BY_BACKGROUND_AND_SCREEN = 1000;
    }

    void onEvent(EventWrapper eventWrapper);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class EventWrapper {
        public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.IEventListener$Event";
        public static final String KEY_ENTER_FROM_TOB = "enter_from_tob";
        public static final String KEY_OPEN_ROOM_ID = "open_room_id";
        public static final String KEY_SEC_ROOM_ID = "sec_room_id";
        public static final int TYPE_COMMENT = 4;
        public static final int TYPE_ENTER = 1;
        public static final int TYPE_EXIT = 2;
        public static final int TYPE_FOLLOW = 3;
        public static final int TYPE_LIVE_CHANNEL_ITEM_DURATION = 8;
        public static final int TYPE_ORDER = 5;
        public static final int TYPE_ORDER_PAYMENT_SUCCESS = 7;
        public static final int TYPE_ORDER_PAYMENT_SUCCESS_PAGE_SHOW = 6;
        public static final int TYPE_UNKNOWN = 0;
        private HashMap<String, String> extra;
        private Object mBase;
        private long time;
        private int type;

        public EventWrapper(int i, long j) {
            this.type = 0;
            this.time = 0L;
            this.extra = new HashMap<>();
            this.type = i;
            this.time = j;
        }

        public EventWrapper(Object obj) {
            this.type = 0;
            this.time = 0L;
            this.extra = new HashMap<>();
            this.mBase = obj;
        }

        public Object convertToBase() {
            Object obj = this.mBase;
            if (obj != null) {
                return obj;
            }
            try {
                obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
                WrapperUtils.setField(obj, "type", Integer.valueOf(this.type));
                WrapperUtils.setField(obj, "time", Long.valueOf(this.time));
                WrapperUtils.setField(obj, "extra", this.extra);
                return obj;
            } catch (Reflector.ReflectedException e) {
                e.printStackTrace();
                return obj;
            }
        }

        public int getType() {
            Object obj = this.mBase;
            return obj == null ? this.type : ((Integer) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "type", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        }

        public long getTime() {
            Object obj = this.mBase;
            return obj == null ? this.time : ((Long) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "time", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
        }

        public HashMap<String, String> getExtra() {
            Object obj = this.mBase;
            return obj == null ? this.extra : (HashMap) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "extra"), HashMap.class, "com.byted.broadcast.lite");
        }

        public void setType(int i) {
            Object obj = this.mBase;
            if (obj == null) {
                this.type = i;
            } else {
                WrapperUtils.setField(obj, "type", Integer.valueOf(i));
            }
        }

        public void setTime(long j) {
            Object obj = this.mBase;
            if (obj == null) {
                this.time = j;
            } else {
                WrapperUtils.setField(obj, "time", Long.valueOf(j));
            }
        }

        public void setExtra(HashMap<String, String> hashMap) {
            Object obj = this.mBase;
            if (obj == null) {
                this.extra.putAll(hashMap);
            } else {
                WrapperUtils.setField(obj, "extra", hashMap);
            }
        }
    }
}
