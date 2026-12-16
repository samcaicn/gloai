package com.bytedance.geckox.model;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.interceptors.FullPatchRetryInterceptor;
import com.bytedance.geckox.statistic.model.UpdateStatisticModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UpdatePackage {

    @SerializedName("access_key")
    private String accessKey;
    private String apiVersion;

    @SerializedName(Api.KEY_CHANNEL)
    private String channel;

    @SerializedName("channel_index")
    private int channelIndex;

    @SerializedName("content")
    private Content content;

    @SerializedName("from")
    private List<String> from;

    @SerializedName("group_name")
    private String groupName;

    @SerializedName("is_zstd")
    private boolean isZstd;
    private boolean isZstdFallback;
    private long localVersion;
    private long localVersionOld;
    private String logId;
    private int notUsePatchReason;

    @SerializedName("package_type")
    private int packageType;
    private UpdateStatisticModel statisticModel;
    private boolean updateWithPatch;
    private boolean usePatched;

    @SerializedName("package_version")
    private long version;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class FileType {
        public static final int COMPRESSED_FILE = 0;
        public static final int UNCOMPRESSED_FILE = 1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface NotUsePatchReason {
        public static final int LOCAL_VERSION_CHANGED = 2;
        public static final int MISS_OLD_FILE = 3;
        public static final int RES_NO_PATCH = 1;
        public static final int UNKNOWN = 10;
    }

    public UpdateStatisticModel getStatisticModel() {
        return this.statisticModel;
    }

    public void setStatisticModel(UpdateStatisticModel updateStatisticModel) {
        this.statisticModel = updateStatisticModel;
    }

    public void putStatisticModelToJson(JSONObject jSONObject) throws Exception {
        jSONObject.put("access_key", this.accessKey);
        jSONObject.put("group_name", this.groupName);
        jSONObject.put(Api.KEY_CHANNEL, this.channel);
        jSONObject.put("id", getFullPackage().getId());
        jSONObject.put("is_zstd", (this.isZstd || this.isZstdFallback) ? 1 : 0);
        jSONObject.put("api_version", this.apiVersion);
        if (!TextUtils.isEmpty(this.logId)) {
            jSONObject.put("x_tt_logid", this.logId);
        }
        long j = this.localVersion;
        if (j != 0) {
            jSONObject.put("local_version", j);
        }
        if (getPatch() != null) {
            jSONObject.put("patch_id", getPatch().getId());
        }
        long j2 = this.localVersionOld;
        if (j2 != 0) {
            jSONObject.put("local_version_old", j2);
        }
        int i = this.packageType;
        if (i > 0) {
            jSONObject.put("package_type", i);
        }
        int i2 = this.notUsePatchReason;
        if (i2 != 0) {
            jSONObject.put("not_use_patch_reason", i2);
        } else if (this.localVersion != 0 && !this.usePatched) {
            jSONObject.put("not_use_patch_reason", 10);
        }
        UpdateStatisticModel updateStatisticModel = this.statisticModel;
        if (updateStatisticModel != null) {
            updateStatisticModel.putDataToJson(jSONObject);
        }
        if (this.updateWithPatch) {
            if (getPatch() != null) {
                jSONObject.put("package_size", getPatch().getLength());
            }
        } else if (getFullPackage() != null) {
            jSONObject.put("package_size", getFullPackage().getLength());
        }
    }

    public boolean isLastStep() {
        if (this.isZstdFallback) {
            return true;
        }
        if (isPatchUpdate()) {
            return false;
        }
        return !hasFallback();
    }

    public void setLogId(String str) {
        this.logId = str;
    }

    public void setApiVersion(String str) {
        this.apiVersion = str;
    }

    public void setNotUsePatchReason(int i) {
        this.notUsePatchReason = i;
    }

    public void setLocalVersionOld(long j) {
        this.localVersionOld = j;
    }

    public Content getContent() {
        return this.content;
    }

    public void setContent(Content content) {
        this.content = content;
    }

    public List<String> getFrom() {
        return this.from;
    }

    public void setFrom(List<String> list) {
        this.from = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public void setAccessKey(String str) {
        this.accessKey = str;
    }

    public UpdatePackage() {
        this.content = new Content();
        this.groupName = Constants.DEFAULT_GROUP;
    }

    public UpdatePackage(long j, String str, Package r4, Package r5) {
        this.version = j;
        this.channel = str;
        Content content = new Content();
        this.content = content;
        content.fullPackage = r4;
        this.content.patch = r5;
        this.groupName = Constants.DEFAULT_GROUP;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public int getChannelIndex() {
        return this.channelIndex;
    }

    public void setChannelIndex(int i) {
        this.channelIndex = i;
    }

    public long getLocalVersion() {
        return this.localVersion;
    }

    public void setLocalVersion(long j) {
        this.localVersion = j;
    }

    public long getVersion() {
        return this.version;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public Package getFullPackage() {
        return this.content.fullPackage;
    }

    public void setFullPackage(Package r2) {
        this.content.fullPackage = r2;
    }

    public Package getPatch() {
        return this.content.patch;
    }

    public void setPatch(Package r2) {
        this.content.patch = r2;
    }

    public Package getPackage() {
        return this.updateWithPatch ? this.content.patch : this.content.fullPackage;
    }

    public void setUpdateWithPatch(boolean z) {
        this.updateWithPatch = z;
        if (z) {
            this.usePatched = true;
        }
    }

    public boolean getUpdateWithPatch() {
        return this.updateWithPatch;
    }

    public void setZstdFallback(boolean z) {
        this.isZstdFallback = z;
    }

    public boolean getZstdFallback() {
        return this.isZstdFallback;
    }

    public Strategy getStrategy() {
        return this.content.strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.content.strategy = strategy;
    }

    public void setPackageType(int i) {
        this.packageType = i;
    }

    public boolean getIsZstd() {
        return this.isZstd;
    }

    public boolean isFullUpdate() {
        return getFullPackage() != null && getFullPackage().getUrlList().size() > 0;
    }

    public boolean isPatchUpdate() {
        return getPatch() != null && getPatch().getUrlList().size() > 0;
    }

    public int getPackageType() {
        return this.packageType;
    }

    public boolean hasFallback() {
        return this.content.fullPackage.fallback != null;
    }

    public UpdatePackage fallbackInstance() {
        UpdatePackage updatePackage = new UpdatePackage();
        updatePackage.groupName = this.groupName;
        updatePackage.channelIndex = this.channelIndex;
        updatePackage.version = this.version;
        updatePackage.channel = this.channel;
        updatePackage.accessKey = this.accessKey;
        updatePackage.from = this.from;
        updatePackage.packageType = this.packageType;
        updatePackage.statisticModel = this.statisticModel;
        updatePackage.apiVersion = this.apiVersion;
        updatePackage.logId = this.logId;
        updatePackage.localVersion = this.localVersion;
        updatePackage.localVersionOld = this.localVersionOld;
        updatePackage.notUsePatchReason = this.notUsePatchReason;
        updatePackage.usePatched = this.usePatched;
        updatePackage.isZstd = false;
        updatePackage.isZstdFallback = true;
        Content content = new Content();
        updatePackage.content = content;
        content.strategy = this.content.strategy;
        Package r1 = this.content.fullPackage;
        Package r2 = new Package();
        r2.id = r1.id;
        r2.urlList = r1.fallback.urlList;
        r2.md5 = r1.fallback.md5;
        updatePackage.content.fullPackage = r2;
        return updatePackage;
    }

    public String toString() {
        return String.format("ak:%s, channel:%s, version:%d, packageType:%d, isZstd:%b, updateWithPatch:%b", this.accessKey, this.channel, Long.valueOf(this.version), Integer.valueOf(this.packageType), Boolean.valueOf(this.isZstd), Boolean.valueOf(this.updateWithPatch));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Fallback {

        @SerializedName("md5")
        String md5;

        @SerializedName("url_list")
        List<String> urlList;

        private Fallback() {
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public String getMd5() {
            return this.md5;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Package {

        @SerializedName("decompress_md5")
        String decompressMd5;

        @SerializedName("fallback")
        Fallback fallback;

        @SerializedName("id")
        long id;

        @SerializedName("size")
        long length;

        @SerializedName("md5")
        String md5;

        @Deprecated
        String url;

        @SerializedName("url_list")
        List<String> urlList;

        public Package() {
        }

        public Package(long j, List<String> list, String str) {
            List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.id = j;
            this.urlList = list2;
            this.md5 = str;
        }

        public long getId() {
            return this.id;
        }

        public void setId(int i) {
            this.id = i;
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String getMd5() {
            return this.md5;
        }

        public void setMd5(String str) {
            this.md5 = str;
        }

        public String getDecompressMd5() {
            return this.decompressMd5;
        }

        public long getLength() {
            return this.length;
        }

        public void setLength(long j) {
            this.length = j;
        }

        public Fallback getFallback() {
            return this.fallback;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public void setUrlList(List<String> list) {
            this.urlList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public String toString() {
            return "Package{url='" + this.url + "', md5='" + this.md5 + "'}";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Content {

        @SerializedName("package")
        private Package fullPackage;

        @SerializedName(FullPatchRetryInterceptor.BRANCH_PATCH)
        private Package patch;

        @SerializedName("strategies")
        private Strategy strategy;

        public Strategy getStrategy() {
            return this.strategy;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Strategy {

        @SerializedName("del_if_download_failed")
        private int deleteIfFail;

        @SerializedName("del_old_pkg_before_download")
        private int deleteOldPackageBeforeDownload;

        @SerializedName("need_unzip")
        private int needUnzip;

        public int getDeleteIfFail() {
            return this.deleteIfFail;
        }

        public void setDeleteIfFail(int i) {
            this.deleteIfFail = i;
        }

        public int getDeleteOldPackageBeforeDownload() {
            return this.deleteOldPackageBeforeDownload;
        }

        public void setDeleteOldPackageBeforeDownload(int i) {
            this.deleteOldPackageBeforeDownload = i;
        }

        public int getNeedUnzip() {
            return this.needUnzip;
        }

        public void setNeedUnzip(int i) {
            this.needUnzip = i;
        }
    }
}
