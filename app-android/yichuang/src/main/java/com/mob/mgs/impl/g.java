package com.mob.mgs.impl;

import android.content.Context;
import android.content.Intent;
import com.mob.mgs.OnAppActiveListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g {
    private static OnAppActiveListener a = null;
    private static int b = 1;
    private static volatile boolean c;

    /* renamed from: com.mob.mgs.impl.g$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class AnonymousClass1 extends h {
        public final /* synthetic */ Intent a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Context c;

        public AnonymousClass1(Intent intent, boolean z, Context context) {
            this.a = intent;
            this.b = z;
            this.c = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00c2 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:3:0x0002, B:12:0x00a3, B:14:0x00a9, B:16:0x00af, B:17:0x00be, B:19:0x00c2, B:21:0x00c8, B:22:0x00cb, B:24:0x00d1, B:25:0x00d9, B:27:0x00df, B:32:0x00b5, B:33:0x00ba), top: B:2:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00d1 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:3:0x0002, B:12:0x00a3, B:14:0x00a9, B:16:0x00af, B:17:0x00be, B:19:0x00c2, B:21:0x00c8, B:22:0x00cb, B:24:0x00d1, B:25:0x00d9, B:27:0x00df, B:32:0x00b5, B:33:0x00ba), top: B:2:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00df A[Catch: all -> 0x00f5, TRY_LEAVE, TryCatch #0 {all -> 0x00f5, blocks: (B:3:0x0002, B:12:0x00a3, B:14:0x00a9, B:16:0x00af, B:17:0x00be, B:19:0x00c2, B:21:0x00c8, B:22:0x00cb, B:24:0x00d1, B:25:0x00d9, B:27:0x00df, B:32:0x00b5, B:33:0x00ba), top: B:2:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
        @Override // com.mob.tools.utils.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mob.mgs.impl.g.AnonymousClass1.a():void");
        }
    }

    public static void a(Context context, Intent intent, boolean z) {
        new AnonymousClass1(intent, z, context).start();
    }

    public static void a(OnAppActiveListener onAppActiveListener) {
        a = onAppActiveListener;
    }
}
