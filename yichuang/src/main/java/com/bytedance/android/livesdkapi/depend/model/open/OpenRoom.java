package com.bytedance.android.livesdkapi.depend.model.open;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenRoom.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0015HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J\u0095\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u00108\u001a\u00020\u00152\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\nHÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "", "owner", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenUser;", AppConstants.BUNDLE_TITLE, "", "contentLabel", "Lcom/bytedance/android/live/base/model/ImageModel;", "operationLabel", "status", "", "coverUrls", "", "audienceCount", "streamUrl", "Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "id", "", "resId", "logPb", "enableDislike", "", "(Lcom/bytedance/android/livesdkapi/depend/model/open/OpenUser;Ljava/lang/String;Lcom/bytedance/android/live/base/model/ImageModel;Lcom/bytedance/android/live/base/model/ImageModel;ILjava/util/List;ILcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;JLjava/lang/String;Ljava/lang/String;Z)V", "getAudienceCount", "()I", "getContentLabel", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getCoverUrls", "()Ljava/util/List;", "getEnableDislike", "()Z", "getId", "()J", "getLogPb", "()Ljava/lang/String;", "getOperationLabel", "getOwner", "()Lcom/bytedance/android/livesdkapi/depend/model/open/OpenUser;", "getResId", "getStatus", "getStreamUrl", "()Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "getTitle", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class OpenRoom {

    @SerializedName("audience_count")
    private final int audienceCount;

    @SerializedName("content_label")
    private final ImageModel contentLabel;

    @SerializedName(LynxVideoManagerLite.COVER)
    private final List<String> coverUrls;

    @SerializedName("enable_dislike")
    private final boolean enableDislike;

    @SerializedName("id")
    private final long id;

    @SerializedName(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB)
    private final String logPb;

    @SerializedName("operation_label")
    private final ImageModel operationLabel;

    @SerializedName("owner")
    private final OpenUser owner;

    @SerializedName(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID)
    private final String resId;

    @SerializedName("status")
    private final int status;

    @SerializedName("stream_url")
    private final StreamUrl streamUrl;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    private final String title;

    public static /* synthetic */ OpenRoom copy$default(OpenRoom openRoom, OpenUser openUser, String str, ImageModel imageModel, ImageModel imageModel2, int i, List list, int i2, StreamUrl streamUrl, long j, String str2, String str3, boolean z, int i3, Object obj) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        OpenUser openUser2 = (i3 & 1) != 0 ? openRoom.owner : openUser;
        String str4 = (i3 & 2) != 0 ? openRoom.title : str;
        ImageModel imageModel3 = (i3 & 4) != 0 ? openRoom.contentLabel : imageModel;
        ImageModel imageModel4 = (i3 & 8) != 0 ? openRoom.operationLabel : imageModel2;
        int i4 = (i3 & 16) != 0 ? openRoom.status : i;
        if ((i3 & 32) != 0) {
            list2 = openRoom.coverUrls;
        }
        return openRoom.copy(openUser2, str4, imageModel3, imageModel4, i4, list2, (i3 & 64) != 0 ? openRoom.audienceCount : i2, (i3 & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? openRoom.streamUrl : streamUrl, (i3 & 256) != 0 ? openRoom.id : j, (i3 & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) != 0 ? openRoom.resId : str2, (i3 & BytePatchException.ErrorCode.modifySameFile) != 0 ? openRoom.logPb : str3, (i3 & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O) != 0 ? openRoom.enableDislike : z);
    }

    /* renamed from: component1, reason: from getter */
    public final OpenUser getOwner() {
        return this.owner;
    }

    /* renamed from: component10, reason: from getter */
    public final String getResId() {
        return this.resId;
    }

    /* renamed from: component11, reason: from getter */
    public final String getLogPb() {
        return this.logPb;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getEnableDislike() {
        return this.enableDislike;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final ImageModel getContentLabel() {
        return this.contentLabel;
    }

    /* renamed from: component4, reason: from getter */
    public final ImageModel getOperationLabel() {
        return this.operationLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final List<String> component6() {
        return this.coverUrls;
    }

    /* renamed from: component7, reason: from getter */
    public final int getAudienceCount() {
        return this.audienceCount;
    }

    /* renamed from: component8, reason: from getter */
    public final StreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    /* renamed from: component9, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final OpenRoom copy(OpenUser owner, String title, ImageModel contentLabel, ImageModel operationLabel, int status, List<String> coverUrls, int audienceCount, StreamUrl streamUrl, long id, String resId, String logPb, boolean enableDislike) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(coverUrls, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(streamUrl, "streamUrl");
        return new OpenRoom(owner, title, contentLabel, operationLabel, status, list, audienceCount, streamUrl, id, resId, logPb, enableDislike);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, OpenRoom.class)) {
            return false;
        }
        OpenRoom openRoom = (OpenRoom) ZeusTransformUtils.preCheckCast(other, OpenRoom.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.owner, openRoom.owner) && l.a(this.title, openRoom.title) && l.a(this.contentLabel, openRoom.contentLabel) && l.a(this.operationLabel, openRoom.operationLabel) && this.status == openRoom.status && l.a(this.coverUrls, openRoom.coverUrls) && this.audienceCount == openRoom.audienceCount && l.a(this.streamUrl, openRoom.streamUrl) && this.id == openRoom.id && l.a(this.resId, openRoom.resId) && l.a(this.logPb, openRoom.logPb) && this.enableDislike == openRoom.enableDislike;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        OpenUser openUser = this.owner;
        int hashCode = (openUser != null ? openUser.hashCode() : 0) * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        ImageModel imageModel = this.contentLabel;
        int hashCode3 = (hashCode2 + (imageModel != null ? imageModel.hashCode() : 0)) * 31;
        ImageModel imageModel2 = this.operationLabel;
        int hashCode4 = (((hashCode3 + (imageModel2 != null ? imageModel2.hashCode() : 0)) * 31) + this.status) * 31;
        List<String> list = this.coverUrls;
        int hashCode5 = (((hashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.audienceCount) * 31;
        StreamUrl streamUrl = this.streamUrl;
        int hashCode6 = (((hashCode5 + (streamUrl != null ? streamUrl.hashCode() : 0)) * 31) + hashCode.hashCode(this.id)) * 31;
        String str2 = this.resId;
        int hashCode7 = (hashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.logPb;
        int hashCode8 = (hashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z = this.enableDislike;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode8 + i;
    }

    public String toString() {
        return "OpenRoom(owner=" + this.owner + ", title=" + this.title + ", contentLabel=" + this.contentLabel + ", operationLabel=" + this.operationLabel + ", status=" + this.status + ", coverUrls=" + this.coverUrls + ", audienceCount=" + this.audienceCount + ", streamUrl=" + this.streamUrl + ", id=" + this.id + ", resId=" + this.resId + ", logPb=" + this.logPb + ", enableDislike=" + this.enableDislike + ")";
    }

    public OpenRoom(OpenUser openUser, String str, ImageModel imageModel, ImageModel imageModel2, int i, List<String> list, int i2, StreamUrl streamUrl, long j, String str2, String str3, boolean z) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(streamUrl, "streamUrl");
        this.owner = openUser;
        this.title = str;
        this.contentLabel = imageModel;
        this.operationLabel = imageModel2;
        this.status = i;
        this.coverUrls = list2;
        this.audienceCount = i2;
        this.streamUrl = streamUrl;
        this.id = j;
        this.resId = str2;
        this.logPb = str3;
        this.enableDislike = z;
    }

    public final OpenUser getOwner() {
        return this.owner;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ImageModel getContentLabel() {
        return this.contentLabel;
    }

    public final ImageModel getOperationLabel() {
        return this.operationLabel;
    }

    public final int getStatus() {
        return this.status;
    }

    public final List<String> getCoverUrls() {
        return this.coverUrls;
    }

    public final int getAudienceCount() {
        return this.audienceCount;
    }

    public final StreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final String getResId() {
        return this.resId;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final boolean getEnableDislike() {
        return this.enableDislike;
    }
}
