package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class UserManagerExtImpl implements IUserManagerExt {
    private UserManager mBase;

    public UserManagerExtImpl(Object base) {
        this.mBase = (UserManager) base;
    }

    public boolean isMultiAppUserId(int userId) {
        return 999 == userId;
    }
}
