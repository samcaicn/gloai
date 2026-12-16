package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.g;
import com.bytedance.android.livehostapi.platform.depend.user.FollowChangedCallback;
import com.bytedance.android.livehostapi.platform.depend.user.ILivePermissionCallback;
import com.bytedance.android.livehostapi.platform.depend.user.ILoginCallback;
import com.bytedance.android.livehostapi.platform.depend.user.IResultCallback;
import com.bytedance.android.livehostapi.platform.depend.user.UserChangedCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostUser implements IHostUser {
    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public boolean hasLivePermission() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public long hostUserId() {
        return 0L;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public String hostUserIdentifier() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public boolean interceptOperation(String str) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public boolean isLogin() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void markAsOutOfDate(boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void onFollowStatusChanged(int i, String str, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void registerCurrentUserUpdateListener(UserChangedCallback userChangedCallback) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void registerFollowStatusListener(FollowChangedCallback followChangedCallback) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void requestLivePermission(ILivePermissionCallback iLivePermissionCallback) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void setRoomAttrsAdminFlag(int i) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void unRegisterCurrentUserUpdateListener(UserChangedCallback userChangedCallback) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void unRegisterFollowStatusListener(FollowChangedCallback followChangedCallback) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void login(FragmentActivity fragmentActivity, ILoginCallback iLoginCallback, String str, String str2, int i, String str3, String str4, String str5) {
        ((ILoginCallback) ZeusTransformUtils.wrapperContextForParams(iLoginCallback, ILoginCallback.class, "com.byted.broadcast.lite")).onCancel(new IllegalAccessException("should not use this login"));
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void unFollowWithConfirm(Activity activity, int i, String str, IResultCallback iResultCallback) {
        IResultCallback iResultCallback2 = (IResultCallback) ZeusTransformUtils.wrapperContextForParams(iResultCallback, IResultCallback.class, "com.byted.broadcast.lite");
        if (iResultCallback2 != null) {
            iResultCallback2.onConfirm();
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void loadRecentContact(int i, g gVar) {
        ((g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite")).a(new ArrayList());
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostUser
    public void hostUserLogin(Activity activity, ILoginCallback iLoginCallback) {
        ((ILoginCallback) ZeusTransformUtils.wrapperContextForParams(iLoginCallback, ILoginCallback.class, "com.byted.broadcast.lite")).onCancel(new IllegalStateException("not impl"));
    }
}
