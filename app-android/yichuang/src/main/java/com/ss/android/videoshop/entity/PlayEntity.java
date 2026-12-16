package com.ss.android.videoshop.entity;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.model.VideoModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PlayEntity {
    private String authorization;
    private Bundle bundle;
    private Object businessModel;
    private Map<String, String> customHeaders;

    @Deprecated
    private DataSource dataSource;
    private String decryptionKey;

    @Deprecated
    private String definition;
    private String directUrlUseDataLoader;
    private String enCodedKey;
    private long id;
    private String localUrl;
    private a localVideoSource;
    private String musicPath;
    private String musicUrl;
    private int playApiVersion;
    private String playAuthToken;
    private boolean portrait;
    private String preloadTaskKey;
    private String ptoken;
    private boolean rotateToFullScreenEnable;
    private String subTag;
    private String tag;
    private String title;
    private boolean useQualityToChooseVideoInfo;
    private String videoId;
    private VideoModel videoModel;
    private String videoUrl;
    private PlaySettings playSettings = PlaySettings.getDefaultSettings();
    private long adId = 0;

    @Deprecated
    private String category = null;

    @Deprecated
    private long itemId = 0;
    private long startPosition = -1;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlayEntity playEntity = (PlayEntity) ZeusTransformUtils.preCheckCast(obj, PlayEntity.class, "com.byted.broadcast.lite");
        return this.id == playEntity.id && isEquals(this.videoId, playEntity.videoId) && isEquals(this.videoModel, playEntity.videoModel) && isEquals(this.videoUrl, playEntity.videoUrl) && isEquals(this.localUrl, playEntity.localUrl) && isEquals(this.localVideoSource, playEntity.localVideoSource) && isEquals(this.musicUrl, playEntity.musicUrl) && isEquals(this.musicPath, playEntity.musicPath) && isEquals(this.preloadTaskKey, playEntity.preloadTaskKey) && isEquals(this.directUrlUseDataLoader, playEntity.directUrlUseDataLoader);
    }

    private boolean isEquals(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public int hashCode() {
        String str = this.videoId;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.videoUrl;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.localUrl;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        a aVar = this.localVideoSource;
        int hashCode4 = (hashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str4 = this.musicUrl;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.musicPath;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.preloadTaskKey;
        int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.directUrlUseDataLoader;
        return ((hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + ((int) (this.id * 31));
    }

    public PlayEntity setId(long j) {
        this.id = j;
        return this;
    }

    public PlayEntity setVideoId(String str) {
        this.videoId = str;
        return this;
    }

    @Deprecated
    public long getItemId() {
        return this.itemId;
    }

    @Deprecated
    public String getCategory() {
        return this.category;
    }

    @Deprecated
    public long getAdId() {
        return this.adId;
    }

    public Map<String, String> getCustomHeaders() {
        return this.customHeaders;
    }

    public void setCustomHeaders(Map<String, String> map) {
        this.customHeaders = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    @Deprecated
    public PlayEntity setItemId(long j) {
        this.itemId = j;
        return this;
    }

    @Deprecated
    public PlayEntity setCategory(String str) {
        this.category = str;
        return this;
    }

    @Deprecated
    public PlayEntity setAdId(long j) {
        this.adId = j;
        return this;
    }

    public PlayEntity setStartPosition(long j) {
        this.startPosition = j;
        return this;
    }

    @Deprecated
    public PlayEntity setBusinessModel(Object obj) {
        this.businessModel = obj;
        return this;
    }

    public PlayEntity setBundle(Bundle bundle) {
        this.bundle = bundle;
        return this;
    }

    public PlayEntity setVideoModel(VideoModel videoModel) {
        this.videoModel = (VideoModel) ZeusTransformUtils.wrapperContextForParams(videoModel, VideoModel.class, "com.byted.broadcast.lite");
        return this;
    }

    public PlayEntity setVideoUrl(String str) {
        this.videoUrl = str;
        return this;
    }

    public PlayEntity setLocalUrl(String str) {
        this.localUrl = str;
        return this;
    }

    @Deprecated
    public PlayEntity setDefinition(String str) {
        this.definition = str;
        return this;
    }

    public PlayEntity setTitle(String str) {
        this.title = str;
        return this;
    }

    public PlayEntity setPlayAuthToken(String str) {
        this.playAuthToken = str;
        return this;
    }

    public PlayEntity setPlayApiVersion(int i) {
        this.playApiVersion = i;
        return this;
    }

    public PlayEntity setAuthorization(String str) {
        this.authorization = str;
        return this;
    }

    public PlayEntity setPtoken(String str) {
        this.ptoken = str;
        return this;
    }

    public PlayEntity setEncodedKey(String str) {
        this.enCodedKey = str;
        return this;
    }

    public PlayEntity setDecryptionKey(String str) {
        this.decryptionKey = str;
        return this;
    }

    public PlayEntity setTag(String str) {
        this.tag = str;
        return this;
    }

    public PlayEntity setSubTag(String str) {
        this.subTag = str;
        return this;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public long getStartPosition() {
        return this.startPosition;
    }

    @Deprecated
    public Object getBusinessModel() {
        return this.businessModel;
    }

    @Deprecated
    public <T> T getBusinessModel(Class<T> cls) {
        if (ZeusTransformUtils.instanceOf(cls, this.businessModel)) {
            return cls.cast(this.businessModel);
        }
        return null;
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public VideoModel getVideoModel() {
        return this.videoModel;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public String getLocalUrl() {
        return this.localUrl;
    }

    @Deprecated
    public String getDefinition() {
        return this.definition;
    }

    @Deprecated
    public String getTitle() {
        return this.title;
    }

    public int getPlayApiVersion() {
        return this.playApiVersion;
    }

    public String getPlayAuthToken() {
        return this.playAuthToken;
    }

    public String getAuthorization() {
        return this.authorization;
    }

    public String getPtoken() {
        return this.ptoken;
    }

    public String getEnCodedKey() {
        return this.enCodedKey;
    }

    public String getDecryptionKey() {
        return this.decryptionKey;
    }

    public String getTag() {
        return this.tag;
    }

    public String getSubTag() {
        return this.subTag;
    }

    public PlayEntity setPlaySettings(PlaySettings playSettings) {
        this.playSettings = playSettings;
        return this;
    }

    public PlaySettings getPlaySettings() {
        return this.playSettings;
    }

    public boolean isPortrait() {
        return this.portrait;
    }

    public PlayEntity setPortrait(boolean z) {
        this.portrait = z;
        return this;
    }

    public PlayEntity setLocalVideoSource(a aVar) {
        this.localVideoSource = aVar;
        return this;
    }

    public a getLocalVideoSource() {
        return this.localVideoSource;
    }

    public PlayEntity setRotateToFullScreenEnable(boolean z) {
        this.rotateToFullScreenEnable = z;
        return this;
    }

    public boolean isRotateToFullScreenEnable() {
        return this.rotateToFullScreenEnable;
    }

    public PlayEntity setMusicUrl(String str) {
        this.musicUrl = str;
        return this;
    }

    public String getMusicUrl() {
        return this.musicUrl;
    }

    public PlayEntity setMusicPath(String str) {
        this.musicPath = str;
        return this;
    }

    public String getMusicPath() {
        return this.musicPath;
    }

    public boolean isMusic() {
        return !TextUtils.isEmpty(this.musicUrl);
    }

    @Deprecated
    public DataSource getDataSource() {
        return this.dataSource;
    }

    @Deprecated
    public PlayEntity setDataSource(DataSource dataSource) {
        this.dataSource = (DataSource) ZeusTransformUtils.wrapperContextForParams(dataSource, DataSource.class, "com.byted.broadcast.lite");
        return this;
    }

    public boolean isUseQualityToChooseVideoInfo() {
        return this.useQualityToChooseVideoInfo;
    }

    public void setUseQualityToChooseVideoInfo(boolean z) {
        this.useQualityToChooseVideoInfo = z;
    }

    public String getDirectUrlUseDataLoader() {
        return this.directUrlUseDataLoader;
    }

    public void setDirectUrlUseDataLoader(String str) {
        this.directUrlUseDataLoader = str;
    }

    public String getPreloadTaskKey() {
        return this.preloadTaskKey;
    }

    public void setPreloadTaskKey(String str) {
        this.preloadTaskKey = str;
    }
}
