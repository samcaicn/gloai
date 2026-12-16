package com.oplus.content;

import android.app.PropertyInvalidatedCache;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import com.oplus.annotation.OplusFeature;
import com.oplus.content.IOplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusFeatureCache {
    public static final int ALL_TYPE = 6;
    private static final PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean> MEMORY_FEATURE_CACHE;
    private static final PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean> PERSIST_FEATURE_CACHE;
    private static final PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean> READONLY_FEATURE_CACHE;
    private static final String TAG = "OplusFeatureCache";
    private static final ArrayList<String> MEMORYFEATURES = new ArrayList<>();
    private static final ArrayList<String> PERSISTFEATURES = new ArrayList<>();
    private static boolean sIsInited = false;
    private static final ArrayMap<Integer, FeatureInvalidatedCache> FEATURES_CACHE_MAP = new ArrayMap<>();

    static {
        int i = 256;
        READONLY_FEATURE_CACHE = new PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean>(i, "sys.cache.has_feature_readonly") { // from class: com.oplus.content.OplusFeatureCache.1
            public Boolean recompute(HasOplusFeatureQuery query) {
                try {
                    return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeatureIPC(query.name));
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
        };
        PERSIST_FEATURE_CACHE = new PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean>(i, "sys.cache.has_feature_persist") { // from class: com.oplus.content.OplusFeatureCache.2
            public Boolean recompute(HasOplusFeatureQuery query) {
                try {
                    return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeatureIPC(query.name));
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
        };
        MEMORY_FEATURE_CACHE = new PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean>(i, "sys.cache.has_feature_memory") { // from class: com.oplus.content.OplusFeatureCache.3
            public Boolean recompute(HasOplusFeatureQuery query) {
                try {
                    return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeatureIPC(query.name));
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            }
        };
        for (int i2 = 0; i2 < IOplusFeatureConfigManager.FeatureID.INVALID.ordinal(); i2++) {
            FEATURES_CACHE_MAP.put(Integer.valueOf(i2), new FeatureInvalidatedCache(i2));
        }
    }

    public OplusFeatureCache() {
        init();
    }

    public static void init() {
        if (sIsInited) {
            return;
        }
        OplusFeatureHelper.loadFeatures(OplusFeatures.MemoryFeature.class, MEMORYFEATURES);
        OplusFeatureHelper.loadFeatures(OplusFeatures.PersistFeature.class, PERSISTFEATURES);
        sIsInited = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class HasOplusFeatureQuery {
        public final String name;
        public final int type;

        public HasOplusFeatureQuery(String name, int type) {
            this.name = name;
            this.type = type;
        }

        public String toString() {
            return String.format("HasOplusFeatureQuery(name=\"%s\", type=%d)", this.name, Integer.valueOf(this.type));
        }

        public boolean equals(Object o) {
            if (!(o instanceof HasOplusFeatureQuery)) {
                return false;
            }
            HasOplusFeatureQuery r = (HasOplusFeatureQuery) o;
            return Objects.equals(this.name, r.name) && this.type == r.type;
        }

        public int hashCode() {
            return Objects.hashCode(this.name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class FeatureInvalidatedCache {
        private int mFeatureID;
        private final PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean> mMemoryFeatureCache;
        private final PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean> mPersistFeatureCache;
        private final PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean> mReadonlyFeatureCache;

        public FeatureInvalidatedCache(int featureID) {
            int i = 256;
            this.mReadonlyFeatureCache = new PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean>(i, "sys.cache.has_feature_readonly") { // from class: com.oplus.content.OplusFeatureCache.FeatureInvalidatedCache.1
                public Boolean recompute(HasOplusFeatureQuery query) {
                    try {
                        return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeatureIPC(query.name, FeatureInvalidatedCache.this.mFeatureID));
                    } catch (RemoteException e) {
                        throw e.rethrowFromSystemServer();
                    }
                }
            };
            this.mPersistFeatureCache = new PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean>(i, "sys.cache.has_feature_persist") { // from class: com.oplus.content.OplusFeatureCache.FeatureInvalidatedCache.2
                public Boolean recompute(HasOplusFeatureQuery query) {
                    try {
                        return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeatureIPC(query.name, FeatureInvalidatedCache.this.mFeatureID));
                    } catch (RemoteException e) {
                        throw e.rethrowFromSystemServer();
                    }
                }
            };
            this.mMemoryFeatureCache = new PropertyInvalidatedCache<HasOplusFeatureQuery, Boolean>(i, "sys.cache.has_feature_memory") { // from class: com.oplus.content.OplusFeatureCache.FeatureInvalidatedCache.3
                public Boolean recompute(HasOplusFeatureQuery query) {
                    try {
                        return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeatureIPC(query.name, FeatureInvalidatedCache.this.mFeatureID));
                    } catch (RemoteException e) {
                        throw e.rethrowFromSystemServer();
                    }
                }
            };
            this.mFeatureID = 0;
            this.mFeatureID = featureID;
        }
    }

    public boolean query(String name) {
        if (MEMORYFEATURES.contains(name)) {
            return ((Boolean) MEMORY_FEATURE_CACHE.query(new HasOplusFeatureQuery(name, OplusFeature.OplusFeatureType.MEMORY_FEATURE.ordinal()))).booleanValue();
        }
        if (PERSISTFEATURES.contains(name)) {
            return ((Boolean) PERSIST_FEATURE_CACHE.query(new HasOplusFeatureQuery(name, OplusFeature.OplusFeatureType.PERSIST_FEATURE.ordinal()))).booleanValue();
        }
        return ((Boolean) READONLY_FEATURE_CACHE.query(new HasOplusFeatureQuery(name, OplusFeature.OplusFeatureType.READONLY_FEATURE.ordinal()))).booleanValue();
    }

    public boolean query(String name, int featureID) {
        if (featureID == IOplusFeatureConfigManager.FeatureID.STATIC_COMPONENT.ordinal()) {
            return query(name);
        }
        FeatureInvalidatedCache featureCache = FEATURES_CACHE_MAP.get(Integer.valueOf(featureID));
        if (featureCache != null) {
            if (MEMORYFEATURES.contains(name)) {
                return ((Boolean) featureCache.mMemoryFeatureCache.query(new HasOplusFeatureQuery(name, OplusFeature.OplusFeatureType.READONLY_FEATURE.ordinal()))).booleanValue();
            }
            if (PERSISTFEATURES.contains(name)) {
                return ((Boolean) featureCache.mPersistFeatureCache.query(new HasOplusFeatureQuery(name, OplusFeature.OplusFeatureType.PERSIST_FEATURE.ordinal()))).booleanValue();
            }
            return ((Boolean) featureCache.mReadonlyFeatureCache.query(new HasOplusFeatureQuery(name, OplusFeature.OplusFeatureType.READONLY_FEATURE.ordinal()))).booleanValue();
        }
        Log.e(TAG, "invalid oplus feature id " + featureID);
        return false;
    }

    public static void disableOplusFeatureCache(int featureType) {
        if (featureType == OplusFeature.OplusFeatureType.MEMORY_FEATURE.ordinal()) {
            MEMORY_FEATURE_CACHE.disableLocal();
            return;
        }
        if (featureType == OplusFeature.OplusFeatureType.PERSIST_FEATURE.ordinal()) {
            PERSIST_FEATURE_CACHE.disableLocal();
            return;
        }
        if (featureType == OplusFeature.OplusFeatureType.READONLY_FEATURE.ordinal()) {
            READONLY_FEATURE_CACHE.disableLocal();
        } else if (featureType == 6) {
            MEMORY_FEATURE_CACHE.disableLocal();
            PERSIST_FEATURE_CACHE.disableLocal();
            READONLY_FEATURE_CACHE.disableLocal();
        }
    }

    public static void invalidateOplusFeatureCache(int featureType) {
        if (featureType == OplusFeature.OplusFeatureType.MEMORY_FEATURE.ordinal()) {
            MEMORY_FEATURE_CACHE.invalidateCache();
            return;
        }
        if (featureType == OplusFeature.OplusFeatureType.PERSIST_FEATURE.ordinal()) {
            PERSIST_FEATURE_CACHE.invalidateCache();
            return;
        }
        if (featureType == OplusFeature.OplusFeatureType.READONLY_FEATURE.ordinal()) {
            READONLY_FEATURE_CACHE.invalidateCache();
        } else if (featureType == 6) {
            MEMORY_FEATURE_CACHE.invalidateCache();
            PERSIST_FEATURE_CACHE.invalidateCache();
            READONLY_FEATURE_CACHE.invalidateCache();
        }
    }

    public static void invalidateOplusFeatureCache(int featureType, int featureID) {
        FeatureInvalidatedCache featureCache = FEATURES_CACHE_MAP.get(Integer.valueOf(featureID));
        if (featureCache != null) {
            if (featureType == OplusFeature.OplusFeatureType.MEMORY_FEATURE.ordinal()) {
                featureCache.mMemoryFeatureCache.invalidateCache();
                return;
            }
            if (featureType == OplusFeature.OplusFeatureType.PERSIST_FEATURE.ordinal()) {
                featureCache.mPersistFeatureCache.invalidateCache();
                return;
            }
            if (featureType == OplusFeature.OplusFeatureType.READONLY_FEATURE.ordinal()) {
                featureCache.mReadonlyFeatureCache.invalidateCache();
            } else if (featureType == 6) {
                featureCache.mMemoryFeatureCache.invalidateCache();
                featureCache.mPersistFeatureCache.invalidateCache();
                featureCache.mReadonlyFeatureCache.invalidateCache();
            }
        }
    }
}
