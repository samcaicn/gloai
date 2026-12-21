package com.android.internal.policy;

import android.os.SystemClock;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AttributeCacheExtImpl implements IAttributeCacheExt {
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;
    private static final String DEFAULT_PACKAGE = "android";
    private static int sCacheSize = -1;
    private final AttributeCache mAttributeCache;
    private final ArrayList<String> mSkipPackageList = new ArrayList<>();
    private final ArrayList<String> mProtectPackageList = new ArrayList<>();
    private long mMaxCacheTime = -1;
    private LinkedHashMap<String, Long> mLruMap = null;

    public AttributeCacheExtImpl(Object base) {
        this.mAttributeCache = (AttributeCache) base;
    }

    public void initCacheSize(int cacheSize) {
        sCacheSize = cacheSize;
        if (this.mLruMap == null && sCacheSize > 0) {
            this.mLruMap = new LinkedHashMap<String, Long>(sCacheSize, 0.75f, true) { // from class: com.android.internal.policy.AttributeCacheExtImpl.1
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                    return size() > AttributeCacheExtImpl.sCacheSize;
                }
            };
        }
    }

    public void removePackage(String packageName) {
        if (this.mLruMap == null) {
            return;
        }
        this.mLruMap.remove(packageName);
    }

    public void evictAll() {
        if (this.mLruMap == null) {
            return;
        }
        this.mLruMap.clear();
    }

    public void getCache(String packageName) {
        if (this.mLruMap == null) {
            return;
        }
        this.mLruMap.put(packageName, Long.valueOf(SystemClock.elapsedRealtime()));
        updateLruCache();
    }

    public boolean putCache(String packageName) {
        if (this.mLruMap == null) {
            return true;
        }
        if (this.mSkipPackageList.contains(packageName)) {
            return false;
        }
        this.mLruMap.put(packageName, Long.valueOf(SystemClock.elapsedRealtime()));
        updateLruCache();
        return true;
    }

    public void updatePackages(Set<String> packageSet, ArrayList<String> skipPackages, ArrayList<String> protectPackages, long maxCacheTime) {
        this.mSkipPackageList.clear();
        if (skipPackages != null) {
            this.mSkipPackageList.addAll(skipPackages);
        }
        this.mProtectPackageList.clear();
        if (protectPackages != null) {
            this.mProtectPackageList.addAll(protectPackages);
        }
        if (this.mLruMap != null) {
            this.mLruMap.clear();
        }
        long currentRealtime = SystemClock.elapsedRealtime();
        for (String packageName : packageSet) {
            if (this.mSkipPackageList.contains(packageName)) {
                this.mAttributeCache.getWrapper().removePackageInternal(packageName);
            } else if (this.mLruMap != null) {
                this.mLruMap.put(packageName, Long.valueOf(currentRealtime));
            }
        }
        this.mMaxCacheTime = maxCacheTime;
    }

    public void dump(PrintWriter pw) {
        pw.println("attr_cache_max_cache_time = " + this.mMaxCacheTime);
        pw.println("attr_cache_skip_list = " + this.mSkipPackageList);
        pw.println("attr_cache_protect_list = " + this.mProtectPackageList);
        pw.println("sCacheSize = " + sCacheSize);
        pw.println("AttributeCacheExtImpl mLruMap = " + this.mLruMap);
    }

    private void updateLruCache() {
        if (this.mMaxCacheTime <= 0 || this.mLruMap == null) {
            return;
        }
        long now = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, Long>> iterator = this.mLruMap.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Long> entry = iterator.next();
            if (now - entry.getValue().longValue() > this.mMaxCacheTime) {
                String packageName = entry.getKey();
                if (!"android".equals(packageName) && !this.mProtectPackageList.contains(packageName)) {
                    iterator.remove();
                    this.mAttributeCache.getWrapper().removePackageInternal(packageName);
                }
            } else {
                return;
            }
        }
    }
}
