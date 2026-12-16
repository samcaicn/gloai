package android.app;

import android.os.RemoteException;
import com.oplus.favorite.IOplusFavoriteQueryCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusDirectActivityManager {
    void favoriteQueryRule(String str, IOplusFavoriteQueryCallback iOplusFavoriteQueryCallback) throws RemoteException;
}
