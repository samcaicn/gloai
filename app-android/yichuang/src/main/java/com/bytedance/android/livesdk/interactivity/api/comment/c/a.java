package com.bytedance.android.livesdk.interactivity.api.comment.c;

import android.app.Activity;
import java.util.Map;

/* compiled from: ILiveInputDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface a {

    /* compiled from: ILiveInputDialog.java */
    /* renamed from: com.bytedance.android.livesdk.interactivity.api.comment.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0149a {
        void a();

        void a(boolean z);

        boolean b();
    }

    /* compiled from: ILiveInputDialog.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(com.bytedance.android.livesdk.interactivity.api.comment.c.b bVar);

        void a(String str, long j, boolean z);

        void a(String str, boolean z, int i, boolean z2, String str2, Map<String, Object> map);
    }

    void a();

    void a(Activity activity, String str);

    void a(b bVar);

    void a(com.bytedance.ies.sdk.widgets.a aVar);

    void a(String str);

    void a(boolean z);

    void b(boolean z);

    void dismissAllowingStateLoss();
}
