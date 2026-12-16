package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.g;
import com.bytedance.android.livehostapi.platform.base.IBaseHostUser;
import com.bytedance.android.livehostapi.platform.depend.user.FollowChangedCallback;
import com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livehostapi.platform.depend.user.IResultCallback;
import com.bytedance.android.livehostapi.platform.depend.user.UserChangedCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostUser extends IBaseHostUser {
    public static final int FROM_FOLLOW = 1;
    public static final int FROM_LIVE_COMMENT_PROMOTION = 18;
    public static final int FROM_REDPACKET = 5;

    @Deprecated
    public static final int MESSAGE_NICKNAME_DUPLICATE = 20014;

    @Deprecated
    public static final int MESSAGE_NICKNAME_DUPLICATE_2 = 20041;

    boolean hasLivePermission();

    long hostUserId();

    String hostUserIdentifier();

    void hostUserLogin(Activity activity, ILoginCallback iLoginCallback);

    boolean interceptOperation(String str);

    boolean isLogin();

    void loadRecentContact(int i, g gVar);

    void login(FragmentActivity fragmentActivity, ILoginCallback iLoginCallback, String str, String str2, int i, String str3, String str4, String str5);

    void markAsOutOfDate(boolean z);

    void onFollowStatusChanged(int i, String str, boolean z);

    void registerCurrentUserUpdateListener(UserChangedCallback userChangedCallback);

    void registerFollowStatusListener(FollowChangedCallback followChangedCallback);

    void requestLivePermission(ILivePermissionCallback iLivePermissionCallback);

    void setRoomAttrsAdminFlag(int i);

    void unFollowWithConfirm(Activity activity, int i, String str, IResultCallback iResultCallback);

    void unRegisterCurrentUserUpdateListener(UserChangedCallback userChangedCallback);

    void unRegisterFollowStatusListener(FollowChangedCallback followChangedCallback);
}
