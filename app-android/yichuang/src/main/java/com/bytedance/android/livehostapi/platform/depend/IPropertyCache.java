package com.bytedance.android.livehostapi.platform.depend;

import com.bytedance.android.live.base.IService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IPropertyCache extends IService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IProperty {
        Object defValue();

        String key();

        boolean supportPersist();

        PropertyType type();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface Stringer<T> {
        T readFromString(String str);

        String writeToString(T t);
    }

    boolean getBoolean(IProperty iProperty);

    float getFloat(IProperty iProperty);

    int getInt(IProperty iProperty);

    long getLong(IProperty iProperty);

    Set<String> getStrSet(IProperty iProperty);

    String getString(IProperty iProperty);

    void removeProperty(IProperty iProperty);

    void setBoolean(IProperty iProperty, boolean z);

    void setFloat(IProperty iProperty, float f);

    void setInt(IProperty iProperty, int i);

    void setLong(IProperty iProperty, long j);

    void setStrSet(IProperty iProperty, Set<String> set);

    void setString(IProperty iProperty, String str);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum PropertyType {
        Boolean,
        Integer,
        Long,
        Float,
        String,
        StrSet;

        public static PropertyType valueOf(String str) {
            return (PropertyType) ZeusTransformUtils.preCheckCast(Enum.valueOf(PropertyType.class, str), PropertyType.class, "com.byted.broadcast.lite");
        }
    }
}
