package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PkFeedbackData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JA\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/rank/model/IssueCategoryV2;", "", "issueContent", "", "reportSerialId", "", "subCategoryInputType", "subCategories", "", "feedBackType", "(Ljava/lang/String;IILjava/util/List;I)V", "getFeedBackType", "()I", "setFeedBackType", "(I)V", "getIssueContent", "()Ljava/lang/String;", "setIssueContent", "(Ljava/lang/String;)V", "getReportSerialId", "setReportSerialId", "getSubCategories", "()Ljava/util/List;", "setSubCategories", "(Ljava/util/List;)V", "getSubCategoryInputType", "setSubCategoryInputType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "liverank-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.model.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class IssueCategoryV2 {

    /* renamed from: a, reason: from toString */
    @SerializedName("content")
    private String issueContent;

    /* renamed from: b, reason: from toString */
    @SerializedName("report_serial_id")
    private int reportSerialId;

    /* renamed from: c, reason: from toString */
    @SerializedName("input_type")
    private int subCategoryInputType;

    /* renamed from: d, reason: from toString */
    @SerializedName("sub_categories")
    private List<IssueCategoryV2> subCategories;

    /* renamed from: e, reason: from toString */
    @SerializedName("feedback_type")
    private int feedBackType;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, IssueCategoryV2.class)) {
            return false;
        }
        IssueCategoryV2 issueCategoryV2 = (IssueCategoryV2) ZeusTransformUtils.preCheckCast(other, IssueCategoryV2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return kotlin.jvm.internal.l.a(this.issueContent, issueCategoryV2.issueContent) && this.reportSerialId == issueCategoryV2.reportSerialId && this.subCategoryInputType == issueCategoryV2.subCategoryInputType && kotlin.jvm.internal.l.a(this.subCategories, issueCategoryV2.subCategories) && this.feedBackType == issueCategoryV2.feedBackType;
    }

    public int hashCode() {
        String str = this.issueContent;
        int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.reportSerialId) * 31) + this.subCategoryInputType) * 31;
        List<IssueCategoryV2> list = this.subCategories;
        return ((hashCode + (list != null ? list.hashCode() : 0)) * 31) + this.feedBackType;
    }

    public String toString() {
        return "IssueCategoryV2(issueContent=" + this.issueContent + ", reportSerialId=" + this.reportSerialId + ", subCategoryInputType=" + this.subCategoryInputType + ", subCategories=" + this.subCategories + ", feedBackType=" + this.feedBackType + ")";
    }

    /* renamed from: a, reason: from getter */
    public final String getIssueContent() {
        return this.issueContent;
    }

    /* renamed from: b, reason: from getter */
    public final int getReportSerialId() {
        return this.reportSerialId;
    }

    /* renamed from: c, reason: from getter */
    public final int getSubCategoryInputType() {
        return this.subCategoryInputType;
    }

    public final List<IssueCategoryV2> d() {
        return this.subCategories;
    }

    /* renamed from: e, reason: from getter */
    public final int getFeedBackType() {
        return this.feedBackType;
    }
}
