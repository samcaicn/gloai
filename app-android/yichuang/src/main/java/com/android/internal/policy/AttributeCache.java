package com.android.internal.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.LruCache;
import android.util.SparseArray;
import java.io.PrintWriter;
import java.util.ArrayList;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class AttributeCache {
    private static final int CACHE_SIZE = 4;
    private static AttributeCache sInstance = null;
    private final Context mContext;
    private PackageMonitor mPackageMonitor;
    private final LruCache<String, Package> mPackages = new LruCache<>(4);
    private final Configuration mConfiguration = new Configuration();
    private final AttributeCacheWrapper mAttributeCacheWrapper = new AttributeCacheWrapper();

    public IAttributeCacheWrapper getWrapper() {
        return this.mAttributeCacheWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public class AttributeCacheWrapper implements IAttributeCacheWrapper {
        private final IAttributeCacheExt mAttributeCacheExt;
        private boolean mNeedOptimize = false;

        public AttributeCacheWrapper() {
            this.mAttributeCacheExt = (IAttributeCacheExt) ExtLoader.type(IAttributeCacheExt.class).base(AttributeCache.this).create();
            this.mAttributeCacheExt.initCacheSize(4);
        }

        @Override // com.android.internal.policy.IAttributeCacheWrapper
        public void setOptimize(boolean needOptimize, ArrayList<String> skipPackages, ArrayList<String> protectPackages, long maxCacheTime) {
            if (needOptimize) {
                if (Thread.holdsLock(AttributeCache.this)) {
                    this.mAttributeCacheExt.updatePackages(AttributeCache.this.mPackages.snapshot().keySet(), skipPackages, protectPackages, maxCacheTime);
                } else {
                    synchronized (AttributeCache.this) {
                        this.mAttributeCacheExt.updatePackages(AttributeCache.this.mPackages.snapshot().keySet(), skipPackages, protectPackages, maxCacheTime);
                    }
                }
            }
            this.mNeedOptimize = needOptimize;
        }

        @Override // com.android.internal.policy.IAttributeCacheWrapper
        public ArrayList<String> getPackages() {
            ArrayList<String> arrayList;
            synchronized (AttributeCache.this) {
                arrayList = new ArrayList<>(AttributeCache.this.mPackages.snapshot().keySet());
            }
            return arrayList;
        }

        @Override // com.android.internal.policy.IAttributeCacheWrapper
        public IAttributeCacheExt getExtImpl() {
            return this.mAttributeCacheExt;
        }

        @Override // com.android.internal.policy.IAttributeCacheWrapper
        public void removePackageInternal(String packageName) {
            if (Thread.holdsLock(AttributeCache.this)) {
                AttributeCache.this.mPackages.remove(packageName);
            }
        }

        @Override // com.android.internal.policy.IAttributeCacheWrapper
        public void dump(PrintWriter pw) {
            pw.println("attr_cache_optimize_feature = " + this.mNeedOptimize);
            if (this.mNeedOptimize) {
                this.mAttributeCacheExt.dump(pw);
            }
            synchronized (AttributeCache.this) {
                pw.println("AttributeCache mPackages = " + AttributeCache.this.mPackages);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static final class Package {
        public final Context context;
        private final SparseArray<ArrayMap<int[], Entry>> mMap = new SparseArray<>();

        public Package(Context c) {
            this.context = c;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static final class Entry {
        public final TypedArray array;
        public final Context context;

        public Entry(Context c, TypedArray ta) {
            this.context = c;
            this.array = ta;
        }

        void recycle() {
            if (this.array != null) {
                this.array.recycle();
            }
        }
    }

    public static void init(Context context) {
        if (sInstance == null) {
            sInstance = new AttributeCache(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void monitorPackageRemove(Handler handler) {
        if (this.mPackageMonitor == null) {
            this.mPackageMonitor = new PackageMonitor(this.mContext, handler);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    static class PackageMonitor extends BroadcastReceiver {
        PackageMonitor(Context context, Handler handler) {
            IntentFilter filter = new IntentFilter("android.intent.action.PACKAGE_REMOVED");
            filter.addDataScheme("package");
            context.registerReceiverAsUser(this, UserHandle.ALL, filter, null, handler);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri packageUri = intent.getData();
            if (packageUri != null) {
                String packageName = packageUri.getEncodedSchemeSpecificPart();
                AttributeCache.instance().removePackage(packageName);
            }
        }
    }

    public static AttributeCache instance() {
        return sInstance;
    }

    public AttributeCache(Context context) {
        this.mContext = context;
    }

    public void removePackage(String packageName) {
        synchronized (this) {
            Package pkg = this.mPackages.remove(packageName);
            if (this.mAttributeCacheWrapper.mNeedOptimize) {
                this.mAttributeCacheWrapper.mAttributeCacheExt.removePackage(packageName);
            }
            if (pkg != null) {
                for (int i = 0; i < pkg.mMap.size(); i++) {
                    ArrayMap<int[], Entry> map = (ArrayMap) pkg.mMap.valueAt(i);
                    for (int j = 0; j < map.size(); j++) {
                        map.valueAt(j).recycle();
                    }
                }
                Resources res = pkg.context.getResources();
                res.flushLayoutCache();
            }
        }
    }

    public void updateConfiguration(Configuration config) {
        synchronized (this) {
            int changes = this.mConfiguration.updateFrom(config);
            if (((-1073741985) & changes) != 0) {
                this.mPackages.evictAll();
                if (this.mAttributeCacheWrapper.mNeedOptimize) {
                    this.mAttributeCacheWrapper.mAttributeCacheExt.evictAll();
                }
            }
        }
    }

    public Entry get(String packageName, int resId, int[] styleable) {
        return get(packageName, resId, styleable, -2);
    }

    public Entry get(String packageName, int resId, int[] styleable, int userId) {
        Entry ent;
        synchronized (this) {
            Package pkg = this.mPackages.get(packageName);
            ArrayMap<int[], Entry> map = null;
            if (pkg != null) {
                if (this.mAttributeCacheWrapper.mNeedOptimize) {
                    this.mAttributeCacheWrapper.mAttributeCacheExt.getCache(packageName);
                }
                map = (ArrayMap) pkg.mMap.get(resId);
                if (map != null && (ent = map.get(styleable)) != null) {
                    return ent;
                }
            } else {
                try {
                    Context context = this.mContext.createPackageContextAsUser(packageName, 0, new UserHandle(userId));
                    if (context == null) {
                        return null;
                    }
                    pkg = new Package(context);
                    if (!this.mAttributeCacheWrapper.mNeedOptimize || this.mAttributeCacheWrapper.mAttributeCacheExt.putCache(packageName)) {
                        this.mPackages.put(packageName, pkg);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    return null;
                }
            }
            if (map == null) {
                map = new ArrayMap<>();
                pkg.mMap.put(resId, map);
            }
            try {
                Entry ent2 = new Entry(pkg.context, pkg.context.obtainStyledAttributes(resId, styleable));
                map.put(styleable, ent2);
                return ent2;
            } catch (Resources.NotFoundException e2) {
                return null;
            }
        }
    }
}
