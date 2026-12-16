package android.widget;

import android.content.Context;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Slog;
import android.view.View;
import com.oplus.aiwidget.IAIWidgetManagerService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AIWidgetEventHandlerExtImpl implements IAIWidgetEventHandlerExt {
    private static final String AISERVICE = "aiwidget";
    private static final boolean DEBUG = false;
    private static final String TAG = "AIWidgetEventHandlerExtImpl";
    private static volatile AIWidgetEventHandlerExtImpl sInstance = null;
    private IAIWidgetManagerService mAIWidgetManagerService;
    private View mBase;
    private Context mContext;

    private AIWidgetEventHandlerExtImpl(Object base) {
        this.mAIWidgetManagerService = null;
        this.mBase = null;
        this.mContext = null;
        if (base != null && (base instanceof View)) {
            this.mBase = (View) base;
        }
        if (base != null && (base instanceof Context)) {
            this.mContext = (Context) base;
        }
        this.mAIWidgetManagerService = IAIWidgetManagerService.Stub.asInterface(ServiceManager.getService(AISERVICE));
    }

    public static AIWidgetEventHandlerExtImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (AIWidgetEventHandlerExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new AIWidgetEventHandlerExtImpl(base);
                }
            }
        }
        return sInstance;
    }

    public void onViewTouchEvent(String invokePackageName, String invokeActivityName, String keyword, int viewId) {
        if (this.mAIWidgetManagerService != null) {
            try {
                this.mAIWidgetManagerService.handleViewTouchEvent(invokePackageName, invokeActivityName, keyword, viewId);
            } catch (RemoteException e) {
                Slog.e(TAG, "serviceRemote notify failed:" + e.getMessage());
            }
        }
    }

    public void onShareWindowShow(String invokePackageName, String invokeActivityName, int viewId) {
        if (this.mAIWidgetManagerService != null) {
            try {
                this.mAIWidgetManagerService.handleShareWindowShow(invokePackageName, invokeActivityName, viewId);
            } catch (RemoteException e) {
                Slog.e(TAG, "serviceRemote notify failed:" + e.getMessage());
            }
        }
    }
}
