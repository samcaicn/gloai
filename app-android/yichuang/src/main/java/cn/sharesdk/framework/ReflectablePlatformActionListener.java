package cn.sharesdk.framework;

import android.os.Handler;
import android.os.Message;
import com.mob.tools.utils.UIHandler;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class ReflectablePlatformActionListener implements PlatformActionListener {
    private int a;
    private Handler.Callback b;

    /* renamed from: c, reason: collision with root package name */
    private int f73c;

    /* renamed from: d, reason: collision with root package name */
    private Handler.Callback f74d;

    /* renamed from: e, reason: collision with root package name */
    private int f75e;

    /* renamed from: f, reason: collision with root package name */
    private Handler.Callback f76f;

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onCancel(Platform platform, int i) {
        if (this.f76f != null) {
            Message message = new Message();
            message.what = this.f75e;
            message.obj = new Object[]{platform, Integer.valueOf(i)};
            UIHandler.sendMessage(message, this.f76f);
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
        if (this.b != null) {
            Message message = new Message();
            message.what = this.a;
            message.obj = new Object[]{platform, Integer.valueOf(i), hashMap};
            UIHandler.sendMessage(message, this.b);
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onError(Platform platform, int i, Throwable th) {
        if (this.f74d != null) {
            Message message = new Message();
            message.what = this.f73c;
            message.obj = new Object[]{platform, Integer.valueOf(i), th};
            UIHandler.sendMessage(message, this.f74d);
        }
    }

    public void setOnCancelCallback(int i, Handler.Callback callback) {
        this.f75e = i;
        this.f76f = callback;
    }

    public void setOnCompleteCallback(int i, Handler.Callback callback) {
        this.a = i;
        this.b = callback;
    }

    public void setOnErrorCallback(int i, Handler.Callback callback) {
        this.f73c = i;
        this.f74d = callback;
    }
}
