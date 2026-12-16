package com.facebook.imagepipeline.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.common.internal.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ProgressiveJpegParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private boolean g;
    private final com.facebook.common.f.a h;
    private int c = 0;
    private int b = 0;
    private int d = 0;
    private int f = 0;
    private int e = 0;
    private int a = 0;

    private static boolean a(int i) {
        if (i == 1) {
            return false;
        }
        return ((i >= 208 && i <= 215) || i == 217 || i == 216) ? false : true;
    }

    public f(com.facebook.common.f.a aVar) {
        this.h = (com.facebook.common.f.a) ZeusTransformUtils.preCheckCast(h.a((com.facebook.common.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.common.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.facebook.common.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean a(com.facebook.imagepipeline.g.e eVar) {
        if (this.a == 6 || eVar.s() <= this.c) {
            return false;
        }
        com.facebook.common.f.g gVar = new com.facebook.common.f.g(eVar.d(), this.h.a(16384), this.h);
        try {
            com.facebook.common.j.d.a(gVar, this.c);
            return a(gVar);
        } catch (IOException e) {
            m.b(e);
            return false;
        } finally {
            com.facebook.common.internal.b.a(gVar);
        }
    }

    private boolean a(InputStream inputStream) {
        int read;
        int i = this.e;
        while (this.a != 6 && (read = inputStream.read()) != -1) {
            try {
                int i2 = this.c + 1;
                this.c = i2;
                if (this.g) {
                    this.a = 6;
                    this.g = false;
                    return false;
                }
                int i3 = this.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    this.a = 5;
                                } else if (i3 == 5) {
                                    int i4 = ((this.b << 8) + read) - 2;
                                    com.facebook.common.j.d.a(inputStream, i4);
                                    this.c += i4;
                                    this.a = 2;
                                } else {
                                    h.b(false);
                                }
                            } else if (read == 255) {
                                this.a = 3;
                            } else if (read == 0) {
                                this.a = 2;
                            } else if (read == 217) {
                                this.g = true;
                                b(i2 - 2);
                                this.a = 2;
                            } else {
                                if (read == 218) {
                                    b(i2 - 2);
                                }
                                if (a(read)) {
                                    this.a = 4;
                                } else {
                                    this.a = 2;
                                }
                            }
                        } else if (read == 255) {
                            this.a = 3;
                        }
                    } else if (read == 216) {
                        this.a = 2;
                    } else {
                        this.a = 6;
                    }
                } else if (read == 255) {
                    this.a = 1;
                } else {
                    this.a = 6;
                }
                this.b = read;
            } catch (IOException e) {
                m.b(e);
            }
        }
        return (this.a == 6 || this.e == i) ? false : true;
    }

    private void b(int i) {
        int i2 = this.d;
        if (i2 > 0) {
            this.f = i;
        }
        this.d = i2 + 1;
        this.e = i2;
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.e;
    }

    public boolean c() {
        return this.g;
    }
}
