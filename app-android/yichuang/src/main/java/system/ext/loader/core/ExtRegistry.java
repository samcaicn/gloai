package system.ext.loader.core;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ExtRegistry {
    private static final Map<Class<?>, ExtCreator<?>> EXT_CREATORS = new HashMap();

    public static <T> void registerExt(Class<T> extClass, ExtCreator<T> extFetcher) {
        if (extClass != null && extFetcher != null) {
            EXT_CREATORS.put(extClass, extFetcher);
        }
    }

    public static <T> ExtCreator<T> getExt(Class<T> extClass) {
        if (extClass == null) {
            return null;
        }
        return (ExtCreator) EXT_CREATORS.get(extClass);
    }

    public static int size() {
        return EXT_CREATORS.size();
    }
}
