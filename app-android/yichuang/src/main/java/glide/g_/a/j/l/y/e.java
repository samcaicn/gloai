package glide.g_.a.j.l.y;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import glide.g_.a.j.j.d;
import glide.g_.a.j.l.n;
import glide.g_.a.j.l.o;
import glide.g_.a.j.l.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* compiled from: QMediaStoreUriLoader.java */
@RequiresApi(29)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e<DataT> implements n<Uri, DataT> {
    public final Context a;
    public final n<File, DataT> b;

    /* renamed from: c, reason: collision with root package name */
    public final n<Uri, DataT> f1214c;

    /* renamed from: d, reason: collision with root package name */
    public final Class<DataT> f1215d;

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static abstract class a<DataT> implements o<Uri, DataT> {
        public final Context a;
        public final Class<DataT> b;

        public a(Context context, Class<DataT> cls) {
            this.a = context;
            this.b = cls;
        }

        @Override // glide.g_.a.j.l.o
        @NonNull
        public final n<Uri, DataT> b(@NonNull r rVar) {
            return new e(this.a, rVar.d(File.class, this.b), rVar.d(Uri.class, this.b), this.b);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class d<DataT> implements glide.g_.a.j.j.d<DataT> {
        public static final String[] k = {"_data"};
        public final Context a;
        public final n<File, DataT> b;

        /* renamed from: c, reason: collision with root package name */
        public final n<Uri, DataT> f1216c;

        /* renamed from: d, reason: collision with root package name */
        public final Uri f1217d;

        /* renamed from: e, reason: collision with root package name */
        public final int f1218e;

        /* renamed from: f, reason: collision with root package name */
        public final int f1219f;
        public final glide.g_.a.j.f g;
        public final Class<DataT> h;
        public volatile boolean i;

        @Nullable
        public volatile glide.g_.a.j.j.d<DataT> j;

        public d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i, int i2, glide.g_.a.j.f fVar, Class<DataT> cls) {
            this.a = context.getApplicationContext();
            this.b = nVar;
            this.f1216c = nVar2;
            this.f1217d = uri;
            this.f1218e = i;
            this.f1219f = i2;
            this.g = fVar;
            this.h = cls;
        }

        @Override // glide.g_.a.j.j.d
        @NonNull
        public Class<DataT> a() {
            return this.h;
        }

        @Override // glide.g_.a.j.j.d
        public void b() {
            glide.g_.a.j.j.d<DataT> dVar = this.j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Nullable
        public final n.a<DataT> c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.b.b(g(this.f1217d), this.f1218e, this.f1219f, this.g);
            }
            return this.f1216c.b(f() ? MediaStore.setRequireOriginal(this.f1217d) : this.f1217d, this.f1218e, this.f1219f, this.g);
        }

        @Override // glide.g_.a.j.j.d
        public void cancel() {
            this.i = true;
            glide.g_.a.j.j.d<DataT> dVar = this.j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // glide.g_.a.j.j.d
        public void d(@NonNull Priority priority, @NonNull d.a<? super DataT> aVar) {
            try {
                glide.g_.a.j.j.d<DataT> e2 = e();
                if (e2 == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f1217d));
                    return;
                }
                this.j = e2;
                if (this.i) {
                    cancel();
                } else {
                    e2.d(priority, aVar);
                }
            } catch (FileNotFoundException e3) {
                aVar.c(e3);
            }
        }

        @Nullable
        public final glide.g_.a.j.j.d<DataT> e() {
            n.a<DataT> c2 = c();
            if (c2 != null) {
                return c2.f1204c;
            }
            return null;
        }

        public final boolean f() {
            return this.a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @NonNull
        public final File g(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor query = this.a.getContentResolver().query(uri, k, null, null, null);
                if (query != null && query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("_data"));
                    if (!TextUtils.isEmpty(string)) {
                        File file = new File(string);
                        if (query != null) {
                            query.close();
                        }
                        return file;
                    }
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // glide.g_.a.j.j.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public e(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.a = context.getApplicationContext();
        this.b = nVar;
        this.f1214c = nVar2;
        this.f1215d = cls;
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<DataT> b(@NonNull Uri uri, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        return new n.a<>(new glide.g_.a.o.d(uri), new d(this.a, this.b, this.f1214c, uri, i, i2, fVar, this.f1215d));
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && glide.g_.a.j.j.p.b.b(uri);
    }
}
