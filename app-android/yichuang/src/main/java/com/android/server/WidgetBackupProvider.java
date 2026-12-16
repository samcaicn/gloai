package com.android.server;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface WidgetBackupProvider {
    List<String> getWidgetParticipants(int i);

    byte[] getWidgetState(String str, int i);

    void restoreWidgetState(String str, byte[] bArr, int i);

    void systemRestoreFinished(int i);

    void systemRestoreStarting(int i);
}
