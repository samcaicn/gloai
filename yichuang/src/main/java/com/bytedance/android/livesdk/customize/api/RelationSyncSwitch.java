package com.bytedance.android.livesdk.customize.api;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: RelationSyncSwitch.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/customize/api/RelationSyncSwitch;", "", "followerSync", "", "followedSync", "followerScope", "(ZZZ)V", "getFollowedSync", "()Z", "setFollowedSync", "(Z)V", "getFollowerScope", "setFollowerScope", "getFollowerSync", "setFollowerSync", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RelationSyncSwitch {

    @SerializedName("followed_sync")
    private boolean followedSync;

    @SerializedName("follower_scope")
    private boolean followerScope;

    @SerializedName("follower_sync")
    private boolean followerSync;

    public RelationSyncSwitch() {
        this(false, false, false, 7, null);
    }

    public RelationSyncSwitch(boolean z, boolean z2, boolean z3) {
        this.followerSync = z;
        this.followedSync = z2;
        this.followerScope = z3;
    }

    public final boolean getFollowerSync() {
        return this.followerSync;
    }

    public final void setFollowerSync(boolean z) {
        this.followerSync = z;
    }

    public final boolean getFollowedSync() {
        return this.followedSync;
    }

    public final void setFollowedSync(boolean z) {
        this.followedSync = z;
    }

    public /* synthetic */ RelationSyncSwitch(boolean z, boolean z2, boolean z3, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }

    public final boolean getFollowerScope() {
        return this.followerScope;
    }

    public final void setFollowerScope(boolean z) {
        this.followerScope = z;
    }
}
