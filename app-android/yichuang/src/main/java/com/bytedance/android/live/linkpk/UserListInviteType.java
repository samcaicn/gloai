package com.bytedance.android.live.linkpk;

import kotlin.Metadata;

/* compiled from: UserListInviteType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/linkpk/UserListInviteType;", "", "()V", "ACTIVITY_INVITE_TYPE", "", "FOLLOWED_INVITE_TYPE", "HISTORY_RECORD_INVITE_TYPE", "HOURLY_RANK_GLOBAL_RECOMMEND_INVITE_TYPE", "HOURLY_RANK_REGION_RECOMMEND_INVITE_TYPE", "NOMAL_INVITE_TYPE", "POPULARITY_RANK_RECOMMEND_INVITE_TYPE", "RECENT_INVITE_TYPE", "RECOMMEND_INVITE_TYPE", "SEARCH_INVITE_TYPE", "WHEN_MATCH_SUCCEED_INVITE_TYPE", "toInviteeListString", "", "inviteType", "toListTypeString", "toManualString", "toRankTypeString", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.linkpk.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class UserListInviteType {

    /* renamed from: a, reason: collision with root package name */
    public static final UserListInviteType f4399a = new UserListInviteType();

    public final String a(int i) {
        switch (i) {
            case 1:
                return "mutual_follow";
            case 2:
                return "recommend";
            case 3:
                return "recent";
            case 4:
            default:
                return "other_follow";
            case 5:
                return "search";
            case 6:
                return "hourly_rank";
            case 7:
                return "regional_rank";
            case 8:
                return "history";
            case 9:
                return "campaign";
            case 10:
                return "popularity_rank";
        }
    }

    private UserListInviteType() {
    }

    public final String b(int i) {
        return a(i);
    }

    public final String c(int i) {
        return a(i);
    }

    public final String d(int i) {
        return a(i);
    }
}
