package com.bytedance.android.livehostapi.foundation;

import android.content.Context;
import com.bytedance.android.live.AbsLiveAppInfo;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.depend.IHostAppConfig;
import com.bytedance.android.livehostapi.platform.depend.IPropertyCache;
import com.bytedance.ies.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostConfig implements IHostConfig {
    private final IHostAppConfig mHostAppConfig = new HostAppConfig();
    private final IPropertyCache mProperty = new Property((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));

    public LiveHostConfig() {
        e.a((Class<LiveHostConfig>) IHostConfig.class, this);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostConfig
    public IHostAppConfig appConfig() {
        return this.mHostAppConfig;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostConfig
    public IPropertyCache pref() {
        return this.mProperty;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class HostAppConfig implements IHostAppConfig {
        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean canPlayInMobile() {
            return false;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public int enableHotsoonCityLiveVideoMix() {
            return 0;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean enableLiveVideoMixOpt() {
            return false;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public String getMobileFlowUrl() {
            return null;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean isLivePlayFragmentOpen() {
            return false;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean isMessageJsonPrintEnable() {
            return true;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean isNetworkStateChanged() {
            return false;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean isShowDebugInfo() {
            return false;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public void setCanPlayInMobile(boolean z) {
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public void setLiveFragmentOpen(boolean z) {
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public void setSettingLoaded(boolean z) {
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean settingLoaded() {
            return false;
        }

        private HostAppConfig() {
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
        public boolean isFreeFlow() {
            IAppInfo appInfo = BDLiveSdk.getAppInfo();
            if (ZeusTransformUtils.instanceOf(appInfo, AbsLiveAppInfo.class)) {
                return ((AbsLiveAppInfo) ZeusTransformUtils.preCheckCast(appInfo, AbsLiveAppInfo.class, "com.byted.broadcast.lite")).isFreeFlow();
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class Property implements IPropertyCache {
        private static final String LIVE_SP_KEY = "live-app-core-sdk";
        private Map<String, Object> cachePropertyMap;
        private a pref;

        public Property(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.cachePropertyMap = new HashMap();
            this.pref = a.a(context2, LIVE_SP_KEY);
            e.a((Class<Property>) IPropertyCache.class, this);
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public boolean getBoolean(IPropertyCache.IProperty iProperty) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Boolean);
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.cachePropertyMap.get(iProperty2.key()), Boolean.class, "com.byted.broadcast.lite");
            if (bool == null) {
                if (iProperty2.supportPersist()) {
                    bool = Boolean.valueOf(this.pref.a(iProperty2.key(), ((Boolean) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
                } else {
                    bool = (Boolean) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Boolean.class, "com.byted.broadcast.lite");
                }
                this.cachePropertyMap.put(iProperty2.key(), bool);
            }
            return bool.booleanValue();
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public void setBoolean(IPropertyCache.IProperty iProperty, boolean z) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Boolean);
            this.cachePropertyMap.put(iProperty2.key(), z ? Boolean.TRUE : Boolean.FALSE);
            if (iProperty2.supportPersist()) {
                this.pref.b().edit().putBoolean(iProperty2.key(), z).apply();
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public int getInt(IPropertyCache.IProperty iProperty) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Integer);
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.cachePropertyMap.get(iProperty2.key()), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                if (iProperty2.supportPersist()) {
                    num = Integer.valueOf(this.pref.a(iProperty2.key(), ((Integer) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Integer.class, "com.byted.broadcast.lite")).intValue()));
                } else {
                    num = (Integer) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Integer.class, "com.byted.broadcast.lite");
                }
                this.cachePropertyMap.put(iProperty2.key(), num);
            }
            return num.intValue();
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public void setInt(IPropertyCache.IProperty iProperty, int i) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Integer);
            this.cachePropertyMap.put(iProperty2.key(), Integer.valueOf(i));
            if (iProperty2.supportPersist()) {
                this.pref.b().edit().putInt(iProperty2.key(), i).apply();
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public long getLong(IPropertyCache.IProperty iProperty) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Long);
            Long l = (Long) ZeusTransformUtils.preCheckCast(this.cachePropertyMap.get(iProperty2.key()), Long.class, "com.byted.broadcast.lite");
            if (l == null) {
                if (iProperty2.supportPersist()) {
                    l = Long.valueOf(this.pref.a(iProperty2.key(), ((Long) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Long.class, "com.byted.broadcast.lite")).longValue()));
                } else {
                    l = (Long) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Long.class, "com.byted.broadcast.lite");
                }
                this.cachePropertyMap.put(iProperty2.key(), l);
            }
            return l.longValue();
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public void setLong(IPropertyCache.IProperty iProperty, long j) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Long);
            this.cachePropertyMap.put(iProperty2.key(), Long.valueOf(j));
            if (iProperty2.supportPersist()) {
                this.pref.b().edit().putLong(iProperty2.key(), j).apply();
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public float getFloat(IPropertyCache.IProperty iProperty) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Float);
            Float f = (Float) ZeusTransformUtils.preCheckCast(this.cachePropertyMap.get(iProperty2.key()), Float.class, "com.byted.broadcast.lite");
            if (f == null) {
                if (iProperty2.supportPersist()) {
                    f = Float.valueOf(this.pref.a(iProperty2.key(), ((Float) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Float.class, "com.byted.broadcast.lite")).floatValue()));
                } else {
                    f = (Float) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Float.class, "com.byted.broadcast.lite");
                }
                this.cachePropertyMap.put(iProperty2.key(), f);
            }
            return glide.floatValue();
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public void setFloat(IPropertyCache.IProperty iProperty, float f) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.Float);
            this.cachePropertyMap.put(iProperty2.key(), Float.valueOf(f));
            if (iProperty2.supportPersist()) {
                this.pref.b().edit().putFloat(iProperty2.key(), f).apply();
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public String getString(IPropertyCache.IProperty iProperty) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.String);
            String str = (String) ZeusTransformUtils.preCheckCast(this.cachePropertyMap.get(iProperty2.key()), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                if (iProperty2.supportPersist()) {
                    str = this.pref.a(iProperty2.key(), (String) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), String.class, "com.byted.broadcast.lite"));
                } else {
                    str = (String) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), String.class, "com.byted.broadcast.lite");
                }
                this.cachePropertyMap.put(iProperty2.key(), str);
            }
            return str;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public void setString(IPropertyCache.IProperty iProperty, String str) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.String);
            this.cachePropertyMap.put(iProperty2.key(), str);
            if (iProperty2.supportPersist()) {
                this.pref.b().edit().putString(iProperty2.key(), str).apply();
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public void setStrSet(IPropertyCache.IProperty iProperty, Set<String> set) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.StrSet);
            this.cachePropertyMap.put(iProperty2.key(), set2);
            if (iProperty2.supportPersist()) {
                this.pref.b().edit().putStringSet(iProperty2.key(), set2).apply();
            }
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public Set<String> getStrSet(IPropertyCache.IProperty iProperty) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            checkArgument(iProperty2.type() == IPropertyCache.PropertyType.StrSet);
            Set<String> set = (Set) ZeusTransformUtils.preCheckCast(this.cachePropertyMap.get(iProperty2.key()), Set.class, "com.byted.broadcast.lite");
            if (set == null) {
                if (iProperty2.supportPersist()) {
                    set = this.pref.a(iProperty2.key(), (Set) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Set.class, "com.byted.broadcast.lite"));
                } else {
                    set = (Set) ZeusTransformUtils.preCheckCast(iProperty2.defValue(), Set.class, "com.byted.broadcast.lite");
                }
                this.cachePropertyMap.put(iProperty2.key(), set);
            }
            return set;
        }

        @Override // com.bytedance.android.livehostapi.platform.depend.IPropertyCache
        public void removeProperty(IPropertyCache.IProperty iProperty) {
            IPropertyCache.IProperty iProperty2 = (IPropertyCache.IProperty) ZeusTransformUtils.wrapperContextForParams(iProperty, IPropertyCache.IProperty.class, "com.byted.broadcast.lite");
            this.cachePropertyMap.remove(iProperty2.key());
            if (iProperty2.supportPersist()) {
                this.pref.b().edit().remove(iProperty2.key()).apply();
            }
        }

        private static void checkArgument(boolean z) {
            if (!z) {
                throw new IllegalArgumentException();
            }
        }
    }
}
