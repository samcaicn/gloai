package com.ttnet.org.chromium.base;

import android.os.Process;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class UserDataHost {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long mThreadId = Process.myTid();
    private HashMap<Class<? extends UserData>, UserData> mUserDataMap = new HashMap<>();

    private void checkThreadAndState() {
    }

    public void destroy() {
        checkThreadAndState();
        HashMap<Class<? extends UserData>, UserData> hashMap = this.mUserDataMap;
        this.mUserDataMap = null;
        Iterator<UserData> it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((UserData) ZeusTransformUtils.preCheckCast(it.next(), UserData.class, "com.byted.broadcast.lite")).destroy();
        }
    }

    public <T extends UserData> T getUserData(Class<T> cls) {
        checkThreadAndState();
        return (T) ZeusTransformUtils.preCheckCast(cls.cast(this.mUserDataMap.get(cls)), UserData.class, "com.byted.broadcast.lite");
    }

    public <T extends UserData> T removeUserData(Class<T> cls) {
        checkThreadAndState();
        return (T) ZeusTransformUtils.preCheckCast(cls.cast(this.mUserDataMap.remove(cls)), UserData.class, "com.byted.broadcast.lite");
    }

    public <T extends UserData> T setUserData(Class<T> cls, T t) {
        UserData userData = (UserData) ZeusTransformUtils.wrapperContextForParams(t, UserData.class, "com.byted.broadcast.lite");
        checkThreadAndState();
        this.mUserDataMap.put(cls, userData);
        return (T) getUserData(cls);
    }
}
