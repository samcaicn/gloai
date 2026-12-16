package com.bytedance.forest.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.ResourceReporter;
import com.bytedance.forest.utils.MemoryUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: ForestInputStreamWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\u0014\u0010\u0014\u001a\u00020\u00102\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\u0012\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\"\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/forest/model/ForestInputStreamWrapper;", "Ljava/io/InputStream;", "response", "Lcom/bytedance/forest/model/Response;", "inputStream", "(Lcom/bytedance/forest/model/Response;Ljava/io/InputStream;)V", "dataValid", "", "Ljava/lang/Boolean;", "enableMemoryCache", "originData", "", "", "available", "", "close", "", "mark", "readlimit", "markSupported", "onException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "read", "b", "", "off", "len", "reset", "skip", "", "n", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ForestInputStreamWrapper extends InputStream {
    private List<Byte> a;
    private Boolean b;
    private final boolean c;
    private final Response d;
    private final InputStream e;

    public ForestInputStreamWrapper(Response response, InputStream inputStream) {
        l.d(response, "response");
        l.d(inputStream, "inputStream");
        this.d = response;
        this.e = inputStream;
        this.a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (!response.getRequest().getP() || response.getFrom() == ResourceFrom.MEMORY || response.getFrom() == ResourceFrom.BUILTIN) ? false : true;
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            int read = this.e.read();
            if (!this.c) {
                this.b = false;
                return read;
            }
            if (read != -1 && (!l.a(this.b, false))) {
                try {
                    this.a.add(Byte.valueOf((byte) read));
                } catch (OutOfMemoryError unused) {
                    this.a.clear();
                    this.b = false;
                }
            }
            if (read == -1 && (!l.a(this.b, false))) {
                this.b = true;
            }
            return read;
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void a(Exception exc) {
        this.b = false;
        this.a.clear();
        ResourceReporter.a.a(this.d, (Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // java.io.InputStream
    public int read(byte[] b) {
        try {
            int read = this.e.read(b);
            if (!this.c) {
                this.b = false;
                return read;
            }
            if (b != null) {
                if ((!(b.length == 0)) && read > 0 && (!l.a(this.b, false))) {
                    try {
                        if (read == b.length) {
                            this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(j.a(b), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        } else {
                            this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(j.a(b).subList(0, read), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                    } catch (OutOfMemoryError unused) {
                        this.a.clear();
                        this.b = false;
                    }
                }
            }
            if (b != null && ((read == -1 || read < b.length) && (!l.a(this.b, false)))) {
                this.b = true;
            }
            return read;
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] b, int off, int len) {
        try {
            int read = this.e.read(b, off, len);
            if (!this.c) {
                this.b = false;
                return read;
            }
            if (b != null) {
                if ((!(b.length == 0)) && read > 0 && (!l.a(this.b, false))) {
                    try {
                        if (read == b.length) {
                            this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(j.a(b), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        } else {
                            this.a.addAll((Collection) ZeusTransformUtils.preCheckCast(j.a(b).subList(0, read), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                    } catch (OutOfMemoryError unused) {
                        this.a.clear();
                        this.b = false;
                    }
                }
            }
            if (b != null && ((read == -1 || read < len) && (!l.a(this.b, false)))) {
                this.b = true;
            }
            return read;
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResourceReporter.a(ResourceReporter.a, this.d, (Throwable) null, 2, (Object) null);
        try {
            this.e.close();
            if (l.a(this.b, true) && this.c) {
                MemoryUtils.a.a(this.d, s.b((Collection) ZeusTransformUtils.preCheckCast(this.a, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            } else {
                this.a.clear();
            }
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // java.io.InputStream
    public long skip(long n) {
        this.b = false;
        this.a.clear();
        try {
            return this.e.skip(n);
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // java.io.InputStream
    public int available() {
        try {
            return this.e.available();
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // java.io.InputStream
    public void mark(int readlimit) {
        try {
            this.e.mark(readlimit);
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // java.io.InputStream
    public void reset() {
        this.b = false;
        this.a.clear();
        try {
            this.e.reset();
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        try {
            return this.e.markSupported();
        } catch (Exception e) {
            a(e);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
