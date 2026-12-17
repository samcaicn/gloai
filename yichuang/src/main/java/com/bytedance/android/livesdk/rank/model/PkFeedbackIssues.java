package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PkFeedbackData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\\PkFeedbackIssues\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\\PkFeedbackIssues\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\u0010\bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/rank/model/PkFeedbackIssues;", "", "issueCategories", "", "Lcom/bytedance/android/livesdk/rank/model/IssueCategory;", "pkIssueCategory", "issuesList", "Lcom/bytedance/android/livesdk/rank/model/IssueCategoryV2;", "(Ljava/util/List;Lcom/bytedance/android/livesdk/rank/model/IssueCategory;Ljava/util/List;)V", "getIssueCategories", "()Ljava/util/List;", "setIssueCategories", "(Ljava/util/List;)V", "getIssuesList", "setIssuesList", "getPkIssueCategory", "()Lcom/bytedance/android/livesdk/rank/model/IssueCategory;", "setPkIssueCategory", "(Lcom/bytedance/android/livesdk/rank/model/IssueCategory;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liverank-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.model.PkFeedbackIssues, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class PkFeedbackIssues {

    /* renamed from: a, reason: from toString */
    @SerializedName("issue_categories")
    private List<IssueCategory> issueCategories;

    /* renamed from: b, reason: from toString */
    @SerializedName("dislike_rival_issue_category")
    private IssueCategory pkIssueCategory;

    /* renamed from: c, reason: from toString */
    @SerializedName("issues")
    private List<IssueCategoryV2> issuesList;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PkFeedbackIssues.class)) {
            return false;
        }
        PkFeedbackIssues pkFeedbackIssues = (PkFeedbackIssues) ZeusTransformUtils.preCheckCast(other, PkFeedbackIssues.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return kotlin.jvm.internal.l.a(this.issueCategories, pkFeedbackIssues.issueCategories) && kotlin.jvm.internal.l.a(this.pkIssueCategory, pkFeedbackIssues.pkIssueCategory) && kotlin.jvm.internal.l.a(this.issuesList, pkFeedbackIssues.issuesList);
    }

    public int hashCode() {
        List<IssueCategory> list = this.issueCategories;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        IssueCategory issueCategory = this.pkIssueCategory;
        int hashCode2 = (hashCode + (issueCategory != null ? issueCategory.hashCode() : 0)) * 31;
        List<IssueCategoryV2> list2 = this.issuesList;
        return hashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "PkFeedbackIssues(issueCategories=" + this.issueCategories + ", pkIssueCategory=" + this.pkIssueCategory + ", issuesList=" + this.issuesList + ")";
    }

    public final List<IssueCategoryV2> a() {
        return this.issuesList;
    }
}
