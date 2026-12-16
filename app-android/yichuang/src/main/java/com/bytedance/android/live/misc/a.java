package com.bytedance.android.live.misc;

import com.bytedance.android.livesdk.init.EmojiRefreshTask;
import com.bytedance.android.livesdk.init.GeckoInitTask;
import com.bytedance.android.livesdk.init.InternalServiceInitTask;
import com.bytedance.android.livesdk.init.LightenInitTask;
import com.bytedance.android.livesdk.init.LynxInitTask;
import com.bytedance.android.livesdk.init.MonitorInitTask;
import com.bytedance.android.livesdk.init.ProtoDecoderInjectTask;
import com.bytedance.android.livesdk.init.TTCjInitTask;
import com.bytedance.android.livesdk.init.TaskManagerInitTask;
import com.bytedance.android.livesdk.launch.b;

/* compiled from: LiveTask$$livesdk.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a() {
        b.a().a(10, new LynxInitTask());
        b.a().a(6, new GeckoInitTask());
        b.a().a(12, new EmojiRefreshTask());
        b.a().a(2, new InternalServiceInitTask());
        b.a().a(8, new LightenInitTask());
        b.a().a(7, new ProtoDecoderInjectTask());
        b.a().a(4, new TaskManagerInitTask());
        b.a().a(5, new TTCjInitTask());
        b.a().a(3, new MonitorInitTask());
    }
}
