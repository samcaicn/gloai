package com.android.internal.telephony.util;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class RemoteCallbackListExt<E extends IInterface> extends RemoteCallbackList<E> {
    public void broadcastAction(Consumer<E> action) {
        int itemCount = beginBroadcast();
        for (int i = 0; i < itemCount; i++) {
            try {
                action.accept(getBroadcastItem(i));
            } finally {
                finishBroadcast();
            }
        }
    }
}
