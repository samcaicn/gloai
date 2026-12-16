package com.bytedance.geckox.debug;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.net.INetWork;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoDebugConfig {
    private final Long appId;
    private final String deviceId;
    private final String[] groupType;
    private final String host;
    private final List<Pair<String, AccessKeyType>> mAllAccessKeys;
    private final Application mApplication;
    private final INetWork mNetWork;
    private final String mVersion;
    private final String region;
    private final File resRootDir;
    private final String uid;

    private GeckoDebugConfig(Builder builder) {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(builder.application, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mApplication = application;
        if (application == null) {
            throw new IllegalArgumentException("application is empty");
        }
        List<Pair<String, AccessKeyType>> list = builder.mAllAccessKeys;
        this.mAllAccessKeys = list;
        Long l = builder.appId;
        this.appId = l;
        String str = builder.deviceId;
        this.deviceId = str;
        this.region = builder.region;
        this.uid = builder.uid;
        this.resRootDir = builder.resRootDir;
        String[] strArr = builder.groupType;
        this.groupType = strArr;
        String str2 = builder.version;
        this.mVersion = str2;
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        if (l == null) {
            throw new IllegalArgumentException("appId == null");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("version == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("deviceId key empty");
        }
        this.mNetWork = builder.mNetWork;
        String str3 = builder.host;
        this.host = str3;
        if (TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("host == empty");
        }
        if (strArr == null || strArr.length <= 0) {
            throw new IllegalArgumentException("groupType == empty");
        }
    }

    public Context getContext() {
        return this.mApplication;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public String[] getAllAccessKeys() {
        String[] strArr = new String[this.mAllAccessKeys.size()];
        for (int i = 0; i < this.mAllAccessKeys.size(); i++) {
            strArr[i] = (String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mAllAccessKeys.get(i), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return strArr;
    }

    public List<String> getAllAccessKeys2() {
        String[] strArr = new String[this.mAllAccessKeys.size()];
        for (int i = 0; i < this.mAllAccessKeys.size(); i++) {
            strArr[i] = (String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mAllAccessKeys.get(i), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return Arrays.asList(strArr);
    }

    public String[] getGroupType() {
        return this.groupType;
    }

    public List<Pair<String, AccessKeyType>> getAllAccessKeys3() {
        return this.mAllAccessKeys;
    }

    public AccessKeyType getAccessKeyType(String str) {
        for (int i = 0; i < this.mAllAccessKeys.size(); i++) {
            if (TextUtils.equals(str, (CharSequence) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mAllAccessKeys.get(i), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).first, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return (AccessKeyType) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mAllAccessKeys.get(i), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, AccessKeyType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return null;
    }

    public String getAccessKeyTypeValue(String str) {
        for (int i = 0; i < this.mAllAccessKeys.size(); i++) {
            if (TextUtils.equals(str, (CharSequence) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mAllAccessKeys.get(i), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).first, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return ((AccessKeyType) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mAllAccessKeys.get(i), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, AccessKeyType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue();
            }
        }
        return "";
    }

    public INetWork getNetWork() {
        return this.mNetWork;
    }

    public String getHost() {
        return this.host;
    }

    public long getAppId() {
        return this.appId.longValue();
    }

    public String getUid() {
        return this.uid;
    }

    public String getRegion() {
        return this.region;
    }

    public File getResRootDir() {
        return this.resRootDir;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum AccessKeyType {
        ONLINE(1, "online"),
        LOCAL_TEST(0, "local test");

        int type;
        String value;

        public static AccessKeyType valueOf(String str) {
            return (AccessKeyType) ZeusTransformUtils.preCheckCast(Enum.valueOf(AccessKeyType.class, str), AccessKeyType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public String getValue() {
            return this.value;
        }

        AccessKeyType(int i, String str) {
            this.type = i;
            this.value = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private Long appId;
        private Application application;
        private String deviceId;
        private String[] groupType;
        private String host;
        private List<Pair<String, AccessKeyType>> mAllAccessKeys;
        private INetWork mNetWork;
        private String region;
        private File resRootDir;
        private String uid;
        private String version;

        public Builder(Application application) {
            this.application = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public Builder allAccessKeys(Pair<String, AccessKeyType>... pairArr) {
            this.mAllAccessKeys = Arrays.asList(pairArr);
            return this;
        }

        public Builder allAccessKeys(List<Pair<String, AccessKeyType>> list) {
            this.mAllAccessKeys = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder appId(long j) {
            this.appId = Long.valueOf(j);
            return this;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder appVersion(String str) {
            this.version = str;
            return this;
        }

        public Builder host(String str) {
            this.host = str;
            return this;
        }

        public Builder uid(String str) {
            this.uid = str;
            return this;
        }

        public Builder region(String str) {
            this.region = str;
            return this;
        }

        public Builder groupType(String... strArr) {
            this.groupType = strArr;
            return this;
        }

        public Builder netStack(INetWork iNetWork) {
            this.mNetWork = (INetWork) ZeusTransformUtils.wrapperContextForParams(iNetWork, INetWork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder resRootDir(File file) {
            this.resRootDir = file;
            return this;
        }

        public GeckoDebugConfig build() {
            return new GeckoDebugConfig(this);
        }
    }
}
