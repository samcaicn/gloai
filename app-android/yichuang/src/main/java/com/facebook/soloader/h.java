package com.facebook.soloader;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.soloader.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: ExoSoSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class h extends s {
    public h(Context context, String str) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    @Override // com.facebook.soloader.s
    public s.f a(byte b2) throws IOException {
        return new a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoSoSource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a extends s.f {
        private final b[] b;

        /* JADX WARN: Code restructure failed: missing block: B:37:0x00fd, code lost:
        
            throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r11 + "]");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(com.facebook.soloader.s r20) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 329
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.h.a.<init>(com.facebook.soloader.h, com.facebook.soloader.s):void");
        }

        @Override // com.facebook.soloader.s.f
        public s.b a() throws IOException {
            return new s.b(this.b);
        }

        @Override // com.facebook.soloader.s.f
        public s.d b() throws IOException {
            return new C0134a();
        }

        /* compiled from: ExoSoSource.java */
        /* renamed from: com.facebook.soloader.h$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        private final class C0134a extends s.d {
            private int b;

            private C0134a() {
            }

            @Override // com.facebook.soloader.s.d
            public boolean a() {
                return this.b < a.this.b.length;
            }

            @Override // com.facebook.soloader.s.d
            public s.c b() throws IOException {
                b[] bVarArr = a.this.b;
                int i = this.b;
                this.b = i + 1;
                b bVar = bVarArr[i];
                FileInputStream fileInputStream = new FileInputStream(bVar.a);
                try {
                    return new s.e(bVar, fileInputStream);
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }
        }
    }

    /* compiled from: ExoSoSource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class b extends s.a {
        final File a;

        b(String str, String str2, File file) {
            super(str, str2);
            this.a = file;
        }
    }
}
