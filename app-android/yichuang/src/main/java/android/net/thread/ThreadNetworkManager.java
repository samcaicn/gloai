package android.net.thread;

import android.annotation.SystemApi;
import android.content.Context;
import android.net.connectivity.android.net.thread.IThreadNetworkController;
import android.net.connectivity.android.net.thread.IThreadNetworkManager;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class ThreadNetworkManager {
    public static final String DISALLOW_THREAD_NETWORK = "no_thread_network";
    public static final String FEATURE_NAME = "android.hardware.thread_network";
    public static final String PERMISSION_THREAD_NETWORK_PRIVILEGED = "android.permission.THREAD_NETWORK_PRIVILEGED";
    public static final String SERVICE_NAME = "thread_network";
    private final Context mContext;
    private final List<ThreadNetworkController> mUnmodifiableControllerServices;

    public ThreadNetworkManager(Context context, IThreadNetworkManager managerService) {
        this(context, makeControllers(managerService));
    }

    private static List<ThreadNetworkController> makeControllers(IThreadNetworkManager managerService) {
        Objects.requireNonNull(managerService, "managerService cannot be null");
        try {
            List<IThreadNetworkController> controllerServices = managerService.getAllThreadNetworkControllers();
            return CollectionUtils.map(controllerServices, new Function() { // from class: android.net.thread.ThreadNetworkManager$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return new ThreadNetworkController((IThreadNetworkController) obj);
                }
            });
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
            return Collections.emptyList();
        }
    }

    private ThreadNetworkManager(Context context, List<ThreadNetworkController> controllerServices) {
        this.mContext = context;
        this.mUnmodifiableControllerServices = Collections.unmodifiableList(controllerServices);
    }

    public List<ThreadNetworkController> getAllThreadNetworkControllers() {
        return this.mUnmodifiableControllerServices;
    }
}
