package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.schema.interfaces.c;
import java.util.Map;

/* compiled from: ILiveActionHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface b extends IService {
    boolean canHandle(Uri uri);

    d getHandler(Uri uri);

    boolean handle(Context context, Uri uri);

    boolean handle(Context context, String str);

    boolean handleFromHost(Context context, String str, boolean z);

    boolean handleWithoutHost(Context context, String str);

    boolean openRoom(Context context, c.a aVar);

    boolean showUserProfile(String str, Context context);

    boolean showUserProfile(String str, String str2, Map<String, String> map, Context context);
}
