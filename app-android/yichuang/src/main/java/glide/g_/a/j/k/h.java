package glide.g_.a.j.k;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* compiled from: DiskCacheStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f78155a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final h f78156b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final h f78157c = new c();

    /* renamed from: d, reason: collision with root package name */
    public static final h f78158d = new d();

    /* renamed from: e, reason: collision with root package name */
    public static final h f78159e = new e();

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a extends h {
        @Override // glide.g_.a.j.k.h
        public boolean a() {
            return true;
        }

        @Override // glide.g_.a.j.k.h
        public boolean b() {
            return true;
        }

        @Override // glide.g_.a.j.k.h
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // glide.g_.a.j.k.h
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b extends h {
        @Override // glide.g_.a.j.k.h
        public boolean a() {
            return false;
        }

        @Override // glide.g_.a.j.k.h
        public boolean b() {
            return false;
        }

        @Override // glide.g_.a.j.k.h
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // glide.g_.a.j.k.h
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c extends h {
        @Override // glide.g_.a.j.k.h
        public boolean a() {
            return true;
        }

        @Override // glide.g_.a.j.k.h
        public boolean b() {
            return false;
        }

        @Override // glide.g_.a.j.k.h
        public boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // glide.g_.a.j.k.h
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class d extends h {
        @Override // glide.g_.a.j.k.h
        public boolean a() {
            return false;
        }

        @Override // glide.g_.a.j.k.h
        public boolean b() {
            return true;
        }

        @Override // glide.g_.a.j.k.h
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // glide.g_.a.j.k.h
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class e extends h {
        @Override // glide.g_.a.j.k.h
        public boolean a() {
            return true;
        }

        @Override // glide.g_.a.j.k.h
        public boolean b() {
            return true;
        }

        @Override // glide.g_.a.j.k.h
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // glide.g_.a.j.k.h
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
