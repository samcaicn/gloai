package com.bytedance.android.livehostapi.business.depend.miniapp;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: AnchorLiveData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u001e\u0010\u001b\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\fR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\fR\u001e\u0010 \u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\"\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\fR \u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\fR\u0013\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\fR\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\f\"\u0004\b3\u0010+R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R \u00106\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\f\"\u0004\b8\u0010+R \u00109\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010+R \u0010<\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010+R \u0010?\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010+¨\u0006B"}, d2 = {"Lcom/bytedance/android/livehostapi/business/depend/miniapp/AnchorLiveData;", "", "type", "", "anchorJsonStr", "", IHostAction.BUNDLE_TITLE, "name", "icon", "id", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnchorJsonStr", "()Ljava/lang/String;", "canModifyMiniappCover", "", "getCanModifyMiniappCover", "()Z", "setCanModifyMiniappCover", "(Z)V", "coverReviewStatus", "Lcom/bytedance/android/livehostapi/business/depend/miniapp/ReviewStatus;", "getCoverReviewStatus", "()Lcom/bytedance/android/livehostapi/business/depend/miniapp/ReviewStatus;", "setCoverReviewStatus", "(Lcom/bytedance/android/livehostapi/business/depend/miniapp/ReviewStatus;)V", "extra", "getExtra", "hadUserChosenCover", "getHadUserChosenCover", "setHadUserChosenCover", "getIcon", "getId", "isIntroducingStamp", "setIntroducingStamp", "isSensitiveTitle", "()Ljava/lang/Boolean;", "setSensitiveTitle", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getName", "oldCoverMiniappImageUri", "getOldCoverMiniappImageUri", "setOldCoverMiniappImageUri", "(Ljava/lang/String;)V", "schema", "getSchema", "snapShotLocalPath", "getSnapShotLocalPath", "stampJson", "Lorg/json/JSONObject;", "getTitle", "setTitle", "getType", "()I", "uploadedMiniappCoverPath", "getUploadedMiniappCoverPath", "setUploadedMiniappCoverPath", "uploadedMiniappCoverUrl", "getUploadedMiniappCoverUrl", "setUploadedMiniappCoverUrl", "uploadedSnapshotPath", "getUploadedSnapshotPath", "setUploadedSnapshotPath", "uploadedSnapshotUrl", "getUploadedSnapshotUrl", "setUploadedSnapshotUrl", "hostapp-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorLiveData {

    @SerializedName("anchorJsonStr")
    private final String anchorJsonStr;

    @SerializedName("canModifyMiniappCover")
    private boolean canModifyMiniappCover;

    @SerializedName("coverReviewStatus")
    private ReviewStatus coverReviewStatus;
    private final String extra;

    @SerializedName("hadUserChosenCover")
    private boolean hadUserChosenCover;

    @SerializedName("icon")
    private final String icon;

    @SerializedName("id")
    private final String id;

    @SerializedName("isIntroducingStamp")
    private boolean isIntroducingStamp;

    @SerializedName("isSensitiveTitle")
    private Boolean isSensitiveTitle;

    @SerializedName("name")
    private final String name;

    @SerializedName("oldCoverMiniappImageUri")
    private String oldCoverMiniappImageUri;
    private final String schema;
    private final String snapShotLocalPath;
    private JSONObject stampJson;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    private String title;

    @SerializedName("type")
    private final int type;

    @SerializedName("uploadedMiniappCoverPath")
    private String uploadedMiniappCoverPath;

    @SerializedName("uploadedMiniappCoverUrl")
    private String uploadedMiniappCoverUrl;

    @SerializedName("uploadedSnapshotPath")
    private String uploadedSnapshotPath;

    @SerializedName("uploadedSnapshotUrl")
    private String uploadedSnapshotUrl;

    public AnchorLiveData(int i) {
        this(i, null, null, null, null, null, 62, null);
    }

    public AnchorLiveData(int i, String str) {
        this(i, str, null, null, null, null, 60, null);
    }

    public AnchorLiveData(int i, String str, String str2) {
        this(i, str, str2, null, null, null, 56, null);
    }

    public AnchorLiveData(int i, String str, String str2, String str3) {
        this(i, str, str2, str3, null, null, 48, null);
    }

    public AnchorLiveData(int i, String str, String str2, String str3, String str4) {
        this(i, str, str2, str3, str4, null, 32, null);
    }

    public AnchorLiveData(int i, String str, String str2, String str3, String str4, String str5) {
        this.type = i;
        this.anchorJsonStr = str;
        this.title = str2;
        this.name = str3;
        this.icon = str4;
        this.id = str5;
        this.uploadedSnapshotUrl = "";
        this.uploadedSnapshotPath = "";
        this.isSensitiveTitle = false;
        this.uploadedMiniappCoverUrl = "";
        this.uploadedMiniappCoverPath = "";
        this.canModifyMiniappCover = true;
        this.oldCoverMiniappImageUri = "";
        this.coverReviewStatus = ReviewStatus.REVIEW_PASS;
        JSONObject jSONObject = new JSONObject(str);
        this.stampJson = jSONObject;
        this.snapShotLocalPath = jSONObject != null ? jSONObject.optString("snapShotUrl") : null;
        JSONObject jSONObject2 = this.stampJson;
        this.schema = jSONObject2 != null ? jSONObject2.optString("schema") : null;
        JSONObject jSONObject3 = this.stampJson;
        this.extra = jSONObject3 != null ? jSONObject3.optString("extra") : null;
    }

    public final int getType() {
        return this.type;
    }

    public final String getAnchorJsonStr() {
        return this.anchorJsonStr;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getName() {
        return this.name;
    }

    public final String getIcon() {
        return this.icon;
    }

    public /* synthetic */ AnchorLiveData(int i, String str, String str2, String str3, String str4, String str5, int i2, g gVar) {
        this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) == 0 ? str5 : "");
    }

    public final String getId() {
        return this.id;
    }

    /* renamed from: isIntroducingStamp, reason: from getter */
    public final boolean getIsIntroducingStamp() {
        return this.isIntroducingStamp;
    }

    public final void setIntroducingStamp(boolean z) {
        this.isIntroducingStamp = z;
    }

    public final String getUploadedSnapshotUrl() {
        return this.uploadedSnapshotUrl;
    }

    public final void setUploadedSnapshotUrl(String str) {
        this.uploadedSnapshotUrl = str;
    }

    public final String getUploadedSnapshotPath() {
        return this.uploadedSnapshotPath;
    }

    public final void setUploadedSnapshotPath(String str) {
        this.uploadedSnapshotPath = str;
    }

    /* renamed from: isSensitiveTitle, reason: from getter */
    public final Boolean getIsSensitiveTitle() {
        return this.isSensitiveTitle;
    }

    public final void setSensitiveTitle(Boolean bool) {
        this.isSensitiveTitle = bool;
    }

    public final String getUploadedMiniappCoverUrl() {
        return this.uploadedMiniappCoverUrl;
    }

    public final void setUploadedMiniappCoverUrl(String str) {
        this.uploadedMiniappCoverUrl = str;
    }

    public final String getUploadedMiniappCoverPath() {
        return this.uploadedMiniappCoverPath;
    }

    public final void setUploadedMiniappCoverPath(String str) {
        this.uploadedMiniappCoverPath = str;
    }

    public final boolean getCanModifyMiniappCover() {
        return this.canModifyMiniappCover;
    }

    public final void setCanModifyMiniappCover(boolean z) {
        this.canModifyMiniappCover = z;
    }

    public final String getOldCoverMiniappImageUri() {
        return this.oldCoverMiniappImageUri;
    }

    public final void setOldCoverMiniappImageUri(String str) {
        this.oldCoverMiniappImageUri = str;
    }

    public final boolean getHadUserChosenCover() {
        return this.hadUserChosenCover;
    }

    public final void setHadUserChosenCover(boolean z) {
        this.hadUserChosenCover = z;
    }

    public final ReviewStatus getCoverReviewStatus() {
        return this.coverReviewStatus;
    }

    public final void setCoverReviewStatus(ReviewStatus reviewStatus) {
        l.d(reviewStatus, "<set-?>");
        this.coverReviewStatus = reviewStatus;
    }

    public final String getSnapShotLocalPath() {
        return this.snapShotLocalPath;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getExtra() {
        return this.extra;
    }
}
