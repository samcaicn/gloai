package com.six.common.net.base;

import com.google.gson.JsonParseException;
import com.six.common.R;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import glide.t_.a.f;
import glide.w_.a.b.c;
import glide.w_.a.m.b;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.text.ParseException;
import k.a.l;
import org.json.JSONException;
import retrofit2.HttpException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class BaseObserver<T extends BaseObjectResponse> implements l<T> {
    public int a;
    public String b;
    public boolean c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum ExceptionReason {
        PARSE_ERROR,
        BAD_NETWORK,
        CONNECT_ERROR,
        CONNECT_TIMEOUT,
        UNKNOWN_ERROR
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ExceptionReason.values().length];
            a = iArr;
            try {
                iArr[ExceptionReason.CONNECT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ExceptionReason.CONNECT_TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ExceptionReason.BAD_NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ExceptionReason.PARSE_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ExceptionReason.UNKNOWN_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public BaseObserver() {
        this.c = true;
    }

    public BaseObserver(boolean z) {
        this.c = true;
        this.c = z;
    }

    public abstract void a(int i, String str);

    public void b(ExceptionReason exceptionReason) {
        int i = a.a[exceptionReason.ordinal()];
        String string = i != 1 ? i != 2 ? i != 3 ? i != 4 ? CommonApp.e().getString(R.string.unknown_error) : CommonApp.e().getString(R.string.parse_error) : CommonApp.e().getString(R.string.bad_network) : CommonApp.e().getString(R.string.connect_timeout) : CommonApp.e().getString(R.string.connect_error);
        BaseActivity baseActivity = (BaseActivity) c.i().j();
        if (baseActivity != null) {
            baseActivity.o();
        }
        a(this.a, string);
        glide.b("onError:_status:" + this.a + ",tip:" + string);
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onNext(T t) {
        this.a = t.getStatus();
        this.b = t.getMsg();
        BaseActivity baseActivity = (BaseActivity) c.i().j();
        if (baseActivity != null && this.c) {
            baseActivity.o();
        }
        int i = this.a;
        if (i == 200) {
            if (t.getData() != null) {
                d(this.b, t);
                return;
            } else {
                e(this.b);
                return;
            }
        }
        if (i != 401) {
            a(i, this.b);
            return;
        }
        b.f("当前账号已在其他设备登录~");
        glide.w_.a.b.b.D();
        c.i().l();
        a(this.a, this.b);
    }

    public abstract void d(String str, T t);

    public abstract void e(String str);

    public void onComplete() {
    }

    public void onError(Throwable th) {
        if (th instanceof HttpException) {
            b(ExceptionReason.BAD_NETWORK);
            return;
        }
        if ((th instanceof ConnectException) || (th instanceof UnknownHostException)) {
            b(ExceptionReason.CONNECT_ERROR);
            return;
        }
        if (th instanceof InterruptedIOException) {
            b(ExceptionReason.CONNECT_TIMEOUT);
        } else if ((th instanceof JsonParseException) || (th instanceof JSONException) || (th instanceof ParseException)) {
            b(ExceptionReason.PARSE_ERROR);
        } else {
            b(ExceptionReason.UNKNOWN_ERROR);
        }
    }

    public void onSubscribe(k.a.q.b bVar) {
    }
}
