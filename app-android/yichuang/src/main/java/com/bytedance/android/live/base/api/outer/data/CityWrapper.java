package com.bytedance.android.live.base.api.outer.data;

import com.bytedance.android.live.base.api.utils.Reflector;
import com.bytedance.android.live.base.api.utils.WrapperUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CityWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.outer.data.City";
    private String cityName;
    private Object mBase;

    public CityWrapper(String str) {
        this.cityName = str;
    }

    public CityWrapper(Object obj) {
        this.mBase = obj;
    }

    public Object convertToBase() {
        Object obj = this.mBase;
        if (obj != null) {
            return obj;
        }
        try {
            obj = Reflector.on(BASE_CLASS_NAME).constructor(new Class[0]).newInstance(new Object[0]);
            WrapperUtils.setField(obj, "cityName", this.cityName);
            return obj;
        } catch (Reflector.ReflectedException e) {
            e.printStackTrace();
            return obj;
        }
    }

    public String getCityName() {
        Object obj = this.mBase;
        return obj == null ? this.cityName : (String) ZeusTransformUtils.preCheckCast(WrapperUtils.getField(obj, "cityName"), String.class, "com.byted.broadcast.lite");
    }

    public void setCityName(String str) {
        Object obj = this.mBase;
        if (obj == null) {
            this.cityName = str;
        } else {
            WrapperUtils.setField(obj, "cityName", str);
        }
    }
}
