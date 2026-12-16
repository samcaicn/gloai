package com.bytedance.android.live.base.api.outer.data;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoomInfoWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.data.RoomInfo";
    private CityWrapper city;
    private String count;
    private String cover;
    private HashMap<Integer, String> extraCover;
    private Object mBase;
    private String openRoomId;
    private long orientation;
    private AnchorInfoWrapper owner;
    private String requestId;
    private long status;
    private String title;
    private String trackExtra;

    public RoomInfoWrapper(String str, String str2, String str3, String str4, long j, CityWrapper cityWrapper, long j2, AnchorInfoWrapper anchorInfoWrapper, String str5, String str6, HashMap<Integer, String> hashMap) {
        this.orientation = 0L;
        this.openRoomId = str;
        this.title = str2;
        this.cover = str3;
        this.count = str4;
        this.orientation = j;
        this.city = cityWrapper;
        this.status = j2;
        this.owner = anchorInfoWrapper;
        this.requestId = str5;
        this.trackExtra = str6;
        this.extraCover = hashMap;
    }

    public RoomInfoWrapper(Object obj) {
        this.orientation = 0L;
        this.mBase = obj;
    }

    public Object convertToBase() {
        Object obj = this.mBase;
        if (obj == null) {
            try {
                obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
                WrapperUtils.setField(obj, "openRoomId", this.openRoomId);
                WrapperUtils.setField(obj, "title", this.title);
                WrapperUtils.setField(obj, "cover", this.cover);
                WrapperUtils.setField(obj, "count", this.count);
                WrapperUtils.setField(obj, "orientation", Long.valueOf(this.orientation));
                CityWrapper cityWrapper = this.city;
                if (cityWrapper != null) {
                    WrapperUtils.setField(obj, "city", cityWrapper.convertToBase());
                }
                WrapperUtils.setField(obj, NotificationCompat.CATEGORY_STATUS, Long.valueOf(this.status));
                AnchorInfoWrapper anchorInfoWrapper = this.owner;
                if (anchorInfoWrapper != null) {
                    WrapperUtils.setField(obj, "owner", anchorInfoWrapper.convertToBase());
                }
                WrapperUtils.setField(obj, "requestId", this.requestId);
                WrapperUtils.setField(obj, "trackExtra", this.trackExtra);
                WrapperUtils.setField(obj, "extraCover", this.extraCover);
            } catch (Reflector.ReflectedException e) {
                e.printStackTrace();
            }
        }
        return obj;
    }

    public String getOpenRoomId() {
        Object obj = this.mBase;
        return obj == null ? this.openRoomId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "openRoomId"), String.class, "com.byted.broadcast.lite");
    }

    public String getTitle() {
        Object obj = this.mBase;
        return obj == null ? this.title : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "title"), String.class, "com.byted.broadcast.lite");
    }

    public String getCover() {
        Object obj = this.mBase;
        return obj == null ? this.cover : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "cover"), String.class, "com.byted.broadcast.lite");
    }

    public String getCount() {
        Object obj = this.mBase;
        return obj == null ? this.count : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "count"), String.class, "com.byted.broadcast.lite");
    }

    public long getOrientation() {
        Object obj = this.mBase;
        return obj == null ? this.orientation : ((Long) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "orientation", 0L), Long.class, "com.byted.broadcast.lite")).longValue();
    }

    public CityWrapper getCity() {
        Object obj = this.mBase;
        return obj == null ? this.city : (CityWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "city"), CityWrapper.class, "com.byted.broadcast.lite");
    }

    public long getStatus() {
        Object obj = this.mBase;
        return obj == null ? this.status : ((Long) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, NotificationCompat.CATEGORY_STATUS, 0L), Long.class, "com.byted.broadcast.lite")).longValue();
    }

    public AnchorInfoWrapper getOwner() {
        Object obj = this.mBase;
        return obj == null ? this.owner : (AnchorInfoWrapper) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "owner"), AnchorInfoWrapper.class, "com.byted.broadcast.lite");
    }

    public String getRequestId() {
        Object obj = this.mBase;
        return obj == null ? this.requestId : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "requestId"), String.class, "com.byted.broadcast.lite");
    }

    public String getTrackExtra() {
        Object obj = this.mBase;
        return obj == null ? this.trackExtra : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "trackExtra"), String.class, "com.byted.broadcast.lite");
    }

    public HashMap<Integer, String> getExtraCover() {
        Object obj = this.mBase;
        return obj == null ? this.extraCover : (HashMap) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "extraCover"), HashMap.class, "com.byted.broadcast.lite");
    }

    public void setOpenRoomId(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.openRoomId = str;
        } else {
            WrapperUtils.setField(obj, "openRoomId", str);
        }
    }

    public void setTitle(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.title = str;
        } else {
            WrapperUtils.setField(obj, "title", str);
        }
    }

    public void setCover(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.cover = str;
        } else {
            WrapperUtils.setField(obj, "cover", str);
        }
    }

    public void setCount(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.count = str;
        } else {
            WrapperUtils.setField(obj, "count", str);
        }
    }

    public void setOrientation(long j) {
        Object obj = this.mBase;
        if (obj == null) {
            this.orientation = j;
        } else {
            WrapperUtils.setField(obj, "orientation", Long.valueOf(j));
        }
    }

    public void setCity(CityWrapper cityWrapper) {
        Object obj = this.mBase;
        if (obj == null) {
            this.city = cityWrapper;
        } else {
            WrapperUtils.setField(obj, "city", cityWrapper);
        }
    }

    public void setStatus(long j) {
        Object obj = this.mBase;
        if (obj == null) {
            this.status = j;
        } else {
            WrapperUtils.setField(obj, NotificationCompat.CATEGORY_STATUS, Long.valueOf(j));
        }
    }

    public void setOwner(AnchorInfoWrapper anchorInfoWrapper) {
        Object obj = this.mBase;
        if (obj == null) {
            this.owner = anchorInfoWrapper;
        } else {
            WrapperUtils.setField(obj, "owner", anchorInfoWrapper);
        }
    }

    public void setRequestId(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.requestId = str;
        } else {
            WrapperUtils.setField(obj, "requestId", str);
        }
    }

    public void setTrackExtra(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.trackExtra = str;
        } else {
            WrapperUtils.setField(obj, "trackExtra", str);
        }
    }

    public void setExtraCover(HashMap<Integer, String> hashMap) {
        Object obj = this.mBase;
        if (obj == null) {
            this.extraCover = hashMap;
        } else {
            WrapperUtils.setField(obj, "extraCover", hashMap);
        }
    }
}
