package com.bytedance.android.livesdkapi.depend.livestream.avatar;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.j;
import com.bytedance.android.livesdkapi.depend.IDependency;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IAvatarUploadService extends IDependency {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface AvatarCallBack {
        void onFail(Exception exc);

        void onSuccess(j jVar);
    }

    boolean hookActivityResult(int i, int i2, Intent intent);

    void onDestroy();

    void startChooseAvatar(Activity activity, AvatarCallBack avatarCallBack, String str);

    void startChooseAvatar(DialogFragment dialogFragment, AvatarCallBack avatarCallBack, String str);

    void startChooseAvatar(Fragment fragment, AvatarCallBack avatarCallBack, String str);
}
